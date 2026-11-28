.class public final Lokio/GzipSource;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lokio/Source;


# instance fields
.field public final A:Lokio/RealBufferedSource;

.field public B:B

.field public final X:Ljava/util/zip/Inflater;

.field public final x:Lokio/InflaterSource;

.field public final y:Ljava/util/zip/CRC32;


# direct methods
.method public constructor <init>(Lokio/Source;)V
    .locals 2

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lokio/RealBufferedSource;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Lokio/RealBufferedSource;-><init>(Lokio/Source;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lokio/GzipSource;->A:Lokio/RealBufferedSource;

    .line 15
    .line 16
    new-instance p1, Ljava/util/zip/Inflater;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {p1, v1}, Ljava/util/zip/Inflater;-><init>(Z)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lokio/GzipSource;->X:Ljava/util/zip/Inflater;

    .line 23
    .line 24
    new-instance v1, Lokio/InflaterSource;

    .line 25
    .line 26
    invoke-direct {v1, v0, p1}, Lokio/InflaterSource;-><init>(Lokio/BufferedSource;Ljava/util/zip/Inflater;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lokio/GzipSource;->x:Lokio/InflaterSource;

    .line 30
    .line 31
    new-instance p1, Ljava/util/zip/CRC32;

    .line 32
    .line 33
    invoke-direct {p1}, Ljava/util/zip/CRC32;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lokio/GzipSource;->y:Ljava/util/zip/CRC32;

    .line 37
    .line 38
    return-void
.end method

.method public static В(Ljava/lang/String;II)V
    .locals 2

    .line 1
    if-ne p2, p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p0, ": actual 0x"

    .line 15
    .line 16
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-static {p2}, Lokio/-SegmentedByteString;->toHexString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Lkotlin/text/StringsKt;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, " != expected 0x"

    .line 31
    .line 32
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, Lokio/-SegmentedByteString;->toHexString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, Lkotlin/text/StringsKt;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0
.end method


# virtual methods
.method public final B(JLokio/Buffer;J)V
    .locals 5

    .line 1
    iget-object p3, p3, Lokio/Buffer;->head:Lokio/Segment;

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :goto_0
    iget v0, p3, Lokio/Segment;->limit:I

    .line 7
    .line 8
    iget v1, p3, Lokio/Segment;->pos:I

    .line 9
    .line 10
    sub-int v2, v0, v1

    .line 11
    .line 12
    int-to-long v2, v2

    .line 13
    cmp-long v4, p1, v2

    .line 14
    .line 15
    if-ltz v4, :cond_0

    .line 16
    .line 17
    sub-int/2addr v0, v1

    .line 18
    int-to-long v0, v0

    .line 19
    sub-long/2addr p1, v0

    .line 20
    iget-object p3, p3, Lokio/Segment;->next:Lokio/Segment;

    .line 21
    .line 22
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    :goto_1
    const-wide/16 v0, 0x0

    .line 27
    .line 28
    cmp-long v2, p4, v0

    .line 29
    .line 30
    if-lez v2, :cond_1

    .line 31
    .line 32
    iget v2, p3, Lokio/Segment;->pos:I

    .line 33
    .line 34
    int-to-long v2, v2

    .line 35
    add-long/2addr v2, p1

    .line 36
    long-to-int p1, v2

    .line 37
    iget p2, p3, Lokio/Segment;->limit:I

    .line 38
    .line 39
    sub-int/2addr p2, p1

    .line 40
    int-to-long v2, p2

    .line 41
    invoke-static {v2, v3, p4, p5}, Ljava/lang/Math;->min(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide v2

    .line 45
    long-to-int p2, v2

    .line 46
    iget-object v2, p0, Lokio/GzipSource;->y:Ljava/util/zip/CRC32;

    .line 47
    .line 48
    iget-object v3, p3, Lokio/Segment;->data:[B

    .line 49
    .line 50
    invoke-virtual {v2, v3, p1, p2}, Ljava/util/zip/CRC32;->update([BII)V

    .line 51
    .line 52
    .line 53
    int-to-long p1, p2

    .line 54
    sub-long/2addr p4, p1

    .line 55
    iget-object p3, p3, Lokio/Segment;->next:Lokio/Segment;

    .line 56
    .line 57
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    move-wide p1, v0

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lokio/GzipSource;->x:Lokio/InflaterSource;

    .line 2
    .line 3
    invoke-virtual {v0}, Lokio/InflaterSource;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public read(Lokio/Buffer;J)J
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move-wide/from16 v7, p2

    .line 6
    .line 7
    const-string v1, "sink"

    .line 8
    .line 9
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v1, 0x0

    .line 13
    .line 14
    cmp-long v3, v7, v1

    .line 15
    .line 16
    if-ltz v3, :cond_12

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    return-wide v1

    .line 21
    :cond_0
    iget-byte v1, v0, Lokio/GzipSource;->B:B

    .line 22
    .line 23
    iget-object v9, v0, Lokio/GzipSource;->y:Ljava/util/zip/CRC32;

    .line 24
    .line 25
    const/4 v10, 0x1

    .line 26
    iget-object v11, v0, Lokio/GzipSource;->A:Lokio/RealBufferedSource;

    .line 27
    .line 28
    const-wide/16 v12, -0x1

    .line 29
    .line 30
    if-nez v1, :cond_d

    .line 31
    .line 32
    const-wide/16 v1, 0xa

    .line 33
    .line 34
    invoke-virtual {v11, v1, v2}, Lokio/RealBufferedSource;->require(J)V

    .line 35
    .line 36
    .line 37
    iget-object v1, v11, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 38
    .line 39
    const-wide/16 v2, 0x3

    .line 40
    .line 41
    invoke-virtual {v1, v2, v3}, Lokio/Buffer;->getByte(J)B

    .line 42
    .line 43
    .line 44
    move-result v14

    .line 45
    shr-int/lit8 v1, v14, 0x1

    .line 46
    .line 47
    and-int/2addr v1, v10

    .line 48
    const/4 v15, 0x0

    .line 49
    if-ne v1, v10, :cond_1

    .line 50
    .line 51
    const/16 v16, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/16 v16, 0x0

    .line 55
    .line 56
    :goto_0
    if-eqz v16, :cond_2

    .line 57
    .line 58
    iget-object v3, v11, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 59
    .line 60
    const-wide/16 v1, 0x0

    .line 61
    .line 62
    const-wide/16 v4, 0xa

    .line 63
    .line 64
    invoke-virtual/range {v0 .. v5}, Lokio/GzipSource;->B(JLokio/Buffer;J)V

    .line 65
    .line 66
    .line 67
    :cond_2
    invoke-virtual {v11}, Lokio/RealBufferedSource;->readShort()S

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    const-string v1, "ID1ID2"

    .line 72
    .line 73
    const/16 v2, 0x1f8b

    .line 74
    .line 75
    invoke-static {v1, v2, v0}, Lokio/GzipSource;->В(Ljava/lang/String;II)V

    .line 76
    .line 77
    .line 78
    const-wide/16 v0, 0x8

    .line 79
    .line 80
    invoke-virtual {v11, v0, v1}, Lokio/RealBufferedSource;->skip(J)V

    .line 81
    .line 82
    .line 83
    shr-int/lit8 v0, v14, 0x2

    .line 84
    .line 85
    and-int/2addr v0, v10

    .line 86
    if-ne v0, v10, :cond_5

    .line 87
    .line 88
    const-wide/16 v0, 0x2

    .line 89
    .line 90
    invoke-virtual {v11, v0, v1}, Lokio/RealBufferedSource;->require(J)V

    .line 91
    .line 92
    .line 93
    if-eqz v16, :cond_3

    .line 94
    .line 95
    iget-object v3, v11, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 96
    .line 97
    const-wide/16 v1, 0x0

    .line 98
    .line 99
    const-wide/16 v4, 0x2

    .line 100
    .line 101
    move-object/from16 v0, p0

    .line 102
    .line 103
    invoke-virtual/range {v0 .. v5}, Lokio/GzipSource;->B(JLokio/Buffer;J)V

    .line 104
    .line 105
    .line 106
    :cond_3
    iget-object v0, v11, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 107
    .line 108
    invoke-virtual {v0}, Lokio/Buffer;->readShortLe()S

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    const v1, 0xffff

    .line 113
    .line 114
    .line 115
    and-int/2addr v0, v1

    .line 116
    int-to-long v4, v0

    .line 117
    invoke-virtual {v11, v4, v5}, Lokio/RealBufferedSource;->require(J)V

    .line 118
    .line 119
    .line 120
    if-eqz v16, :cond_4

    .line 121
    .line 122
    iget-object v3, v11, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 123
    .line 124
    const-wide/16 v1, 0x0

    .line 125
    .line 126
    move-object/from16 v0, p0

    .line 127
    .line 128
    invoke-virtual/range {v0 .. v5}, Lokio/GzipSource;->B(JLokio/Buffer;J)V

    .line 129
    .line 130
    .line 131
    :cond_4
    invoke-virtual {v11, v4, v5}, Lokio/RealBufferedSource;->skip(J)V

    .line 132
    .line 133
    .line 134
    :cond_5
    shr-int/lit8 v0, v14, 0x3

    .line 135
    .line 136
    and-int/2addr v0, v10

    .line 137
    const-wide/16 v17, 0x1

    .line 138
    .line 139
    if-ne v0, v10, :cond_8

    .line 140
    .line 141
    invoke-virtual {v11, v15}, Lokio/RealBufferedSource;->indexOf(B)J

    .line 142
    .line 143
    .line 144
    move-result-wide v19

    .line 145
    cmp-long v0, v19, v12

    .line 146
    .line 147
    if-eqz v0, :cond_7

    .line 148
    .line 149
    if-eqz v16, :cond_6

    .line 150
    .line 151
    iget-object v3, v11, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 152
    .line 153
    const-wide/16 v1, 0x0

    .line 154
    .line 155
    add-long v4, v19, v17

    .line 156
    .line 157
    move-object/from16 v0, p0

    .line 158
    .line 159
    invoke-virtual/range {v0 .. v5}, Lokio/GzipSource;->B(JLokio/Buffer;J)V

    .line 160
    .line 161
    .line 162
    :cond_6
    add-long v0, v19, v17

    .line 163
    .line 164
    invoke-virtual {v11, v0, v1}, Lokio/RealBufferedSource;->skip(J)V

    .line 165
    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_7
    new-instance v0, Ljava/io/EOFException;

    .line 169
    .line 170
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 171
    .line 172
    .line 173
    throw v0

    .line 174
    :cond_8
    :goto_1
    shr-int/lit8 v0, v14, 0x4

    .line 175
    .line 176
    and-int/2addr v0, v10

    .line 177
    if-ne v0, v10, :cond_b

    .line 178
    .line 179
    invoke-virtual {v11, v15}, Lokio/RealBufferedSource;->indexOf(B)J

    .line 180
    .line 181
    .line 182
    move-result-wide v14

    .line 183
    cmp-long v0, v14, v12

    .line 184
    .line 185
    if-eqz v0, :cond_a

    .line 186
    .line 187
    if-eqz v16, :cond_9

    .line 188
    .line 189
    iget-object v3, v11, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 190
    .line 191
    const-wide/16 v1, 0x0

    .line 192
    .line 193
    add-long v4, v14, v17

    .line 194
    .line 195
    move-object/from16 v0, p0

    .line 196
    .line 197
    invoke-virtual/range {v0 .. v5}, Lokio/GzipSource;->B(JLokio/Buffer;J)V

    .line 198
    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_9
    move-object/from16 v0, p0

    .line 202
    .line 203
    :goto_2
    add-long v14, v14, v17

    .line 204
    .line 205
    invoke-virtual {v11, v14, v15}, Lokio/RealBufferedSource;->skip(J)V

    .line 206
    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_a
    move-object/from16 v0, p0

    .line 210
    .line 211
    new-instance v1, Ljava/io/EOFException;

    .line 212
    .line 213
    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    .line 214
    .line 215
    .line 216
    throw v1

    .line 217
    :cond_b
    move-object/from16 v0, p0

    .line 218
    .line 219
    :goto_3
    if-eqz v16, :cond_c

    .line 220
    .line 221
    invoke-virtual {v11}, Lokio/RealBufferedSource;->readShortLe()S

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    invoke-virtual {v9}, Ljava/util/zip/CRC32;->getValue()J

    .line 226
    .line 227
    .line 228
    move-result-wide v2

    .line 229
    long-to-int v3, v2

    .line 230
    int-to-short v2, v3

    .line 231
    const-string v3, "FHCRC"

    .line 232
    .line 233
    invoke-static {v3, v1, v2}, Lokio/GzipSource;->В(Ljava/lang/String;II)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v9}, Ljava/util/zip/CRC32;->reset()V

    .line 237
    .line 238
    .line 239
    :cond_c
    iput-byte v10, v0, Lokio/GzipSource;->B:B

    .line 240
    .line 241
    :cond_d
    iget-byte v1, v0, Lokio/GzipSource;->B:B

    .line 242
    .line 243
    const/4 v14, 0x2

    .line 244
    if-ne v1, v10, :cond_f

    .line 245
    .line 246
    invoke-virtual {v6}, Lokio/Buffer;->size()J

    .line 247
    .line 248
    .line 249
    move-result-wide v1

    .line 250
    iget-object v3, v0, Lokio/GzipSource;->x:Lokio/InflaterSource;

    .line 251
    .line 252
    invoke-virtual {v3, v6, v7, v8}, Lokio/InflaterSource;->read(Lokio/Buffer;J)J

    .line 253
    .line 254
    .line 255
    move-result-wide v4

    .line 256
    cmp-long v3, v4, v12

    .line 257
    .line 258
    if-eqz v3, :cond_e

    .line 259
    .line 260
    move-object v3, v6

    .line 261
    invoke-virtual/range {v0 .. v5}, Lokio/GzipSource;->B(JLokio/Buffer;J)V

    .line 262
    .line 263
    .line 264
    return-wide v4

    .line 265
    :cond_e
    iput-byte v14, v0, Lokio/GzipSource;->B:B

    .line 266
    .line 267
    :cond_f
    iget-byte v1, v0, Lokio/GzipSource;->B:B

    .line 268
    .line 269
    if-ne v1, v14, :cond_11

    .line 270
    .line 271
    invoke-virtual {v11}, Lokio/RealBufferedSource;->readIntLe()I

    .line 272
    .line 273
    .line 274
    move-result v1

    .line 275
    invoke-virtual {v9}, Ljava/util/zip/CRC32;->getValue()J

    .line 276
    .line 277
    .line 278
    move-result-wide v2

    .line 279
    long-to-int v3, v2

    .line 280
    const-string v2, "CRC"

    .line 281
    .line 282
    invoke-static {v2, v1, v3}, Lokio/GzipSource;->В(Ljava/lang/String;II)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v11}, Lokio/RealBufferedSource;->readIntLe()I

    .line 286
    .line 287
    .line 288
    move-result v1

    .line 289
    iget-object v2, v0, Lokio/GzipSource;->X:Ljava/util/zip/Inflater;

    .line 290
    .line 291
    invoke-virtual {v2}, Ljava/util/zip/Inflater;->getBytesWritten()J

    .line 292
    .line 293
    .line 294
    move-result-wide v2

    .line 295
    long-to-int v3, v2

    .line 296
    const-string v2, "ISIZE"

    .line 297
    .line 298
    invoke-static {v2, v1, v3}, Lokio/GzipSource;->В(Ljava/lang/String;II)V

    .line 299
    .line 300
    .line 301
    const/4 v1, 0x3

    .line 302
    iput-byte v1, v0, Lokio/GzipSource;->B:B

    .line 303
    .line 304
    invoke-virtual {v11}, Lokio/RealBufferedSource;->exhausted()Z

    .line 305
    .line 306
    .line 307
    move-result v1

    .line 308
    if-eqz v1, :cond_10

    .line 309
    .line 310
    goto :goto_4

    .line 311
    :cond_10
    new-instance v1, Ljava/io/IOException;

    .line 312
    .line 313
    const-string v2, "gzip finished without exhausting source"

    .line 314
    .line 315
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    throw v1

    .line 319
    :cond_11
    :goto_4
    return-wide v12

    .line 320
    :cond_12
    const-string v1, "byteCount < 0: "

    .line 321
    .line 322
    invoke-static {v1, v7, v8}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 327
    .line 328
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    throw v2
.end method

.method public timeout()Lokio/Timeout;
    .locals 1

    .line 1
    iget-object v0, p0, Lokio/GzipSource;->A:Lokio/RealBufferedSource;

    .line 2
    .line 3
    invoke-virtual {v0}, Lokio/RealBufferedSource;->timeout()Lokio/Timeout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
