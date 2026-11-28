.class public final LR3/H;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/H$a;
    }
.end annotation


# instance fields
.field public final a:LV3/b;

.field public final b:I

.field public final c:LC3/K;

.field public d:LR3/H$a;

.field public e:LR3/H$a;

.field public f:LR3/H$a;

.field public g:J


# direct methods
.method public constructor <init>(LV3/b;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/H;->a:LV3/b;

    .line 5
    .line 6
    invoke-interface {p1}, LV3/b;->getIndividualAllocationLength()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, LR3/H;->b:I

    .line 11
    .line 12
    new-instance v0, LC3/K;

    .line 13
    .line 14
    const/16 v1, 0x20

    .line 15
    .line 16
    invoke-direct {v0, v1}, LC3/K;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LR3/H;->c:LC3/K;

    .line 20
    .line 21
    new-instance v0, LR3/H$a;

    .line 22
    .line 23
    const-wide/16 v1, 0x0

    .line 24
    .line 25
    invoke-direct {v0, v1, v2, p1}, LR3/H$a;-><init>(JI)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LR3/H;->d:LR3/H$a;

    .line 29
    .line 30
    iput-object v0, p0, LR3/H;->e:LR3/H$a;

    .line 31
    .line 32
    iput-object v0, p0, LR3/H;->f:LR3/H$a;

    .line 33
    .line 34
    return-void
.end method

.method public static c(LR3/H$a;JLjava/nio/ByteBuffer;I)LR3/H$a;
    .locals 5

    .line 1
    :goto_0
    iget-wide v0, p0, LR3/H$a;->b:J

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LR3/H$a;->d:LR3/H$a;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    :goto_1
    if-lez p4, :cond_1

    .line 11
    .line 12
    iget-wide v0, p0, LR3/H$a;->b:J

    .line 13
    .line 14
    sub-long/2addr v0, p1

    .line 15
    long-to-int v0, v0

    .line 16
    invoke-static {p4, v0}, Ljava/lang/Math;->min(II)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, LR3/H$a;->c:LV3/a;

    .line 21
    .line 22
    iget-object v2, v1, LV3/a;->a:[B

    .line 23
    .line 24
    iget-wide v3, p0, LR3/H$a;->a:J

    .line 25
    .line 26
    sub-long v3, p1, v3

    .line 27
    .line 28
    long-to-int v3, v3

    .line 29
    iget v1, v1, LV3/a;->b:I

    .line 30
    .line 31
    add-int/2addr v3, v1

    .line 32
    invoke-virtual {p3, v2, v3, v0}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 33
    .line 34
    .line 35
    sub-int/2addr p4, v0

    .line 36
    int-to-long v0, v0

    .line 37
    add-long/2addr p1, v0

    .line 38
    iget-wide v0, p0, LR3/H$a;->b:J

    .line 39
    .line 40
    cmp-long v0, p1, v0

    .line 41
    .line 42
    if-nez v0, :cond_0

    .line 43
    .line 44
    iget-object p0, p0, LR3/H$a;->d:LR3/H$a;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    return-object p0
.end method

.method public static d(LR3/H$a;J[BI)LR3/H$a;
    .locals 6

    .line 1
    :goto_0
    iget-wide v0, p0, LR3/H$a;->b:J

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LR3/H$a;->d:LR3/H$a;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, p4

    .line 11
    :cond_1
    :goto_1
    if-lez v0, :cond_2

    .line 12
    .line 13
    iget-wide v1, p0, LR3/H$a;->b:J

    .line 14
    .line 15
    sub-long/2addr v1, p1

    .line 16
    long-to-int v1, v1

    .line 17
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, LR3/H$a;->c:LV3/a;

    .line 22
    .line 23
    iget-object v3, v2, LV3/a;->a:[B

    .line 24
    .line 25
    iget-wide v4, p0, LR3/H$a;->a:J

    .line 26
    .line 27
    sub-long v4, p1, v4

    .line 28
    .line 29
    long-to-int v4, v4

    .line 30
    iget v2, v2, LV3/a;->b:I

    .line 31
    .line 32
    add-int/2addr v4, v2

    .line 33
    sub-int v2, p4, v0

    .line 34
    .line 35
    invoke-static {v3, v4, p3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 36
    .line 37
    .line 38
    sub-int/2addr v0, v1

    .line 39
    int-to-long v1, v1

    .line 40
    add-long/2addr p1, v1

    .line 41
    iget-wide v1, p0, LR3/H$a;->b:J

    .line 42
    .line 43
    cmp-long v1, p1, v1

    .line 44
    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    iget-object p0, p0, LR3/H$a;->d:LR3/H$a;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    return-object p0
.end method

.method public static e(LR3/H$a;LH3/f;LR3/I$a;LC3/K;)LR3/H$a;
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/high16 v1, 0x40000000    # 2.0f

    .line 3
    .line 4
    invoke-virtual {p1, v1}, LH3/a;->e(I)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_9

    .line 9
    .line 10
    iget-wide v1, p2, LR3/I$a;->b:J

    .line 11
    .line 12
    invoke-virtual {p3, v0}, LC3/K;->K(I)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p3, LC3/K;->a:[B

    .line 16
    .line 17
    invoke-static {p0, v1, v2, v3, v0}, LR3/H;->d(LR3/H$a;J[BI)LR3/H$a;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-wide/16 v3, 0x1

    .line 22
    .line 23
    add-long/2addr v1, v3

    .line 24
    iget-object v3, p3, LC3/K;->a:[B

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    aget-byte v3, v3, v4

    .line 28
    .line 29
    and-int/lit16 v5, v3, 0x80

    .line 30
    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    move v5, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v5, v4

    .line 36
    :goto_0
    and-int/lit8 v3, v3, 0x7f

    .line 37
    .line 38
    iget-object v6, p1, LH3/f;->c:LH3/c;

    .line 39
    .line 40
    iget-object v7, v6, LH3/c;->a:[B

    .line 41
    .line 42
    if-nez v7, :cond_1

    .line 43
    .line 44
    const/16 v7, 0x10

    .line 45
    .line 46
    new-array v7, v7, [B

    .line 47
    .line 48
    iput-object v7, v6, LH3/c;->a:[B

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-static {v7, v4}, Ljava/util/Arrays;->fill([BB)V

    .line 52
    .line 53
    .line 54
    :goto_1
    iget-object v7, v6, LH3/c;->a:[B

    .line 55
    .line 56
    invoke-static {p0, v1, v2, v7, v3}, LR3/H;->d(LR3/H$a;J[BI)LR3/H$a;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    int-to-long v7, v3

    .line 61
    add-long/2addr v1, v7

    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    const/4 v3, 0x2

    .line 65
    invoke-virtual {p3, v3}, LC3/K;->K(I)V

    .line 66
    .line 67
    .line 68
    iget-object v7, p3, LC3/K;->a:[B

    .line 69
    .line 70
    invoke-static {p0, v1, v2, v7, v3}, LR3/H;->d(LR3/H$a;J[BI)LR3/H$a;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const-wide/16 v7, 0x2

    .line 75
    .line 76
    add-long/2addr v1, v7

    .line 77
    invoke-virtual {p3}, LC3/K;->H()I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    move v3, v0

    .line 83
    :goto_2
    iget-object v7, v6, LH3/c;->d:[I

    .line 84
    .line 85
    if-eqz v7, :cond_3

    .line 86
    .line 87
    array-length v8, v7

    .line 88
    if-ge v8, v3, :cond_4

    .line 89
    .line 90
    :cond_3
    new-array v7, v3, [I

    .line 91
    .line 92
    :cond_4
    iget-object v8, v6, LH3/c;->e:[I

    .line 93
    .line 94
    if-eqz v8, :cond_5

    .line 95
    .line 96
    array-length v9, v8

    .line 97
    if-ge v9, v3, :cond_6

    .line 98
    .line 99
    :cond_5
    new-array v8, v3, [I

    .line 100
    .line 101
    :cond_6
    if-eqz v5, :cond_7

    .line 102
    .line 103
    mul-int/lit8 v5, v3, 0x6

    .line 104
    .line 105
    invoke-virtual {p3, v5}, LC3/K;->K(I)V

    .line 106
    .line 107
    .line 108
    iget-object v9, p3, LC3/K;->a:[B

    .line 109
    .line 110
    invoke-static {p0, v1, v2, v9, v5}, LR3/H;->d(LR3/H$a;J[BI)LR3/H$a;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    int-to-long v9, v5

    .line 115
    add-long/2addr v1, v9

    .line 116
    invoke-virtual {p3, v4}, LC3/K;->N(I)V

    .line 117
    .line 118
    .line 119
    :goto_3
    if-ge v4, v3, :cond_8

    .line 120
    .line 121
    invoke-virtual {p3}, LC3/K;->H()I

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    aput v5, v7, v4

    .line 126
    .line 127
    invoke-virtual {p3}, LC3/K;->E()I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    aput v5, v8, v4

    .line 132
    .line 133
    add-int/2addr v4, v0

    .line 134
    goto :goto_3

    .line 135
    :cond_7
    aput v4, v7, v4

    .line 136
    .line 137
    iget v0, p2, LR3/I$a;->a:I

    .line 138
    .line 139
    iget-wide v9, p2, LR3/I$a;->b:J

    .line 140
    .line 141
    sub-long v9, v1, v9

    .line 142
    .line 143
    long-to-int v5, v9

    .line 144
    sub-int/2addr v0, v5

    .line 145
    aput v0, v8, v4

    .line 146
    .line 147
    :cond_8
    iget-object v0, p2, LR3/I$a;->c:LZ3/M$a;

    .line 148
    .line 149
    sget v4, LC3/d0;->a:I

    .line 150
    .line 151
    iget-object v4, v0, LZ3/M$a;->b:[B

    .line 152
    .line 153
    iget-object v5, v6, LH3/c;->a:[B

    .line 154
    .line 155
    iput v3, v6, LH3/c;->f:I

    .line 156
    .line 157
    iput-object v7, v6, LH3/c;->d:[I

    .line 158
    .line 159
    iput-object v8, v6, LH3/c;->e:[I

    .line 160
    .line 161
    iput-object v4, v6, LH3/c;->b:[B

    .line 162
    .line 163
    iput-object v5, v6, LH3/c;->a:[B

    .line 164
    .line 165
    iget v9, v0, LZ3/M$a;->a:I

    .line 166
    .line 167
    iput v9, v6, LH3/c;->c:I

    .line 168
    .line 169
    iget v10, v0, LZ3/M$a;->c:I

    .line 170
    .line 171
    iput v10, v6, LH3/c;->g:I

    .line 172
    .line 173
    iget v0, v0, LZ3/M$a;->d:I

    .line 174
    .line 175
    iput v0, v6, LH3/c;->h:I

    .line 176
    .line 177
    iget-object v11, v6, LH3/c;->i:Landroid/media/MediaCodec$CryptoInfo;

    .line 178
    .line 179
    iput v3, v11, Landroid/media/MediaCodec$CryptoInfo;->numSubSamples:I

    .line 180
    .line 181
    iput-object v7, v11, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    .line 182
    .line 183
    iput-object v8, v11, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfEncryptedData:[I

    .line 184
    .line 185
    iput-object v4, v11, Landroid/media/MediaCodec$CryptoInfo;->key:[B

    .line 186
    .line 187
    iput-object v5, v11, Landroid/media/MediaCodec$CryptoInfo;->iv:[B

    .line 188
    .line 189
    iput v9, v11, Landroid/media/MediaCodec$CryptoInfo;->mode:I

    .line 190
    .line 191
    iget-object v3, v6, LH3/c;->j:LH3/c$a;

    .line 192
    .line 193
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    iget-object v4, v3, LH3/c$a;->b:Landroid/media/MediaCodec$CryptoInfo$Pattern;

    .line 197
    .line 198
    invoke-virtual {v4, v10, v0}, Landroid/media/MediaCodec$CryptoInfo$Pattern;->set(II)V

    .line 199
    .line 200
    .line 201
    iget-object v0, v3, LH3/c$a;->a:Landroid/media/MediaCodec$CryptoInfo;

    .line 202
    .line 203
    invoke-virtual {v0, v4}, Landroid/media/MediaCodec$CryptoInfo;->setPattern(Landroid/media/MediaCodec$CryptoInfo$Pattern;)V

    .line 204
    .line 205
    .line 206
    iget-wide v3, p2, LR3/I$a;->b:J

    .line 207
    .line 208
    sub-long/2addr v1, v3

    .line 209
    long-to-int v0, v1

    .line 210
    int-to-long v1, v0

    .line 211
    add-long/2addr v3, v1

    .line 212
    iput-wide v3, p2, LR3/I$a;->b:J

    .line 213
    .line 214
    iget v1, p2, LR3/I$a;->a:I

    .line 215
    .line 216
    sub-int/2addr v1, v0

    .line 217
    iput v1, p2, LR3/I$a;->a:I

    .line 218
    .line 219
    :cond_9
    const/high16 v0, 0x10000000

    .line 220
    .line 221
    invoke-virtual {p1, v0}, LH3/a;->e(I)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_c

    .line 226
    .line 227
    const/4 v0, 0x4

    .line 228
    invoke-virtual {p3, v0}, LC3/K;->K(I)V

    .line 229
    .line 230
    .line 231
    iget-wide v1, p2, LR3/I$a;->b:J

    .line 232
    .line 233
    iget-object v3, p3, LC3/K;->a:[B

    .line 234
    .line 235
    invoke-static {p0, v1, v2, v3, v0}, LR3/H;->d(LR3/H$a;J[BI)LR3/H$a;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    invoke-virtual {p3}, LC3/K;->E()I

    .line 240
    .line 241
    .line 242
    move-result p3

    .line 243
    iget-wide v1, p2, LR3/I$a;->b:J

    .line 244
    .line 245
    const-wide/16 v3, 0x4

    .line 246
    .line 247
    add-long/2addr v1, v3

    .line 248
    iput-wide v1, p2, LR3/I$a;->b:J

    .line 249
    .line 250
    iget v1, p2, LR3/I$a;->a:I

    .line 251
    .line 252
    sub-int/2addr v1, v0

    .line 253
    iput v1, p2, LR3/I$a;->a:I

    .line 254
    .line 255
    invoke-virtual {p1, p3}, LH3/f;->o(I)V

    .line 256
    .line 257
    .line 258
    iget-wide v0, p2, LR3/I$a;->b:J

    .line 259
    .line 260
    iget-object v2, p1, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 261
    .line 262
    invoke-static {p0, v0, v1, v2, p3}, LR3/H;->c(LR3/H$a;JLjava/nio/ByteBuffer;I)LR3/H$a;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    iget-wide v0, p2, LR3/I$a;->b:J

    .line 267
    .line 268
    int-to-long v2, p3

    .line 269
    add-long/2addr v0, v2

    .line 270
    iput-wide v0, p2, LR3/I$a;->b:J

    .line 271
    .line 272
    iget v0, p2, LR3/I$a;->a:I

    .line 273
    .line 274
    sub-int/2addr v0, p3

    .line 275
    iput v0, p2, LR3/I$a;->a:I

    .line 276
    .line 277
    iget-object p3, p1, LH3/f;->g:Ljava/nio/ByteBuffer;

    .line 278
    .line 279
    if-eqz p3, :cond_b

    .line 280
    .line 281
    invoke-virtual {p3}, Ljava/nio/Buffer;->capacity()I

    .line 282
    .line 283
    .line 284
    move-result p3

    .line 285
    if-ge p3, v0, :cond_a

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_a
    iget-object p3, p1, LH3/f;->g:Ljava/nio/ByteBuffer;

    .line 289
    .line 290
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 291
    .line 292
    .line 293
    goto :goto_5

    .line 294
    :cond_b
    :goto_4
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 295
    .line 296
    .line 297
    move-result-object p3

    .line 298
    iput-object p3, p1, LH3/f;->g:Ljava/nio/ByteBuffer;

    .line 299
    .line 300
    :goto_5
    iget-wide v0, p2, LR3/I$a;->b:J

    .line 301
    .line 302
    iget-object p1, p1, LH3/f;->g:Ljava/nio/ByteBuffer;

    .line 303
    .line 304
    iget p2, p2, LR3/I$a;->a:I

    .line 305
    .line 306
    invoke-static {p0, v0, v1, p1, p2}, LR3/H;->c(LR3/H$a;JLjava/nio/ByteBuffer;I)LR3/H$a;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    return-object p0

    .line 311
    :cond_c
    iget p3, p2, LR3/I$a;->a:I

    .line 312
    .line 313
    invoke-virtual {p1, p3}, LH3/f;->o(I)V

    .line 314
    .line 315
    .line 316
    iget-wide v0, p2, LR3/I$a;->b:J

    .line 317
    .line 318
    iget-object p1, p1, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 319
    .line 320
    iget p2, p2, LR3/I$a;->a:I

    .line 321
    .line 322
    invoke-static {p0, v0, v1, p1, p2}, LR3/H;->c(LR3/H$a;JLjava/nio/ByteBuffer;I)LR3/H$a;

    .line 323
    .line 324
    .line 325
    move-result-object p0

    .line 326
    return-object p0
.end method


# virtual methods
.method public final a(J)V
    .locals 3

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    :goto_0
    iget-object v0, p0, LR3/H;->d:LR3/H$a;

    .line 9
    .line 10
    iget-wide v1, v0, LR3/H$a;->b:J

    .line 11
    .line 12
    cmp-long v1, p1, v1

    .line 13
    .line 14
    if-ltz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, LR3/H;->a:LV3/b;

    .line 17
    .line 18
    iget-object v0, v0, LR3/H$a;->c:LV3/a;

    .line 19
    .line 20
    invoke-interface {v1, v0}, LV3/b;->a(LV3/a;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LR3/H;->d:LR3/H$a;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    iput-object v1, v0, LR3/H$a;->c:LV3/a;

    .line 27
    .line 28
    iget-object v2, v0, LR3/H$a;->d:LR3/H$a;

    .line 29
    .line 30
    iput-object v1, v0, LR3/H$a;->d:LR3/H$a;

    .line 31
    .line 32
    iput-object v2, p0, LR3/H;->d:LR3/H$a;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object p1, p0, LR3/H;->e:LR3/H$a;

    .line 36
    .line 37
    iget-wide p1, p1, LR3/H$a;->a:J

    .line 38
    .line 39
    iget-wide v1, v0, LR3/H$a;->a:J

    .line 40
    .line 41
    cmp-long p1, p1, v1

    .line 42
    .line 43
    if-gez p1, :cond_2

    .line 44
    .line 45
    iput-object v0, p0, LR3/H;->e:LR3/H$a;

    .line 46
    .line 47
    :cond_2
    :goto_1
    return-void
.end method

.method public final b(I)I
    .locals 6

    .line 1
    iget-object v0, p0, LR3/H;->f:LR3/H$a;

    .line 2
    .line 3
    iget-object v1, v0, LR3/H$a;->c:LV3/a;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, LR3/H;->a:LV3/b;

    .line 8
    .line 9
    invoke-interface {v1}, LV3/b;->allocate()LV3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, LR3/H$a;

    .line 14
    .line 15
    iget-object v3, p0, LR3/H;->f:LR3/H$a;

    .line 16
    .line 17
    iget-wide v3, v3, LR3/H$a;->b:J

    .line 18
    .line 19
    iget v5, p0, LR3/H;->b:I

    .line 20
    .line 21
    invoke-direct {v2, v3, v4, v5}, LR3/H$a;-><init>(JI)V

    .line 22
    .line 23
    .line 24
    iput-object v1, v0, LR3/H$a;->c:LV3/a;

    .line 25
    .line 26
    iput-object v2, v0, LR3/H$a;->d:LR3/H$a;

    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, LR3/H;->f:LR3/H$a;

    .line 29
    .line 30
    iget-wide v0, v0, LR3/H$a;->b:J

    .line 31
    .line 32
    iget-wide v2, p0, LR3/H;->g:J

    .line 33
    .line 34
    sub-long/2addr v0, v2

    .line 35
    long-to-int p0, v0

    .line 36
    invoke-static {p1, p0}, Ljava/lang/Math;->min(II)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0
.end method
