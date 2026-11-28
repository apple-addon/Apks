.class public final Lokio/CipherSource;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lokio/Source;


# instance fields
.field public final A:Ljavax/crypto/Cipher;

.field public final B:Lokio/BufferedSource;

.field public K:Z

.field public final X:I

.field public final x:Lokio/Buffer;

.field public y:Z


# direct methods
.method public constructor <init>(Lokio/BufferedSource;Ljavax/crypto/Cipher;)V
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "cipher"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lokio/CipherSource;->B:Lokio/BufferedSource;

    .line 15
    .line 16
    iput-object p2, p0, Lokio/CipherSource;->A:Ljavax/crypto/Cipher;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljavax/crypto/Cipher;->getBlockSize()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lokio/CipherSource;->X:I

    .line 23
    .line 24
    new-instance v0, Lokio/Buffer;

    .line 25
    .line 26
    invoke-direct {v0}, Lokio/Buffer;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lokio/CipherSource;->x:Lokio/Buffer;

    .line 30
    .line 31
    if-lez p1, :cond_0

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v0, "Block cipher required "

    .line 37
    .line 38
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p2
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lokio/CipherSource;->K:Z

    .line 3
    .line 4
    iget-object v0, p0, Lokio/CipherSource;->B:Lokio/BufferedSource;

    .line 5
    .line 6
    invoke-interface {v0}, Lokio/Source;->close()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final getCipher()Ljavax/crypto/Cipher;
    .locals 1

    .line 1
    iget-object v0, p0, Lokio/CipherSource;->A:Ljavax/crypto/Cipher;

    .line 2
    .line 3
    return-object v0
.end method

.method public read(Lokio/Buffer;J)J
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v2, p2

    .line 6
    .line 7
    const-string v4, "sink"

    .line 8
    .line 9
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v4, 0x0

    .line 13
    .line 14
    cmp-long v6, v2, v4

    .line 15
    .line 16
    if-ltz v6, :cond_7

    .line 17
    .line 18
    iget-boolean v7, v0, Lokio/CipherSource;->K:Z

    .line 19
    .line 20
    if-nez v7, :cond_6

    .line 21
    .line 22
    if-nez v6, :cond_0

    .line 23
    .line 24
    return-wide v4

    .line 25
    :cond_0
    :goto_0
    iget-object v6, v0, Lokio/CipherSource;->x:Lokio/Buffer;

    .line 26
    .line 27
    invoke-virtual {v6}, Lokio/Buffer;->size()J

    .line 28
    .line 29
    .line 30
    move-result-wide v7

    .line 31
    cmp-long v9, v7, v4

    .line 32
    .line 33
    if-nez v9, :cond_5

    .line 34
    .line 35
    iget-boolean v7, v0, Lokio/CipherSource;->y:Z

    .line 36
    .line 37
    if-nez v7, :cond_5

    .line 38
    .line 39
    iget-object v7, v0, Lokio/CipherSource;->B:Lokio/BufferedSource;

    .line 40
    .line 41
    invoke-interface {v7}, Lokio/BufferedSource;->exhausted()Z

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    iget-object v9, v0, Lokio/CipherSource;->A:Ljavax/crypto/Cipher;

    .line 46
    .line 47
    const/4 v10, 0x1

    .line 48
    if-eqz v8, :cond_2

    .line 49
    .line 50
    iput-boolean v10, v0, Lokio/CipherSource;->y:Z

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    invoke-virtual {v9, v4}, Ljavax/crypto/Cipher;->getOutputSize(I)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_1

    .line 58
    .line 59
    goto/16 :goto_2

    .line 60
    .line 61
    :cond_1
    invoke-virtual {v6, v4}, Lokio/Buffer;->writableSegment$okio(I)Lokio/Segment;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    iget-object v5, v4, Lokio/Segment;->data:[B

    .line 66
    .line 67
    iget v7, v4, Lokio/Segment;->pos:I

    .line 68
    .line 69
    invoke-virtual {v9, v5, v7}, Ljavax/crypto/Cipher;->doFinal([BI)I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    iget v7, v4, Lokio/Segment;->limit:I

    .line 74
    .line 75
    add-int/2addr v7, v5

    .line 76
    iput v7, v4, Lokio/Segment;->limit:I

    .line 77
    .line 78
    invoke-virtual {v6}, Lokio/Buffer;->size()J

    .line 79
    .line 80
    .line 81
    move-result-wide v7

    .line 82
    int-to-long v9, v5

    .line 83
    add-long/2addr v7, v9

    .line 84
    invoke-virtual {v6, v7, v8}, Lokio/Buffer;->setSize$okio(J)V

    .line 85
    .line 86
    .line 87
    iget v5, v4, Lokio/Segment;->pos:I

    .line 88
    .line 89
    iget v7, v4, Lokio/Segment;->limit:I

    .line 90
    .line 91
    if-ne v5, v7, :cond_5

    .line 92
    .line 93
    invoke-virtual {v4}, Lokio/Segment;->pop()Lokio/Segment;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    iput-object v5, v6, Lokio/Buffer;->head:Lokio/Segment;

    .line 98
    .line 99
    invoke-static {v4}, Lokio/SegmentPool;->recycle(Lokio/Segment;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_2
    invoke-interface {v7}, Lokio/BufferedSource;->getBuffer()Lokio/Buffer;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    iget-object v8, v8, Lokio/Buffer;->head:Lokio/Segment;

    .line 108
    .line 109
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    iget v11, v8, Lokio/Segment;->limit:I

    .line 113
    .line 114
    iget v12, v8, Lokio/Segment;->pos:I

    .line 115
    .line 116
    sub-int/2addr v11, v12

    .line 117
    invoke-virtual {v9, v11}, Ljavax/crypto/Cipher;->getOutputSize(I)I

    .line 118
    .line 119
    .line 120
    move-result v12

    .line 121
    move/from16 v16, v12

    .line 122
    .line 123
    move v12, v11

    .line 124
    move/from16 v11, v16

    .line 125
    .line 126
    :goto_1
    const/16 v13, 0x2000

    .line 127
    .line 128
    if-le v11, v13, :cond_4

    .line 129
    .line 130
    iget v11, v0, Lokio/CipherSource;->X:I

    .line 131
    .line 132
    if-gt v12, v11, :cond_3

    .line 133
    .line 134
    iput-boolean v10, v0, Lokio/CipherSource;->y:Z

    .line 135
    .line 136
    invoke-interface {v7}, Lokio/BufferedSource;->readByteArray()[B

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    invoke-virtual {v9, v7}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-virtual {v6, v7}, Lokio/Buffer;->write([B)Lokio/Buffer;

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_3
    sub-int/2addr v12, v11

    .line 149
    invoke-virtual {v9, v12}, Ljavax/crypto/Cipher;->getOutputSize(I)I

    .line 150
    .line 151
    .line 152
    move-result v11

    .line 153
    goto :goto_1

    .line 154
    :cond_4
    invoke-virtual {v6, v11}, Lokio/Buffer;->writableSegment$okio(I)Lokio/Segment;

    .line 155
    .line 156
    .line 157
    move-result-object v15

    .line 158
    iget-object v10, v8, Lokio/Segment;->data:[B

    .line 159
    .line 160
    iget v11, v8, Lokio/Segment;->pos:I

    .line 161
    .line 162
    iget-object v13, v15, Lokio/Segment;->data:[B

    .line 163
    .line 164
    iget v14, v15, Lokio/Segment;->pos:I

    .line 165
    .line 166
    invoke-virtual/range {v9 .. v14}, Ljavax/crypto/Cipher;->update([BII[BI)I

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    int-to-long v9, v12

    .line 171
    invoke-interface {v7, v9, v10}, Lokio/BufferedSource;->skip(J)V

    .line 172
    .line 173
    .line 174
    iget v7, v15, Lokio/Segment;->limit:I

    .line 175
    .line 176
    add-int/2addr v7, v8

    .line 177
    iput v7, v15, Lokio/Segment;->limit:I

    .line 178
    .line 179
    invoke-virtual {v6}, Lokio/Buffer;->size()J

    .line 180
    .line 181
    .line 182
    move-result-wide v9

    .line 183
    int-to-long v7, v8

    .line 184
    add-long/2addr v9, v7

    .line 185
    invoke-virtual {v6, v9, v10}, Lokio/Buffer;->setSize$okio(J)V

    .line 186
    .line 187
    .line 188
    iget v7, v15, Lokio/Segment;->pos:I

    .line 189
    .line 190
    iget v8, v15, Lokio/Segment;->limit:I

    .line 191
    .line 192
    if-ne v7, v8, :cond_0

    .line 193
    .line 194
    invoke-virtual {v15}, Lokio/Segment;->pop()Lokio/Segment;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    iput-object v7, v6, Lokio/Buffer;->head:Lokio/Segment;

    .line 199
    .line 200
    invoke-static {v15}, Lokio/SegmentPool;->recycle(Lokio/Segment;)V

    .line 201
    .line 202
    .line 203
    goto/16 :goto_0

    .line 204
    .line 205
    :cond_5
    :goto_2
    invoke-virtual {v6, v1, v2, v3}, Lokio/Buffer;->read(Lokio/Buffer;J)J

    .line 206
    .line 207
    .line 208
    move-result-wide v1

    .line 209
    return-wide v1

    .line 210
    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 211
    .line 212
    const-string v2, "closed"

    .line 213
    .line 214
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw v1

    .line 218
    :cond_7
    const-string v1, "byteCount < 0: "

    .line 219
    .line 220
    invoke-static {v1, v2, v3}, Lׅ/fw1;->X(Ljava/lang/String;J)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 225
    .line 226
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw v2
.end method

.method public timeout()Lokio/Timeout;
    .locals 1

    .line 1
    iget-object v0, p0, Lokio/CipherSource;->B:Lokio/BufferedSource;

    .line 2
    .line 3
    invoke-interface {v0}, Lokio/Source;->timeout()Lokio/Timeout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
