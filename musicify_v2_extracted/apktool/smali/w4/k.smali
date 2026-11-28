.class public final Lw4/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw4/k$a;
    }
.end annotation


# instance fields
.field public final a:Lw4/n;

.field public final b:Lz3/r;

.field public final c:Ljava/util/ArrayList;

.field public final d:LC3/K;

.field public e:[B

.field public f:LZ3/M;

.field public g:I

.field public h:I

.field public i:[J

.field public j:J


# direct methods
.method public constructor <init>(Lw4/n;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw4/k;->a:Lw4/n;

    .line 5
    .line 6
    sget-object p1, LC3/d0;->f:[B

    .line 7
    .line 8
    iput-object p1, p0, Lw4/k;->e:[B

    .line 9
    .line 10
    new-instance p1, LC3/K;

    .line 11
    .line 12
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lw4/k;->d:LC3/K;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, Lw4/k;->b:Lz3/r;

    .line 19
    .line 20
    new-instance p1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lw4/k;->c:Ljava/util/ArrayList;

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    iput p1, p0, Lw4/k;->h:I

    .line 29
    .line 30
    sget-object p1, LC3/d0;->g:[J

    .line 31
    .line 32
    iput-object p1, p0, Lw4/k;->i:[J

    .line 33
    .line 34
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    iput-wide v0, p0, Lw4/k;->j:J

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 7

    .line 1
    iget v0, p0, Lw4/k;->h:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    invoke-interface {p1, v1, v0}, LZ3/p;->track(II)LZ3/M;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lw4/k;->f:LZ3/M;

    .line 19
    .line 20
    iget-object v3, p0, Lw4/k;->b:Lz3/r;

    .line 21
    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    invoke-interface {v0, v3}, LZ3/M;->f(Lz3/r;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p1}, LZ3/p;->endTracks()V

    .line 28
    .line 29
    .line 30
    new-instance v0, LZ3/C;

    .line 31
    .line 32
    const-wide/16 v3, 0x0

    .line 33
    .line 34
    new-array v5, v2, [J

    .line 35
    .line 36
    aput-wide v3, v5, v1

    .line 37
    .line 38
    new-array v6, v2, [J

    .line 39
    .line 40
    aput-wide v3, v6, v1

    .line 41
    .line 42
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    invoke-direct {v0, v3, v4, v5, v6}, LZ3/C;-><init>(J[J[J)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p1, v0}, LZ3/p;->b(LZ3/F;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iput v2, p0, Lw4/k;->h:I

    .line 54
    .line 55
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lw4/k;->h:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v4, 0x5

    .line 10
    if-eq v1, v4, :cond_0

    .line 11
    .line 12
    move v1, v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v2

    .line 15
    :goto_0
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 16
    .line 17
    .line 18
    iget v1, v0, Lw4/k;->h:I

    .line 19
    .line 20
    const/4 v4, 0x2

    .line 21
    const/16 v5, 0x400

    .line 22
    .line 23
    const-wide/16 v6, -0x1

    .line 24
    .line 25
    if-ne v1, v3, :cond_3

    .line 26
    .line 27
    move-object/from16 v1, p1

    .line 28
    .line 29
    check-cast v1, LZ3/j;

    .line 30
    .line 31
    iget-wide v8, v1, LZ3/j;->c:J

    .line 32
    .line 33
    cmp-long v1, v8, v6

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    move-object/from16 v1, p1

    .line 38
    .line 39
    check-cast v1, LZ3/j;

    .line 40
    .line 41
    iget-wide v8, v1, LZ3/j;->c:J

    .line 42
    .line 43
    invoke-static {v8, v9}, LYf/b;->i1(J)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v1, v5

    .line 49
    :goto_1
    iget-object v8, v0, Lw4/k;->e:[B

    .line 50
    .line 51
    array-length v8, v8

    .line 52
    if-le v1, v8, :cond_2

    .line 53
    .line 54
    new-array v1, v1, [B

    .line 55
    .line 56
    iput-object v1, v0, Lw4/k;->e:[B

    .line 57
    .line 58
    :cond_2
    iput v2, v0, Lw4/k;->g:I

    .line 59
    .line 60
    iput v4, v0, Lw4/k;->h:I

    .line 61
    .line 62
    :cond_3
    iget v1, v0, Lw4/k;->h:I

    .line 63
    .line 64
    iget-object v8, v0, Lw4/k;->c:Ljava/util/ArrayList;

    .line 65
    .line 66
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    const/4 v11, 0x4

    .line 72
    const/4 v12, -0x1

    .line 73
    if-ne v1, v4, :cond_a

    .line 74
    .line 75
    iget-object v1, v0, Lw4/k;->e:[B

    .line 76
    .line 77
    array-length v4, v1

    .line 78
    iget v13, v0, Lw4/k;->g:I

    .line 79
    .line 80
    if-ne v4, v13, :cond_4

    .line 81
    .line 82
    array-length v4, v1

    .line 83
    add-int/2addr v4, v5

    .line 84
    invoke-static {v1, v4}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    iput-object v1, v0, Lw4/k;->e:[B

    .line 89
    .line 90
    :cond_4
    iget-object v1, v0, Lw4/k;->e:[B

    .line 91
    .line 92
    iget v4, v0, Lw4/k;->g:I

    .line 93
    .line 94
    array-length v13, v1

    .line 95
    sub-int/2addr v13, v4

    .line 96
    move-object/from16 v14, p1

    .line 97
    .line 98
    check-cast v14, LZ3/j;

    .line 99
    .line 100
    invoke-virtual {v14, v1, v4, v13}, LZ3/j;->read([BII)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eq v1, v12, :cond_5

    .line 105
    .line 106
    iget v4, v0, Lw4/k;->g:I

    .line 107
    .line 108
    add-int/2addr v4, v1

    .line 109
    iput v4, v0, Lw4/k;->g:I

    .line 110
    .line 111
    :cond_5
    iget-wide v13, v14, LZ3/j;->c:J

    .line 112
    .line 113
    cmp-long v4, v13, v6

    .line 114
    .line 115
    if-eqz v4, :cond_6

    .line 116
    .line 117
    iget v4, v0, Lw4/k;->g:I

    .line 118
    .line 119
    move-wide v15, v6

    .line 120
    int-to-long v5, v4

    .line 121
    cmp-long v4, v5, v13

    .line 122
    .line 123
    if-eqz v4, :cond_7

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    move-wide v15, v6

    .line 127
    :goto_2
    if-ne v1, v12, :cond_b

    .line 128
    .line 129
    :cond_7
    :try_start_0
    iget-wide v4, v0, Lw4/k;->j:J

    .line 130
    .line 131
    cmp-long v1, v4, v9

    .line 132
    .line 133
    if-eqz v1, :cond_8

    .line 134
    .line 135
    new-instance v1, Lw4/n$b;

    .line 136
    .line 137
    invoke-direct {v1, v4, v5, v3}, Lw4/n$b;-><init>(JZ)V

    .line 138
    .line 139
    .line 140
    :goto_3
    move-object/from16 v21, v1

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_8
    sget-object v1, Lw4/n$b;->c:Lw4/n$b;

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :goto_4
    iget-object v1, v0, Lw4/k;->a:Lw4/n;

    .line 147
    .line 148
    iget-object v4, v0, Lw4/k;->e:[B

    .line 149
    .line 150
    iget v5, v0, Lw4/k;->g:I

    .line 151
    .line 152
    new-instance v6, LD9/o;

    .line 153
    .line 154
    const/4 v7, 0x6

    .line 155
    invoke-direct {v6, v0, v7}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 156
    .line 157
    .line 158
    const/16 v19, 0x0

    .line 159
    .line 160
    move-object/from16 v17, v1

    .line 161
    .line 162
    move-object/from16 v18, v4

    .line 163
    .line 164
    move/from16 v20, v5

    .line 165
    .line 166
    move-object/from16 v22, v6

    .line 167
    .line 168
    invoke-interface/range {v17 .. v22}, Lw4/n;->b([BIILw4/n$b;LC3/o;)V

    .line 169
    .line 170
    .line 171
    invoke-static {v8}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    new-array v1, v1, [J

    .line 179
    .line 180
    iput-object v1, v0, Lw4/k;->i:[J

    .line 181
    .line 182
    move v1, v2

    .line 183
    :goto_5
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    if-ge v1, v4, :cond_9

    .line 188
    .line 189
    iget-object v4, v0, Lw4/k;->i:[J

    .line 190
    .line 191
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    check-cast v5, Lw4/k$a;

    .line 196
    .line 197
    iget-wide v5, v5, Lw4/k$a;->a:J

    .line 198
    .line 199
    aput-wide v5, v4, v1

    .line 200
    .line 201
    add-int/lit8 v1, v1, 0x1

    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_9
    sget-object v1, LC3/d0;->f:[B

    .line 205
    .line 206
    iput-object v1, v0, Lw4/k;->e:[B
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 207
    .line 208
    iput v11, v0, Lw4/k;->h:I

    .line 209
    .line 210
    goto :goto_6

    .line 211
    :catch_0
    move-exception v0

    .line 212
    const-string v1, "SubtitleParser failed."

    .line 213
    .line 214
    invoke-static {v0, v1}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    throw v0

    .line 219
    :cond_a
    move-wide v15, v6

    .line 220
    :cond_b
    :goto_6
    iget v1, v0, Lw4/k;->h:I

    .line 221
    .line 222
    const/4 v4, 0x3

    .line 223
    if-ne v1, v4, :cond_f

    .line 224
    .line 225
    move-object/from16 v1, p1

    .line 226
    .line 227
    check-cast v1, LZ3/j;

    .line 228
    .line 229
    iget-wide v4, v1, LZ3/j;->c:J

    .line 230
    .line 231
    cmp-long v1, v4, v15

    .line 232
    .line 233
    if-eqz v1, :cond_c

    .line 234
    .line 235
    move-object/from16 v1, p1

    .line 236
    .line 237
    check-cast v1, LZ3/j;

    .line 238
    .line 239
    iget-wide v4, v1, LZ3/j;->c:J

    .line 240
    .line 241
    invoke-static {v4, v5}, LYf/b;->i1(J)I

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    goto :goto_7

    .line 246
    :cond_c
    const/16 v5, 0x400

    .line 247
    .line 248
    :goto_7
    move-object/from16 v1, p1

    .line 249
    .line 250
    check-cast v1, LZ3/j;

    .line 251
    .line 252
    invoke-virtual {v1, v5}, LZ3/j;->g(I)I

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    if-ne v1, v12, :cond_f

    .line 257
    .line 258
    iget-wide v4, v0, Lw4/k;->j:J

    .line 259
    .line 260
    cmp-long v1, v4, v9

    .line 261
    .line 262
    if-nez v1, :cond_d

    .line 263
    .line 264
    move v1, v2

    .line 265
    goto :goto_8

    .line 266
    :cond_d
    iget-object v1, v0, Lw4/k;->i:[J

    .line 267
    .line 268
    invoke-static {v1, v4, v5, v3}, LC3/d0;->f([JJZ)I

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    :goto_8
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 273
    .line 274
    .line 275
    move-result v3

    .line 276
    if-ge v1, v3, :cond_e

    .line 277
    .line 278
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    check-cast v3, Lw4/k$a;

    .line 283
    .line 284
    invoke-virtual {v0, v3}, Lw4/k;->f(Lw4/k$a;)V

    .line 285
    .line 286
    .line 287
    add-int/lit8 v1, v1, 0x1

    .line 288
    .line 289
    goto :goto_8

    .line 290
    :cond_e
    iput v11, v0, Lw4/k;->h:I

    .line 291
    .line 292
    :cond_f
    iget v0, v0, Lw4/k;->h:I

    .line 293
    .line 294
    if-ne v0, v11, :cond_10

    .line 295
    .line 296
    return v12

    .line 297
    :cond_10
    return v2
.end method

.method public final f(Lw4/k$a;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lw4/k;->f:LZ3/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lw4/k$a;->b:[B

    .line 7
    .line 8
    array-length v5, v0

    .line 9
    iget-object v1, p0, Lw4/k;->d:LC3/K;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    array-length v2, v0

    .line 15
    invoke-virtual {v1, v0, v2}, LC3/K;->L([BI)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lw4/k;->f:LZ3/M;

    .line 19
    .line 20
    invoke-interface {v0, v5, v1}, LZ3/M;->b(ILC3/K;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lw4/k;->f:LZ3/M;

    .line 24
    .line 25
    iget-wide v2, p1, Lw4/k$a;->a:J

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    invoke-interface/range {v1 .. v7}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final release()V
    .locals 2

    .line 1
    iget v0, p0, Lw4/k;->h:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object v0, p0, Lw4/k;->a:Lw4/n;

    .line 8
    .line 9
    invoke-interface {v0}, Lw4/n;->reset()V

    .line 10
    .line 11
    .line 12
    iput v1, p0, Lw4/k;->h:I

    .line 13
    .line 14
    return-void
.end method

.method public final seek(JJ)V
    .locals 1

    .line 1
    iget p1, p0, Lw4/k;->h:I

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x5

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    move p1, p2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    invoke-static {p1}, LF3/m;->y(Z)V

    .line 13
    .line 14
    .line 15
    iput-wide p3, p0, Lw4/k;->j:J

    .line 16
    .line 17
    iget p1, p0, Lw4/k;->h:I

    .line 18
    .line 19
    const/4 p3, 0x2

    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    iput p2, p0, Lw4/k;->h:I

    .line 23
    .line 24
    :cond_1
    iget p1, p0, Lw4/k;->h:I

    .line 25
    .line 26
    const/4 p2, 0x4

    .line 27
    if-ne p1, p2, :cond_2

    .line 28
    .line 29
    const/4 p1, 0x3

    .line 30
    iput p1, p0, Lw4/k;->h:I

    .line 31
    .line 32
    :cond_2
    return-void
.end method
