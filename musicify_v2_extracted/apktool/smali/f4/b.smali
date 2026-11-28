.class public final Lf4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:LC3/K;

.field public final b:LC3/K;

.field public final c:LC3/K;

.field public final d:LC3/K;

.field public final e:Lf4/c;

.field public f:LZ3/p;

.field public g:I

.field public h:Z

.field public i:J

.field public j:I

.field public k:I

.field public l:I

.field public m:J

.field public n:Z

.field public o:Lf4/a;

.field public p:Lf4/e;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, LC3/K;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lf4/b;->a:LC3/K;

    .line 11
    .line 12
    new-instance v0, LC3/K;

    .line 13
    .line 14
    const/16 v1, 0x9

    .line 15
    .line 16
    invoke-direct {v0, v1}, LC3/K;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lf4/b;->b:LC3/K;

    .line 20
    .line 21
    new-instance v0, LC3/K;

    .line 22
    .line 23
    const/16 v1, 0xb

    .line 24
    .line 25
    invoke-direct {v0, v1}, LC3/K;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lf4/b;->c:LC3/K;

    .line 29
    .line 30
    new-instance v0, LC3/K;

    .line 31
    .line 32
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lf4/b;->d:LC3/K;

    .line 36
    .line 37
    new-instance v0, Lf4/c;

    .line 38
    .line 39
    new-instance v1, LZ3/l;

    .line 40
    .line 41
    invoke-direct {v1}, LZ3/l;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-direct {v0, v1}, Lf4/d;-><init>(LZ3/M;)V

    .line 45
    .line 46
    .line 47
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    iput-wide v1, v0, Lf4/c;->b:J

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    new-array v2, v1, [J

    .line 56
    .line 57
    iput-object v2, v0, Lf4/c;->c:[J

    .line 58
    .line 59
    new-array v1, v1, [J

    .line 60
    .line 61
    iput-object v1, v0, Lf4/c;->d:[J

    .line 62
    .line 63
    iput-object v0, p0, Lf4/b;->e:Lf4/c;

    .line 64
    .line 65
    const/4 v0, 0x1

    .line 66
    iput v0, p0, Lf4/b;->g:I

    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf4/b;->f:LZ3/p;

    .line 2
    .line 3
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lf4/b;->a:LC3/K;

    .line 2
    .line 3
    iget-object v0, p0, LC3/K;->a:[B

    .line 4
    .line 5
    check-cast p1, LZ3/j;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x3

    .line 9
    invoke-virtual {p1, v0, v1, v2, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, LC3/K;->N(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LC3/K;->D()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const v2, 0x464c56

    .line 20
    .line 21
    .line 22
    if-eq v0, v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, LC3/K;->a:[B

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    invoke-virtual {p1, v0, v1, v2, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1}, LC3/K;->N(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, LC3/K;->H()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    and-int/lit16 v0, v0, 0xfa

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object v0, p0, LC3/K;->a:[B

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-virtual {p1, v0, v1, v2, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v1}, LC3/K;->N(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, LC3/K;->m()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iput v1, p1, LZ3/j;->f:I

    .line 57
    .line 58
    invoke-virtual {p1, v0, v1}, LZ3/j;->c(IZ)Z

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, LC3/K;->a:[B

    .line 62
    .line 63
    invoke-virtual {p1, v0, v1, v2, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, LC3/K;->N(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, LC3/K;->m()I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-nez p0, :cond_2

    .line 74
    .line 75
    const/4 p0, 0x1

    .line 76
    return p0

    .line 77
    :cond_2
    :goto_0
    return v1
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 31
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lf4/b;->f:LZ3/p;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    :cond_0
    :goto_0
    iget v1, v0, Lf4/b;->g:I

    .line 9
    .line 10
    const/4 v2, 0x4

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x1

    .line 13
    const/16 v5, 0x9

    .line 14
    .line 15
    const/16 v6, 0x8

    .line 16
    .line 17
    const/4 v7, 0x2

    .line 18
    if-eq v1, v4, :cond_28

    .line 19
    .line 20
    const/4 v8, 0x3

    .line 21
    if-eq v1, v7, :cond_27

    .line 22
    .line 23
    if-eq v1, v8, :cond_25

    .line 24
    .line 25
    if-ne v1, v2, :cond_24

    .line 26
    .line 27
    iget-boolean v1, v0, Lf4/b;->h:Z

    .line 28
    .line 29
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    iget-object v12, v0, Lf4/b;->e:Lf4/c;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    iget-wide v13, v0, Lf4/b;->i:J

    .line 39
    .line 40
    iget-wide v10, v0, Lf4/b;->m:J

    .line 41
    .line 42
    add-long/2addr v13, v10

    .line 43
    :goto_1
    move-wide/from16 v18, v13

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    iget-wide v10, v12, Lf4/c;->b:J

    .line 47
    .line 48
    cmp-long v1, v10, v8

    .line 49
    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    const-wide/16 v18, 0x0

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    iget-wide v13, v0, Lf4/b;->m:J

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :goto_2
    iget v1, v0, Lf4/b;->k:I

    .line 59
    .line 60
    if-ne v1, v6, :cond_e

    .line 61
    .line 62
    iget-object v6, v0, Lf4/b;->o:Lf4/a;

    .line 63
    .line 64
    if-eqz v6, :cond_e

    .line 65
    .line 66
    iget-boolean v1, v0, Lf4/b;->n:Z

    .line 67
    .line 68
    if-nez v1, :cond_3

    .line 69
    .line 70
    iget-object v1, v0, Lf4/b;->f:LZ3/p;

    .line 71
    .line 72
    new-instance v5, LZ3/F$b;

    .line 73
    .line 74
    invoke-direct {v5, v8, v9}, LZ3/F$b;-><init>(J)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v1, v5}, LZ3/p;->b(LZ3/F;)V

    .line 78
    .line 79
    .line 80
    iput-boolean v4, v0, Lf4/b;->n:Z

    .line 81
    .line 82
    :cond_3
    iget-object v1, v0, Lf4/b;->o:Lf4/a;

    .line 83
    .line 84
    move-object/from16 v5, p1

    .line 85
    .line 86
    check-cast v5, LZ3/j;

    .line 87
    .line 88
    invoke-virtual {v0, v5}, Lf4/b;->f(LZ3/j;)LC3/K;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    iget-boolean v6, v1, Lf4/a;->b:Z

    .line 93
    .line 94
    const/4 v10, 0x1

    .line 95
    if-nez v6, :cond_9

    .line 96
    .line 97
    invoke-virtual {v5}, LC3/K;->A()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    shr-int/lit8 v11, v6, 0x4

    .line 102
    .line 103
    and-int/lit8 v11, v11, 0xf

    .line 104
    .line 105
    iput v11, v1, Lf4/a;->d:I

    .line 106
    .line 107
    iget-object v13, v1, Lf4/d;->a:LZ3/M;

    .line 108
    .line 109
    const-string v14, "video/x-flv"

    .line 110
    .line 111
    const/4 v15, 0x2

    .line 112
    if-ne v11, v15, :cond_4

    .line 113
    .line 114
    shr-int/2addr v6, v15

    .line 115
    and-int/lit8 v6, v6, 0x3

    .line 116
    .line 117
    sget-object v11, Lf4/a;->e:[I

    .line 118
    .line 119
    aget v6, v11, v6

    .line 120
    .line 121
    new-instance v11, Lz3/r$a;

    .line 122
    .line 123
    invoke-direct {v11}, Lz3/r$a;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-static {v14}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v14

    .line 130
    iput-object v14, v11, Lz3/r$a;->m:Ljava/lang/String;

    .line 131
    .line 132
    const-string v14, "audio/mpeg"

    .line 133
    .line 134
    invoke-static {v14}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v14

    .line 138
    iput-object v14, v11, Lz3/r$a;->n:Ljava/lang/String;

    .line 139
    .line 140
    iput v10, v11, Lz3/r$a;->F:I

    .line 141
    .line 142
    iput v6, v11, Lz3/r$a;->G:I

    .line 143
    .line 144
    invoke-static {v11, v13}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 145
    .line 146
    .line 147
    iput-boolean v10, v1, Lf4/a;->c:Z

    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_4
    const/4 v6, 0x7

    .line 151
    if-eq v11, v6, :cond_7

    .line 152
    .line 153
    const/16 v15, 0x8

    .line 154
    .line 155
    if-ne v11, v15, :cond_5

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_5
    const/16 v6, 0xa

    .line 159
    .line 160
    if-ne v11, v6, :cond_6

    .line 161
    .line 162
    goto :goto_5

    .line 163
    :cond_6
    new-instance v0, Lf4/d$a;

    .line 164
    .line 165
    new-instance v2, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    const-string v3, "Audio format not supported: "

    .line 168
    .line 169
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    iget v1, v1, Lf4/a;->d:I

    .line 173
    .line 174
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-direct {v0, v1}, Lf4/d$a;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v0

    .line 185
    :cond_7
    :goto_3
    if-ne v11, v6, :cond_8

    .line 186
    .line 187
    const-string v6, "audio/g711-alaw"

    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_8
    const-string v6, "audio/g711-mlaw"

    .line 191
    .line 192
    :goto_4
    new-instance v11, Lz3/r$a;

    .line 193
    .line 194
    invoke-direct {v11}, Lz3/r$a;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-static {v14}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v14

    .line 201
    iput-object v14, v11, Lz3/r$a;->m:Ljava/lang/String;

    .line 202
    .line 203
    invoke-static {v6}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    iput-object v6, v11, Lz3/r$a;->n:Ljava/lang/String;

    .line 208
    .line 209
    iput v10, v11, Lz3/r$a;->F:I

    .line 210
    .line 211
    const/16 v6, 0x1f40

    .line 212
    .line 213
    iput v6, v11, Lz3/r$a;->G:I

    .line 214
    .line 215
    invoke-static {v11, v13}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 216
    .line 217
    .line 218
    iput-boolean v10, v1, Lf4/a;->c:Z

    .line 219
    .line 220
    :goto_5
    iput-boolean v10, v1, Lf4/a;->b:Z

    .line 221
    .line 222
    goto :goto_6

    .line 223
    :cond_9
    invoke-virtual {v5, v10}, LC3/K;->O(I)V

    .line 224
    .line 225
    .line 226
    :goto_6
    iget v6, v1, Lf4/a;->d:I

    .line 227
    .line 228
    const/4 v10, 0x2

    .line 229
    iget-object v11, v1, Lf4/d;->a:LZ3/M;

    .line 230
    .line 231
    const/4 v13, 0x1

    .line 232
    if-ne v6, v10, :cond_a

    .line 233
    .line 234
    invoke-virtual {v5}, LC3/K;->a()I

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    invoke-interface {v11, v6, v5}, LZ3/M;->b(ILC3/K;)V

    .line 239
    .line 240
    .line 241
    iget-object v1, v1, Lf4/d;->a:LZ3/M;

    .line 242
    .line 243
    const/16 v20, 0x1

    .line 244
    .line 245
    const/16 v22, 0x0

    .line 246
    .line 247
    const/16 v23, 0x0

    .line 248
    .line 249
    move-object/from16 v17, v1

    .line 250
    .line 251
    move/from16 v21, v6

    .line 252
    .line 253
    invoke-interface/range {v17 .. v23}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 254
    .line 255
    .line 256
    goto :goto_7

    .line 257
    :cond_a
    invoke-virtual {v5}, LC3/K;->A()I

    .line 258
    .line 259
    .line 260
    move-result v6

    .line 261
    const/4 v10, 0x0

    .line 262
    if-nez v6, :cond_c

    .line 263
    .line 264
    iget-boolean v14, v1, Lf4/a;->c:Z

    .line 265
    .line 266
    if-nez v14, :cond_c

    .line 267
    .line 268
    invoke-virtual {v5}, LC3/K;->a()I

    .line 269
    .line 270
    .line 271
    move-result v6

    .line 272
    new-array v14, v6, [B

    .line 273
    .line 274
    invoke-virtual {v5, v14, v10, v6}, LC3/K;->k([BII)V

    .line 275
    .line 276
    .line 277
    new-instance v5, LC3/I;

    .line 278
    .line 279
    invoke-direct {v5, v14, v6}, LC3/I;-><init>([BI)V

    .line 280
    .line 281
    .line 282
    invoke-static {v5, v10}, LZ3/a;->b(LC3/I;Z)LZ3/a$a;

    .line 283
    .line 284
    .line 285
    move-result-object v5

    .line 286
    new-instance v6, Lz3/r$a;

    .line 287
    .line 288
    invoke-direct {v6}, Lz3/r$a;-><init>()V

    .line 289
    .line 290
    .line 291
    const-string v15, "video/x-flv"

    .line 292
    .line 293
    invoke-static {v15}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v15

    .line 297
    iput-object v15, v6, Lz3/r$a;->m:Ljava/lang/String;

    .line 298
    .line 299
    const-string v15, "audio/mp4a-latm"

    .line 300
    .line 301
    invoke-static {v15}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v15

    .line 305
    iput-object v15, v6, Lz3/r$a;->n:Ljava/lang/String;

    .line 306
    .line 307
    iget-object v15, v5, LZ3/a$a;->c:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v15, v6, Lz3/r$a;->j:Ljava/lang/String;

    .line 310
    .line 311
    iget v15, v5, LZ3/a$a;->b:I

    .line 312
    .line 313
    iput v15, v6, Lz3/r$a;->F:I

    .line 314
    .line 315
    iget v5, v5, LZ3/a$a;->a:I

    .line 316
    .line 317
    iput v5, v6, Lz3/r$a;->G:I

    .line 318
    .line 319
    invoke-static {v14}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    iput-object v5, v6, Lz3/r$a;->q:Ljava/util/List;

    .line 324
    .line 325
    invoke-static {v6, v11}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 326
    .line 327
    .line 328
    iput-boolean v13, v1, Lf4/a;->c:Z

    .line 329
    .line 330
    :cond_b
    move v13, v10

    .line 331
    goto :goto_7

    .line 332
    :cond_c
    iget v14, v1, Lf4/a;->d:I

    .line 333
    .line 334
    const/16 v15, 0xa

    .line 335
    .line 336
    if-ne v14, v15, :cond_d

    .line 337
    .line 338
    if-ne v6, v13, :cond_b

    .line 339
    .line 340
    :cond_d
    invoke-virtual {v5}, LC3/K;->a()I

    .line 341
    .line 342
    .line 343
    move-result v6

    .line 344
    invoke-interface {v11, v6, v5}, LZ3/M;->b(ILC3/K;)V

    .line 345
    .line 346
    .line 347
    iget-object v1, v1, Lf4/d;->a:LZ3/M;

    .line 348
    .line 349
    const/16 v20, 0x1

    .line 350
    .line 351
    const/16 v22, 0x0

    .line 352
    .line 353
    const/16 v23, 0x0

    .line 354
    .line 355
    move-object/from16 v17, v1

    .line 356
    .line 357
    move/from16 v21, v6

    .line 358
    .line 359
    invoke-interface/range {v17 .. v23}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 360
    .line 361
    .line 362
    :goto_7
    move v1, v4

    .line 363
    move-wide/from16 v16, v8

    .line 364
    .line 365
    goto/16 :goto_11

    .line 366
    .line 367
    :cond_e
    if-ne v1, v5, :cond_18

    .line 368
    .line 369
    iget-object v5, v0, Lf4/b;->p:Lf4/e;

    .line 370
    .line 371
    if-eqz v5, :cond_18

    .line 372
    .line 373
    iget-boolean v1, v0, Lf4/b;->n:Z

    .line 374
    .line 375
    if-nez v1, :cond_f

    .line 376
    .line 377
    iget-object v1, v0, Lf4/b;->f:LZ3/p;

    .line 378
    .line 379
    new-instance v5, LZ3/F$b;

    .line 380
    .line 381
    invoke-direct {v5, v8, v9}, LZ3/F$b;-><init>(J)V

    .line 382
    .line 383
    .line 384
    invoke-interface {v1, v5}, LZ3/p;->b(LZ3/F;)V

    .line 385
    .line 386
    .line 387
    iput-boolean v4, v0, Lf4/b;->n:Z

    .line 388
    .line 389
    :cond_f
    iget-object v1, v0, Lf4/b;->p:Lf4/e;

    .line 390
    .line 391
    move-object/from16 v5, p1

    .line 392
    .line 393
    check-cast v5, LZ3/j;

    .line 394
    .line 395
    invoke-virtual {v0, v5}, Lf4/b;->f(LZ3/j;)LC3/K;

    .line 396
    .line 397
    .line 398
    move-result-object v5

    .line 399
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v5}, LC3/K;->A()I

    .line 403
    .line 404
    .line 405
    move-result v6

    .line 406
    shr-int/lit8 v10, v6, 0x4

    .line 407
    .line 408
    and-int/lit8 v10, v10, 0xf

    .line 409
    .line 410
    and-int/lit8 v6, v6, 0xf

    .line 411
    .line 412
    const/4 v11, 0x7

    .line 413
    if-ne v6, v11, :cond_17

    .line 414
    .line 415
    iput v10, v1, Lf4/e;->g:I

    .line 416
    .line 417
    const/4 v6, 0x5

    .line 418
    if-eq v10, v6, :cond_10

    .line 419
    .line 420
    const/4 v6, 0x1

    .line 421
    goto :goto_8

    .line 422
    :cond_10
    const/4 v6, 0x0

    .line 423
    :goto_8
    if-eqz v6, :cond_16

    .line 424
    .line 425
    invoke-virtual {v5}, LC3/K;->A()I

    .line 426
    .line 427
    .line 428
    move-result v6

    .line 429
    const/4 v10, 0x3

    .line 430
    invoke-virtual {v5, v10}, LC3/K;->f(I)V

    .line 431
    .line 432
    .line 433
    iget-object v11, v5, LC3/K;->a:[B

    .line 434
    .line 435
    iget v13, v5, LC3/K;->b:I

    .line 436
    .line 437
    add-int/lit8 v14, v13, 0x1

    .line 438
    .line 439
    iput v14, v5, LC3/K;->b:I

    .line 440
    .line 441
    aget-byte v15, v11, v13

    .line 442
    .line 443
    and-int/lit16 v15, v15, 0xff

    .line 444
    .line 445
    shl-int/lit8 v15, v15, 0x18

    .line 446
    .line 447
    shr-int/lit8 v15, v15, 0x8

    .line 448
    .line 449
    move-wide/from16 v16, v8

    .line 450
    .line 451
    add-int/lit8 v8, v13, 0x2

    .line 452
    .line 453
    iput v8, v5, LC3/K;->b:I

    .line 454
    .line 455
    aget-byte v9, v11, v14

    .line 456
    .line 457
    and-int/lit16 v9, v9, 0xff

    .line 458
    .line 459
    shl-int/lit8 v9, v9, 0x8

    .line 460
    .line 461
    or-int/2addr v9, v15

    .line 462
    add-int/2addr v13, v10

    .line 463
    iput v13, v5, LC3/K;->b:I

    .line 464
    .line 465
    aget-byte v8, v11, v8

    .line 466
    .line 467
    and-int/lit16 v8, v8, 0xff

    .line 468
    .line 469
    or-int/2addr v8, v9

    .line 470
    int-to-long v8, v8

    .line 471
    const-wide/16 v10, 0x3e8

    .line 472
    .line 473
    mul-long/2addr v8, v10

    .line 474
    add-long v25, v8, v18

    .line 475
    .line 476
    const/4 v8, 0x1

    .line 477
    iget-object v9, v1, Lf4/d;->a:LZ3/M;

    .line 478
    .line 479
    const/4 v10, 0x0

    .line 480
    if-nez v6, :cond_12

    .line 481
    .line 482
    iget-boolean v11, v1, Lf4/e;->e:Z

    .line 483
    .line 484
    if-nez v11, :cond_12

    .line 485
    .line 486
    new-instance v6, LC3/K;

    .line 487
    .line 488
    invoke-virtual {v5}, LC3/K;->a()I

    .line 489
    .line 490
    .line 491
    move-result v11

    .line 492
    new-array v11, v11, [B

    .line 493
    .line 494
    invoke-direct {v6, v11}, LC3/K;-><init>([B)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v5}, LC3/K;->a()I

    .line 498
    .line 499
    .line 500
    move-result v13

    .line 501
    invoke-virtual {v5, v11, v10, v13}, LC3/K;->k([BII)V

    .line 502
    .line 503
    .line 504
    invoke-static {v6}, LZ3/d;->a(LC3/K;)LZ3/d;

    .line 505
    .line 506
    .line 507
    move-result-object v5

    .line 508
    iget v6, v5, LZ3/d;->b:I

    .line 509
    .line 510
    iput v6, v1, Lf4/e;->d:I

    .line 511
    .line 512
    new-instance v6, Lz3/r$a;

    .line 513
    .line 514
    invoke-direct {v6}, Lz3/r$a;-><init>()V

    .line 515
    .line 516
    .line 517
    const-string v11, "video/x-flv"

    .line 518
    .line 519
    invoke-static {v11}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v11

    .line 523
    iput-object v11, v6, Lz3/r$a;->m:Ljava/lang/String;

    .line 524
    .line 525
    const-string v11, "video/avc"

    .line 526
    .line 527
    invoke-static {v11}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 528
    .line 529
    .line 530
    move-result-object v11

    .line 531
    iput-object v11, v6, Lz3/r$a;->n:Ljava/lang/String;

    .line 532
    .line 533
    iget-object v11, v5, LZ3/d;->l:Ljava/lang/String;

    .line 534
    .line 535
    iput-object v11, v6, Lz3/r$a;->j:Ljava/lang/String;

    .line 536
    .line 537
    iget v11, v5, LZ3/d;->c:I

    .line 538
    .line 539
    iput v11, v6, Lz3/r$a;->u:I

    .line 540
    .line 541
    iget v11, v5, LZ3/d;->d:I

    .line 542
    .line 543
    iput v11, v6, Lz3/r$a;->v:I

    .line 544
    .line 545
    iget v11, v5, LZ3/d;->k:F

    .line 546
    .line 547
    iput v11, v6, Lz3/r$a;->A:F

    .line 548
    .line 549
    iget-object v5, v5, LZ3/d;->a:Ljava/util/ArrayList;

    .line 550
    .line 551
    iput-object v5, v6, Lz3/r$a;->q:Ljava/util/List;

    .line 552
    .line 553
    invoke-static {v6, v9}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 554
    .line 555
    .line 556
    iput-boolean v8, v1, Lf4/e;->e:Z

    .line 557
    .line 558
    :cond_11
    :goto_9
    move v8, v10

    .line 559
    goto :goto_c

    .line 560
    :cond_12
    if-ne v6, v8, :cond_11

    .line 561
    .line 562
    iget-boolean v6, v1, Lf4/e;->e:Z

    .line 563
    .line 564
    if-eqz v6, :cond_11

    .line 565
    .line 566
    iget v6, v1, Lf4/e;->g:I

    .line 567
    .line 568
    if-ne v6, v8, :cond_13

    .line 569
    .line 570
    move/from16 v27, v8

    .line 571
    .line 572
    goto :goto_a

    .line 573
    :cond_13
    move/from16 v27, v10

    .line 574
    .line 575
    :goto_a
    iget-boolean v6, v1, Lf4/e;->f:Z

    .line 576
    .line 577
    if-nez v6, :cond_14

    .line 578
    .line 579
    if-nez v27, :cond_14

    .line 580
    .line 581
    goto :goto_9

    .line 582
    :cond_14
    iget-object v6, v1, Lf4/e;->c:LC3/K;

    .line 583
    .line 584
    iget-object v11, v6, LC3/K;->a:[B

    .line 585
    .line 586
    aput-byte v10, v11, v10

    .line 587
    .line 588
    aput-byte v10, v11, v8

    .line 589
    .line 590
    const/4 v13, 0x2

    .line 591
    aput-byte v10, v11, v13

    .line 592
    .line 593
    iget v11, v1, Lf4/e;->d:I

    .line 594
    .line 595
    const/4 v13, 0x4

    .line 596
    rsub-int/lit8 v11, v11, 0x4

    .line 597
    .line 598
    move/from16 v28, v10

    .line 599
    .line 600
    :goto_b
    invoke-virtual {v5}, LC3/K;->a()I

    .line 601
    .line 602
    .line 603
    move-result v14

    .line 604
    if-lez v14, :cond_15

    .line 605
    .line 606
    iget-object v14, v6, LC3/K;->a:[B

    .line 607
    .line 608
    iget v15, v1, Lf4/e;->d:I

    .line 609
    .line 610
    invoke-virtual {v5, v14, v11, v15}, LC3/K;->k([BII)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v6, v10}, LC3/K;->N(I)V

    .line 614
    .line 615
    .line 616
    invoke-virtual {v6}, LC3/K;->E()I

    .line 617
    .line 618
    .line 619
    move-result v14

    .line 620
    iget-object v15, v1, Lf4/e;->b:LC3/K;

    .line 621
    .line 622
    invoke-virtual {v15, v10}, LC3/K;->N(I)V

    .line 623
    .line 624
    .line 625
    invoke-interface {v9, v13, v15}, LZ3/M;->b(ILC3/K;)V

    .line 626
    .line 627
    .line 628
    add-int/lit8 v28, v28, 0x4

    .line 629
    .line 630
    invoke-interface {v9, v14, v5}, LZ3/M;->b(ILC3/K;)V

    .line 631
    .line 632
    .line 633
    add-int v28, v28, v14

    .line 634
    .line 635
    goto :goto_b

    .line 636
    :cond_15
    const/16 v30, 0x0

    .line 637
    .line 638
    iget-object v5, v1, Lf4/d;->a:LZ3/M;

    .line 639
    .line 640
    const/16 v29, 0x0

    .line 641
    .line 642
    move-object/from16 v24, v5

    .line 643
    .line 644
    invoke-interface/range {v24 .. v30}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 645
    .line 646
    .line 647
    iput-boolean v8, v1, Lf4/e;->f:Z

    .line 648
    .line 649
    :goto_c
    if-eqz v8, :cond_20

    .line 650
    .line 651
    move v13, v4

    .line 652
    goto :goto_d

    .line 653
    :cond_16
    move-wide/from16 v16, v8

    .line 654
    .line 655
    goto/16 :goto_10

    .line 656
    .line 657
    :goto_d
    move v1, v4

    .line 658
    goto/16 :goto_11

    .line 659
    .line 660
    :cond_17
    new-instance v0, Lf4/d$a;

    .line 661
    .line 662
    const-string v1, "Video format not supported: "

    .line 663
    .line 664
    invoke-static {v6, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v1

    .line 668
    invoke-direct {v0, v1}, Lf4/d$a;-><init>(Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    throw v0

    .line 672
    :cond_18
    move-wide/from16 v16, v8

    .line 673
    .line 674
    const/16 v5, 0x12

    .line 675
    .line 676
    if-ne v1, v5, :cond_21

    .line 677
    .line 678
    iget-boolean v1, v0, Lf4/b;->n:Z

    .line 679
    .line 680
    if-nez v1, :cond_21

    .line 681
    .line 682
    move-object/from16 v1, p1

    .line 683
    .line 684
    check-cast v1, LZ3/j;

    .line 685
    .line 686
    invoke-virtual {v0, v1}, Lf4/b;->f(LZ3/j;)LC3/K;

    .line 687
    .line 688
    .line 689
    move-result-object v1

    .line 690
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 691
    .line 692
    .line 693
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 694
    .line 695
    .line 696
    invoke-virtual {v1}, LC3/K;->A()I

    .line 697
    .line 698
    .line 699
    move-result v5

    .line 700
    const/4 v6, 0x2

    .line 701
    const/4 v8, 0x0

    .line 702
    if-eq v5, v6, :cond_19

    .line 703
    .line 704
    goto/16 :goto_f

    .line 705
    .line 706
    :cond_19
    invoke-static {v1}, Lf4/c;->c(LC3/K;)Ljava/lang/String;

    .line 707
    .line 708
    .line 709
    move-result-object v5

    .line 710
    const-string v6, "onMetaData"

    .line 711
    .line 712
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    move-result v5

    .line 716
    if-nez v5, :cond_1a

    .line 717
    .line 718
    goto/16 :goto_f

    .line 719
    .line 720
    :cond_1a
    invoke-virtual {v1}, LC3/K;->a()I

    .line 721
    .line 722
    .line 723
    move-result v5

    .line 724
    if-nez v5, :cond_1b

    .line 725
    .line 726
    goto/16 :goto_f

    .line 727
    .line 728
    :cond_1b
    invoke-virtual {v1}, LC3/K;->A()I

    .line 729
    .line 730
    .line 731
    move-result v5

    .line 732
    const/16 v6, 0x8

    .line 733
    .line 734
    if-eq v5, v6, :cond_1c

    .line 735
    .line 736
    goto/16 :goto_f

    .line 737
    .line 738
    :cond_1c
    invoke-static {v1}, Lf4/c;->b(LC3/K;)Ljava/util/HashMap;

    .line 739
    .line 740
    .line 741
    move-result-object v1

    .line 742
    const-string v5, "duration"

    .line 743
    .line 744
    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v5

    .line 748
    instance-of v6, v5, Ljava/lang/Double;

    .line 749
    .line 750
    const-wide v9, 0x412e848000000000L    # 1000000.0

    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    if-eqz v6, :cond_1d

    .line 756
    .line 757
    check-cast v5, Ljava/lang/Double;

    .line 758
    .line 759
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 760
    .line 761
    .line 762
    move-result-wide v5

    .line 763
    const-wide/16 v13, 0x0

    .line 764
    .line 765
    cmpl-double v11, v5, v13

    .line 766
    .line 767
    if-lez v11, :cond_1d

    .line 768
    .line 769
    mul-double/2addr v5, v9

    .line 770
    double-to-long v5, v5

    .line 771
    iput-wide v5, v12, Lf4/c;->b:J

    .line 772
    .line 773
    :cond_1d
    const-string v5, "keyframes"

    .line 774
    .line 775
    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 776
    .line 777
    .line 778
    move-result-object v1

    .line 779
    instance-of v5, v1, Ljava/util/Map;

    .line 780
    .line 781
    if-eqz v5, :cond_1f

    .line 782
    .line 783
    check-cast v1, Ljava/util/Map;

    .line 784
    .line 785
    const-string v5, "filepositions"

    .line 786
    .line 787
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    move-result-object v5

    .line 791
    const-string v6, "times"

    .line 792
    .line 793
    invoke-interface {v1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 794
    .line 795
    .line 796
    move-result-object v1

    .line 797
    instance-of v6, v5, Ljava/util/List;

    .line 798
    .line 799
    if-eqz v6, :cond_1f

    .line 800
    .line 801
    instance-of v6, v1, Ljava/util/List;

    .line 802
    .line 803
    if-eqz v6, :cond_1f

    .line 804
    .line 805
    check-cast v5, Ljava/util/List;

    .line 806
    .line 807
    check-cast v1, Ljava/util/List;

    .line 808
    .line 809
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 810
    .line 811
    .line 812
    move-result v6

    .line 813
    new-array v11, v6, [J

    .line 814
    .line 815
    iput-object v11, v12, Lf4/c;->c:[J

    .line 816
    .line 817
    new-array v11, v6, [J

    .line 818
    .line 819
    iput-object v11, v12, Lf4/c;->d:[J

    .line 820
    .line 821
    move v11, v8

    .line 822
    :goto_e
    if-ge v11, v6, :cond_1f

    .line 823
    .line 824
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v13

    .line 828
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 829
    .line 830
    .line 831
    move-result-object v14

    .line 832
    instance-of v15, v14, Ljava/lang/Double;

    .line 833
    .line 834
    if-eqz v15, :cond_1e

    .line 835
    .line 836
    instance-of v15, v13, Ljava/lang/Double;

    .line 837
    .line 838
    if-eqz v15, :cond_1e

    .line 839
    .line 840
    iget-object v15, v12, Lf4/c;->c:[J

    .line 841
    .line 842
    check-cast v14, Ljava/lang/Double;

    .line 843
    .line 844
    invoke-virtual {v14}, Ljava/lang/Double;->doubleValue()D

    .line 845
    .line 846
    .line 847
    move-result-wide v18

    .line 848
    move-wide/from16 v20, v9

    .line 849
    .line 850
    mul-double v9, v18, v20

    .line 851
    .line 852
    double-to-long v9, v9

    .line 853
    aput-wide v9, v15, v11

    .line 854
    .line 855
    iget-object v9, v12, Lf4/c;->d:[J

    .line 856
    .line 857
    check-cast v13, Ljava/lang/Double;

    .line 858
    .line 859
    invoke-virtual {v13}, Ljava/lang/Double;->longValue()J

    .line 860
    .line 861
    .line 862
    move-result-wide v13

    .line 863
    aput-wide v13, v9, v11

    .line 864
    .line 865
    add-int/lit8 v11, v11, 0x1

    .line 866
    .line 867
    move-wide/from16 v9, v20

    .line 868
    .line 869
    goto :goto_e

    .line 870
    :cond_1e
    new-array v1, v8, [J

    .line 871
    .line 872
    iput-object v1, v12, Lf4/c;->c:[J

    .line 873
    .line 874
    new-array v1, v8, [J

    .line 875
    .line 876
    iput-object v1, v12, Lf4/c;->d:[J

    .line 877
    .line 878
    :cond_1f
    :goto_f
    iget-wide v5, v12, Lf4/c;->b:J

    .line 879
    .line 880
    cmp-long v1, v5, v16

    .line 881
    .line 882
    if-eqz v1, :cond_20

    .line 883
    .line 884
    iget-object v1, v0, Lf4/b;->f:LZ3/p;

    .line 885
    .line 886
    new-instance v8, LZ3/C;

    .line 887
    .line 888
    iget-object v9, v12, Lf4/c;->d:[J

    .line 889
    .line 890
    iget-object v10, v12, Lf4/c;->c:[J

    .line 891
    .line 892
    invoke-direct {v8, v5, v6, v9, v10}, LZ3/C;-><init>(J[J[J)V

    .line 893
    .line 894
    .line 895
    invoke-interface {v1, v8}, LZ3/p;->b(LZ3/F;)V

    .line 896
    .line 897
    .line 898
    iput-boolean v4, v0, Lf4/b;->n:Z

    .line 899
    .line 900
    :cond_20
    :goto_10
    move v13, v3

    .line 901
    goto/16 :goto_d

    .line 902
    .line 903
    :cond_21
    iget v1, v0, Lf4/b;->l:I

    .line 904
    .line 905
    move-object/from16 v5, p1

    .line 906
    .line 907
    check-cast v5, LZ3/j;

    .line 908
    .line 909
    invoke-virtual {v5, v1, v3}, LZ3/j;->h(IZ)Z

    .line 910
    .line 911
    .line 912
    move v1, v3

    .line 913
    move v13, v1

    .line 914
    :goto_11
    iget-boolean v5, v0, Lf4/b;->h:Z

    .line 915
    .line 916
    if-nez v5, :cond_23

    .line 917
    .line 918
    if-eqz v13, :cond_23

    .line 919
    .line 920
    iput-boolean v4, v0, Lf4/b;->h:Z

    .line 921
    .line 922
    iget-wide v4, v12, Lf4/c;->b:J

    .line 923
    .line 924
    cmp-long v4, v4, v16

    .line 925
    .line 926
    if-nez v4, :cond_22

    .line 927
    .line 928
    iget-wide v4, v0, Lf4/b;->m:J

    .line 929
    .line 930
    neg-long v10, v4

    .line 931
    goto :goto_12

    .line 932
    :cond_22
    const-wide/16 v10, 0x0

    .line 933
    .line 934
    :goto_12
    iput-wide v10, v0, Lf4/b;->i:J

    .line 935
    .line 936
    :cond_23
    iput v2, v0, Lf4/b;->j:I

    .line 937
    .line 938
    iput v7, v0, Lf4/b;->g:I

    .line 939
    .line 940
    if-eqz v1, :cond_0

    .line 941
    .line 942
    return v3

    .line 943
    :cond_24
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 944
    .line 945
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 946
    .line 947
    .line 948
    throw v0

    .line 949
    :cond_25
    iget-object v1, v0, Lf4/b;->c:LC3/K;

    .line 950
    .line 951
    iget-object v5, v1, LC3/K;->a:[B

    .line 952
    .line 953
    const/16 v6, 0xb

    .line 954
    .line 955
    move-object/from16 v7, p1

    .line 956
    .line 957
    check-cast v7, LZ3/j;

    .line 958
    .line 959
    invoke-virtual {v7, v5, v3, v6, v4}, LZ3/j;->readFully([BIIZ)Z

    .line 960
    .line 961
    .line 962
    move-result v4

    .line 963
    if-nez v4, :cond_26

    .line 964
    .line 965
    goto :goto_13

    .line 966
    :cond_26
    invoke-virtual {v1, v3}, LC3/K;->N(I)V

    .line 967
    .line 968
    .line 969
    invoke-virtual {v1}, LC3/K;->A()I

    .line 970
    .line 971
    .line 972
    move-result v3

    .line 973
    iput v3, v0, Lf4/b;->k:I

    .line 974
    .line 975
    invoke-virtual {v1}, LC3/K;->D()I

    .line 976
    .line 977
    .line 978
    move-result v3

    .line 979
    iput v3, v0, Lf4/b;->l:I

    .line 980
    .line 981
    invoke-virtual {v1}, LC3/K;->D()I

    .line 982
    .line 983
    .line 984
    move-result v3

    .line 985
    int-to-long v3, v3

    .line 986
    iput-wide v3, v0, Lf4/b;->m:J

    .line 987
    .line 988
    invoke-virtual {v1}, LC3/K;->A()I

    .line 989
    .line 990
    .line 991
    move-result v3

    .line 992
    shl-int/lit8 v3, v3, 0x18

    .line 993
    .line 994
    int-to-long v3, v3

    .line 995
    iget-wide v5, v0, Lf4/b;->m:J

    .line 996
    .line 997
    or-long/2addr v3, v5

    .line 998
    const-wide/16 v5, 0x3e8

    .line 999
    .line 1000
    mul-long/2addr v3, v5

    .line 1001
    iput-wide v3, v0, Lf4/b;->m:J

    .line 1002
    .line 1003
    invoke-virtual {v1, v8}, LC3/K;->O(I)V

    .line 1004
    .line 1005
    .line 1006
    iput v2, v0, Lf4/b;->g:I

    .line 1007
    .line 1008
    goto/16 :goto_0

    .line 1009
    .line 1010
    :cond_27
    iget v1, v0, Lf4/b;->j:I

    .line 1011
    .line 1012
    move-object/from16 v2, p1

    .line 1013
    .line 1014
    check-cast v2, LZ3/j;

    .line 1015
    .line 1016
    invoke-virtual {v2, v1, v3}, LZ3/j;->h(IZ)Z

    .line 1017
    .line 1018
    .line 1019
    iput v3, v0, Lf4/b;->j:I

    .line 1020
    .line 1021
    iput v8, v0, Lf4/b;->g:I

    .line 1022
    .line 1023
    goto/16 :goto_0

    .line 1024
    .line 1025
    :cond_28
    iget-object v1, v0, Lf4/b;->b:LC3/K;

    .line 1026
    .line 1027
    iget-object v8, v1, LC3/K;->a:[B

    .line 1028
    .line 1029
    move-object/from16 v9, p1

    .line 1030
    .line 1031
    check-cast v9, LZ3/j;

    .line 1032
    .line 1033
    invoke-virtual {v9, v8, v3, v5, v4}, LZ3/j;->readFully([BIIZ)Z

    .line 1034
    .line 1035
    .line 1036
    move-result v8

    .line 1037
    if-nez v8, :cond_29

    .line 1038
    .line 1039
    :goto_13
    const/4 v0, -0x1

    .line 1040
    return v0

    .line 1041
    :cond_29
    invoke-virtual {v1, v3}, LC3/K;->N(I)V

    .line 1042
    .line 1043
    .line 1044
    invoke-virtual {v1, v2}, LC3/K;->O(I)V

    .line 1045
    .line 1046
    .line 1047
    invoke-virtual {v1}, LC3/K;->A()I

    .line 1048
    .line 1049
    .line 1050
    move-result v2

    .line 1051
    and-int/lit8 v8, v2, 0x4

    .line 1052
    .line 1053
    if-eqz v8, :cond_2a

    .line 1054
    .line 1055
    move v8, v4

    .line 1056
    goto :goto_14

    .line 1057
    :cond_2a
    move v8, v3

    .line 1058
    :goto_14
    and-int/lit8 v2, v2, 0x1

    .line 1059
    .line 1060
    if-eqz v2, :cond_2b

    .line 1061
    .line 1062
    move v3, v4

    .line 1063
    :cond_2b
    if-eqz v8, :cond_2c

    .line 1064
    .line 1065
    iget-object v2, v0, Lf4/b;->o:Lf4/a;

    .line 1066
    .line 1067
    if-nez v2, :cond_2c

    .line 1068
    .line 1069
    new-instance v2, Lf4/a;

    .line 1070
    .line 1071
    iget-object v8, v0, Lf4/b;->f:LZ3/p;

    .line 1072
    .line 1073
    invoke-interface {v8, v6, v4}, LZ3/p;->track(II)LZ3/M;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v4

    .line 1077
    invoke-direct {v2, v4}, Lf4/d;-><init>(LZ3/M;)V

    .line 1078
    .line 1079
    .line 1080
    iput-object v2, v0, Lf4/b;->o:Lf4/a;

    .line 1081
    .line 1082
    :cond_2c
    if-eqz v3, :cond_2d

    .line 1083
    .line 1084
    iget-object v2, v0, Lf4/b;->p:Lf4/e;

    .line 1085
    .line 1086
    if-nez v2, :cond_2d

    .line 1087
    .line 1088
    new-instance v2, Lf4/e;

    .line 1089
    .line 1090
    iget-object v3, v0, Lf4/b;->f:LZ3/p;

    .line 1091
    .line 1092
    invoke-interface {v3, v5, v7}, LZ3/p;->track(II)LZ3/M;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v3

    .line 1096
    invoke-direct {v2, v3}, Lf4/e;-><init>(LZ3/M;)V

    .line 1097
    .line 1098
    .line 1099
    iput-object v2, v0, Lf4/b;->p:Lf4/e;

    .line 1100
    .line 1101
    :cond_2d
    iget-object v2, v0, Lf4/b;->f:LZ3/p;

    .line 1102
    .line 1103
    invoke-interface {v2}, LZ3/p;->endTracks()V

    .line 1104
    .line 1105
    .line 1106
    invoke-virtual {v1}, LC3/K;->m()I

    .line 1107
    .line 1108
    .line 1109
    move-result v1

    .line 1110
    add-int/lit8 v1, v1, -0x5

    .line 1111
    .line 1112
    iput v1, v0, Lf4/b;->j:I

    .line 1113
    .line 1114
    iput v7, v0, Lf4/b;->g:I

    .line 1115
    .line 1116
    goto/16 :goto_0
.end method

.method public final f(LZ3/j;)LC3/K;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lf4/b;->l:I

    .line 2
    .line 3
    iget-object v1, p0, Lf4/b;->d:LC3/K;

    .line 4
    .line 5
    iget-object v2, v1, LC3/K;->a:[B

    .line 6
    .line 7
    array-length v3, v2

    .line 8
    const/4 v4, 0x0

    .line 9
    if-le v0, v3, :cond_0

    .line 10
    .line 11
    array-length v2, v2

    .line 12
    mul-int/lit8 v2, v2, 0x2

    .line 13
    .line 14
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    new-array v0, v0, [B

    .line 19
    .line 20
    invoke-virtual {v1, v0, v4}, LC3/K;->L([BI)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1, v4}, LC3/K;->N(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget v0, p0, Lf4/b;->l:I

    .line 28
    .line 29
    invoke-virtual {v1, v0}, LC3/K;->M(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v1, LC3/K;->a:[B

    .line 33
    .line 34
    iget p0, p0, Lf4/b;->l:I

    .line 35
    .line 36
    invoke-virtual {p1, v0, v4, p0, v4}, LZ3/j;->readFully([BIIZ)Z

    .line 37
    .line 38
    .line 39
    return-object v1
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 0

    .line 1
    const-wide/16 p3, 0x0

    .line 2
    .line 3
    cmp-long p1, p1, p3

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput p1, p0, Lf4/b;->g:I

    .line 10
    .line 11
    iput-boolean p2, p0, Lf4/b;->h:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x3

    .line 15
    iput p1, p0, Lf4/b;->g:I

    .line 16
    .line 17
    :goto_0
    iput p2, p0, Lf4/b;->j:I

    .line 18
    .line 19
    return-void
.end method
