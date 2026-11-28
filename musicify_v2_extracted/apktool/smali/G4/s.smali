.class public final LG4/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG4/l;


# instance fields
.field public final a:LC3/K;

.field public final b:LZ3/D$a;

.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:Ljava/lang/String;

.field public f:LZ3/M;

.field public g:Ljava/lang/String;

.field public h:I

.field public i:I

.field public j:Z

.field public k:Z

.field public l:J

.field public m:I

.field public n:J


# direct methods
.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LG4/s;->h:I

    .line 6
    .line 7
    new-instance v1, LC3/K;

    .line 8
    .line 9
    const/4 v2, 0x4

    .line 10
    invoke-direct {v1, v2}, LC3/K;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, LG4/s;->a:LC3/K;

    .line 14
    .line 15
    iget-object v1, v1, LC3/K;->a:[B

    .line 16
    .line 17
    const/4 v2, -0x1

    .line 18
    aput-byte v2, v1, v0

    .line 19
    .line 20
    new-instance v0, LZ3/D$a;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LG4/s;->b:LZ3/D$a;

    .line 26
    .line 27
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    iput-wide v0, p0, LG4/s;->n:J

    .line 33
    .line 34
    iput-object p1, p0, LG4/s;->c:Ljava/lang/String;

    .line 35
    .line 36
    iput p2, p0, LG4/s;->d:I

    .line 37
    .line 38
    iput-object p3, p0, LG4/s;->e:Ljava/lang/String;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final b(LC3/K;)V
    .locals 11

    .line 1
    iget-object v0, p0, LG4/s;->f:LZ3/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    :goto_0
    invoke-virtual {p1}, LC3/K;->a()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_c

    .line 11
    .line 12
    iget v0, p0, LG4/s;->h:I

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    iget-object v2, p0, LG4/s;->a:LC3/K;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x2

    .line 19
    if-eqz v0, :cond_7

    .line 20
    .line 21
    if-eq v0, v1, :cond_3

    .line 22
    .line 23
    if-ne v0, v4, :cond_2

    .line 24
    .line 25
    invoke-virtual {p1}, LC3/K;->a()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget v2, p0, LG4/s;->m:I

    .line 30
    .line 31
    iget v4, p0, LG4/s;->i:I

    .line 32
    .line 33
    sub-int/2addr v2, v4

    .line 34
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget-object v2, p0, LG4/s;->f:LZ3/M;

    .line 39
    .line 40
    invoke-interface {v2, v0, p1}, LZ3/M;->b(ILC3/K;)V

    .line 41
    .line 42
    .line 43
    iget v2, p0, LG4/s;->i:I

    .line 44
    .line 45
    add-int/2addr v2, v0

    .line 46
    iput v2, p0, LG4/s;->i:I

    .line 47
    .line 48
    iget v0, p0, LG4/s;->m:I

    .line 49
    .line 50
    if-ge v2, v0, :cond_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-wide v4, p0, LG4/s;->n:J

    .line 54
    .line 55
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    cmp-long v0, v4, v6

    .line 61
    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move v1, v3

    .line 66
    :goto_1
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 67
    .line 68
    .line 69
    iget-object v4, p0, LG4/s;->f:LZ3/M;

    .line 70
    .line 71
    iget-wide v5, p0, LG4/s;->n:J

    .line 72
    .line 73
    iget v8, p0, LG4/s;->m:I

    .line 74
    .line 75
    const/4 v7, 0x1

    .line 76
    const/4 v9, 0x0

    .line 77
    const/4 v10, 0x0

    .line 78
    invoke-interface/range {v4 .. v10}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 79
    .line 80
    .line 81
    iget-wide v0, p0, LG4/s;->n:J

    .line 82
    .line 83
    iget-wide v4, p0, LG4/s;->l:J

    .line 84
    .line 85
    add-long/2addr v0, v4

    .line 86
    iput-wide v0, p0, LG4/s;->n:J

    .line 87
    .line 88
    iput v3, p0, LG4/s;->i:I

    .line 89
    .line 90
    iput v3, p0, LG4/s;->h:I

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 94
    .line 95
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 96
    .line 97
    .line 98
    throw p0

    .line 99
    :cond_3
    invoke-virtual {p1}, LC3/K;->a()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iget v5, p0, LG4/s;->i:I

    .line 104
    .line 105
    const/4 v6, 0x4

    .line 106
    rsub-int/lit8 v5, v5, 0x4

    .line 107
    .line 108
    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    iget-object v5, v2, LC3/K;->a:[B

    .line 113
    .line 114
    iget v7, p0, LG4/s;->i:I

    .line 115
    .line 116
    invoke-virtual {p1, v5, v7, v0}, LC3/K;->k([BII)V

    .line 117
    .line 118
    .line 119
    iget v5, p0, LG4/s;->i:I

    .line 120
    .line 121
    add-int/2addr v5, v0

    .line 122
    iput v5, p0, LG4/s;->i:I

    .line 123
    .line 124
    if-ge v5, v6, :cond_4

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_4
    invoke-virtual {v2, v3}, LC3/K;->N(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2}, LC3/K;->m()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    iget-object v5, p0, LG4/s;->b:LZ3/D$a;

    .line 135
    .line 136
    invoke-virtual {v5, v0}, LZ3/D$a;->a(I)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_5

    .line 141
    .line 142
    iput v3, p0, LG4/s;->i:I

    .line 143
    .line 144
    iput v1, p0, LG4/s;->h:I

    .line 145
    .line 146
    goto/16 :goto_0

    .line 147
    .line 148
    :cond_5
    iget v0, v5, LZ3/D$a;->c:I

    .line 149
    .line 150
    iput v0, p0, LG4/s;->m:I

    .line 151
    .line 152
    iget-boolean v0, p0, LG4/s;->j:Z

    .line 153
    .line 154
    if-nez v0, :cond_6

    .line 155
    .line 156
    iget v0, v5, LZ3/D$a;->g:I

    .line 157
    .line 158
    int-to-long v7, v0

    .line 159
    const-wide/32 v9, 0xf4240

    .line 160
    .line 161
    .line 162
    mul-long/2addr v7, v9

    .line 163
    iget v0, v5, LZ3/D$a;->d:I

    .line 164
    .line 165
    int-to-long v9, v0

    .line 166
    div-long/2addr v7, v9

    .line 167
    iput-wide v7, p0, LG4/s;->l:J

    .line 168
    .line 169
    new-instance v0, Lz3/r$a;

    .line 170
    .line 171
    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 172
    .line 173
    .line 174
    iget-object v7, p0, LG4/s;->g:Ljava/lang/String;

    .line 175
    .line 176
    iput-object v7, v0, Lz3/r$a;->a:Ljava/lang/String;

    .line 177
    .line 178
    iget-object v7, p0, LG4/s;->e:Ljava/lang/String;

    .line 179
    .line 180
    invoke-static {v7}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    iput-object v7, v0, Lz3/r$a;->m:Ljava/lang/String;

    .line 185
    .line 186
    iget-object v7, v5, LZ3/D$a;->b:Ljava/lang/String;

    .line 187
    .line 188
    invoke-static {v7}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    iput-object v7, v0, Lz3/r$a;->n:Ljava/lang/String;

    .line 193
    .line 194
    const/16 v7, 0x1000

    .line 195
    .line 196
    iput v7, v0, Lz3/r$a;->o:I

    .line 197
    .line 198
    iget v7, v5, LZ3/D$a;->e:I

    .line 199
    .line 200
    iput v7, v0, Lz3/r$a;->F:I

    .line 201
    .line 202
    iget v5, v5, LZ3/D$a;->d:I

    .line 203
    .line 204
    iput v5, v0, Lz3/r$a;->G:I

    .line 205
    .line 206
    iget-object v5, p0, LG4/s;->c:Ljava/lang/String;

    .line 207
    .line 208
    iput-object v5, v0, Lz3/r$a;->d:Ljava/lang/String;

    .line 209
    .line 210
    iget v5, p0, LG4/s;->d:I

    .line 211
    .line 212
    iput v5, v0, Lz3/r$a;->f:I

    .line 213
    .line 214
    new-instance v5, Lz3/r;

    .line 215
    .line 216
    invoke-direct {v5, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 217
    .line 218
    .line 219
    iget-object v0, p0, LG4/s;->f:LZ3/M;

    .line 220
    .line 221
    invoke-interface {v0, v5}, LZ3/M;->f(Lz3/r;)V

    .line 222
    .line 223
    .line 224
    iput-boolean v1, p0, LG4/s;->j:Z

    .line 225
    .line 226
    :cond_6
    invoke-virtual {v2, v3}, LC3/K;->N(I)V

    .line 227
    .line 228
    .line 229
    iget-object v0, p0, LG4/s;->f:LZ3/M;

    .line 230
    .line 231
    invoke-interface {v0, v6, v2}, LZ3/M;->b(ILC3/K;)V

    .line 232
    .line 233
    .line 234
    iput v4, p0, LG4/s;->h:I

    .line 235
    .line 236
    goto/16 :goto_0

    .line 237
    .line 238
    :cond_7
    iget-object v0, p1, LC3/K;->a:[B

    .line 239
    .line 240
    iget v5, p1, LC3/K;->b:I

    .line 241
    .line 242
    iget v6, p1, LC3/K;->c:I

    .line 243
    .line 244
    :goto_2
    if-ge v5, v6, :cond_b

    .line 245
    .line 246
    aget-byte v7, v0, v5

    .line 247
    .line 248
    and-int/lit16 v8, v7, 0xff

    .line 249
    .line 250
    const/16 v9, 0xff

    .line 251
    .line 252
    if-ne v8, v9, :cond_8

    .line 253
    .line 254
    move v8, v1

    .line 255
    goto :goto_3

    .line 256
    :cond_8
    move v8, v3

    .line 257
    :goto_3
    iget-boolean v9, p0, LG4/s;->k:Z

    .line 258
    .line 259
    if-eqz v9, :cond_9

    .line 260
    .line 261
    and-int/lit16 v7, v7, 0xe0

    .line 262
    .line 263
    const/16 v9, 0xe0

    .line 264
    .line 265
    if-ne v7, v9, :cond_9

    .line 266
    .line 267
    move v7, v1

    .line 268
    goto :goto_4

    .line 269
    :cond_9
    move v7, v3

    .line 270
    :goto_4
    iput-boolean v8, p0, LG4/s;->k:Z

    .line 271
    .line 272
    if-eqz v7, :cond_a

    .line 273
    .line 274
    add-int/lit8 v6, v5, 0x1

    .line 275
    .line 276
    invoke-virtual {p1, v6}, LC3/K;->N(I)V

    .line 277
    .line 278
    .line 279
    iput-boolean v3, p0, LG4/s;->k:Z

    .line 280
    .line 281
    iget-object v2, v2, LC3/K;->a:[B

    .line 282
    .line 283
    aget-byte v0, v0, v5

    .line 284
    .line 285
    aput-byte v0, v2, v1

    .line 286
    .line 287
    iput v4, p0, LG4/s;->i:I

    .line 288
    .line 289
    iput v1, p0, LG4/s;->h:I

    .line 290
    .line 291
    goto/16 :goto_0

    .line 292
    .line 293
    :cond_a
    add-int/lit8 v5, v5, 0x1

    .line 294
    .line 295
    goto :goto_2

    .line 296
    :cond_b
    invoke-virtual {p1, v6}, LC3/K;->N(I)V

    .line 297
    .line 298
    .line 299
    goto/16 :goto_0

    .line 300
    .line 301
    :cond_c
    return-void
.end method

.method public final c(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(LZ3/p;LG4/K$c;)V
    .locals 1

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
    iput-object v0, p0, LG4/s;->g:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p2}, LG4/K$c;->b()V

    .line 12
    .line 13
    .line 14
    iget p2, p2, LG4/K$c;->d:I

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-interface {p1, p2, v0}, LZ3/p;->track(II)LZ3/M;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, LG4/s;->f:LZ3/M;

    .line 22
    .line 23
    return-void
.end method

.method public final packetStarted(JI)V
    .locals 0

    .line 1
    iput-wide p1, p0, LG4/s;->n:J

    .line 2
    .line 3
    return-void
.end method

.method public final seek()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LG4/s;->h:I

    .line 3
    .line 4
    iput v0, p0, LG4/s;->i:I

    .line 5
    .line 6
    iput-boolean v0, p0, LG4/s;->k:Z

    .line 7
    .line 8
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    iput-wide v0, p0, LG4/s;->n:J

    .line 14
    .line 15
    return-void
.end method
