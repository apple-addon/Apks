.class public final Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;,
        Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;,
        Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;,
        Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StszSampleSizeBox;,
        Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$Stz2SampleSizeBox;,
        Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$SampleSizeBox;,
        Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;
    }
.end annotation


# static fields
.field private static final MAX_GAPLESS_TRIM_SIZE_SAMPLES:I = 0x4

.field private static final TAG:Ljava/lang/String; = "AtomParsers"

.field private static final TYPE_clcp:I = 0x636c6370

.field private static final TYPE_mdta:I = 0x6d647461

.field private static final TYPE_meta:I = 0x6d657461

.field private static final TYPE_sbtl:I = 0x7362746c

.field private static final TYPE_soun:I = 0x736f756e

.field private static final TYPE_subt:I = 0x73756274

.field private static final TYPE_text:I = 0x74657874

.field private static final TYPE_vide:I = 0x76696465

.field private static final opusMagic:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "OpusHead"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/exoplayer2/util/Util;->getUtf8Bytes(Ljava/lang/String;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->opusMagic:[B

    .line 8
    .line 9
    return-void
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

.method private static canApplyEditWithGaplessInfo([JJJJ)Z
    .locals 7

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x1

    .line 3
    sub-int/2addr v0, v1

    .line 4
    const/4 v2, 0x4

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v2, v3, v0}, Lcom/google/android/exoplayer2/util/Util;->constrainValue(III)I

    .line 7
    .line 8
    .line 9
    move-result v4

    .line 10
    array-length v5, p0

    .line 11
    sub-int/2addr v5, v2

    .line 12
    invoke-static {v5, v3, v0}, Lcom/google/android/exoplayer2/util/Util;->constrainValue(III)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    aget-wide v5, p0, v3

    .line 17
    .line 18
    cmp-long v2, v5, p3

    .line 19
    .line 20
    if-gtz v2, :cond_0

    .line 21
    .line 22
    aget-wide v4, p0, v4

    .line 23
    .line 24
    cmp-long p3, p3, v4

    .line 25
    .line 26
    if-gez p3, :cond_0

    .line 27
    .line 28
    aget-wide p3, p0, v0

    .line 29
    .line 30
    cmp-long p0, p3, p5

    .line 31
    .line 32
    if-gez p0, :cond_0

    .line 33
    .line 34
    cmp-long p0, p5, p1

    .line 35
    .line 36
    if-gtz p0, :cond_0

    .line 37
    .line 38
    return v1

    .line 39
    :cond_0
    return v3
.end method

.method private static findEsdsPosition(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :goto_0
    sub-int v1, v0, p1

    .line 6
    .line 7
    if-ge v1, p2, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-lez v1, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    :goto_1
    const-string v3, "childAtomSize should be positive"

    .line 22
    .line 23
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const v3, 0x65736473

    .line 31
    .line 32
    .line 33
    if-ne v2, v3, :cond_1

    .line 34
    .line 35
    return v0

    .line 36
    :cond_1
    add-int/2addr v0, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const/4 p0, -0x1

    .line 39
    return p0
.end method

.method private static fixedPointFromBits(III)F
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    shl-int v1, v0, p2

    .line 3
    .line 4
    add-int/lit8 v2, v1, -0x1

    .line 5
    .line 6
    shl-int p1, v0, p1

    .line 7
    .line 8
    sub-int/2addr p1, v0

    .line 9
    sub-int/2addr p1, v2

    .line 10
    and-int/2addr p1, p0

    .line 11
    shr-int/2addr p1, p2

    .line 12
    and-int/2addr p0, v2

    .line 13
    int-to-float p0, p0

    .line 14
    int-to-float p2, v1

    .line 15
    div-float/2addr p0, p2

    .line 16
    int-to-float p1, p1

    .line 17
    add-float/2addr p1, p0

    .line 18
    return p1
.end method

.method private static getTrackTypeForHdlr(I)I
    .locals 1

    .line 1
    const v0, 0x736f756e

    .line 2
    .line 3
    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const v0, 0x76696465

    .line 9
    .line 10
    .line 11
    if-ne p0, v0, :cond_1

    .line 12
    .line 13
    const/4 p0, 0x2

    .line 14
    return p0

    .line 15
    :cond_1
    const v0, 0x74657874

    .line 16
    .line 17
    .line 18
    if-eq p0, v0, :cond_4

    .line 19
    .line 20
    const v0, 0x7362746c

    .line 21
    .line 22
    .line 23
    if-eq p0, v0, :cond_4

    .line 24
    .line 25
    const v0, 0x73756274

    .line 26
    .line 27
    .line 28
    if-eq p0, v0, :cond_4

    .line 29
    .line 30
    const v0, 0x636c6370

    .line 31
    .line 32
    .line 33
    if-ne p0, v0, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const v0, 0x6d657461

    .line 37
    .line 38
    .line 39
    if-ne p0, v0, :cond_3

    .line 40
    .line 41
    const/4 p0, 0x4

    .line 42
    return p0

    .line 43
    :cond_3
    const/4 p0, -0x1

    .line 44
    return p0

    .line 45
    :cond_4
    :goto_0
    const/4 p0, 0x3

    .line 46
    return p0
.end method

.method private static parseAudioSampleEntry(Lcom/google/android/exoplayer2/util/ParsableByteArray;IIIILjava/lang/String;ZLcom/google/android/exoplayer2/drm/DrmInitData;Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;I)V
    .locals 25
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v11, p5

    .line 10
    .line 11
    move-object/from16 v4, p7

    .line 12
    .line 13
    move-object/from16 v15, p8

    .line 14
    .line 15
    add-int/lit8 v5, v2, 0x10

    .line 16
    .line 17
    invoke-virtual {v0, v5}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 18
    .line 19
    .line 20
    const/4 v5, 0x6

    .line 21
    if-eqz p6, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedShort()I

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    invoke-virtual {v0, v5}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/16 v7, 0x8

    .line 32
    .line 33
    invoke-virtual {v0, v7}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 34
    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    :goto_0
    const/4 v8, 0x2

    .line 38
    const/4 v9, 0x1

    .line 39
    const/16 v10, 0x10

    .line 40
    .line 41
    if-eqz v7, :cond_2

    .line 42
    .line 43
    if-ne v7, v9, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    if-ne v7, v8, :cond_29

    .line 47
    .line 48
    invoke-virtual {v0, v10}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readDouble()D

    .line 52
    .line 53
    .line 54
    move-result-wide v12

    .line 55
    invoke-static {v12, v13}, Ljava/lang/Math;->round(D)J

    .line 56
    .line 57
    .line 58
    move-result-wide v12

    .line 59
    long-to-int v5, v12

    .line 60
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    const/16 v10, 0x14

    .line 65
    .line 66
    invoke-virtual {v0, v10}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    :goto_1
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedShort()I

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    invoke-virtual {v0, v5}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedFixedPoint1616()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-ne v7, v9, :cond_3

    .line 82
    .line 83
    invoke-virtual {v0, v10}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 84
    .line 85
    .line 86
    :cond_3
    move v7, v12

    .line 87
    :goto_2
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    const v12, 0x656e6361

    .line 92
    .line 93
    .line 94
    const/16 v16, 0x0

    .line 95
    .line 96
    if-eq v1, v12, :cond_5

    .line 97
    .line 98
    const v12, 0x64726d73

    .line 99
    .line 100
    .line 101
    if-ne v1, v12, :cond_4

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_4
    :goto_3
    move-object v12, v4

    .line 105
    goto :goto_6

    .line 106
    :cond_5
    :goto_4
    invoke-static {v0, v2, v3}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseSampleEntryEncryptionData(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)Landroid/util/Pair;

    .line 107
    .line 108
    .line 109
    move-result-object v12

    .line 110
    if-eqz v12, :cond_7

    .line 111
    .line 112
    iget-object v1, v12, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v1, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v4, :cond_6

    .line 121
    .line 122
    move-object/from16 v4, v16

    .line 123
    .line 124
    goto :goto_5

    .line 125
    :cond_6
    iget-object v13, v12, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v13, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 128
    .line 129
    iget-object v13, v13, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;->schemeType:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v4, v13}, Lcom/google/android/exoplayer2/drm/DrmInitData;->copyWithSchemeType(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    :goto_5
    iget-object v13, v15, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->trackEncryptionBoxes:[Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 136
    .line 137
    iget-object v12, v12, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v12, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 140
    .line 141
    aput-object v12, v13, p9

    .line 142
    .line 143
    :cond_7
    invoke-virtual {v0, v10}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 144
    .line 145
    .line 146
    goto :goto_3

    .line 147
    :goto_6
    const v4, 0x61632d33

    .line 148
    .line 149
    .line 150
    const v13, 0x616c6163

    .line 151
    .line 152
    .line 153
    const/4 v14, -0x1

    .line 154
    if-ne v1, v4, :cond_8

    .line 155
    .line 156
    const-string v1, "audio/ac3"

    .line 157
    .line 158
    :goto_7
    move-object/from16 v17, v1

    .line 159
    .line 160
    move v1, v14

    .line 161
    goto/16 :goto_a

    .line 162
    .line 163
    :cond_8
    const v4, 0x65632d33

    .line 164
    .line 165
    .line 166
    if-ne v1, v4, :cond_9

    .line 167
    .line 168
    const-string v1, "audio/eac3"

    .line 169
    .line 170
    goto :goto_7

    .line 171
    :cond_9
    const v4, 0x61632d34

    .line 172
    .line 173
    .line 174
    if-ne v1, v4, :cond_a

    .line 175
    .line 176
    const-string v1, "audio/ac4"

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_a
    const v4, 0x64747363

    .line 180
    .line 181
    .line 182
    if-ne v1, v4, :cond_b

    .line 183
    .line 184
    const-string v1, "audio/vnd.dts"

    .line 185
    .line 186
    goto :goto_7

    .line 187
    :cond_b
    const v4, 0x64747368

    .line 188
    .line 189
    .line 190
    if-eq v1, v4, :cond_19

    .line 191
    .line 192
    const v4, 0x6474736c

    .line 193
    .line 194
    .line 195
    if-ne v1, v4, :cond_c

    .line 196
    .line 197
    goto/16 :goto_9

    .line 198
    .line 199
    :cond_c
    const v4, 0x64747365

    .line 200
    .line 201
    .line 202
    if-ne v1, v4, :cond_d

    .line 203
    .line 204
    const-string v1, "audio/vnd.dts.hd;profile=lbr"

    .line 205
    .line 206
    goto :goto_7

    .line 207
    :cond_d
    const v4, 0x73616d72

    .line 208
    .line 209
    .line 210
    if-ne v1, v4, :cond_e

    .line 211
    .line 212
    const-string v1, "audio/3gpp"

    .line 213
    .line 214
    goto :goto_7

    .line 215
    :cond_e
    const v4, 0x73617762

    .line 216
    .line 217
    .line 218
    if-ne v1, v4, :cond_f

    .line 219
    .line 220
    const-string v1, "audio/amr-wb"

    .line 221
    .line 222
    goto :goto_7

    .line 223
    :cond_f
    const v4, 0x6c70636d

    .line 224
    .line 225
    .line 226
    const-string v17, "audio/raw"

    .line 227
    .line 228
    if-eq v1, v4, :cond_18

    .line 229
    .line 230
    const v4, 0x736f7774

    .line 231
    .line 232
    .line 233
    if-ne v1, v4, :cond_10

    .line 234
    .line 235
    goto :goto_8

    .line 236
    :cond_10
    const v4, 0x74776f73

    .line 237
    .line 238
    .line 239
    if-ne v1, v4, :cond_11

    .line 240
    .line 241
    const/high16 v1, 0x10000000

    .line 242
    .line 243
    goto :goto_a

    .line 244
    :cond_11
    const v4, 0x2e6d7033

    .line 245
    .line 246
    .line 247
    if-ne v1, v4, :cond_12

    .line 248
    .line 249
    const-string v1, "audio/mpeg"

    .line 250
    .line 251
    goto :goto_7

    .line 252
    :cond_12
    if-ne v1, v13, :cond_13

    .line 253
    .line 254
    const-string v1, "audio/alac"

    .line 255
    .line 256
    goto :goto_7

    .line 257
    :cond_13
    const v4, 0x616c6177

    .line 258
    .line 259
    .line 260
    if-ne v1, v4, :cond_14

    .line 261
    .line 262
    const-string v1, "audio/g711-alaw"

    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_14
    const v4, 0x756c6177

    .line 266
    .line 267
    .line 268
    if-ne v1, v4, :cond_15

    .line 269
    .line 270
    const-string v1, "audio/g711-mlaw"

    .line 271
    .line 272
    goto :goto_7

    .line 273
    :cond_15
    const v4, 0x4f707573

    .line 274
    .line 275
    .line 276
    if-ne v1, v4, :cond_16

    .line 277
    .line 278
    const-string v1, "audio/opus"

    .line 279
    .line 280
    goto :goto_7

    .line 281
    :cond_16
    const v4, 0x664c6143

    .line 282
    .line 283
    .line 284
    if-ne v1, v4, :cond_17

    .line 285
    .line 286
    const-string v1, "audio/flac"

    .line 287
    .line 288
    goto/16 :goto_7

    .line 289
    .line 290
    :cond_17
    move v1, v14

    .line 291
    move-object/from16 v17, v16

    .line 292
    .line 293
    goto :goto_a

    .line 294
    :cond_18
    :goto_8
    move v1, v8

    .line 295
    goto :goto_a

    .line 296
    :cond_19
    :goto_9
    const-string v1, "audio/vnd.dts.hd"

    .line 297
    .line 298
    goto/16 :goto_7

    .line 299
    .line 300
    :goto_a
    move v4, v10

    .line 301
    move-object/from16 v18, v16

    .line 302
    .line 303
    move v10, v5

    .line 304
    move v5, v7

    .line 305
    const/4 v7, 0x0

    .line 306
    :goto_b
    sub-int v6, v4, v2

    .line 307
    .line 308
    if-ge v6, v3, :cond_27

    .line 309
    .line 310
    invoke-virtual {v0, v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 314
    .line 315
    .line 316
    move-result v6

    .line 317
    if-lez v6, :cond_1a

    .line 318
    .line 319
    move v8, v9

    .line 320
    goto :goto_c

    .line 321
    :cond_1a
    const/4 v8, 0x0

    .line 322
    :goto_c
    const-string v9, "childAtomSize should be positive"

    .line 323
    .line 324
    invoke-static {v8, v9}, Lcom/google/android/exoplayer2/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 328
    .line 329
    .line 330
    move-result v8

    .line 331
    const v9, 0x65736473

    .line 332
    .line 333
    .line 334
    if-eq v8, v9, :cond_23

    .line 335
    .line 336
    if-eqz p6, :cond_1b

    .line 337
    .line 338
    const v13, 0x77617665

    .line 339
    .line 340
    .line 341
    if-ne v8, v13, :cond_1b

    .line 342
    .line 343
    move/from16 p7, v1

    .line 344
    .line 345
    move v1, v4

    .line 346
    const v4, 0x616c6163

    .line 347
    .line 348
    .line 349
    :goto_d
    move v2, v6

    .line 350
    move/from16 v24, v7

    .line 351
    .line 352
    move v6, v10

    .line 353
    const/4 v10, 0x0

    .line 354
    const/16 v20, 0x2

    .line 355
    .line 356
    const/16 v21, 0x1

    .line 357
    .line 358
    goto/16 :goto_12

    .line 359
    .line 360
    :cond_1b
    const v9, 0x64616333

    .line 361
    .line 362
    .line 363
    if-ne v8, v9, :cond_1c

    .line 364
    .line 365
    add-int/lit8 v8, v4, 0x8

    .line 366
    .line 367
    invoke-virtual {v0, v8}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 368
    .line 369
    .line 370
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v8

    .line 374
    invoke-static {v0, v8, v11, v12}, Lcom/google/android/exoplayer2/audio/Ac3Util;->parseAc3AnnexFFormat(Lcom/google/android/exoplayer2/util/ParsableByteArray;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;

    .line 375
    .line 376
    .line 377
    move-result-object v8

    .line 378
    iput-object v8, v15, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 379
    .line 380
    :goto_e
    move/from16 p7, v1

    .line 381
    .line 382
    move v1, v4

    .line 383
    move v2, v6

    .line 384
    move/from16 v24, v7

    .line 385
    .line 386
    move v6, v10

    .line 387
    const v4, 0x616c6163

    .line 388
    .line 389
    .line 390
    const/4 v10, 0x0

    .line 391
    const/16 v20, 0x2

    .line 392
    .line 393
    const/16 v21, 0x1

    .line 394
    .line 395
    goto/16 :goto_11

    .line 396
    .line 397
    :cond_1c
    const v9, 0x64656333

    .line 398
    .line 399
    .line 400
    if-ne v8, v9, :cond_1d

    .line 401
    .line 402
    add-int/lit8 v8, v4, 0x8

    .line 403
    .line 404
    invoke-virtual {v0, v8}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 405
    .line 406
    .line 407
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v8

    .line 411
    invoke-static {v0, v8, v11, v12}, Lcom/google/android/exoplayer2/audio/Ac3Util;->parseEAc3AnnexFFormat(Lcom/google/android/exoplayer2/util/ParsableByteArray;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;

    .line 412
    .line 413
    .line 414
    move-result-object v8

    .line 415
    iput-object v8, v15, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 416
    .line 417
    goto :goto_e

    .line 418
    :cond_1d
    const v9, 0x64616334

    .line 419
    .line 420
    .line 421
    if-ne v8, v9, :cond_1e

    .line 422
    .line 423
    add-int/lit8 v8, v4, 0x8

    .line 424
    .line 425
    invoke-virtual {v0, v8}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 426
    .line 427
    .line 428
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v8

    .line 432
    invoke-static {v0, v8, v11, v12}, Lcom/google/android/exoplayer2/audio/Ac4Util;->parseAc4AnnexEFormat(Lcom/google/android/exoplayer2/util/ParsableByteArray;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;

    .line 433
    .line 434
    .line 435
    move-result-object v8

    .line 436
    iput-object v8, v15, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 437
    .line 438
    goto :goto_e

    .line 439
    :cond_1e
    const v9, 0x64647473

    .line 440
    .line 441
    .line 442
    if-ne v8, v9, :cond_20

    .line 443
    .line 444
    move v9, v4

    .line 445
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    const/4 v11, 0x0

    .line 450
    const/4 v13, 0x0

    .line 451
    move v8, v6

    .line 452
    const/4 v6, 0x0

    .line 453
    move/from16 v22, v7

    .line 454
    .line 455
    const/4 v7, -0x1

    .line 456
    move/from16 v23, v8

    .line 457
    .line 458
    const/4 v8, -0x1

    .line 459
    move-object/from16 v14, p5

    .line 460
    .line 461
    move/from16 p7, v1

    .line 462
    .line 463
    move v1, v9

    .line 464
    move/from16 v24, v22

    .line 465
    .line 466
    move/from16 v2, v23

    .line 467
    .line 468
    const/16 v20, 0x2

    .line 469
    .line 470
    const/16 v21, 0x1

    .line 471
    .line 472
    move v9, v5

    .line 473
    move-object/from16 v5, v17

    .line 474
    .line 475
    invoke-static/range {v4 .. v14}, Lcom/google/android/exoplayer2/Format;->createAudioSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;ILjava/lang/String;)Lcom/google/android/exoplayer2/Format;

    .line 476
    .line 477
    .line 478
    move-result-object v4

    .line 479
    move v5, v9

    .line 480
    move v6, v10

    .line 481
    iput-object v4, v15, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 482
    .line 483
    const v4, 0x616c6163

    .line 484
    .line 485
    .line 486
    :cond_1f
    const/4 v10, 0x0

    .line 487
    goto/16 :goto_11

    .line 488
    .line 489
    :cond_20
    move/from16 p7, v1

    .line 490
    .line 491
    move v1, v4

    .line 492
    move v2, v6

    .line 493
    move/from16 v24, v7

    .line 494
    .line 495
    move v6, v10

    .line 496
    const/16 v20, 0x2

    .line 497
    .line 498
    const/16 v21, 0x1

    .line 499
    .line 500
    const v4, 0x644f7073

    .line 501
    .line 502
    .line 503
    if-ne v8, v4, :cond_21

    .line 504
    .line 505
    add-int/lit8 v4, v2, -0x8

    .line 506
    .line 507
    sget-object v7, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->opusMagic:[B

    .line 508
    .line 509
    array-length v8, v7

    .line 510
    add-int/2addr v8, v4

    .line 511
    new-array v8, v8, [B

    .line 512
    .line 513
    array-length v9, v7

    .line 514
    const/4 v10, 0x0

    .line 515
    invoke-static {v7, v10, v8, v10, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 516
    .line 517
    .line 518
    add-int/lit8 v9, v1, 0x8

    .line 519
    .line 520
    invoke-virtual {v0, v9}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 521
    .line 522
    .line 523
    array-length v7, v7

    .line 524
    invoke-virtual {v0, v8, v7, v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readBytes([BII)V

    .line 525
    .line 526
    .line 527
    move-object/from16 v18, v8

    .line 528
    .line 529
    :goto_f
    move/from16 v7, v24

    .line 530
    .line 531
    const v4, 0x616c6163

    .line 532
    .line 533
    .line 534
    const/4 v8, -0x1

    .line 535
    const/4 v10, 0x0

    .line 536
    goto/16 :goto_15

    .line 537
    .line 538
    :cond_21
    const v4, 0x64664c61

    .line 539
    .line 540
    .line 541
    if-ne v8, v4, :cond_22

    .line 542
    .line 543
    add-int/lit8 v4, v2, -0xc

    .line 544
    .line 545
    add-int/lit8 v7, v2, -0x8

    .line 546
    .line 547
    new-array v7, v7, [B

    .line 548
    .line 549
    const/16 v8, 0x66

    .line 550
    .line 551
    const/16 v19, 0x0

    .line 552
    .line 553
    aput-byte v8, v7, v19

    .line 554
    .line 555
    const/16 v8, 0x4c

    .line 556
    .line 557
    aput-byte v8, v7, v21

    .line 558
    .line 559
    const/16 v8, 0x61

    .line 560
    .line 561
    aput-byte v8, v7, v20

    .line 562
    .line 563
    const/4 v8, 0x3

    .line 564
    const/16 v9, 0x43

    .line 565
    .line 566
    aput-byte v9, v7, v8

    .line 567
    .line 568
    add-int/lit8 v8, v1, 0xc

    .line 569
    .line 570
    invoke-virtual {v0, v8}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 571
    .line 572
    .line 573
    const/4 v8, 0x4

    .line 574
    invoke-virtual {v0, v7, v8, v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readBytes([BII)V

    .line 575
    .line 576
    .line 577
    move-object/from16 v18, v7

    .line 578
    .line 579
    goto :goto_f

    .line 580
    :cond_22
    const v4, 0x616c6163

    .line 581
    .line 582
    .line 583
    if-ne v8, v4, :cond_1f

    .line 584
    .line 585
    add-int/lit8 v6, v2, -0xc

    .line 586
    .line 587
    new-array v5, v6, [B

    .line 588
    .line 589
    add-int/lit8 v7, v1, 0xc

    .line 590
    .line 591
    invoke-virtual {v0, v7}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 592
    .line 593
    .line 594
    const/4 v10, 0x0

    .line 595
    invoke-virtual {v0, v5, v10, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readBytes([BII)V

    .line 596
    .line 597
    .line 598
    invoke-static {v5}, Lcom/google/android/exoplayer2/util/CodecSpecificDataUtil;->parseAlacAudioSpecificConfig([B)Landroid/util/Pair;

    .line 599
    .line 600
    .line 601
    move-result-object v6

    .line 602
    iget-object v7, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 603
    .line 604
    check-cast v7, Ljava/lang/Integer;

    .line 605
    .line 606
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 607
    .line 608
    .line 609
    move-result v7

    .line 610
    iget-object v8, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 611
    .line 612
    check-cast v8, Landroid/util/Pair;

    .line 613
    .line 614
    iget-object v8, v8, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 615
    .line 616
    check-cast v8, Ljava/lang/Integer;

    .line 617
    .line 618
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 619
    .line 620
    .line 621
    move-result v8

    .line 622
    iget-object v6, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 623
    .line 624
    check-cast v6, Landroid/util/Pair;

    .line 625
    .line 626
    iget-object v6, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 627
    .line 628
    check-cast v6, Ljava/lang/Integer;

    .line 629
    .line 630
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 631
    .line 632
    .line 633
    move-result v6

    .line 634
    move/from16 v18, v7

    .line 635
    .line 636
    move v7, v6

    .line 637
    move/from16 v6, v18

    .line 638
    .line 639
    move-object/from16 v18, v5

    .line 640
    .line 641
    move v5, v8

    .line 642
    :goto_10
    const/4 v8, -0x1

    .line 643
    goto :goto_15

    .line 644
    :goto_11
    move/from16 v7, v24

    .line 645
    .line 646
    goto :goto_10

    .line 647
    :cond_23
    move/from16 p7, v1

    .line 648
    .line 649
    move v1, v4

    .line 650
    move v4, v13

    .line 651
    goto/16 :goto_d

    .line 652
    .line 653
    :goto_12
    if-ne v8, v9, :cond_24

    .line 654
    .line 655
    move v7, v1

    .line 656
    :goto_13
    const/4 v8, -0x1

    .line 657
    goto :goto_14

    .line 658
    :cond_24
    invoke-static {v0, v1, v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->findEsdsPosition(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)I

    .line 659
    .line 660
    .line 661
    move-result v7

    .line 662
    goto :goto_13

    .line 663
    :goto_14
    if-eq v7, v8, :cond_26

    .line 664
    .line 665
    invoke-static {v0, v7}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseEsdsFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Landroid/util/Pair;

    .line 666
    .line 667
    .line 668
    move-result-object v7

    .line 669
    iget-object v9, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 670
    .line 671
    check-cast v9, Ljava/lang/String;

    .line 672
    .line 673
    iget-object v7, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 674
    .line 675
    move-object/from16 v18, v7

    .line 676
    .line 677
    check-cast v18, [B

    .line 678
    .line 679
    const-string v7, "audio/mp4a-latm"

    .line 680
    .line 681
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 682
    .line 683
    .line 684
    move-result v7

    .line 685
    if-eqz v7, :cond_25

    .line 686
    .line 687
    invoke-static/range {v18 .. v18}, Lcom/google/android/exoplayer2/util/CodecSpecificDataUtil;->parseAacAudioSpecificConfig([B)Landroid/util/Pair;

    .line 688
    .line 689
    .line 690
    move-result-object v5

    .line 691
    iget-object v6, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 692
    .line 693
    check-cast v6, Ljava/lang/Integer;

    .line 694
    .line 695
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 696
    .line 697
    .line 698
    move-result v6

    .line 699
    iget-object v5, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 700
    .line 701
    check-cast v5, Ljava/lang/Integer;

    .line 702
    .line 703
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 704
    .line 705
    .line 706
    move-result v5

    .line 707
    :cond_25
    move-object/from16 v17, v9

    .line 708
    .line 709
    :cond_26
    move/from16 v7, v24

    .line 710
    .line 711
    :goto_15
    add-int/2addr v1, v2

    .line 712
    move/from16 v2, p2

    .line 713
    .line 714
    move-object/from16 v11, p5

    .line 715
    .line 716
    move v13, v4

    .line 717
    move v10, v6

    .line 718
    move v14, v8

    .line 719
    move/from16 v8, v20

    .line 720
    .line 721
    move/from16 v9, v21

    .line 722
    .line 723
    move v4, v1

    .line 724
    move/from16 v1, p7

    .line 725
    .line 726
    goto/16 :goto_b

    .line 727
    .line 728
    :cond_27
    move/from16 p7, v1

    .line 729
    .line 730
    move/from16 v24, v7

    .line 731
    .line 732
    move v6, v10

    .line 733
    iget-object v0, v15, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 734
    .line 735
    if-nez v0, :cond_29

    .line 736
    .line 737
    if-eqz v17, :cond_29

    .line 738
    .line 739
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v0

    .line 743
    if-nez v18, :cond_28

    .line 744
    .line 745
    :goto_16
    move-object/from16 v8, v16

    .line 746
    .line 747
    goto :goto_17

    .line 748
    :cond_28
    invoke-static/range {v18 .. v18}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 749
    .line 750
    .line 751
    move-result-object v16

    .line 752
    goto :goto_16

    .line 753
    :goto_17
    const/4 v10, 0x0

    .line 754
    const/4 v2, 0x0

    .line 755
    const/4 v3, -0x1

    .line 756
    const/4 v4, -0x1

    .line 757
    move-object/from16 v11, p5

    .line 758
    .line 759
    move/from16 v7, p7

    .line 760
    .line 761
    move-object v9, v12

    .line 762
    move-object/from16 v1, v17

    .line 763
    .line 764
    invoke-static/range {v0 .. v11}, Lcom/google/android/exoplayer2/Format;->createAudioSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;ILjava/lang/String;)Lcom/google/android/exoplayer2/Format;

    .line 765
    .line 766
    .line 767
    move-result-object v0

    .line 768
    iput-object v0, v15, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 769
    .line 770
    move/from16 v6, v24

    .line 771
    .line 772
    iput v6, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 773
    .line 774
    :cond_29
    return-void
.end method

.method public static parseCommonEncryptionSinfFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)Landroid/util/Pair;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/util/ParsableByteArray;",
            "II)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;",
            ">;"
        }
    .end annotation

    .line 1
    add-int/lit8 v0, p1, 0x8

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move v4, v1

    .line 7
    move v5, v2

    .line 8
    move-object v6, v3

    .line 9
    move-object v12, v6

    .line 10
    :goto_0
    sub-int v7, v0, p1

    .line 11
    .line 12
    if-ge v7, p2, :cond_3

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 18
    .line 19
    .line 20
    move-result v7

    .line 21
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 22
    .line 23
    .line 24
    move-result v8

    .line 25
    const v9, 0x66726d61

    .line 26
    .line 27
    .line 28
    if-ne v8, v9, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v12

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const v9, 0x7363686d

    .line 40
    .line 41
    .line 42
    if-ne v8, v9, :cond_1

    .line 43
    .line 44
    const/4 v6, 0x4

    .line 45
    invoke-virtual {p0, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const v9, 0x73636869

    .line 54
    .line 55
    .line 56
    if-ne v8, v9, :cond_2

    .line 57
    .line 58
    move v4, v0

    .line 59
    move v5, v7

    .line 60
    :cond_2
    :goto_1
    add-int/2addr v0, v7

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    const-string p1, "cenc"

    .line 63
    .line 64
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_6

    .line 69
    .line 70
    const-string p1, "cbc1"

    .line 71
    .line 72
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_6

    .line 77
    .line 78
    const-string p1, "cens"

    .line 79
    .line 80
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-nez p1, :cond_6

    .line 85
    .line 86
    const-string p1, "cbcs"

    .line 87
    .line 88
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_4

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    const-string p0, "itun"

    .line 96
    .line 97
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    if-eqz p0, :cond_5

    .line 102
    .line 103
    new-instance v4, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 104
    .line 105
    new-array v8, v2, [B

    .line 106
    .line 107
    const/4 v10, 0x0

    .line 108
    new-array v11, v2, [B

    .line 109
    .line 110
    const/4 v5, 0x1

    .line 111
    const/4 v7, 0x0

    .line 112
    const/4 v9, 0x0

    .line 113
    invoke-direct/range {v4 .. v11}, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;-><init>(ZLjava/lang/String;I[BII[B)V

    .line 114
    .line 115
    .line 116
    invoke-static {v12, v4}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :cond_5
    return-object v3

    .line 122
    :cond_6
    :goto_2
    const/4 p1, 0x1

    .line 123
    if-eqz v12, :cond_7

    .line 124
    .line 125
    move p2, p1

    .line 126
    goto :goto_3

    .line 127
    :cond_7
    move p2, v2

    .line 128
    :goto_3
    const-string v0, "frma atom is mandatory"

    .line 129
    .line 130
    invoke-static {p2, v0}, Lcom/google/android/exoplayer2/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    if-eq v4, v1, :cond_8

    .line 134
    .line 135
    move p2, p1

    .line 136
    goto :goto_4

    .line 137
    :cond_8
    move p2, v2

    .line 138
    :goto_4
    const-string v0, "schi atom is mandatory"

    .line 139
    .line 140
    invoke-static {p2, v0}, Lcom/google/android/exoplayer2/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    invoke-static {p0, v4, v5, v6}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseSchiFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;IILjava/lang/String;)Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    if-eqz p0, :cond_9

    .line 148
    .line 149
    move v2, p1

    .line 150
    :cond_9
    const-string p1, "tenc atom is mandatory"

    .line 151
    .line 152
    invoke-static {v2, p1}, Lcom/google/android/exoplayer2/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-static {v12, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    return-object p0
.end method

.method private static parseEdts(Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;)Landroid/util/Pair;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;",
            ")",
            "Landroid/util/Pair<",
            "[J[J>;"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_5

    .line 2
    .line 3
    const v0, 0x656c7374

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    goto :goto_3

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 14
    .line 15
    const/16 v0, 0x8

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {v0}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->parseFullAtomVersion(I)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    new-array v2, v1, [J

    .line 33
    .line 34
    new-array v3, v1, [J

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    :goto_0
    if-ge v4, v1, :cond_4

    .line 38
    .line 39
    const/4 v5, 0x1

    .line 40
    if-ne v0, v5, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedLongToLong()J

    .line 43
    .line 44
    .line 45
    move-result-wide v6

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedInt()J

    .line 48
    .line 49
    .line 50
    move-result-wide v6

    .line 51
    :goto_1
    aput-wide v6, v2, v4

    .line 52
    .line 53
    if-ne v0, v5, :cond_2

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readLong()J

    .line 56
    .line 57
    .line 58
    move-result-wide v6

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    int-to-long v6, v6

    .line 65
    :goto_2
    aput-wide v6, v3, v4

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readShort()S

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-ne v6, v5, :cond_3

    .line 72
    .line 73
    const/4 v5, 0x2

    .line 74
    invoke-virtual {p0, v5}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 75
    .line 76
    .line 77
    add-int/lit8 v4, v4, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 81
    .line 82
    const-string v0, "Unsupported media rate."

    .line 83
    .line 84
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p0

    .line 88
    :cond_4
    invoke-static {v2, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :cond_5
    :goto_3
    const/4 p0, 0x0

    .line 94
    invoke-static {p0, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method

.method private static parseElng(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readNullTerminatedString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static parseEsdsFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Landroid/util/Pair;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/util/ParsableByteArray;",
            "I)",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "[B>;"
        }
    .end annotation

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    add-int/2addr p1, v0

    .line 4
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseExpandableClassSize(Lcom/google/android/exoplayer2/util/ParsableByteArray;)I

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-virtual {p0, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    and-int/lit16 v3, v2, 0x80

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    and-int/lit8 v3, v2, 0x40

    .line 30
    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedShort()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-virtual {p0, v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 38
    .line 39
    .line 40
    :cond_1
    and-int/lit8 v2, v2, 0x20

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 48
    .line 49
    .line 50
    invoke-static {p0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseExpandableClassSize(Lcom/google/android/exoplayer2/util/ParsableByteArray;)I

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-static {v1}, Lcom/google/android/exoplayer2/util/MimeTypes;->getMimeTypeFromMp4ObjectType(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-string v2, "audio/mpeg"

    .line 62
    .line 63
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_4

    .line 68
    .line 69
    const-string v2, "audio/vnd.dts"

    .line 70
    .line 71
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-nez v2, :cond_4

    .line 76
    .line 77
    const-string v2, "audio/vnd.dts.hd"

    .line 78
    .line 79
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 90
    .line 91
    .line 92
    invoke-static {p0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseExpandableClassSize(Lcom/google/android/exoplayer2/util/ParsableByteArray;)I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    new-array v0, p1, [B

    .line 97
    .line 98
    const/4 v2, 0x0

    .line 99
    invoke-virtual {p0, v0, v2, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readBytes([BII)V

    .line 100
    .line 101
    .line 102
    invoke-static {v1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 108
    invoke-static {v1, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0
.end method

.method private static parseExpandableClassSize(Lcom/google/android/exoplayer2/util/ParsableByteArray;)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v1, v0, 0x7f

    .line 6
    .line 7
    :goto_0
    const/16 v2, 0x80

    .line 8
    .line 9
    and-int/2addr v0, v2

    .line 10
    if-ne v0, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    shl-int/lit8 v1, v1, 0x7

    .line 17
    .line 18
    and-int/lit8 v2, v0, 0x7f

    .line 19
    .line 20
    or-int/2addr v1, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return v1
.end method

.method private static parseHdlr(Lcom/google/android/exoplayer2/util/ParsableByteArray;)I
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static parseIlst(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/Metadata;
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ge v1, p1, :cond_1

    .line 16
    .line 17
    invoke-static {p0}, Lcom/google/android/exoplayer2/extractor/mp4/MetadataUtil;->parseIlstElement(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/metadata/Metadata$Entry;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    return-object p0

    .line 35
    :cond_2
    new-instance p0, Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 36
    .line 37
    invoke-direct {p0, v0}, Lcom/google/android/exoplayer2/metadata/Metadata;-><init>(Ljava/util/List;)V

    .line 38
    .line 39
    .line 40
    return-object p0
.end method

.method private static parseLoudnessInfo(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;
    .locals 14

    .line 1
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->getAtomTypeString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->parseFullAtomVersion(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    const/4 v3, 0x2

    .line 18
    if-lt v1, v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    and-int/lit8 v4, v4, 0x3f

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    move v4, v2

    .line 31
    :goto_1
    const/4 v5, 0x0

    .line 32
    move v6, v2

    .line 33
    :goto_2
    if-gt v6, v4, :cond_7

    .line 34
    .line 35
    if-lt v1, v2, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 38
    .line 39
    .line 40
    :cond_2
    invoke-virtual {p0, v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedInt24()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    const v8, 0xfff000

    .line 48
    .line 49
    .line 50
    and-int/2addr v8, v7

    .line 51
    const/16 v9, 0xc

    .line 52
    .line 53
    shr-int/2addr v8, v9

    .line 54
    and-int/lit16 v7, v7, 0xfff

    .line 55
    .line 56
    const/4 v10, 0x5

    .line 57
    const/high16 v11, 0x41a00000    # 20.0f

    .line 58
    .line 59
    const/high16 v12, 0x7fc00000    # Float.NaN

    .line 60
    .line 61
    if-nez v8, :cond_3

    .line 62
    .line 63
    move v8, v12

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    invoke-static {v8, v9, v10}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->fixedPointFromBits(III)F

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    sub-float v8, v11, v8

    .line 70
    .line 71
    :goto_3
    if-nez v7, :cond_4

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_4
    invoke-static {v7, v9, v10}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->fixedPointFromBits(III)F

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    sub-float v12, v11, v7

    .line 79
    .line 80
    :goto_4
    invoke-virtual {p0, v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    move v9, v2

    .line 88
    :goto_5
    if-gt v9, v7, :cond_6

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 95
    .line 96
    .line 97
    move-result v11

    .line 98
    invoke-static {v10, v11}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseLoudnessMethodValue(II)F

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 103
    .line 104
    .line 105
    move-result v13

    .line 106
    and-int/lit8 v13, v13, 0xf

    .line 107
    .line 108
    if-ne v10, v2, :cond_5

    .line 109
    .line 110
    const/4 v10, 0x3

    .line 111
    if-ne v13, v10, :cond_5

    .line 112
    .line 113
    new-instance v5, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

    .line 114
    .line 115
    invoke-direct {v5, v0, v11, v8, v12}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;-><init>(IFFF)V

    .line 116
    .line 117
    .line 118
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_7
    return-object v5
.end method

.method private static parseLoudnessMethodValue(II)F
    .locals 3

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-lt p0, v1, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x5

    .line 7
    if-gt p0, v2, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x2

    .line 10
    invoke-static {p1, v0, p0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->fixedPointFromBits(III)F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    const/high16 p1, -0x3d990000    # -57.75f

    .line 15
    .line 16
    add-float/2addr p0, p1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 v2, 0x6

    .line 19
    if-ne p0, v2, :cond_1

    .line 20
    .line 21
    invoke-static {p1}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseLoudnessRange(I)F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_1
    const/4 v2, 0x7

    .line 27
    if-ne p0, v2, :cond_2

    .line 28
    .line 29
    add-int/lit8 p1, p1, 0x50

    .line 30
    .line 31
    and-int/lit8 p0, p1, 0x1f

    .line 32
    .line 33
    int-to-float p0, p0

    .line 34
    return p0

    .line 35
    :cond_2
    if-ne p0, v0, :cond_3

    .line 36
    .line 37
    and-int/lit8 p0, p1, 0x3

    .line 38
    .line 39
    int-to-float p0, p0

    .line 40
    return p0

    .line 41
    :cond_3
    const/16 v2, 0x9

    .line 42
    .line 43
    if-ne p0, v2, :cond_4

    .line 44
    .line 45
    const/high16 p0, -0x3d180000    # -116.0f

    .line 46
    .line 47
    invoke-static {p1, v0, v1}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->fixedPointFromBits(III)F

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    add-float/2addr p1, p0

    .line 52
    return p1

    .line 53
    :cond_4
    const-string p1, "parseLoudnessMethodValue() Unexpected methodDefinition: "

    .line 54
    .line 55
    const-string v0, "AtomParsers"

    .line 56
    .line 57
    invoke-static {p0, p1, v0}, LJ3/j;->g(ILjava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const/4 p0, 0x0

    .line 61
    return p0
.end method

.method private static parseLoudnessRange(I)F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method private static parseLudt(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;
    .locals 7

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->limit()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-ge v2, v3, :cond_4

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-ge v3, v0, :cond_0

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_0
    add-int/2addr v2, v3

    .line 29
    invoke-static {p0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseLoudnessInfo(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eqz v3, :cond_3

    .line 34
    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    new-instance v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;

    .line 38
    .line 39
    invoke-direct {v1}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;-><init>()V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-static {v3}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;->access$300(Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;)I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const v5, 0x746c6f75

    .line 47
    .line 48
    .line 49
    const/4 v6, 0x0

    .line 50
    if-ne v4, v5, :cond_2

    .line 51
    .line 52
    iget-object v4, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;->trackLoudnessInfo:[Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

    .line 53
    .line 54
    aput-object v3, v4, v6

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    invoke-static {v3}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;->access$300(Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;)I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    const v5, 0x616c6f75

    .line 62
    .line 63
    .line 64
    if-ne v4, v5, :cond_3

    .line 65
    .line 66
    iget-object v4, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;->albumLoudnessInfo:[Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

    .line 67
    .line 68
    aput-object v3, v4, v6

    .line 69
    .line 70
    :cond_3
    :goto_1
    invoke-virtual {p0, v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    :goto_2
    return-object v1
.end method

.method private static parseMdhd(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Landroid/util/Pair;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/util/ParsableByteArray;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-static {v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->parseFullAtomVersion(I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    move v2, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 v2, 0x10

    .line 19
    .line 20
    :goto_0
    invoke-virtual {p0, v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedInt()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    :cond_1
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedShort()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v1, ""

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    shr-int/lit8 v1, p0, 0xa

    .line 45
    .line 46
    and-int/lit8 v1, v1, 0x1f

    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x60

    .line 49
    .line 50
    int-to-char v1, v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    shr-int/lit8 v1, p0, 0x5

    .line 55
    .line 56
    and-int/lit8 v1, v1, 0x1f

    .line 57
    .line 58
    add-int/lit8 v1, v1, 0x60

    .line 59
    .line 60
    int-to-char v1, v1

    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    and-int/lit8 p0, p0, 0x1f

    .line 65
    .line 66
    add-int/lit8 p0, p0, 0x60

    .line 67
    .line 68
    int-to-char p0, p0

    .line 69
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0
.end method

.method public static parseMdtaFromMeta(Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;)Lcom/google/android/exoplayer2/metadata/Metadata;
    .locals 10

    .line 1
    const v0, 0x68646c72    # 4.3148E24f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x6b657973

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x696c7374

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v0, :cond_6

    .line 24
    .line 25
    if-eqz v1, :cond_6

    .line 26
    .line 27
    if-eqz p0, :cond_6

    .line 28
    .line 29
    iget-object v0, v0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseHdlr(Lcom/google/android/exoplayer2/util/ParsableByteArray;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const v3, 0x6d647461

    .line 36
    .line 37
    .line 38
    if-eq v0, v3, :cond_0

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_0
    iget-object v0, v1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 42
    .line 43
    const/16 v1, 0xc

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    new-array v3, v1, [Ljava/lang/String;

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    :goto_0
    const/16 v5, 0x8

    .line 56
    .line 57
    if-ge v4, v1, :cond_1

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    const/4 v7, 0x4

    .line 64
    invoke-virtual {v0, v7}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 65
    .line 66
    .line 67
    sub-int/2addr v6, v5

    .line 68
    invoke-virtual {v0, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    aput-object v5, v3, v4

    .line 73
    .line 74
    add-int/lit8 v4, v4, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 78
    .line 79
    invoke-virtual {p0, v5}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 80
    .line 81
    .line 82
    new-instance v0, Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 85
    .line 86
    .line 87
    :goto_1
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->bytesLeft()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-le v4, v5, :cond_4

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    add-int/lit8 v7, v7, -0x1

    .line 106
    .line 107
    if-ltz v7, :cond_2

    .line 108
    .line 109
    if-ge v7, v1, :cond_2

    .line 110
    .line 111
    aget-object v7, v3, v7

    .line 112
    .line 113
    add-int v8, v4, v6

    .line 114
    .line 115
    invoke-static {p0, v8, v7}, Lcom/google/android/exoplayer2/extractor/mp4/MetadataUtil;->parseMdtaMetadataEntryFromIlst(Lcom/google/android/exoplayer2/util/ParsableByteArray;ILjava/lang/String;)Lcom/google/android/exoplayer2/extractor/mp4/MdtaMetadataEntry;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    if-eqz v7, :cond_3

    .line 120
    .line 121
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_2
    const-string v8, "Skipped metadata with unknown key index: "

    .line 126
    .line 127
    const-string v9, "AtomParsers"

    .line 128
    .line 129
    invoke-static {v7, v8, v9}, LJ3/j;->g(ILjava/lang/String;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :cond_3
    :goto_2
    add-int/2addr v4, v6

    .line 133
    invoke-virtual {p0, v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    if-eqz p0, :cond_5

    .line 142
    .line 143
    return-object v2

    .line 144
    :cond_5
    new-instance p0, Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 145
    .line 146
    invoke-direct {p0, v0}, Lcom/google/android/exoplayer2/metadata/Metadata;-><init>(Ljava/util/List;)V

    .line 147
    .line 148
    .line 149
    return-object p0

    .line 150
    :cond_6
    :goto_3
    return-object v2
.end method

.method private static parseMvhd(Lcom/google/android/exoplayer2/util/ParsableByteArray;)J
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-static {v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->parseFullAtomVersion(I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 v0, 0x10

    .line 18
    .line 19
    :goto_0
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedInt()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    return-wide v0
.end method

.method private static parsePaspFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)F
    .locals 0

    .line 1
    add-int/lit8 p1, p1, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    int-to-float p1, p1

    .line 15
    int-to-float p0, p0

    .line 16
    div-float/2addr p1, p0

    .line 17
    return p1
.end method

.method private static parseProjFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)[B
    .locals 4

    .line 1
    add-int/lit8 v0, p1, 0x8

    .line 2
    .line 3
    :goto_0
    sub-int v1, v0, p1

    .line 4
    .line 5
    if-ge v1, p2, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const v3, 0x70726f6a

    .line 19
    .line 20
    .line 21
    if-ne v2, v3, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 24
    .line 25
    add-int/2addr v1, v0

    .line 26
    invoke-static {p0, v0, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    add-int/2addr v0, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method private static parseRoleFlagsFromTagc(Ljava/lang/String;)I
    .locals 2

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const-string v0, ","

    .line 10
    .line 11
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/util/Util;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "public.accessibility.describes-video"

    .line 16
    .line 17
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const/16 v1, 0x200

    .line 24
    .line 25
    :cond_1
    const-string v0, "public.accessibility.transcribes-spoken-dialog"

    .line 26
    .line 27
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    or-int/lit16 v1, v1, 0x1000

    .line 34
    .line 35
    :cond_2
    const-string v0, "public.accessibility.describes-music-and-sound"

    .line 36
    .line 37
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    or-int/lit16 v1, v1, 0x400

    .line 44
    .line 45
    :cond_3
    const-string v0, "public.easy-to-read"

    .line 46
    .line 47
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_4

    .line 52
    .line 53
    or-int/lit16 p0, v1, 0x2000

    .line 54
    .line 55
    return p0

    .line 56
    :cond_4
    return v1
.end method

.method private static parseSampleEntryEncryptionData(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)Landroid/util/Pair;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/util/ParsableByteArray;",
            "II)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :goto_0
    sub-int v1, v0, p1

    .line 6
    .line 7
    if-ge v1, p2, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-lez v1, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    :goto_1
    const-string v3, "childAtomSize should be positive"

    .line 22
    .line 23
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const v3, 0x73696e66

    .line 31
    .line 32
    .line 33
    if-ne v2, v3, :cond_1

    .line 34
    .line 35
    invoke-static {p0, v0, v1}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseCommonEncryptionSinfFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)Landroid/util/Pair;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    return-object v2

    .line 42
    :cond_1
    add-int/2addr v0, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 p0, 0x0

    .line 45
    return-object p0
.end method

.method private static parseSchiFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;IILjava/lang/String;)Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;
    .locals 11

    .line 1
    add-int/lit8 v0, p1, 0x8

    .line 2
    .line 3
    :goto_0
    sub-int v1, v0, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v1, p2, :cond_4

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const v4, 0x74656e63

    .line 20
    .line 21
    .line 22
    if-ne v3, v4, :cond_3

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-static {p1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->parseFullAtomVersion(I)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/4 p2, 0x1

    .line 33
    invoke-virtual {p0, p2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0, p2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 40
    .line 41
    .line 42
    move v8, v0

    .line 43
    move v9, v8

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    and-int/lit16 v1, p1, 0xf0

    .line 50
    .line 51
    shr-int/lit8 v1, v1, 0x4

    .line 52
    .line 53
    and-int/lit8 p1, p1, 0xf

    .line 54
    .line 55
    move v9, p1

    .line 56
    move v8, v1

    .line 57
    :goto_1
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-ne p1, p2, :cond_1

    .line 62
    .line 63
    move v4, p2

    .line 64
    goto :goto_2

    .line 65
    :cond_1
    move v4, v0

    .line 66
    :goto_2
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    const/16 p1, 0x10

    .line 71
    .line 72
    new-array v7, p1, [B

    .line 73
    .line 74
    invoke-virtual {p0, v7, v0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readBytes([BII)V

    .line 75
    .line 76
    .line 77
    if-eqz v4, :cond_2

    .line 78
    .line 79
    if-nez v6, :cond_2

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    new-array v2, p1, [B

    .line 86
    .line 87
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readBytes([BII)V

    .line 88
    .line 89
    .line 90
    :cond_2
    move-object v10, v2

    .line 91
    new-instance v3, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 92
    .line 93
    move-object v5, p3

    .line 94
    invoke-direct/range {v3 .. v10}, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;-><init>(ZLjava/lang/String;I[BII[B)V

    .line 95
    .line 96
    .line 97
    return-object v3

    .line 98
    :cond_3
    move-object v5, p3

    .line 99
    add-int/2addr v0, v1

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    return-object v2
.end method

.method public static parseStbl(Lcom/google/android/exoplayer2/extractor/mp4/Track;Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;Lcom/google/android/exoplayer2/extractor/GaplessInfoHolder;)Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;
    .locals 36
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const v2, 0x7374737a

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v2}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    new-instance v3, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StszSampleSizeBox;

    .line 13
    .line 14
    invoke-direct {v3, v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StszSampleSizeBox;-><init>(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const v2, 0x73747a32

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_2e

    .line 26
    .line 27
    new-instance v3, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$Stz2SampleSizeBox;

    .line 28
    .line 29
    invoke-direct {v3, v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$Stz2SampleSizeBox;-><init>(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-interface {v3}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$SampleSizeBox;->getSampleCount()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/4 v4, 0x0

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    new-instance v0, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;

    .line 40
    .line 41
    new-array v2, v4, [J

    .line 42
    .line 43
    new-array v3, v4, [I

    .line 44
    .line 45
    new-array v5, v4, [J

    .line 46
    .line 47
    new-array v6, v4, [I

    .line 48
    .line 49
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    move-object/from16 v1, p0

    .line 56
    .line 57
    invoke-direct/range {v0 .. v8}, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;-><init>(Lcom/google/android/exoplayer2/extractor/mp4/Track;[J[II[J[IJ)V

    .line 58
    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_1
    move-object/from16 v1, p0

    .line 62
    .line 63
    const v6, 0x7374636f

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v6}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    const/4 v7, 0x1

    .line 71
    if-nez v6, :cond_2

    .line 72
    .line 73
    const v6, 0x636f3634

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v6}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    move v8, v7

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    move v8, v4

    .line 83
    :goto_1
    iget-object v6, v6, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 84
    .line 85
    const v9, 0x73747363

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v9}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    iget-object v9, v9, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 93
    .line 94
    const v10, 0x73747473

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v10}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    iget-object v10, v10, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 102
    .line 103
    const v11, 0x73747373

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v11}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    const/4 v12, 0x0

    .line 111
    if-eqz v11, :cond_3

    .line 112
    .line 113
    iget-object v11, v11, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_3
    move-object v11, v12

    .line 117
    :goto_2
    const v13, 0x63747473

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v13}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    if-eqz v0, :cond_4

    .line 125
    .line 126
    iget-object v0, v0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_4
    move-object v0, v12

    .line 130
    :goto_3
    new-instance v13, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;

    .line 131
    .line 132
    invoke-direct {v13, v9, v6, v8}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;-><init>(Lcom/google/android/exoplayer2/util/ParsableByteArray;Lcom/google/android/exoplayer2/util/ParsableByteArray;Z)V

    .line 133
    .line 134
    .line 135
    const/16 v6, 0xc

    .line 136
    .line 137
    invoke-virtual {v10, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    sub-int/2addr v8, v7

    .line 145
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 146
    .line 147
    .line 148
    move-result v9

    .line 149
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 150
    .line 151
    .line 152
    move-result v14

    .line 153
    if-eqz v0, :cond_5

    .line 154
    .line 155
    invoke-virtual {v0, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 159
    .line 160
    .line 161
    move-result v15

    .line 162
    goto :goto_4

    .line 163
    :cond_5
    move v15, v4

    .line 164
    :goto_4
    const/16 v16, -0x1

    .line 165
    .line 166
    if-eqz v11, :cond_6

    .line 167
    .line 168
    invoke-virtual {v11, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v11}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-lez v6, :cond_7

    .line 176
    .line 177
    invoke-virtual {v11}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    add-int/lit8 v16, v12, -0x1

    .line 182
    .line 183
    :goto_5
    move-object v12, v11

    .line 184
    goto :goto_6

    .line 185
    :cond_6
    move v6, v4

    .line 186
    goto :goto_5

    .line 187
    :cond_7
    :goto_6
    invoke-interface {v3}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$SampleSizeBox;->isFixedSampleSize()Z

    .line 188
    .line 189
    .line 190
    move-result v11

    .line 191
    if-eqz v11, :cond_8

    .line 192
    .line 193
    iget-object v11, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->format:Lcom/google/android/exoplayer2/Format;

    .line 194
    .line 195
    iget-object v11, v11, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 196
    .line 197
    move/from16 v17, v4

    .line 198
    .line 199
    const-string v4, "audio/raw"

    .line 200
    .line 201
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    if-eqz v4, :cond_9

    .line 206
    .line 207
    if-nez v8, :cond_9

    .line 208
    .line 209
    if-nez v15, :cond_9

    .line 210
    .line 211
    if-nez v6, :cond_9

    .line 212
    .line 213
    move v4, v7

    .line 214
    goto :goto_7

    .line 215
    :cond_8
    move/from16 v17, v4

    .line 216
    .line 217
    :cond_9
    move/from16 v4, v17

    .line 218
    .line 219
    :goto_7
    const-wide/16 v18, 0x0

    .line 220
    .line 221
    if-nez v4, :cond_18

    .line 222
    .line 223
    new-array v4, v2, [J

    .line 224
    .line 225
    new-array v11, v2, [I

    .line 226
    .line 227
    move/from16 v20, v7

    .line 228
    .line 229
    new-array v7, v2, [J

    .line 230
    .line 231
    move-object/from16 p1, v0

    .line 232
    .line 233
    new-array v0, v2, [I

    .line 234
    .line 235
    move/from16 v21, v16

    .line 236
    .line 237
    move-object/from16 v16, v3

    .line 238
    .line 239
    move/from16 v3, v21

    .line 240
    .line 241
    move-object/from16 v21, v10

    .line 242
    .line 243
    move-object/from16 v22, v12

    .line 244
    .line 245
    move/from16 v28, v15

    .line 246
    .line 247
    move/from16 v10, v17

    .line 248
    .line 249
    move v12, v10

    .line 250
    move v15, v12

    .line 251
    move/from16 v25, v15

    .line 252
    .line 253
    move/from16 v29, v25

    .line 254
    .line 255
    move-wide/from16 v23, v18

    .line 256
    .line 257
    move-wide/from16 v26, v23

    .line 258
    .line 259
    :goto_8
    const-string v5, "AtomParsers"

    .line 260
    .line 261
    if-ge v10, v2, :cond_12

    .line 262
    .line 263
    move-wide/from16 v30, v26

    .line 264
    .line 265
    move/from16 v26, v25

    .line 266
    .line 267
    move/from16 v25, v20

    .line 268
    .line 269
    :goto_9
    if-nez v26, :cond_a

    .line 270
    .line 271
    invoke-virtual {v13}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;->moveNext()Z

    .line 272
    .line 273
    .line 274
    move-result v25

    .line 275
    if-eqz v25, :cond_a

    .line 276
    .line 277
    move/from16 v27, v8

    .line 278
    .line 279
    move/from16 v32, v9

    .line 280
    .line 281
    iget-wide v8, v13, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;->offset:J

    .line 282
    .line 283
    move/from16 v33, v2

    .line 284
    .line 285
    iget v2, v13, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;->numSamples:I

    .line 286
    .line 287
    move/from16 v26, v2

    .line 288
    .line 289
    move-wide/from16 v30, v8

    .line 290
    .line 291
    move/from16 v8, v27

    .line 292
    .line 293
    move/from16 v9, v32

    .line 294
    .line 295
    move/from16 v2, v33

    .line 296
    .line 297
    goto :goto_9

    .line 298
    :cond_a
    move/from16 v33, v2

    .line 299
    .line 300
    move/from16 v27, v8

    .line 301
    .line 302
    move/from16 v32, v9

    .line 303
    .line 304
    if-nez v25, :cond_b

    .line 305
    .line 306
    const-string v2, "Unexpected end of chunk data"

    .line 307
    .line 308
    invoke-static {v5, v2}, Lcom/google/android/exoplayer2/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    invoke-static {v4, v10}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    invoke-static {v11, v10}, Ljava/util/Arrays;->copyOf([II)[I

    .line 316
    .line 317
    .line 318
    move-result-object v11

    .line 319
    invoke-static {v7, v10}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 320
    .line 321
    .line 322
    move-result-object v7

    .line 323
    invoke-static {v0, v10}, Ljava/util/Arrays;->copyOf([II)[I

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    move v2, v10

    .line 328
    move/from16 v3, v26

    .line 329
    .line 330
    goto/16 :goto_d

    .line 331
    .line 332
    :cond_b
    if-eqz p1, :cond_d

    .line 333
    .line 334
    move/from16 v5, v29

    .line 335
    .line 336
    :goto_a
    if-nez v5, :cond_c

    .line 337
    .line 338
    if-lez v28, :cond_c

    .line 339
    .line 340
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 345
    .line 346
    .line 347
    move-result v12

    .line 348
    add-int/lit8 v28, v28, -0x1

    .line 349
    .line 350
    goto :goto_a

    .line 351
    :cond_c
    add-int/lit8 v5, v5, -0x1

    .line 352
    .line 353
    move/from16 v29, v5

    .line 354
    .line 355
    :cond_d
    aput-wide v30, v4, v10

    .line 356
    .line 357
    invoke-interface/range {v16 .. v16}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$SampleSizeBox;->readNextSampleSize()I

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    aput v2, v11, v10

    .line 362
    .line 363
    if-le v2, v15, :cond_e

    .line 364
    .line 365
    move v15, v2

    .line 366
    :cond_e
    int-to-long v8, v12

    .line 367
    add-long v8, v23, v8

    .line 368
    .line 369
    aput-wide v8, v7, v10

    .line 370
    .line 371
    if-nez v22, :cond_f

    .line 372
    .line 373
    move/from16 v2, v20

    .line 374
    .line 375
    goto :goto_b

    .line 376
    :cond_f
    move/from16 v2, v17

    .line 377
    .line 378
    :goto_b
    aput v2, v0, v10

    .line 379
    .line 380
    if-ne v10, v3, :cond_10

    .line 381
    .line 382
    aput v20, v0, v10

    .line 383
    .line 384
    add-int/lit8 v6, v6, -0x1

    .line 385
    .line 386
    if-lez v6, :cond_10

    .line 387
    .line 388
    invoke-virtual/range {v22 .. v22}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 389
    .line 390
    .line 391
    move-result v2

    .line 392
    add-int/lit8 v2, v2, -0x1

    .line 393
    .line 394
    move v3, v2

    .line 395
    :cond_10
    int-to-long v8, v14

    .line 396
    add-long v23, v23, v8

    .line 397
    .line 398
    add-int/lit8 v9, v32, -0x1

    .line 399
    .line 400
    if-nez v9, :cond_11

    .line 401
    .line 402
    if-lez v27, :cond_11

    .line 403
    .line 404
    invoke-virtual/range {v21 .. v21}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 405
    .line 406
    .line 407
    move-result v2

    .line 408
    invoke-virtual/range {v21 .. v21}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 409
    .line 410
    .line 411
    move-result v5

    .line 412
    add-int/lit8 v8, v27, -0x1

    .line 413
    .line 414
    move v9, v2

    .line 415
    move v14, v5

    .line 416
    goto :goto_c

    .line 417
    :cond_11
    move/from16 v8, v27

    .line 418
    .line 419
    :goto_c
    aget v2, v11, v10

    .line 420
    .line 421
    move v5, v3

    .line 422
    int-to-long v2, v2

    .line 423
    add-long v2, v30, v2

    .line 424
    .line 425
    add-int/lit8 v25, v26, -0x1

    .line 426
    .line 427
    add-int/lit8 v10, v10, 0x1

    .line 428
    .line 429
    move-wide/from16 v26, v2

    .line 430
    .line 431
    move v3, v5

    .line 432
    move/from16 v2, v33

    .line 433
    .line 434
    goto/16 :goto_8

    .line 435
    .line 436
    :cond_12
    move/from16 v33, v2

    .line 437
    .line 438
    move/from16 v27, v8

    .line 439
    .line 440
    move/from16 v32, v9

    .line 441
    .line 442
    move/from16 v3, v25

    .line 443
    .line 444
    :goto_d
    int-to-long v8, v12

    .line 445
    add-long v23, v23, v8

    .line 446
    .line 447
    :goto_e
    if-lez v28, :cond_14

    .line 448
    .line 449
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedIntToInt()I

    .line 450
    .line 451
    .line 452
    move-result v8

    .line 453
    if-eqz v8, :cond_13

    .line 454
    .line 455
    move/from16 v8, v17

    .line 456
    .line 457
    goto :goto_f

    .line 458
    :cond_13
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 459
    .line 460
    .line 461
    add-int/lit8 v28, v28, -0x1

    .line 462
    .line 463
    goto :goto_e

    .line 464
    :cond_14
    move/from16 v8, v20

    .line 465
    .line 466
    :goto_f
    if-nez v6, :cond_15

    .line 467
    .line 468
    if-nez v32, :cond_15

    .line 469
    .line 470
    if-nez v3, :cond_15

    .line 471
    .line 472
    if-nez v27, :cond_15

    .line 473
    .line 474
    if-nez v29, :cond_15

    .line 475
    .line 476
    if-nez v8, :cond_17

    .line 477
    .line 478
    :cond_15
    new-instance v9, Ljava/lang/StringBuilder;

    .line 479
    .line 480
    const-string v10, "Inconsistent stbl box for track "

    .line 481
    .line 482
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    iget v10, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->id:I

    .line 486
    .line 487
    const-string v12, ": remainingSynchronizationSamples "

    .line 488
    .line 489
    const-string v13, ", remainingSamplesAtTimestampDelta "

    .line 490
    .line 491
    invoke-static {v9, v10, v12, v6, v13}, LI3/d;->f(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 492
    .line 493
    .line 494
    const-string v6, ", remainingSamplesInChunk "

    .line 495
    .line 496
    const-string v10, ", remainingTimestampDeltaChanges "

    .line 497
    .line 498
    move/from16 v12, v32

    .line 499
    .line 500
    invoke-static {v9, v12, v6, v3, v10}, LI3/d;->f(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 501
    .line 502
    .line 503
    move/from16 v3, v27

    .line 504
    .line 505
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    .line 508
    const-string v3, ", remainingSamplesAtTimestampOffset "

    .line 509
    .line 510
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 511
    .line 512
    .line 513
    move/from16 v3, v29

    .line 514
    .line 515
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 516
    .line 517
    .line 518
    if-nez v8, :cond_16

    .line 519
    .line 520
    const-string v3, ", ctts invalid"

    .line 521
    .line 522
    goto :goto_10

    .line 523
    :cond_16
    const-string v3, ""

    .line 524
    .line 525
    :goto_10
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v3

    .line 532
    invoke-static {v5, v3}, Lcom/google/android/exoplayer2/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    :cond_17
    move-object v6, v0

    .line 536
    move-object v5, v7

    .line 537
    move-wide/from16 v7, v23

    .line 538
    .line 539
    :goto_11
    move-object v3, v11

    .line 540
    goto :goto_13

    .line 541
    :cond_18
    move/from16 v33, v2

    .line 542
    .line 543
    move/from16 v20, v7

    .line 544
    .line 545
    iget v0, v13, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;->length:I

    .line 546
    .line 547
    new-array v2, v0, [J

    .line 548
    .line 549
    new-array v0, v0, [I

    .line 550
    .line 551
    :goto_12
    invoke-virtual {v13}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;->moveNext()Z

    .line 552
    .line 553
    .line 554
    move-result v3

    .line 555
    if-eqz v3, :cond_19

    .line 556
    .line 557
    iget v3, v13, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;->index:I

    .line 558
    .line 559
    iget-wide v4, v13, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;->offset:J

    .line 560
    .line 561
    aput-wide v4, v2, v3

    .line 562
    .line 563
    iget v4, v13, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$ChunkIterator;->numSamples:I

    .line 564
    .line 565
    aput v4, v0, v3

    .line 566
    .line 567
    goto :goto_12

    .line 568
    :cond_19
    iget-object v3, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->format:Lcom/google/android/exoplayer2/Format;

    .line 569
    .line 570
    iget v4, v3, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 571
    .line 572
    iget v3, v3, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 573
    .line 574
    invoke-static {v4, v3}, Lcom/google/android/exoplayer2/util/Util;->getPcmFrameSize(II)I

    .line 575
    .line 576
    .line 577
    move-result v3

    .line 578
    int-to-long v4, v14

    .line 579
    invoke-static {v3, v2, v0, v4, v5}, Lcom/google/android/exoplayer2/extractor/mp4/FixedSampleSizeRechunker;->rechunk(I[J[IJ)Lcom/google/android/exoplayer2/extractor/mp4/FixedSampleSizeRechunker$Results;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    iget-object v4, v0, Lcom/google/android/exoplayer2/extractor/mp4/FixedSampleSizeRechunker$Results;->offsets:[J

    .line 584
    .line 585
    iget-object v11, v0, Lcom/google/android/exoplayer2/extractor/mp4/FixedSampleSizeRechunker$Results;->sizes:[I

    .line 586
    .line 587
    iget v15, v0, Lcom/google/android/exoplayer2/extractor/mp4/FixedSampleSizeRechunker$Results;->maximumSize:I

    .line 588
    .line 589
    iget-object v7, v0, Lcom/google/android/exoplayer2/extractor/mp4/FixedSampleSizeRechunker$Results;->timestamps:[J

    .line 590
    .line 591
    iget-object v2, v0, Lcom/google/android/exoplayer2/extractor/mp4/FixedSampleSizeRechunker$Results;->flags:[I

    .line 592
    .line 593
    iget-wide v5, v0, Lcom/google/android/exoplayer2/extractor/mp4/FixedSampleSizeRechunker$Results;->duration:J

    .line 594
    .line 595
    move-wide/from16 v34, v5

    .line 596
    .line 597
    move-object v5, v7

    .line 598
    move-wide/from16 v7, v34

    .line 599
    .line 600
    move-object v6, v2

    .line 601
    move/from16 v2, v33

    .line 602
    .line 603
    goto :goto_11

    .line 604
    :goto_13
    iget-wide v11, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 605
    .line 606
    const-wide/32 v9, 0xf4240

    .line 607
    .line 608
    .line 609
    invoke-static/range {v7 .. v12}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 610
    .line 611
    .line 612
    move-result-wide v9

    .line 613
    iget-object v0, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListDurations:[J

    .line 614
    .line 615
    const-wide/32 v11, 0xf4240

    .line 616
    .line 617
    .line 618
    if-nez v0, :cond_1a

    .line 619
    .line 620
    iget-wide v7, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 621
    .line 622
    invoke-static {v5, v11, v12, v7, v8}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestampsInPlace([JJJ)V

    .line 623
    .line 624
    .line 625
    new-instance v0, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;

    .line 626
    .line 627
    move-object v2, v4

    .line 628
    move-wide v7, v9

    .line 629
    move v4, v15

    .line 630
    invoke-direct/range {v0 .. v8}, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;-><init>(Lcom/google/android/exoplayer2/extractor/mp4/Track;[J[II[J[IJ)V

    .line 631
    .line 632
    .line 633
    return-object v0

    .line 634
    :cond_1a
    move v14, v2

    .line 635
    move-object v2, v4

    .line 636
    move v4, v15

    .line 637
    array-length v9, v0

    .line 638
    move/from16 v10, v20

    .line 639
    .line 640
    if-ne v9, v10, :cond_1d

    .line 641
    .line 642
    iget v9, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->type:I

    .line 643
    .line 644
    if-ne v9, v10, :cond_1d

    .line 645
    .line 646
    array-length v9, v5

    .line 647
    const/4 v10, 0x2

    .line 648
    if-lt v9, v10, :cond_1d

    .line 649
    .line 650
    iget-object v9, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListMediaTimes:[J

    .line 651
    .line 652
    aget-wide v9, v9, v17

    .line 653
    .line 654
    aget-wide v21, v0, v17

    .line 655
    .line 656
    iget-wide v11, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 657
    .line 658
    move-object/from16 p1, v2

    .line 659
    .line 660
    move-object v0, v3

    .line 661
    iget-wide v2, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->movieTimescale:J

    .line 662
    .line 663
    move-wide/from16 v25, v2

    .line 664
    .line 665
    move-wide/from16 v23, v11

    .line 666
    .line 667
    invoke-static/range {v21 .. v26}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 668
    .line 669
    .line 670
    move-result-wide v2

    .line 671
    add-long v12, v9, v2

    .line 672
    .line 673
    move-wide v10, v9

    .line 674
    const-wide/32 v2, 0xf4240

    .line 675
    .line 676
    .line 677
    move-wide v8, v7

    .line 678
    move-object v7, v5

    .line 679
    invoke-static/range {v7 .. v13}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->canApplyEditWithGaplessInfo([JJJJ)Z

    .line 680
    .line 681
    .line 682
    move-result v5

    .line 683
    move-wide/from16 v34, v8

    .line 684
    .line 685
    move v9, v5

    .line 686
    move-object v5, v7

    .line 687
    move-wide/from16 v7, v34

    .line 688
    .line 689
    if-eqz v9, :cond_1b

    .line 690
    .line 691
    sub-long v21, v7, v12

    .line 692
    .line 693
    aget-wide v12, v5, v17

    .line 694
    .line 695
    sub-long v23, v10, v12

    .line 696
    .line 697
    iget-object v9, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->format:Lcom/google/android/exoplayer2/Format;

    .line 698
    .line 699
    iget v9, v9, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 700
    .line 701
    int-to-long v9, v9

    .line 702
    iget-wide v11, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 703
    .line 704
    move-wide/from16 v25, v9

    .line 705
    .line 706
    move-wide/from16 v27, v11

    .line 707
    .line 708
    invoke-static/range {v23 .. v28}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 709
    .line 710
    .line 711
    move-result-wide v9

    .line 712
    iget-object v11, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->format:Lcom/google/android/exoplayer2/Format;

    .line 713
    .line 714
    iget v11, v11, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 715
    .line 716
    int-to-long v11, v11

    .line 717
    iget-wide v2, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 718
    .line 719
    move-wide/from16 v25, v2

    .line 720
    .line 721
    move-wide/from16 v23, v11

    .line 722
    .line 723
    invoke-static/range {v21 .. v26}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 724
    .line 725
    .line 726
    move-result-wide v2

    .line 727
    cmp-long v11, v9, v18

    .line 728
    .line 729
    if-nez v11, :cond_1c

    .line 730
    .line 731
    cmp-long v11, v2, v18

    .line 732
    .line 733
    if-eqz v11, :cond_1b

    .line 734
    .line 735
    goto :goto_14

    .line 736
    :cond_1b
    move-object/from16 v2, p1

    .line 737
    .line 738
    move-object v3, v0

    .line 739
    goto :goto_15

    .line 740
    :cond_1c
    :goto_14
    const-wide/32 v11, 0x7fffffff

    .line 741
    .line 742
    .line 743
    cmp-long v13, v9, v11

    .line 744
    .line 745
    if-gtz v13, :cond_1b

    .line 746
    .line 747
    cmp-long v11, v2, v11

    .line 748
    .line 749
    if-gtz v11, :cond_1b

    .line 750
    .line 751
    long-to-int v7, v9

    .line 752
    move-object/from16 v8, p2

    .line 753
    .line 754
    iput v7, v8, Lcom/google/android/exoplayer2/extractor/GaplessInfoHolder;->encoderDelay:I

    .line 755
    .line 756
    long-to-int v2, v2

    .line 757
    iput v2, v8, Lcom/google/android/exoplayer2/extractor/GaplessInfoHolder;->encoderPadding:I

    .line 758
    .line 759
    iget-wide v2, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 760
    .line 761
    const-wide/32 v7, 0xf4240

    .line 762
    .line 763
    .line 764
    invoke-static {v5, v7, v8, v2, v3}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestampsInPlace([JJJ)V

    .line 765
    .line 766
    .line 767
    iget-object v2, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListDurations:[J

    .line 768
    .line 769
    aget-wide v7, v2, v17

    .line 770
    .line 771
    const-wide/32 v9, 0xf4240

    .line 772
    .line 773
    .line 774
    iget-wide v11, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->movieTimescale:J

    .line 775
    .line 776
    invoke-static/range {v7 .. v12}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 777
    .line 778
    .line 779
    move-result-wide v7

    .line 780
    move-object v3, v0

    .line 781
    new-instance v0, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;

    .line 782
    .line 783
    move-object/from16 v2, p1

    .line 784
    .line 785
    invoke-direct/range {v0 .. v8}, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;-><init>(Lcom/google/android/exoplayer2/extractor/mp4/Track;[J[II[J[IJ)V

    .line 786
    .line 787
    .line 788
    return-object v0

    .line 789
    :cond_1d
    :goto_15
    iget-object v0, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListDurations:[J

    .line 790
    .line 791
    array-length v9, v0

    .line 792
    const/4 v10, 0x1

    .line 793
    if-ne v9, v10, :cond_1f

    .line 794
    .line 795
    aget-wide v9, v0, v17

    .line 796
    .line 797
    cmp-long v9, v9, v18

    .line 798
    .line 799
    if-nez v9, :cond_1f

    .line 800
    .line 801
    iget-object v0, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListMediaTimes:[J

    .line 802
    .line 803
    aget-wide v9, v0, v17

    .line 804
    .line 805
    move/from16 v0, v17

    .line 806
    .line 807
    :goto_16
    array-length v11, v5

    .line 808
    if-ge v0, v11, :cond_1e

    .line 809
    .line 810
    aget-wide v11, v5, v0

    .line 811
    .line 812
    sub-long v13, v11, v9

    .line 813
    .line 814
    const-wide/32 v15, 0xf4240

    .line 815
    .line 816
    .line 817
    iget-wide v11, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 818
    .line 819
    move-wide/from16 v17, v11

    .line 820
    .line 821
    invoke-static/range {v13 .. v18}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 822
    .line 823
    .line 824
    move-result-wide v11

    .line 825
    aput-wide v11, v5, v0

    .line 826
    .line 827
    add-int/lit8 v0, v0, 0x1

    .line 828
    .line 829
    goto :goto_16

    .line 830
    :cond_1e
    sub-long v11, v7, v9

    .line 831
    .line 832
    const-wide/32 v13, 0xf4240

    .line 833
    .line 834
    .line 835
    iget-wide v7, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 836
    .line 837
    move-wide v15, v7

    .line 838
    invoke-static/range {v11 .. v16}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 839
    .line 840
    .line 841
    move-result-wide v7

    .line 842
    new-instance v0, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;

    .line 843
    .line 844
    invoke-direct/range {v0 .. v8}, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;-><init>(Lcom/google/android/exoplayer2/extractor/mp4/Track;[J[II[J[IJ)V

    .line 845
    .line 846
    .line 847
    return-object v0

    .line 848
    :cond_1f
    iget v7, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->type:I

    .line 849
    .line 850
    const/4 v10, 0x1

    .line 851
    if-ne v7, v10, :cond_20

    .line 852
    .line 853
    const/4 v10, 0x1

    .line 854
    goto :goto_17

    .line 855
    :cond_20
    move/from16 v10, v17

    .line 856
    .line 857
    :goto_17
    array-length v7, v0

    .line 858
    new-array v7, v7, [I

    .line 859
    .line 860
    array-length v0, v0

    .line 861
    new-array v0, v0, [I

    .line 862
    .line 863
    move/from16 v8, v17

    .line 864
    .line 865
    move v9, v8

    .line 866
    move v11, v9

    .line 867
    move v12, v11

    .line 868
    :goto_18
    iget-object v13, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListDurations:[J

    .line 869
    .line 870
    array-length v15, v13

    .line 871
    if-ge v8, v15, :cond_24

    .line 872
    .line 873
    iget-object v15, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListMediaTimes:[J

    .line 874
    .line 875
    move-object/from16 v16, v7

    .line 876
    .line 877
    move/from16 v21, v8

    .line 878
    .line 879
    aget-wide v7, v15, v21

    .line 880
    .line 881
    const-wide/16 v22, -0x1

    .line 882
    .line 883
    cmp-long v15, v7, v22

    .line 884
    .line 885
    if-eqz v15, :cond_23

    .line 886
    .line 887
    aget-wide v22, v13, v21

    .line 888
    .line 889
    move-object v13, v3

    .line 890
    move/from16 p1, v4

    .line 891
    .line 892
    iget-wide v3, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 893
    .line 894
    move-wide/from16 v24, v3

    .line 895
    .line 896
    iget-wide v3, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->movieTimescale:J

    .line 897
    .line 898
    move-wide/from16 v26, v3

    .line 899
    .line 900
    invoke-static/range {v22 .. v27}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 901
    .line 902
    .line 903
    move-result-wide v3

    .line 904
    const/4 v15, 0x1

    .line 905
    invoke-static {v5, v7, v8, v15, v15}, Lcom/google/android/exoplayer2/util/Util;->binarySearchCeil([JJZZ)I

    .line 906
    .line 907
    .line 908
    move-result v20

    .line 909
    aput v20, v16, v21

    .line 910
    .line 911
    add-long/2addr v7, v3

    .line 912
    move/from16 v3, v17

    .line 913
    .line 914
    invoke-static {v5, v7, v8, v10, v3}, Lcom/google/android/exoplayer2/util/Util;->binarySearchCeil([JJZZ)I

    .line 915
    .line 916
    .line 917
    move-result v4

    .line 918
    aput v4, v0, v21

    .line 919
    .line 920
    :goto_19
    aget v4, v16, v21

    .line 921
    .line 922
    aget v7, v0, v21

    .line 923
    .line 924
    if-ge v4, v7, :cond_21

    .line 925
    .line 926
    aget v8, v6, v4

    .line 927
    .line 928
    and-int/2addr v8, v15

    .line 929
    if-nez v8, :cond_21

    .line 930
    .line 931
    add-int/lit8 v4, v4, 0x1

    .line 932
    .line 933
    aput v4, v16, v21

    .line 934
    .line 935
    goto :goto_19

    .line 936
    :cond_21
    sub-int v8, v7, v4

    .line 937
    .line 938
    add-int/2addr v11, v8

    .line 939
    if-eq v12, v4, :cond_22

    .line 940
    .line 941
    move v4, v15

    .line 942
    goto :goto_1a

    .line 943
    :cond_22
    move v4, v3

    .line 944
    :goto_1a
    or-int/2addr v9, v4

    .line 945
    move v12, v7

    .line 946
    goto :goto_1b

    .line 947
    :cond_23
    move-object v13, v3

    .line 948
    move/from16 p1, v4

    .line 949
    .line 950
    move/from16 v3, v17

    .line 951
    .line 952
    const/4 v15, 0x1

    .line 953
    :goto_1b
    add-int/lit8 v8, v21, 0x1

    .line 954
    .line 955
    move/from16 v4, p1

    .line 956
    .line 957
    move/from16 v17, v3

    .line 958
    .line 959
    move-object v3, v13

    .line 960
    move-object/from16 v7, v16

    .line 961
    .line 962
    goto :goto_18

    .line 963
    :cond_24
    move-object v13, v3

    .line 964
    move/from16 p1, v4

    .line 965
    .line 966
    move-object/from16 v16, v7

    .line 967
    .line 968
    move/from16 v3, v17

    .line 969
    .line 970
    const/4 v15, 0x1

    .line 971
    if-eq v11, v14, :cond_25

    .line 972
    .line 973
    move v7, v15

    .line 974
    goto :goto_1c

    .line 975
    :cond_25
    move v7, v3

    .line 976
    :goto_1c
    or-int v4, v9, v7

    .line 977
    .line 978
    if-eqz v4, :cond_26

    .line 979
    .line 980
    new-array v7, v11, [J

    .line 981
    .line 982
    goto :goto_1d

    .line 983
    :cond_26
    move-object v7, v2

    .line 984
    :goto_1d
    if-eqz v4, :cond_27

    .line 985
    .line 986
    new-array v8, v11, [I

    .line 987
    .line 988
    move/from16 v17, v3

    .line 989
    .line 990
    move-object v3, v8

    .line 991
    goto :goto_1e

    .line 992
    :cond_27
    move/from16 v17, v3

    .line 993
    .line 994
    move-object v3, v13

    .line 995
    :goto_1e
    if-eqz v4, :cond_28

    .line 996
    .line 997
    move/from16 v15, v17

    .line 998
    .line 999
    goto :goto_1f

    .line 1000
    :cond_28
    move/from16 v15, p1

    .line 1001
    .line 1002
    :goto_1f
    if-eqz v4, :cond_29

    .line 1003
    .line 1004
    new-array v8, v11, [I

    .line 1005
    .line 1006
    goto :goto_20

    .line 1007
    :cond_29
    move-object v8, v6

    .line 1008
    :goto_20
    new-array v9, v11, [J

    .line 1009
    .line 1010
    move/from16 v10, v17

    .line 1011
    .line 1012
    move v11, v10

    .line 1013
    move-wide/from16 v17, v18

    .line 1014
    .line 1015
    :goto_21
    iget-object v12, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListDurations:[J

    .line 1016
    .line 1017
    array-length v12, v12

    .line 1018
    if-ge v10, v12, :cond_2d

    .line 1019
    .line 1020
    iget-object v12, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListMediaTimes:[J

    .line 1021
    .line 1022
    aget-wide v23, v12, v10

    .line 1023
    .line 1024
    aget v12, v16, v10

    .line 1025
    .line 1026
    aget v14, v0, v10

    .line 1027
    .line 1028
    move-object/from16 v25, v0

    .line 1029
    .line 1030
    if-eqz v4, :cond_2a

    .line 1031
    .line 1032
    sub-int v0, v14, v12

    .line 1033
    .line 1034
    invoke-static {v2, v12, v7, v11, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1035
    .line 1036
    .line 1037
    invoke-static {v13, v12, v3, v11, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1038
    .line 1039
    .line 1040
    invoke-static {v6, v12, v8, v11, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1041
    .line 1042
    .line 1043
    :cond_2a
    :goto_22
    if-ge v12, v14, :cond_2c

    .line 1044
    .line 1045
    const-wide/32 v19, 0xf4240

    .line 1046
    .line 1047
    .line 1048
    move-object/from16 p1, v2

    .line 1049
    .line 1050
    move-object v0, v3

    .line 1051
    iget-wide v2, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->movieTimescale:J

    .line 1052
    .line 1053
    move-wide/from16 v21, v2

    .line 1054
    .line 1055
    invoke-static/range {v17 .. v22}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 1056
    .line 1057
    .line 1058
    move-result-wide v2

    .line 1059
    aget-wide v19, v5, v12

    .line 1060
    .line 1061
    sub-long v26, v19, v23

    .line 1062
    .line 1063
    const-wide/32 v28, 0xf4240

    .line 1064
    .line 1065
    .line 1066
    move-wide/from16 v19, v2

    .line 1067
    .line 1068
    iget-wide v2, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->timescale:J

    .line 1069
    .line 1070
    move-wide/from16 v30, v2

    .line 1071
    .line 1072
    invoke-static/range {v26 .. v31}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 1073
    .line 1074
    .line 1075
    move-result-wide v2

    .line 1076
    add-long v2, v19, v2

    .line 1077
    .line 1078
    aput-wide v2, v9, v11

    .line 1079
    .line 1080
    if-eqz v4, :cond_2b

    .line 1081
    .line 1082
    aget v2, v0, v11

    .line 1083
    .line 1084
    if-le v2, v15, :cond_2b

    .line 1085
    .line 1086
    aget v15, v13, v12

    .line 1087
    .line 1088
    :cond_2b
    add-int/lit8 v11, v11, 0x1

    .line 1089
    .line 1090
    add-int/lit8 v12, v12, 0x1

    .line 1091
    .line 1092
    move-object/from16 v2, p1

    .line 1093
    .line 1094
    move-object v3, v0

    .line 1095
    goto :goto_22

    .line 1096
    :cond_2c
    move-object/from16 p1, v2

    .line 1097
    .line 1098
    move-object v0, v3

    .line 1099
    iget-object v2, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->editListDurations:[J

    .line 1100
    .line 1101
    aget-wide v2, v2, v10

    .line 1102
    .line 1103
    add-long v17, v17, v2

    .line 1104
    .line 1105
    add-int/lit8 v10, v10, 0x1

    .line 1106
    .line 1107
    move-object/from16 v2, p1

    .line 1108
    .line 1109
    move-object v3, v0

    .line 1110
    move-object/from16 v0, v25

    .line 1111
    .line 1112
    goto :goto_21

    .line 1113
    :cond_2d
    move-object v0, v3

    .line 1114
    const-wide/32 v19, 0xf4240

    .line 1115
    .line 1116
    .line 1117
    iget-wide v2, v1, Lcom/google/android/exoplayer2/extractor/mp4/Track;->movieTimescale:J

    .line 1118
    .line 1119
    move-wide/from16 v21, v2

    .line 1120
    .line 1121
    invoke-static/range {v17 .. v22}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 1122
    .line 1123
    .line 1124
    move-result-wide v2

    .line 1125
    move-object v6, v8

    .line 1126
    move-wide/from16 v34, v2

    .line 1127
    .line 1128
    move-object v3, v0

    .line 1129
    move-object v2, v7

    .line 1130
    move-wide/from16 v7, v34

    .line 1131
    .line 1132
    new-instance v0, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;

    .line 1133
    .line 1134
    move-object v5, v9

    .line 1135
    move v4, v15

    .line 1136
    invoke-direct/range {v0 .. v8}, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;-><init>(Lcom/google/android/exoplayer2/extractor/mp4/Track;[J[II[J[IJ)V

    .line 1137
    .line 1138
    .line 1139
    return-object v0

    .line 1140
    :cond_2e
    new-instance v0, Lcom/google/android/exoplayer2/ParserException;

    .line 1141
    .line 1142
    const-string v1, "Track has no sample table size information"

    .line 1143
    .line 1144
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/ParserException;-><init>(Ljava/lang/String;)V

    .line 1145
    .line 1146
    .line 1147
    throw v0
.end method

.method private static parseStsd(Lcom/google/android/exoplayer2/util/ParsableByteArray;IILjava/lang/String;Lcom/google/android/exoplayer2/drm/DrmInitData;Z)Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    new-instance v7, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;

    .line 11
    .line 12
    invoke-direct {v7, v0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const/4 v11, 0x0

    .line 16
    move v10, v11

    .line 17
    :goto_0
    if-ge v10, v0, :cond_8

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-lez v4, :cond_0

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    move v1, v11

    .line 32
    :goto_1
    const-string v2, "childAtomSize should be positive"

    .line 33
    .line 34
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const v1, 0x61766331

    .line 42
    .line 43
    .line 44
    if-eq v2, v1, :cond_1

    .line 45
    .line 46
    const v1, 0x61766333

    .line 47
    .line 48
    .line 49
    if-eq v2, v1, :cond_1

    .line 50
    .line 51
    const v1, 0x656e6376

    .line 52
    .line 53
    .line 54
    if-eq v2, v1, :cond_1

    .line 55
    .line 56
    const v1, 0x6d703476

    .line 57
    .line 58
    .line 59
    if-eq v2, v1, :cond_1

    .line 60
    .line 61
    const v1, 0x68766331

    .line 62
    .line 63
    .line 64
    if-eq v2, v1, :cond_1

    .line 65
    .line 66
    const v1, 0x68657631

    .line 67
    .line 68
    .line 69
    if-eq v2, v1, :cond_1

    .line 70
    .line 71
    const v1, 0x73323633

    .line 72
    .line 73
    .line 74
    if-eq v2, v1, :cond_1

    .line 75
    .line 76
    const v1, 0x76703038

    .line 77
    .line 78
    .line 79
    if-eq v2, v1, :cond_1

    .line 80
    .line 81
    const v1, 0x76703039

    .line 82
    .line 83
    .line 84
    if-eq v2, v1, :cond_1

    .line 85
    .line 86
    const v1, 0x61763031

    .line 87
    .line 88
    .line 89
    if-eq v2, v1, :cond_1

    .line 90
    .line 91
    const v1, 0x64766176

    .line 92
    .line 93
    .line 94
    if-eq v2, v1, :cond_1

    .line 95
    .line 96
    const v1, 0x64766131

    .line 97
    .line 98
    .line 99
    if-eq v2, v1, :cond_1

    .line 100
    .line 101
    const v1, 0x64766865

    .line 102
    .line 103
    .line 104
    if-eq v2, v1, :cond_1

    .line 105
    .line 106
    const v1, 0x64766831

    .line 107
    .line 108
    .line 109
    if-eq v2, v1, :cond_1

    .line 110
    .line 111
    const v1, 0x64726d69

    .line 112
    .line 113
    .line 114
    if-ne v2, v1, :cond_2

    .line 115
    .line 116
    :cond_1
    move-object v1, p0

    .line 117
    move v5, p1

    .line 118
    move v6, p2

    .line 119
    move-object v8, v7

    .line 120
    move v9, v10

    .line 121
    move-object/from16 v7, p4

    .line 122
    .line 123
    goto/16 :goto_4

    .line 124
    .line 125
    :cond_2
    const v1, 0x6d703461

    .line 126
    .line 127
    .line 128
    if-eq v2, v1, :cond_3

    .line 129
    .line 130
    const v1, 0x656e6361

    .line 131
    .line 132
    .line 133
    if-eq v2, v1, :cond_3

    .line 134
    .line 135
    const v1, 0x61632d33

    .line 136
    .line 137
    .line 138
    if-eq v2, v1, :cond_3

    .line 139
    .line 140
    const v1, 0x65632d33

    .line 141
    .line 142
    .line 143
    if-eq v2, v1, :cond_3

    .line 144
    .line 145
    const v1, 0x61632d34

    .line 146
    .line 147
    .line 148
    if-eq v2, v1, :cond_3

    .line 149
    .line 150
    const v1, 0x64747363

    .line 151
    .line 152
    .line 153
    if-eq v2, v1, :cond_3

    .line 154
    .line 155
    const v1, 0x64747365

    .line 156
    .line 157
    .line 158
    if-eq v2, v1, :cond_3

    .line 159
    .line 160
    const v1, 0x64747368

    .line 161
    .line 162
    .line 163
    if-eq v2, v1, :cond_3

    .line 164
    .line 165
    const v1, 0x6474736c

    .line 166
    .line 167
    .line 168
    if-eq v2, v1, :cond_3

    .line 169
    .line 170
    const v1, 0x73616d72

    .line 171
    .line 172
    .line 173
    if-eq v2, v1, :cond_3

    .line 174
    .line 175
    const v1, 0x73617762

    .line 176
    .line 177
    .line 178
    if-eq v2, v1, :cond_3

    .line 179
    .line 180
    const v1, 0x6c70636d

    .line 181
    .line 182
    .line 183
    if-eq v2, v1, :cond_3

    .line 184
    .line 185
    const v1, 0x736f7774

    .line 186
    .line 187
    .line 188
    if-eq v2, v1, :cond_3

    .line 189
    .line 190
    const v1, 0x74776f73

    .line 191
    .line 192
    .line 193
    if-eq v2, v1, :cond_3

    .line 194
    .line 195
    const v1, 0x2e6d7033

    .line 196
    .line 197
    .line 198
    if-eq v2, v1, :cond_3

    .line 199
    .line 200
    const v1, 0x616c6163

    .line 201
    .line 202
    .line 203
    if-eq v2, v1, :cond_3

    .line 204
    .line 205
    const v1, 0x616c6177

    .line 206
    .line 207
    .line 208
    if-eq v2, v1, :cond_3

    .line 209
    .line 210
    const v1, 0x756c6177

    .line 211
    .line 212
    .line 213
    if-eq v2, v1, :cond_3

    .line 214
    .line 215
    const v1, 0x4f707573

    .line 216
    .line 217
    .line 218
    if-eq v2, v1, :cond_3

    .line 219
    .line 220
    const v1, 0x664c6143

    .line 221
    .line 222
    .line 223
    if-eq v2, v1, :cond_3

    .line 224
    .line 225
    const v1, 0x64726d73

    .line 226
    .line 227
    .line 228
    if-ne v2, v1, :cond_4

    .line 229
    .line 230
    :cond_3
    move-object v1, p0

    .line 231
    move v5, p1

    .line 232
    move-object v6, p3

    .line 233
    move-object/from16 v8, p4

    .line 234
    .line 235
    move-object v9, v7

    .line 236
    move/from16 v7, p5

    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_4
    const v1, 0x54544d4c

    .line 240
    .line 241
    .line 242
    if-eq v2, v1, :cond_5

    .line 243
    .line 244
    const v1, 0x74783367

    .line 245
    .line 246
    .line 247
    if-eq v2, v1, :cond_5

    .line 248
    .line 249
    const v1, 0x77767474

    .line 250
    .line 251
    .line 252
    if-eq v2, v1, :cond_5

    .line 253
    .line 254
    const v1, 0x73747070

    .line 255
    .line 256
    .line 257
    if-eq v2, v1, :cond_5

    .line 258
    .line 259
    const v1, 0x63363038

    .line 260
    .line 261
    .line 262
    if-eq v2, v1, :cond_5

    .line 263
    .line 264
    const v1, 0x70363038

    .line 265
    .line 266
    .line 267
    if-eq v2, v1, :cond_5

    .line 268
    .line 269
    const v1, 0x64726d74

    .line 270
    .line 271
    .line 272
    if-eq v2, v1, :cond_5

    .line 273
    .line 274
    const v1, 0x73767474

    .line 275
    .line 276
    .line 277
    if-ne v2, v1, :cond_6

    .line 278
    .line 279
    :cond_5
    move-object v1, p0

    .line 280
    move v5, p1

    .line 281
    move-object v6, p3

    .line 282
    goto :goto_2

    .line 283
    :cond_6
    const v1, 0x63616d6d

    .line 284
    .line 285
    .line 286
    if-ne v2, v1, :cond_7

    .line 287
    .line 288
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    const-string v2, "application/x-camera-motion"

    .line 293
    .line 294
    const/4 v5, -0x1

    .line 295
    const/4 v6, 0x0

    .line 296
    invoke-static {v1, v2, v6, v5, v6}, Lcom/google/android/exoplayer2/Format;->createSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    iput-object v1, v7, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 301
    .line 302
    goto :goto_5

    .line 303
    :goto_2
    invoke-static/range {v1 .. v7}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseTextSampleEntry(Lcom/google/android/exoplayer2/util/ParsableByteArray;IIIILjava/lang/String;Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;)V

    .line 304
    .line 305
    .line 306
    goto :goto_5

    .line 307
    :goto_3
    invoke-static/range {v1 .. v10}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseAudioSampleEntry(Lcom/google/android/exoplayer2/util/ParsableByteArray;IIIILjava/lang/String;ZLcom/google/android/exoplayer2/drm/DrmInitData;Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;I)V

    .line 308
    .line 309
    .line 310
    move-object v7, v9

    .line 311
    goto :goto_5

    .line 312
    :goto_4
    invoke-static/range {v1 .. v9}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseVideoSampleEntry(Lcom/google/android/exoplayer2/util/ParsableByteArray;IIIIILcom/google/android/exoplayer2/drm/DrmInitData;Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;I)V

    .line 313
    .line 314
    .line 315
    move-object v7, v8

    .line 316
    move v10, v9

    .line 317
    :cond_7
    :goto_5
    add-int/2addr v3, v4

    .line 318
    invoke-virtual {p0, v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 319
    .line 320
    .line 321
    add-int/lit8 v10, v10, 0x1

    .line 322
    .line 323
    goto/16 :goto_0

    .line 324
    .line 325
    :cond_8
    return-object v7
.end method

.method private static parseTagc(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Ljava/lang/String;
    .locals 0

    .line 1
    add-int/lit8 p1, p1, -0x8

    .line 2
    .line 3
    if-lez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readNullTerminatedString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method private static parseTextSampleEntry(Lcom/google/android/exoplayer2/util/ParsableByteArray;IIIILjava/lang/String;Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;)V
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p6

    .line 6
    .line 7
    add-int/lit8 v3, p2, 0x10

    .line 8
    .line 9
    invoke-virtual {v0, v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 10
    .line 11
    .line 12
    const v3, 0x54544d4c

    .line 13
    .line 14
    .line 15
    const-string v4, "application/ttml+xml"

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    const-wide v6, 0x7fffffffffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    if-ne v1, v3, :cond_0

    .line 24
    .line 25
    :goto_0
    move-object v9, v4

    .line 26
    move-object/from16 v18, v5

    .line 27
    .line 28
    move-wide/from16 v16, v6

    .line 29
    .line 30
    goto :goto_4

    .line 31
    :cond_0
    const v3, 0x74783367

    .line 32
    .line 33
    .line 34
    if-eq v1, v3, :cond_7

    .line 35
    .line 36
    const v3, 0x64726d74

    .line 37
    .line 38
    .line 39
    if-ne v1, v3, :cond_1

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_1
    const v0, 0x77767474

    .line 43
    .line 44
    .line 45
    if-eq v1, v0, :cond_6

    .line 46
    .line 47
    const v0, 0x73767474

    .line 48
    .line 49
    .line 50
    if-ne v1, v0, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const v0, 0x73747070

    .line 54
    .line 55
    .line 56
    if-ne v1, v0, :cond_3

    .line 57
    .line 58
    const-wide/16 v6, 0x0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    const v0, 0x63363038

    .line 62
    .line 63
    .line 64
    if-eq v1, v0, :cond_5

    .line 65
    .line 66
    const v0, 0x70363038

    .line 67
    .line 68
    .line 69
    if-ne v1, v0, :cond_4

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :cond_5
    :goto_1
    const/4 v0, 0x1

    .line 79
    iput v0, v2, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->requiredSampleTransformation:I

    .line 80
    .line 81
    const-string v4, "application/x-mp4-cea-608"

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_6
    :goto_2
    const-string v4, "application/x-mp4-vtt"

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_7
    :goto_3
    add-int/lit8 v1, p3, -0x10

    .line 88
    .line 89
    new-array v3, v1, [B

    .line 90
    .line 91
    const/4 v4, 0x0

    .line 92
    invoke-virtual {v0, v3, v4, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readBytes([BII)V

    .line 93
    .line 94
    .line 95
    invoke-static {v3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    const-string v4, "application/x-quicktime-tx3g"

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :goto_4
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    const/4 v14, -0x1

    .line 107
    const/4 v15, 0x0

    .line 108
    const/4 v10, 0x0

    .line 109
    const/4 v11, -0x1

    .line 110
    const/4 v12, 0x0

    .line 111
    move-object/from16 v13, p5

    .line 112
    .line 113
    invoke-static/range {v8 .. v18}, Lcom/google/android/exoplayer2/Format;->createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/google/android/exoplayer2/drm/DrmInitData;JLjava/util/List;)Lcom/google/android/exoplayer2/Format;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    iput-object v0, v2, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 118
    .line 119
    return-void
.end method

.method private static parseTkhd(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;
    .locals 12

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-static {v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->parseFullAtomVersion(I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/16 v2, 0x10

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    move v3, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v3, v2

    .line 21
    :goto_0
    invoke-virtual {p0, v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x4

    .line 29
    invoke-virtual {p0, v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    move v0, v4

    .line 39
    :cond_1
    const/4 v6, 0x0

    .line 40
    move v7, v6

    .line 41
    :goto_1
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    if-ge v7, v0, :cond_5

    .line 47
    .line 48
    iget-object v10, p0, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 49
    .line 50
    add-int v11, v5, v7

    .line 51
    .line 52
    aget-byte v10, v10, v11

    .line 53
    .line 54
    const/4 v11, -0x1

    .line 55
    if-eq v10, v11, :cond_4

    .line 56
    .line 57
    if-nez v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedInt()J

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedLongToLong()J

    .line 65
    .line 66
    .line 67
    move-result-wide v0

    .line 68
    :goto_2
    const-wide/16 v10, 0x0

    .line 69
    .line 70
    cmp-long v5, v0, v10

    .line 71
    .line 72
    if-nez v5, :cond_3

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_3
    move-wide v8, v0

    .line 76
    goto :goto_3

    .line 77
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 81
    .line 82
    .line 83
    :goto_3
    invoke-virtual {p0, v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-virtual {p0, v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    const/high16 v4, -0x10000

    .line 106
    .line 107
    const/high16 v5, 0x10000

    .line 108
    .line 109
    if-nez v0, :cond_6

    .line 110
    .line 111
    if-ne v1, v5, :cond_6

    .line 112
    .line 113
    if-ne v2, v4, :cond_6

    .line 114
    .line 115
    if-nez p0, :cond_6

    .line 116
    .line 117
    const/16 v6, 0x5a

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_6
    if-nez v0, :cond_7

    .line 121
    .line 122
    if-ne v1, v4, :cond_7

    .line 123
    .line 124
    if-ne v2, v5, :cond_7

    .line 125
    .line 126
    if-nez p0, :cond_7

    .line 127
    .line 128
    const/16 v6, 0x10e

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_7
    if-ne v0, v4, :cond_8

    .line 132
    .line 133
    if-nez v1, :cond_8

    .line 134
    .line 135
    if-nez v2, :cond_8

    .line 136
    .line 137
    if-ne p0, v4, :cond_8

    .line 138
    .line 139
    const/16 v6, 0xb4

    .line 140
    .line 141
    :cond_8
    :goto_4
    new-instance p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;

    .line 142
    .line 143
    invoke-direct {p0, v3, v8, v9, v6}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;-><init>(IJI)V

    .line 144
    .line 145
    .line 146
    return-object p0
.end method

.method public static parseTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;JLcom/google/android/exoplayer2/drm/DrmInitData;ZZ)Lcom/google/android/exoplayer2/extractor/mp4/Track;
    .locals 22
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v1, 0x6d646961

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getContainerAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const v2, 0x68646c72    # 4.3148E24f

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v2, v2, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 18
    .line 19
    invoke-static {v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseHdlr(Lcom/google/android/exoplayer2/util/ParsableByteArray;)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->getTrackTypeForHdlr(I)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    const/4 v2, -0x1

    .line 28
    const/4 v3, 0x0

    .line 29
    if-ne v5, v2, :cond_0

    .line 30
    .line 31
    return-object v3

    .line 32
    :cond_0
    const v2, 0x746b6864

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v2}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v2, v2, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 40
    .line 41
    invoke-static {v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseTkhd(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    cmp-long v4, p2, v6

    .line 51
    .line 52
    if-nez v4, :cond_1

    .line 53
    .line 54
    invoke-static {v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;->access$000(Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;)J

    .line 55
    .line 56
    .line 57
    move-result-wide v8

    .line 58
    move-wide v10, v8

    .line 59
    :goto_0
    move-object/from16 v4, p1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    move-wide/from16 v10, p2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :goto_1
    iget-object v4, v4, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 66
    .line 67
    invoke-static {v4}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseMvhd(Lcom/google/android/exoplayer2/util/ParsableByteArray;)J

    .line 68
    .line 69
    .line 70
    move-result-wide v14

    .line 71
    cmp-long v4, v10, v6

    .line 72
    .line 73
    if-nez v4, :cond_2

    .line 74
    .line 75
    :goto_2
    move-wide v10, v6

    .line 76
    goto :goto_3

    .line 77
    :cond_2
    const-wide/32 v12, 0xf4240

    .line 78
    .line 79
    .line 80
    invoke-static/range {v10 .. v15}, Lcom/google/android/exoplayer2/util/Util;->scaleLargeTimestamp(JJJ)J

    .line 81
    .line 82
    .line 83
    move-result-wide v6

    .line 84
    goto :goto_2

    .line 85
    :goto_3
    const v4, 0x6d696e66

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v4}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getContainerAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    const v6, 0x7374626c

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4, v6}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getContainerAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    const v6, 0x6d646864

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v6}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    iget-object v6, v6, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 107
    .line 108
    invoke-static {v6}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseMdhd(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Landroid/util/Pair;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    const v7, 0x656c6e67

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v7}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-static {v1}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseElng(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    if-nez v1, :cond_3

    .line 124
    .line 125
    iget-object v1, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v1, Ljava/lang/String;

    .line 128
    .line 129
    :cond_3
    move-object/from16 v19, v1

    .line 130
    .line 131
    const v1, 0x73747364

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    iget-object v1, v1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 139
    .line 140
    invoke-static {v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;->access$100(Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;)I

    .line 141
    .line 142
    .line 143
    move-result v17

    .line 144
    invoke-static {v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;->access$200(Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;)I

    .line 145
    .line 146
    .line 147
    move-result v18

    .line 148
    move-object/from16 v20, p4

    .line 149
    .line 150
    move/from16 v21, p6

    .line 151
    .line 152
    move-object/from16 v16, v1

    .line 153
    .line 154
    invoke-static/range {v16 .. v21}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseStsd(Lcom/google/android/exoplayer2/util/ParsableByteArray;IILjava/lang/String;Lcom/google/android/exoplayer2/drm/DrmInitData;Z)Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    if-nez p5, :cond_4

    .line 159
    .line 160
    const v4, 0x65647473

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v4}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getContainerAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    invoke-static {v4}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseEdts(Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;)Landroid/util/Pair;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    iget-object v7, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v7, [J

    .line 174
    .line 175
    iget-object v4, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v4, [J

    .line 178
    .line 179
    move-object/from16 v17, v4

    .line 180
    .line 181
    move-object/from16 v16, v7

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_4
    move-object/from16 v16, v3

    .line 185
    .line 186
    move-object/from16 v17, v16

    .line 187
    .line 188
    :goto_4
    const v4, 0x75647461

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v4}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    if-eqz v4, :cond_9

    .line 196
    .line 197
    iget-object v4, v4, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 198
    .line 199
    const/16 v7, 0x8

    .line 200
    .line 201
    invoke-virtual {v4, v7}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 202
    .line 203
    .line 204
    new-instance v8, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 207
    .line 208
    .line 209
    const/high16 v9, 0x7fc00000    # Float.NaN

    .line 210
    .line 211
    :goto_5
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->bytesLeft()I

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    if-lt v12, v7, :cond_7

    .line 216
    .line 217
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 218
    .line 219
    .line 220
    move-result v12

    .line 221
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 222
    .line 223
    .line 224
    move-result v13

    .line 225
    move-object/from16 v18, v3

    .line 226
    .line 227
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    const v7, 0x6c756474

    .line 232
    .line 233
    .line 234
    if-ne v3, v7, :cond_5

    .line 235
    .line 236
    invoke-virtual {v4, v12}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 237
    .line 238
    .line 239
    invoke-static {v4}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseLudt(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    if-eqz v3, :cond_6

    .line 244
    .line 245
    invoke-virtual {v3}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;->getTrackLoudness()F

    .line 246
    .line 247
    .line 248
    move-result v9

    .line 249
    goto :goto_6

    .line 250
    :cond_5
    const v7, 0x74616763

    .line 251
    .line 252
    .line 253
    if-ne v3, v7, :cond_6

    .line 254
    .line 255
    invoke-static {v4, v13}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseTagc(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    const-string v3, ","

    .line 263
    .line 264
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    :cond_6
    :goto_6
    add-int/2addr v12, v13

    .line 268
    invoke-virtual {v4, v12}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 269
    .line 270
    .line 271
    move-object/from16 v3, v18

    .line 272
    .line 273
    const/16 v7, 0x8

    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_7
    move-object/from16 v18, v3

    .line 277
    .line 278
    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    if-nez v3, :cond_8

    .line 283
    .line 284
    iget-object v3, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 285
    .line 286
    if-eqz v3, :cond_8

    .line 287
    .line 288
    invoke-virtual {v3, v9}, Lcom/google/android/exoplayer2/Format;->copyWithLoudness(F)Lcom/google/android/exoplayer2/Format;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    iput-object v3, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 293
    .line 294
    :cond_8
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    invoke-static {v3}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseRoleFlagsFromTagc(Ljava/lang/String;)I

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    iget-object v4, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 303
    .line 304
    iget v4, v4, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 305
    .line 306
    const-string v7, "parseTrak() preRoleFlags: "

    .line 307
    .line 308
    const-string v9, " roleFlags: "

    .line 309
    .line 310
    const-string v12, " tagc: "

    .line 311
    .line 312
    invoke-static {v7, v4, v9, v3, v12}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    move-result-object v4

    .line 316
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    const-string v7, "AtomParsers"

    .line 324
    .line 325
    invoke-static {v7, v4}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    if-eqz v3, :cond_a

    .line 329
    .line 330
    iget-object v4, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 331
    .line 332
    if-eqz v4, :cond_a

    .line 333
    .line 334
    invoke-virtual {v4, v3}, Lcom/google/android/exoplayer2/Format;->copyWithRoleFlags(I)Lcom/google/android/exoplayer2/Format;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    iput-object v3, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 339
    .line 340
    goto :goto_7

    .line 341
    :cond_9
    move-object/from16 v18, v3

    .line 342
    .line 343
    :cond_a
    :goto_7
    const v3, 0x74726566

    .line 344
    .line 345
    .line 346
    invoke-virtual {v0, v3}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getContainerAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-static {v0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseTref(Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;)[I

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    iget-object v3, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 355
    .line 356
    if-nez v3, :cond_b

    .line 357
    .line 358
    return-object v18

    .line 359
    :cond_b
    new-instance v3, Lcom/google/android/exoplayer2/extractor/mp4/Track;

    .line 360
    .line 361
    invoke-static {v2}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;->access$100(Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$TkhdData;)I

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    iget-object v2, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 366
    .line 367
    check-cast v2, Ljava/lang/Long;

    .line 368
    .line 369
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 370
    .line 371
    .line 372
    move-result-wide v6

    .line 373
    iget-object v12, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 374
    .line 375
    iget v13, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->requiredSampleTransformation:I

    .line 376
    .line 377
    move-wide v8, v14

    .line 378
    iget-object v14, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->trackEncryptionBoxes:[Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 379
    .line 380
    iget v15, v1, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->nalUnitLengthFieldLength:I

    .line 381
    .line 382
    move-object/from16 v18, v0

    .line 383
    .line 384
    invoke-direct/range {v3 .. v18}, Lcom/google/android/exoplayer2/extractor/mp4/Track;-><init>(IIJJJLcom/google/android/exoplayer2/Format;I[Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;I[J[J[I)V

    .line 385
    .line 386
    .line 387
    return-object v3
.end method

.method private static parseTref(Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;)[I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const v1, 0x63686170

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_1

    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 16
    .line 17
    const/16 v1, 0x8

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->bytesLeft()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    div-int/lit8 v1, v1, 0x4

    .line 27
    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_2
    new-array v0, v1, [I

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    :goto_0
    if-ge v2, v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    aput v3, v0, v2

    .line 41
    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    return-object v0
.end method

.method public static parseUdta(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;Z)Lcom/google/android/exoplayer2/metadata/Metadata;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 6
    .line 7
    const/16 p1, 0x8

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->bytesLeft()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-lt v1, p1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    const v4, 0x6d657461

    .line 31
    .line 32
    .line 33
    if-ne v3, v4, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 36
    .line 37
    .line 38
    add-int/2addr v1, v2

    .line 39
    invoke-static {p0, v1}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseUdtaMeta(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_1
    add-int/2addr v1, v2

    .line 45
    invoke-virtual {p0, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    return-object v0
.end method

.method private static parseUdtaMeta(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/Metadata;
    .locals 4

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 4
    .line 5
    .line 6
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ge v0, p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const v3, 0x696c7374

    .line 25
    .line 26
    .line 27
    if-ne v2, v3, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 30
    .line 31
    .line 32
    add-int/2addr v0, v1

    .line 33
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseIlst(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_0
    add-int/2addr v0, v1

    .line 39
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 p0, 0x0

    .line 44
    return-object p0
.end method

.method private static parseVideoSampleEntry(Lcom/google/android/exoplayer2/util/ParsableByteArray;IIIIILcom/google/android/exoplayer2/drm/DrmInitData;Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;I)V
    .locals 22
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    move-object/from16 v5, p7

    .line 12
    .line 13
    add-int/lit8 v6, v2, 0x10

    .line 14
    .line 15
    invoke-virtual {v0, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 16
    .line 17
    .line 18
    const/16 v6, 0x10

    .line 19
    .line 20
    invoke-virtual {v0, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedShort()I

    .line 24
    .line 25
    .line 26
    move-result v12

    .line 27
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedShort()I

    .line 28
    .line 29
    .line 30
    move-result v13

    .line 31
    const/16 v6, 0x32

    .line 32
    .line 33
    invoke-virtual {v0, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    const v7, 0x656e6376

    .line 41
    .line 42
    .line 43
    const v8, 0x64726d69

    .line 44
    .line 45
    .line 46
    const/4 v9, 0x0

    .line 47
    if-eq v1, v7, :cond_1

    .line 48
    .line 49
    if-ne v1, v8, :cond_0

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    :goto_0
    move-object/from16 v21, v4

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_1
    :goto_1
    invoke-static {v0, v2, v3}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseSampleEntryEncryptionData(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)Landroid/util/Pair;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    if-eqz v7, :cond_3

    .line 60
    .line 61
    iget-object v1, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v1, Ljava/lang/Integer;

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v4, :cond_2

    .line 70
    .line 71
    move-object v4, v9

    .line 72
    goto :goto_2

    .line 73
    :cond_2
    iget-object v10, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v10, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 76
    .line 77
    iget-object v10, v10, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;->schemeType:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v4, v10}, Lcom/google/android/exoplayer2/drm/DrmInitData;->copyWithSchemeType(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    :goto_2
    iget-object v10, v5, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->trackEncryptionBoxes:[Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 84
    .line 85
    iget-object v7, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v7, Lcom/google/android/exoplayer2/extractor/mp4/TrackEncryptionBox;

    .line 88
    .line 89
    aput-object v7, v10, p8

    .line 90
    .line 91
    :cond_3
    invoke-virtual {v0, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :goto_3
    const/high16 v7, 0x3f800000    # 1.0f

    .line 96
    .line 97
    const/4 v10, -0x1

    .line 98
    move/from16 v17, v7

    .line 99
    .line 100
    move-object v7, v9

    .line 101
    move-object v15, v7

    .line 102
    move-object/from16 v18, v15

    .line 103
    .line 104
    move/from16 v19, v10

    .line 105
    .line 106
    const/4 v10, 0x0

    .line 107
    :goto_4
    sub-int v11, v6, v2

    .line 108
    .line 109
    if-ge v11, v3, :cond_1d

    .line 110
    .line 111
    invoke-virtual {v0, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 115
    .line 116
    .line 117
    move-result v11

    .line 118
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 119
    .line 120
    .line 121
    move-result v14

    .line 122
    if-nez v14, :cond_4

    .line 123
    .line 124
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 125
    .line 126
    .line 127
    move-result v16

    .line 128
    sub-int v4, v16, v2

    .line 129
    .line 130
    if-ne v4, v3, :cond_4

    .line 131
    .line 132
    goto/16 :goto_11

    .line 133
    .line 134
    :cond_4
    if-lez v14, :cond_5

    .line 135
    .line 136
    const/4 v4, 0x1

    .line 137
    goto :goto_5

    .line 138
    :cond_5
    const/4 v4, 0x0

    .line 139
    :goto_5
    const-string v8, "childAtomSize should be positive"

    .line 140
    .line 141
    invoke-static {v4, v8}, Lcom/google/android/exoplayer2/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    const v8, 0x61766343

    .line 149
    .line 150
    .line 151
    if-eq v4, v8, :cond_6

    .line 152
    .line 153
    const v8, 0x64726d69

    .line 154
    .line 155
    .line 156
    if-ne v4, v8, :cond_7

    .line 157
    .line 158
    :cond_6
    const/4 v4, 0x1

    .line 159
    goto/16 :goto_e

    .line 160
    .line 161
    :cond_7
    const v8, 0x68766343

    .line 162
    .line 163
    .line 164
    if-ne v4, v8, :cond_9

    .line 165
    .line 166
    if-nez v7, :cond_8

    .line 167
    .line 168
    const/4 v4, 0x1

    .line 169
    goto :goto_6

    .line 170
    :cond_8
    const/4 v4, 0x0

    .line 171
    :goto_6
    invoke-static {v4}, Lcom/google/android/exoplayer2/util/Assertions;->checkState(Z)V

    .line 172
    .line 173
    .line 174
    add-int/lit8 v11, v11, 0x8

    .line 175
    .line 176
    invoke-virtual {v0, v11}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 177
    .line 178
    .line 179
    invoke-static {v0}, Lcom/google/android/exoplayer2/video/HevcConfig;->parse(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/video/HevcConfig;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    iget-object v7, v4, Lcom/google/android/exoplayer2/video/HevcConfig;->initializationData:Ljava/util/List;

    .line 184
    .line 185
    iget v4, v4, Lcom/google/android/exoplayer2/video/HevcConfig;->nalUnitLengthFieldLength:I

    .line 186
    .line 187
    iput v4, v5, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->nalUnitLengthFieldLength:I

    .line 188
    .line 189
    const-string v4, "video/hevc"

    .line 190
    .line 191
    :goto_7
    move-object v15, v7

    .line 192
    :goto_8
    move-object v7, v4

    .line 193
    goto/16 :goto_10

    .line 194
    .line 195
    :cond_9
    const v8, 0x64766343

    .line 196
    .line 197
    .line 198
    if-eq v4, v8, :cond_19

    .line 199
    .line 200
    const v8, 0x64767643

    .line 201
    .line 202
    .line 203
    if-ne v4, v8, :cond_a

    .line 204
    .line 205
    goto/16 :goto_d

    .line 206
    .line 207
    :cond_a
    const v8, 0x76706343

    .line 208
    .line 209
    .line 210
    if-ne v4, v8, :cond_d

    .line 211
    .line 212
    if-nez v7, :cond_b

    .line 213
    .line 214
    const/4 v4, 0x1

    .line 215
    goto :goto_9

    .line 216
    :cond_b
    const/4 v4, 0x0

    .line 217
    :goto_9
    invoke-static {v4}, Lcom/google/android/exoplayer2/util/Assertions;->checkState(Z)V

    .line 218
    .line 219
    .line 220
    const v4, 0x76703038

    .line 221
    .line 222
    .line 223
    if-ne v1, v4, :cond_c

    .line 224
    .line 225
    const-string v4, "video/x-vnd.on2.vp8"

    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_c
    const-string v4, "video/x-vnd.on2.vp9"

    .line 229
    .line 230
    goto :goto_8

    .line 231
    :cond_d
    const v8, 0x61763143

    .line 232
    .line 233
    .line 234
    if-ne v4, v8, :cond_f

    .line 235
    .line 236
    if-nez v7, :cond_e

    .line 237
    .line 238
    const/4 v4, 0x1

    .line 239
    goto :goto_a

    .line 240
    :cond_e
    const/4 v4, 0x0

    .line 241
    :goto_a
    invoke-static {v4}, Lcom/google/android/exoplayer2/util/Assertions;->checkState(Z)V

    .line 242
    .line 243
    .line 244
    const-string v4, "video/av01"

    .line 245
    .line 246
    goto :goto_8

    .line 247
    :cond_f
    const v8, 0x64323633

    .line 248
    .line 249
    .line 250
    if-ne v4, v8, :cond_11

    .line 251
    .line 252
    if-nez v7, :cond_10

    .line 253
    .line 254
    const/4 v4, 0x1

    .line 255
    goto :goto_b

    .line 256
    :cond_10
    const/4 v4, 0x0

    .line 257
    :goto_b
    invoke-static {v4}, Lcom/google/android/exoplayer2/util/Assertions;->checkState(Z)V

    .line 258
    .line 259
    .line 260
    const-string v4, "video/3gpp"

    .line 261
    .line 262
    goto :goto_8

    .line 263
    :cond_11
    const v8, 0x65736473

    .line 264
    .line 265
    .line 266
    if-ne v4, v8, :cond_13

    .line 267
    .line 268
    if-nez v7, :cond_12

    .line 269
    .line 270
    const/4 v4, 0x1

    .line 271
    goto :goto_c

    .line 272
    :cond_12
    const/4 v4, 0x0

    .line 273
    :goto_c
    invoke-static {v4}, Lcom/google/android/exoplayer2/util/Assertions;->checkState(Z)V

    .line 274
    .line 275
    .line 276
    invoke-static {v0, v11}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseEsdsFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Landroid/util/Pair;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    iget-object v7, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast v7, Ljava/lang/String;

    .line 283
    .line 284
    iget-object v4, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 285
    .line 286
    check-cast v4, [B

    .line 287
    .line 288
    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    move-object v15, v4

    .line 293
    goto/16 :goto_10

    .line 294
    .line 295
    :cond_13
    const v8, 0x70617370

    .line 296
    .line 297
    .line 298
    if-ne v4, v8, :cond_14

    .line 299
    .line 300
    invoke-static {v0, v11}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parsePaspFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;I)F

    .line 301
    .line 302
    .line 303
    move-result v4

    .line 304
    move/from16 v17, v4

    .line 305
    .line 306
    const/4 v10, 0x1

    .line 307
    goto :goto_10

    .line 308
    :cond_14
    const v8, 0x73763364

    .line 309
    .line 310
    .line 311
    if-ne v4, v8, :cond_15

    .line 312
    .line 313
    invoke-static {v0, v11, v14}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseProjFromParent(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)[B

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    move-object/from16 v18, v4

    .line 318
    .line 319
    goto :goto_10

    .line 320
    :cond_15
    const v8, 0x73743364

    .line 321
    .line 322
    .line 323
    if-ne v4, v8, :cond_1c

    .line 324
    .line 325
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 326
    .line 327
    .line 328
    move-result v4

    .line 329
    const/4 v8, 0x3

    .line 330
    invoke-virtual {v0, v8}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 331
    .line 332
    .line 333
    if-nez v4, :cond_1c

    .line 334
    .line 335
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedByte()I

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    if-eqz v4, :cond_18

    .line 340
    .line 341
    const/4 v11, 0x1

    .line 342
    if-eq v4, v11, :cond_17

    .line 343
    .line 344
    const/4 v11, 0x2

    .line 345
    if-eq v4, v11, :cond_17

    .line 346
    .line 347
    if-eq v4, v8, :cond_16

    .line 348
    .line 349
    goto :goto_10

    .line 350
    :cond_16
    move/from16 v19, v8

    .line 351
    .line 352
    goto :goto_10

    .line 353
    :cond_17
    move/from16 v19, v11

    .line 354
    .line 355
    goto :goto_10

    .line 356
    :cond_18
    const/16 v19, 0x0

    .line 357
    .line 358
    goto :goto_10

    .line 359
    :cond_19
    :goto_d
    invoke-static {v0}, Lcom/google/android/exoplayer2/video/DolbyVisionConfig;->parse(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/video/DolbyVisionConfig;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    if-eqz v4, :cond_1c

    .line 364
    .line 365
    iget-object v9, v4, Lcom/google/android/exoplayer2/video/DolbyVisionConfig;->codecs:Ljava/lang/String;

    .line 366
    .line 367
    const-string v7, "video/dolby-vision"

    .line 368
    .line 369
    goto :goto_10

    .line 370
    :goto_e
    if-nez v7, :cond_1a

    .line 371
    .line 372
    goto :goto_f

    .line 373
    :cond_1a
    const/4 v4, 0x0

    .line 374
    :goto_f
    invoke-static {v4}, Lcom/google/android/exoplayer2/util/Assertions;->checkState(Z)V

    .line 375
    .line 376
    .line 377
    add-int/lit8 v11, v11, 0x8

    .line 378
    .line 379
    invoke-virtual {v0, v11}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 380
    .line 381
    .line 382
    invoke-static {v0}, Lcom/google/android/exoplayer2/video/AvcConfig;->parse(Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/video/AvcConfig;

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    iget-object v7, v4, Lcom/google/android/exoplayer2/video/AvcConfig;->initializationData:Ljava/util/List;

    .line 387
    .line 388
    iget v8, v4, Lcom/google/android/exoplayer2/video/AvcConfig;->nalUnitLengthFieldLength:I

    .line 389
    .line 390
    iput v8, v5, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->nalUnitLengthFieldLength:I

    .line 391
    .line 392
    if-nez v10, :cond_1b

    .line 393
    .line 394
    iget v4, v4, Lcom/google/android/exoplayer2/video/AvcConfig;->pixelWidthAspectRatio:F

    .line 395
    .line 396
    move/from16 v17, v4

    .line 397
    .line 398
    :cond_1b
    const-string v4, "video/avc"

    .line 399
    .line 400
    goto/16 :goto_7

    .line 401
    .line 402
    :cond_1c
    :goto_10
    add-int/2addr v6, v14

    .line 403
    const v8, 0x64726d69

    .line 404
    .line 405
    .line 406
    goto/16 :goto_4

    .line 407
    .line 408
    :cond_1d
    :goto_11
    if-nez v7, :cond_1e

    .line 409
    .line 410
    return-void

    .line 411
    :cond_1e
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    const/high16 v14, -0x40800000    # -1.0f

    .line 416
    .line 417
    const/16 v20, 0x0

    .line 418
    .line 419
    const/4 v10, -0x1

    .line 420
    const/4 v11, -0x1

    .line 421
    move/from16 v16, p5

    .line 422
    .line 423
    move-object v8, v7

    .line 424
    move-object v7, v0

    .line 425
    invoke-static/range {v7 .. v21}, Lcom/google/android/exoplayer2/Format;->createVideoSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFLjava/util/List;IF[BILcom/google/android/exoplayer2/video/ColorInfo;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    iput-object v0, v5, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$StsdData;->format:Lcom/google/android/exoplayer2/Format;

    .line 430
    .line 431
    return-void
.end method
