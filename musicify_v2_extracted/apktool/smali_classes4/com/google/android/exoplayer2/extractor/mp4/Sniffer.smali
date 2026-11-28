.class final Lcom/google/android/exoplayer2/extractor/mp4/Sniffer;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final COMPATIBLE_BRANDS:[I

.field private static final SEARCH_LENGTH:I = 0x1000


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/google/android/exoplayer2/extractor/mp4/Sniffer;->COMPATIBLE_BRANDS:[I

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 4
        0x69736f6d
        0x69736f32
        0x69736f33
        0x69736f34
        0x69736f35
        0x69736f36
        0x61766331
        0x68766331
        0x68657631
        0x61763031
        0x6d703431
        0x6d703432
        0x33673261
        0x33673262
        0x33677236
        0x33677336
        0x33676536
        0x33676736
        0x4d345620    # 1.8909645E8f
        0x4d344120    # 1.8901043E8f
        0x66347620
        0x6b646469
        0x4d345650
        0x71742020
        0x4d534e56    # 2.215704E8f
        0x64627931
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static isCompatibleBrand(I)Z
    .locals 6

    .line 1
    ushr-int/lit8 v0, p0, 0x8

    .line 2
    .line 3
    const v1, 0x336770

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return v2

    .line 10
    :cond_0
    sget-object v0, Lcom/google/android/exoplayer2/extractor/mp4/Sniffer;->COMPATIBLE_BRANDS:[I

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    const/4 v3, 0x0

    .line 14
    move v4, v3

    .line 15
    :goto_0
    if-ge v4, v1, :cond_2

    .line 16
    .line 17
    aget v5, v0, v4

    .line 18
    .line 19
    if-ne v5, p0, :cond_1

    .line 20
    .line 21
    return v2

    .line 22
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    return v3
.end method

.method public static sniffFragmented(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/extractor/mp4/Sniffer;->sniffInternal(Lcom/google/android/exoplayer2/extractor/ExtractorInput;Z)Z

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method private static sniffInternal(Lcom/google/android/exoplayer2/extractor/ExtractorInput;Z)Z
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->getLength()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    const-wide/16 v3, -0x1

    .line 8
    .line 9
    cmp-long v5, v1, v3

    .line 10
    .line 11
    const-wide/16 v6, 0x1000

    .line 12
    .line 13
    if-eqz v5, :cond_1

    .line 14
    .line 15
    cmp-long v8, v1, v6

    .line 16
    .line 17
    if-lez v8, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide v6, v1

    .line 21
    :cond_1
    :goto_0
    long-to-int v6, v6

    .line 22
    new-instance v7, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 23
    .line 24
    const/16 v8, 0x40

    .line 25
    .line 26
    invoke-direct {v7, v8}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 27
    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    move v9, v8

    .line 31
    move v10, v9

    .line 32
    :goto_1
    if-ge v9, v6, :cond_10

    .line 33
    .line 34
    const/16 v12, 0x8

    .line 35
    .line 36
    invoke-virtual {v7, v12}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->reset(I)V

    .line 37
    .line 38
    .line 39
    iget-object v13, v7, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 40
    .line 41
    invoke-interface {v0, v13, v8, v12}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->peekFully([BII)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v7}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedInt()J

    .line 45
    .line 46
    .line 47
    move-result-wide v13

    .line 48
    invoke-virtual {v7}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 49
    .line 50
    .line 51
    move-result v15

    .line 52
    const-wide/16 v16, 0x1

    .line 53
    .line 54
    cmp-long v16, v13, v16

    .line 55
    .line 56
    if-nez v16, :cond_2

    .line 57
    .line 58
    iget-object v13, v7, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 59
    .line 60
    invoke-interface {v0, v13, v12, v12}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->peekFully([BII)V

    .line 61
    .line 62
    .line 63
    const/16 v13, 0x10

    .line 64
    .line 65
    invoke-virtual {v7, v13}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setLimit(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readLong()J

    .line 69
    .line 70
    .line 71
    move-result-wide v16

    .line 72
    move v4, v8

    .line 73
    move/from16 v18, v9

    .line 74
    .line 75
    move v3, v13

    .line 76
    move-wide/from16 v13, v16

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_2
    const-wide/16 v16, 0x0

    .line 80
    .line 81
    cmp-long v16, v13, v16

    .line 82
    .line 83
    if-nez v16, :cond_3

    .line 84
    .line 85
    invoke-interface {v0}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->getLength()J

    .line 86
    .line 87
    .line 88
    move-result-wide v16

    .line 89
    cmp-long v18, v16, v3

    .line 90
    .line 91
    if-eqz v18, :cond_3

    .line 92
    .line 93
    invoke-interface {v0}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->getPeekPosition()J

    .line 94
    .line 95
    .line 96
    move-result-wide v13

    .line 97
    sub-long v16, v16, v13

    .line 98
    .line 99
    int-to-long v13, v12

    .line 100
    add-long v13, v16, v13

    .line 101
    .line 102
    :cond_3
    move v4, v8

    .line 103
    move/from16 v18, v9

    .line 104
    .line 105
    move v3, v12

    .line 106
    :goto_2
    int-to-long v8, v3

    .line 107
    cmp-long v19, v13, v8

    .line 108
    .line 109
    if-gez v19, :cond_4

    .line 110
    .line 111
    return v4

    .line 112
    :cond_4
    add-int v3, v18, v3

    .line 113
    .line 114
    move/from16 v18, v4

    .line 115
    .line 116
    const v4, 0x6d6f6f76

    .line 117
    .line 118
    .line 119
    if-ne v15, v4, :cond_6

    .line 120
    .line 121
    long-to-int v4, v13

    .line 122
    add-int/2addr v6, v4

    .line 123
    if-eqz v5, :cond_5

    .line 124
    .line 125
    int-to-long v8, v6

    .line 126
    cmp-long v4, v8, v1

    .line 127
    .line 128
    if-lez v4, :cond_5

    .line 129
    .line 130
    long-to-int v6, v1

    .line 131
    :cond_5
    move v9, v3

    .line 132
    move/from16 v8, v18

    .line 133
    .line 134
    const-wide/16 v3, -0x1

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_6
    const v4, 0x6d6f6f66

    .line 138
    .line 139
    .line 140
    if-eq v15, v4, :cond_f

    .line 141
    .line 142
    const v4, 0x6d766578

    .line 143
    .line 144
    .line 145
    if-ne v15, v4, :cond_7

    .line 146
    .line 147
    goto :goto_6

    .line 148
    :cond_7
    int-to-long v11, v3

    .line 149
    add-long/2addr v11, v13

    .line 150
    sub-long/2addr v11, v8

    .line 151
    move/from16 v20, v5

    .line 152
    .line 153
    int-to-long v4, v6

    .line 154
    cmp-long v4, v11, v4

    .line 155
    .line 156
    if-ltz v4, :cond_8

    .line 157
    .line 158
    goto :goto_7

    .line 159
    :cond_8
    sub-long/2addr v13, v8

    .line 160
    long-to-int v5, v13

    .line 161
    add-int v9, v3, v5

    .line 162
    .line 163
    const v3, 0x66747970

    .line 164
    .line 165
    .line 166
    if-ne v15, v3, :cond_d

    .line 167
    .line 168
    const/16 v4, 0x8

    .line 169
    .line 170
    if-ge v5, v4, :cond_9

    .line 171
    .line 172
    return v18

    .line 173
    :cond_9
    invoke-virtual {v7, v5}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->reset(I)V

    .line 174
    .line 175
    .line 176
    iget-object v3, v7, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 177
    .line 178
    move/from16 v4, v18

    .line 179
    .line 180
    invoke-interface {v0, v3, v4, v5}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->peekFully([BII)V

    .line 181
    .line 182
    .line 183
    div-int/lit8 v5, v5, 0x4

    .line 184
    .line 185
    const/4 v3, 0x0

    .line 186
    :goto_3
    if-ge v3, v5, :cond_c

    .line 187
    .line 188
    const/4 v8, 0x1

    .line 189
    if-ne v3, v8, :cond_a

    .line 190
    .line 191
    const/4 v8, 0x4

    .line 192
    invoke-virtual {v7, v8}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 193
    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_a
    invoke-virtual {v7}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 197
    .line 198
    .line 199
    move-result v8

    .line 200
    invoke-static {v8}, Lcom/google/android/exoplayer2/extractor/mp4/Sniffer;->isCompatibleBrand(I)Z

    .line 201
    .line 202
    .line 203
    move-result v8

    .line 204
    if-eqz v8, :cond_b

    .line 205
    .line 206
    const/4 v10, 0x1

    .line 207
    goto :goto_5

    .line 208
    :cond_b
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_c
    :goto_5
    if-nez v10, :cond_e

    .line 212
    .line 213
    const/4 v4, 0x0

    .line 214
    return v4

    .line 215
    :cond_d
    if-eqz v5, :cond_e

    .line 216
    .line 217
    invoke-interface {v0, v5}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->advancePeekPosition(I)V

    .line 218
    .line 219
    .line 220
    :cond_e
    move/from16 v5, v20

    .line 221
    .line 222
    const-wide/16 v3, -0x1

    .line 223
    .line 224
    const/4 v8, 0x0

    .line 225
    goto/16 :goto_1

    .line 226
    .line 227
    :cond_f
    :goto_6
    const/4 v0, 0x1

    .line 228
    goto :goto_8

    .line 229
    :cond_10
    :goto_7
    const/4 v0, 0x0

    .line 230
    :goto_8
    if-eqz v10, :cond_11

    .line 231
    .line 232
    move/from16 v1, p1

    .line 233
    .line 234
    if-ne v1, v0, :cond_11

    .line 235
    .line 236
    const/16 v19, 0x1

    .line 237
    .line 238
    return v19

    .line 239
    :cond_11
    const/4 v4, 0x0

    .line 240
    return v4
.end method

.method public static sniffUnfragmented(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/extractor/mp4/Sniffer;->sniffInternal(Lcom/google/android/exoplayer2/extractor/ExtractorInput;Z)Z

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method
