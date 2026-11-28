.class public abstract Lkotlin/text/HexExtensionsKt;
.super Ljava/lang/Object;
.source "_"


# static fields
.field private static final HEX_DIGITS_TO_DECIMAL:[I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const/16 v0, 0x100

    .line 2
    .line 3
    new-array v1, v0, [I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    const-string v4, "0123456789abcdef"

    .line 8
    .line 9
    if-ge v3, v0, :cond_0

    .line 10
    .line 11
    shr-int/lit8 v5, v3, 0x4

    .line 12
    .line 13
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    shl-int/lit8 v5, v5, 0x8

    .line 18
    .line 19
    and-int/lit8 v6, v3, 0xf

    .line 20
    .line 21
    invoke-virtual {v4, v6}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    or-int/2addr v4, v5

    .line 26
    aput v4, v1, v3

    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-array v1, v0, [I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    :goto_1
    const-string v5, "0123456789ABCDEF"

    .line 35
    .line 36
    if-ge v3, v0, :cond_1

    .line 37
    .line 38
    shr-int/lit8 v6, v3, 0x4

    .line 39
    .line 40
    invoke-virtual {v5, v6}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    shl-int/lit8 v6, v6, 0x8

    .line 45
    .line 46
    and-int/lit8 v7, v3, 0xf

    .line 47
    .line 48
    invoke-virtual {v5, v7}, Ljava/lang/String;->charAt(I)C

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    or-int/2addr v5, v6

    .line 53
    aput v5, v1, v3

    .line 54
    .line 55
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    new-array v1, v0, [I

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    :goto_2
    if-ge v3, v0, :cond_2

    .line 62
    .line 63
    const/4 v6, -0x1

    .line 64
    aput v6, v1, v3

    .line 65
    .line 66
    add-int/lit8 v3, v3, 0x1

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    const/4 v3, 0x0

    .line 70
    const/4 v6, 0x0

    .line 71
    :goto_3
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-ge v3, v7, :cond_3

    .line 76
    .line 77
    invoke-interface {v4, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    add-int/lit8 v8, v6, 0x1

    .line 82
    .line 83
    aput v6, v1, v7

    .line 84
    .line 85
    add-int/lit8 v3, v3, 0x1

    .line 86
    .line 87
    move v6, v8

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    const/4 v3, 0x0

    .line 90
    const/4 v6, 0x0

    .line 91
    :goto_4
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-ge v3, v7, :cond_4

    .line 96
    .line 97
    invoke-interface {v5, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    add-int/lit8 v8, v6, 0x1

    .line 102
    .line 103
    aput v6, v1, v7

    .line 104
    .line 105
    add-int/lit8 v3, v3, 0x1

    .line 106
    .line 107
    move v6, v8

    .line 108
    goto :goto_4

    .line 109
    :cond_4
    sput-object v1, Lkotlin/text/HexExtensionsKt;->HEX_DIGITS_TO_DECIMAL:[I

    .line 110
    .line 111
    new-array v1, v0, [J

    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    :goto_5
    if-ge v3, v0, :cond_5

    .line 115
    .line 116
    const-wide/16 v6, -0x1

    .line 117
    .line 118
    aput-wide v6, v1, v3

    .line 119
    .line 120
    add-int/lit8 v3, v3, 0x1

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_5
    const/4 v0, 0x0

    .line 124
    const/4 v3, 0x0

    .line 125
    :goto_6
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-ge v0, v6, :cond_6

    .line 130
    .line 131
    invoke-interface {v4, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    add-int/lit8 v7, v3, 0x1

    .line 136
    .line 137
    int-to-long v8, v3

    .line 138
    aput-wide v8, v1, v6

    .line 139
    .line 140
    add-int/lit8 v0, v0, 0x1

    .line 141
    .line 142
    move v3, v7

    .line 143
    goto :goto_6

    .line 144
    :cond_6
    const/4 v0, 0x0

    .line 145
    :goto_7
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-ge v2, v3, :cond_7

    .line 150
    .line 151
    invoke-interface {v5, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    add-int/lit8 v4, v0, 0x1

    .line 156
    .line 157
    int-to-long v6, v0

    .line 158
    aput-wide v6, v1, v3

    .line 159
    .line 160
    add-int/lit8 v2, v2, 0x1

    .line 161
    .line 162
    move v0, v4

    .line 163
    goto :goto_7

    .line 164
    :cond_7
    return-void
.end method

.method private static final charsPerSet(IJI)J
    .locals 6

    .line 1
    if-lez p0, :cond_0

    .line 2
    .line 3
    int-to-long v0, p0

    .line 4
    mul-long p1, p1, v0

    .line 5
    .line 6
    int-to-long v2, p3

    .line 7
    const-wide/16 v4, 0x1

    .line 8
    .line 9
    sub-long/2addr v0, v4

    .line 10
    mul-long v0, v0, v2

    .line 11
    .line 12
    add-long/2addr v0, p1

    .line 13
    return-wide v0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string p1, "Failed requirement."

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public static hexToByteArray$default(Ljava/lang/String;)[B
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "format"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    sget-object v3, Lkotlin/collections/AbstractList;->Companion:Lkotlin/collections/AbstractList$Companion;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-static {v3, v2, v4}, Lkotlin/collections/AbstractList$Companion;->checkBoundsIndexes$kotlin_stdlib(III)V

    .line 27
    .line 28
    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    new-array v0, v3, [B

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_0
    invoke-virtual {v1}, Lkotlin/text/HexFormat;->getBytes()Lkotlin/text/HexFormat$BytesHexFormat;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Lkotlin/text/HexFormat$BytesHexFormat;->getNoLineAndGroupSeparator$kotlin_stdlib()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const/4 v6, 0x1

    .line 43
    const-wide/16 v7, 0x2

    .line 44
    .line 45
    const/4 v9, 0x2

    .line 46
    if-eqz v4, :cond_9

    .line 47
    .line 48
    invoke-virtual {v1}, Lkotlin/text/HexFormat$BytesHexFormat;->getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_3

    .line 53
    .line 54
    and-int/lit8 v4, v2, 0x1

    .line 55
    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    move-wide/from16 v18, v7

    .line 59
    .line 60
    :goto_0
    const/4 v10, 0x0

    .line 61
    :goto_1
    const/16 v16, 0x0

    .line 62
    .line 63
    goto/16 :goto_6

    .line 64
    .line 65
    :cond_1
    shr-int/lit8 v4, v2, 0x1

    .line 66
    .line 67
    new-array v10, v4, [B

    .line 68
    .line 69
    const/4 v11, 0x0

    .line 70
    const/4 v12, 0x0

    .line 71
    :goto_2
    if-ge v11, v4, :cond_2

    .line 72
    .line 73
    invoke-static {v12, v0}, Lkotlin/text/HexExtensionsKt;->parseByteAt(ILjava/lang/String;)B

    .line 74
    .line 75
    .line 76
    move-result v13

    .line 77
    aput-byte v13, v10, v11

    .line 78
    .line 79
    add-int/2addr v12, v9

    .line 80
    add-int/lit8 v11, v11, 0x1

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    move-wide/from16 v18, v7

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    int-to-long v10, v3

    .line 87
    add-long v12, v10, v7

    .line 88
    .line 89
    add-long/2addr v12, v10

    .line 90
    add-long/2addr v12, v10

    .line 91
    int-to-long v14, v2

    .line 92
    add-long v16, v14, v10

    .line 93
    .line 94
    move-wide/from16 v18, v7

    .line 95
    .line 96
    div-long v7, v16, v12

    .line 97
    .line 98
    long-to-int v4, v7

    .line 99
    int-to-long v7, v4

    .line 100
    mul-long v7, v7, v12

    .line 101
    .line 102
    sub-long/2addr v7, v10

    .line 103
    cmp-long v10, v7, v14

    .line 104
    .line 105
    if-eqz v10, :cond_4

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    invoke-virtual {v1}, Lkotlin/text/HexFormat$BytesHexFormat;->getIgnoreCase$kotlin_stdlib()Z

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    new-array v10, v4, [B

    .line 113
    .line 114
    sub-int/2addr v4, v6

    .line 115
    const/4 v8, 0x0

    .line 116
    const/4 v11, 0x0

    .line 117
    :goto_3
    if-ge v8, v4, :cond_8

    .line 118
    .line 119
    invoke-static {v11, v0}, Lkotlin/text/HexExtensionsKt;->parseByteAt(ILjava/lang/String;)B

    .line 120
    .line 121
    .line 122
    move-result v12

    .line 123
    aput-byte v12, v10, v8

    .line 124
    .line 125
    add-int/lit8 v11, v11, 0x2

    .line 126
    .line 127
    const-string v12, ""

    .line 128
    .line 129
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 130
    .line 131
    .line 132
    move-result v13

    .line 133
    if-nez v13, :cond_5

    .line 134
    .line 135
    const/16 v16, 0x0

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_5
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 139
    .line 140
    .line 141
    move-result v13

    .line 142
    const/4 v14, 0x0

    .line 143
    :goto_4
    if-ge v14, v13, :cond_7

    .line 144
    .line 145
    invoke-virtual {v12, v14}, Ljava/lang/String;->charAt(I)C

    .line 146
    .line 147
    .line 148
    move-result v15

    .line 149
    const/16 v16, 0x0

    .line 150
    .line 151
    add-int v5, v11, v14

    .line 152
    .line 153
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    invoke-static {v15, v5, v7}, Lkotlin/text/CharsKt;->equals(CCZ)Z

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    if-eqz v5, :cond_6

    .line 162
    .line 163
    add-int/lit8 v14, v14, 0x1

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_6
    const-string v1, "byte suffix + byte separator + byte prefix"

    .line 167
    .line 168
    invoke-static {v11, v2, v0, v12, v1}, Lkotlin/text/HexExtensionsKt;->throwNotContainedAt(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw v16

    .line 172
    :cond_7
    const/16 v16, 0x0

    .line 173
    .line 174
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    add-int/2addr v5, v11

    .line 179
    move v11, v5

    .line 180
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_8
    const/16 v16, 0x0

    .line 184
    .line 185
    invoke-static {v11, v0}, Lkotlin/text/HexExtensionsKt;->parseByteAt(ILjava/lang/String;)B

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    aput-byte v5, v10, v4

    .line 190
    .line 191
    :goto_6
    if-eqz v10, :cond_a

    .line 192
    .line 193
    return-object v10

    .line 194
    :cond_9
    move-wide/from16 v18, v7

    .line 195
    .line 196
    const/16 v16, 0x0

    .line 197
    .line 198
    :cond_a
    invoke-virtual {v1}, Lkotlin/text/HexFormat$BytesHexFormat;->getIgnoreCase$kotlin_stdlib()Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-lez v2, :cond_16

    .line 203
    .line 204
    int-to-long v4, v3

    .line 205
    add-long v7, v4, v18

    .line 206
    .line 207
    add-long/2addr v7, v4

    .line 208
    const v10, 0x7fffffff

    .line 209
    .line 210
    .line 211
    invoke-static {v10, v7, v8, v3}, Lkotlin/text/HexExtensionsKt;->charsPerSet(IJI)J

    .line 212
    .line 213
    .line 214
    move-result-wide v11

    .line 215
    invoke-static {v10, v7, v8, v3}, Lkotlin/text/HexExtensionsKt;->charsPerSet(IJI)J

    .line 216
    .line 217
    .line 218
    move-result-wide v13

    .line 219
    move-wide/from16 v17, v4

    .line 220
    .line 221
    int-to-long v3, v2

    .line 222
    invoke-static {v3, v4, v13, v14, v6}, Lkotlin/text/HexExtensionsKt;->wholeElementsPerSet(JJI)J

    .line 223
    .line 224
    .line 225
    move-result-wide v19

    .line 226
    const-wide/16 v21, 0x1

    .line 227
    .line 228
    add-long v13, v13, v21

    .line 229
    .line 230
    mul-long v13, v13, v19

    .line 231
    .line 232
    sub-long/2addr v3, v13

    .line 233
    invoke-static {v3, v4, v11, v12, v9}, Lkotlin/text/HexExtensionsKt;->wholeElementsPerSet(JJI)J

    .line 234
    .line 235
    .line 236
    move-result-wide v13

    .line 237
    move-wide/from16 v21, v11

    .line 238
    .line 239
    int-to-long v10, v9

    .line 240
    add-long v10, v21, v10

    .line 241
    .line 242
    mul-long v10, v10, v13

    .line 243
    .line 244
    sub-long/2addr v3, v10

    .line 245
    const/4 v15, 0x0

    .line 246
    invoke-static {v3, v4, v7, v8, v15}, Lkotlin/text/HexExtensionsKt;->wholeElementsPerSet(JJI)J

    .line 247
    .line 248
    .line 249
    move-result-wide v10

    .line 250
    add-long v7, v7, v17

    .line 251
    .line 252
    mul-long v7, v7, v10

    .line 253
    .line 254
    sub-long/2addr v3, v7

    .line 255
    const-wide/16 v7, 0x0

    .line 256
    .line 257
    cmp-long v12, v3, v7

    .line 258
    .line 259
    if-lez v12, :cond_b

    .line 260
    .line 261
    const/4 v3, 0x1

    .line 262
    :goto_7
    const v5, 0x7fffffff

    .line 263
    .line 264
    .line 265
    goto :goto_8

    .line 266
    :cond_b
    const/4 v3, 0x0

    .line 267
    goto :goto_7

    .line 268
    :goto_8
    int-to-long v7, v5

    .line 269
    mul-long v19, v19, v7

    .line 270
    .line 271
    mul-long v13, v13, v7

    .line 272
    .line 273
    add-long v13, v13, v19

    .line 274
    .line 275
    add-long/2addr v13, v10

    .line 276
    int-to-long v3, v3

    .line 277
    add-long/2addr v13, v3

    .line 278
    long-to-int v3, v13

    .line 279
    new-array v4, v3, [B

    .line 280
    .line 281
    const/4 v7, 0x0

    .line 282
    const/4 v8, 0x0

    .line 283
    const/4 v10, 0x0

    .line 284
    const/4 v11, 0x0

    .line 285
    :goto_9
    if-ge v7, v2, :cond_14

    .line 286
    .line 287
    if-ne v10, v5, :cond_f

    .line 288
    .line 289
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 290
    .line 291
    .line 292
    move-result v10

    .line 293
    const/16 v11, 0xd

    .line 294
    .line 295
    const/16 v12, 0xa

    .line 296
    .line 297
    if-ne v10, v11, :cond_d

    .line 298
    .line 299
    add-int/lit8 v10, v7, 0x1

    .line 300
    .line 301
    if-ge v10, v2, :cond_c

    .line 302
    .line 303
    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    .line 304
    .line 305
    .line 306
    move-result v11

    .line 307
    if-ne v11, v12, :cond_c

    .line 308
    .line 309
    add-int/lit8 v7, v7, 0x2

    .line 310
    .line 311
    goto :goto_a

    .line 312
    :cond_c
    move v7, v10

    .line 313
    goto :goto_a

    .line 314
    :cond_d
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 315
    .line 316
    .line 317
    move-result v10

    .line 318
    if-ne v10, v12, :cond_e

    .line 319
    .line 320
    add-int/lit8 v7, v7, 0x1

    .line 321
    .line 322
    :goto_a
    const v5, 0x7fffffff

    .line 323
    .line 324
    .line 325
    const/4 v10, 0x0

    .line 326
    :goto_b
    const/4 v11, 0x0

    .line 327
    goto :goto_d

    .line 328
    :cond_e
    new-instance v1, Ljava/lang/NumberFormatException;

    .line 329
    .line 330
    const-string v2, "Expected a new line at index "

    .line 331
    .line 332
    const-string v3, ", but was "

    .line 333
    .line 334
    invoke-static {v7, v2, v3}, Lׅ/hw1;->C(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 339
    .line 340
    .line 341
    move-result v0

    .line 342
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-direct {v1, v0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    throw v1

    .line 353
    :cond_f
    if-ne v11, v5, :cond_12

    .line 354
    .line 355
    const/4 v11, 0x0

    .line 356
    :goto_c
    if-ge v11, v9, :cond_11

    .line 357
    .line 358
    const-string v12, "  "

    .line 359
    .line 360
    invoke-virtual {v12, v11}, Ljava/lang/String;->charAt(I)C

    .line 361
    .line 362
    .line 363
    move-result v13

    .line 364
    add-int v14, v7, v11

    .line 365
    .line 366
    invoke-virtual {v0, v14}, Ljava/lang/String;->charAt(I)C

    .line 367
    .line 368
    .line 369
    move-result v14

    .line 370
    invoke-static {v13, v14, v1}, Lkotlin/text/CharsKt;->equals(CCZ)Z

    .line 371
    .line 372
    .line 373
    move-result v13

    .line 374
    if-eqz v13, :cond_10

    .line 375
    .line 376
    add-int/lit8 v11, v11, 0x1

    .line 377
    .line 378
    goto :goto_c

    .line 379
    :cond_10
    const-string v1, "group separator"

    .line 380
    .line 381
    invoke-static {v7, v2, v0, v12, v1}, Lkotlin/text/HexExtensionsKt;->throwNotContainedAt(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    throw v16

    .line 385
    :cond_11
    add-int/2addr v7, v9

    .line 386
    goto :goto_b

    .line 387
    :cond_12
    :goto_d
    add-int/2addr v10, v6

    .line 388
    add-int/2addr v11, v6

    .line 389
    add-int/lit8 v12, v2, -0x2

    .line 390
    .line 391
    if-lt v12, v7, :cond_13

    .line 392
    .line 393
    add-int/lit8 v12, v8, 0x1

    .line 394
    .line 395
    invoke-static {v7, v0}, Lkotlin/text/HexExtensionsKt;->parseByteAt(ILjava/lang/String;)B

    .line 396
    .line 397
    .line 398
    move-result v13

    .line 399
    aput-byte v13, v4, v8

    .line 400
    .line 401
    add-int/lit8 v7, v7, 0x2

    .line 402
    .line 403
    move v8, v12

    .line 404
    goto :goto_9

    .line 405
    :cond_13
    invoke-virtual {v0, v7, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    new-instance v1, Ljava/lang/NumberFormatException;

    .line 410
    .line 411
    new-instance v3, Ljava/lang/StringBuilder;

    .line 412
    .line 413
    const-string v4, "Expected exactly 2 hexadecimal digits at index "

    .line 414
    .line 415
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    const-string v4, ", but was \""

    .line 422
    .line 423
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    const-string v0, "\" of length "

    .line 430
    .line 431
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    sub-int/2addr v2, v7

    .line 435
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    invoke-direct {v1, v0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    throw v1

    .line 446
    :cond_14
    if-ne v8, v3, :cond_15

    .line 447
    .line 448
    return-object v4

    .line 449
    :cond_15
    invoke-static {v4, v8}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    return-object v0

    .line 454
    :cond_16
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 455
    .line 456
    const-string v1, "Failed requirement."

    .line 457
    .line 458
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    throw v0
.end method

.method private static final parseByteAt(ILjava/lang/String;)B
    .locals 5

    .line 1
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    ushr-int/lit8 v1, v0, 0x8

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    sget-object v1, Lkotlin/text/HexExtensionsKt;->HEX_DIGITS_TO_DECIMAL:[I

    .line 11
    .line 12
    aget v0, v1, v0

    .line 13
    .line 14
    if-ltz v0, :cond_1

    .line 15
    .line 16
    add-int/lit8 p0, p0, 0x1

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    ushr-int/lit8 v4, v3, 0x8

    .line 23
    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    aget v1, v1, v3

    .line 27
    .line 28
    if-ltz v1, :cond_0

    .line 29
    .line 30
    shl-int/lit8 p0, v0, 0x4

    .line 31
    .line 32
    or-int/2addr p0, v1

    .line 33
    int-to-byte p0, p0

    .line 34
    return p0

    .line 35
    :cond_0
    invoke-static {p0, p1}, Lkotlin/text/HexExtensionsKt;->throwInvalidDigitAt(ILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v2

    .line 39
    :cond_1
    invoke-static {p0, p1}, Lkotlin/text/HexExtensionsKt;->throwInvalidDigitAt(ILjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v2
.end method

.method private static final throwInvalidDigitAt(ILjava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 2
    .line 3
    const-string v1, "Expected a hexadecimal digit at index "

    .line 4
    .line 5
    const-string v2, ", but was "

    .line 6
    .line 7
    invoke-static {p0, v1, v2}, Lׅ/hw1;->C(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v0, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method private static final throwNotContainedAt(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p0

    .line 6
    if-le v0, p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move p1, v0

    .line 10
    :goto_0
    invoke-virtual {p2, p0, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance p2, Ljava/lang/NumberFormatException;

    .line 15
    .line 16
    const-string v0, " \""

    .line 17
    .line 18
    const-string v1, "\" at index "

    .line 19
    .line 20
    const-string v2, "Expected "

    .line 21
    .line 22
    invoke-static {v2, p4, v0, p3, v1}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p0, ", but was "

    .line 30
    .line 31
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {p2, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p2
.end method

.method public static final toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;
    .locals 10

    const-string v0, "format"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lkotlin/text/HexFormat;->getUpperCase()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "0123456789ABCDEF"

    goto :goto_0

    :cond_0
    const-string v0, "0123456789abcdef"

    .line 2
    :goto_0
    invoke-virtual {p1}, Lkotlin/text/HexFormat;->getNumber()Lkotlin/text/HexFormat$NumberHexFormat;

    move-result-object p1

    .line 3
    invoke-virtual {p1}, Lkotlin/text/HexFormat$NumberHexFormat;->isDigitsOnlyAndNoPadding$kotlin_stdlib()Z

    move-result v1

    if-eqz v1, :cond_3

    shr-int/lit8 v1, p0, 0x1c

    and-int/lit8 v1, v1, 0xf

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    shr-int/lit8 v2, p0, 0x18

    and-int/lit8 v2, v2, 0xf

    .line 5
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    shr-int/lit8 v3, p0, 0x14

    and-int/lit8 v3, v3, 0xf

    .line 6
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    shr-int/lit8 v4, p0, 0x10

    and-int/lit8 v4, v4, 0xf

    .line 7
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    shr-int/lit8 v5, p0, 0xc

    and-int/lit8 v5, v5, 0xf

    .line 8
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    shr-int/lit8 v6, p0, 0x8

    and-int/lit8 v6, v6, 0xf

    .line 9
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    shr-int/lit8 v7, p0, 0x4

    and-int/lit8 v7, v7, 0xf

    .line 10
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    and-int/lit8 v8, p0, 0xf

    .line 11
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v8, 0x8

    new-array v8, v8, [C

    const/4 v9, 0x0

    aput-char v1, v8, v9

    const/4 v1, 0x1

    aput-char v2, v8, v1

    const/4 v1, 0x2

    aput-char v3, v8, v1

    const/4 v2, 0x3

    aput-char v4, v8, v2

    const/4 v2, 0x4

    aput-char v5, v8, v2

    const/4 v2, 0x5

    aput-char v6, v8, v2

    const/4 v2, 0x6

    aput-char v7, v8, v2

    const/4 v2, 0x7

    aput-char v0, v8, v2

    .line 12
    invoke-virtual {p1}, Lkotlin/text/HexFormat$NumberHexFormat;->getRemoveLeadingZeros()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result p0

    shr-int/2addr p0, v1

    if-le p0, v2, :cond_1

    goto :goto_1

    :cond_1
    move v2, p0

    :goto_1
    const/4 p0, 0x0

    invoke-static {v8, v2, v9, v1, p0}, Lkotlin/text/StringsKt__StringsJVMKt;->concatToString$default([CIIILjava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 14
    :cond_2
    invoke-static {v8}, Lkotlin/text/StringsKt__StringsJVMKt;->concatToString([C)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_3
    int-to-long v1, p0

    const/16 p0, 0x20

    .line 15
    invoke-static {v1, v2, p1, v0, p0}, Lkotlin/text/HexExtensionsKt;->toHexStringImpl(JLkotlin/text/HexFormat$NumberHexFormat;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final toHexString(JLkotlin/text/HexFormat;)Ljava/lang/String;
    .locals 26

    move-wide/from16 v0, p0

    const-string v2, "format"

    move-object/from16 v3, p2

    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {v3}, Lkotlin/text/HexFormat;->getUpperCase()Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v2, "0123456789ABCDEF"

    goto :goto_0

    :cond_0
    const-string v2, "0123456789abcdef"

    .line 17
    :goto_0
    invoke-virtual {v3}, Lkotlin/text/HexFormat;->getNumber()Lkotlin/text/HexFormat$NumberHexFormat;

    move-result-object v3

    .line 18
    invoke-virtual {v3}, Lkotlin/text/HexFormat$NumberHexFormat;->isDigitsOnlyAndNoPadding$kotlin_stdlib()Z

    move-result v4

    if-eqz v4, :cond_3

    const/16 v4, 0x3c

    shr-long v4, v0, v4

    const-wide/16 v6, 0xf

    and-long/2addr v4, v6

    long-to-int v5, v4

    .line 19
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x38

    shr-long v8, v0, v5

    and-long/2addr v8, v6

    long-to-int v5, v8

    .line 20
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v8, 0x34

    shr-long v8, v0, v8

    and-long/2addr v8, v6

    long-to-int v9, v8

    .line 21
    invoke-virtual {v2, v9}, Ljava/lang/String;->charAt(I)C

    move-result v8

    const/16 v9, 0x30

    shr-long v9, v0, v9

    and-long/2addr v9, v6

    long-to-int v10, v9

    .line 22
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v9

    const/16 v10, 0x2c

    shr-long v10, v0, v10

    and-long/2addr v10, v6

    long-to-int v11, v10

    .line 23
    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    move-result v10

    const/16 v11, 0x28

    shr-long v11, v0, v11

    and-long/2addr v11, v6

    long-to-int v12, v11

    .line 24
    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    move-result v11

    const/16 v12, 0x24

    shr-long v12, v0, v12

    and-long/2addr v12, v6

    long-to-int v13, v12

    .line 25
    invoke-virtual {v2, v13}, Ljava/lang/String;->charAt(I)C

    move-result v12

    const/16 v13, 0x20

    shr-long v13, v0, v13

    and-long/2addr v13, v6

    long-to-int v14, v13

    .line 26
    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    move-result v13

    const/16 v14, 0x1c

    shr-long v14, v0, v14

    and-long/2addr v14, v6

    long-to-int v15, v14

    .line 27
    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    move-result v14

    const/16 v15, 0x18

    shr-long v15, v0, v15

    move-wide/from16 v17, v6

    and-long v6, v15, v17

    long-to-int v7, v6

    .line 28
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v6

    const/16 v7, 0x14

    shr-long v15, v0, v7

    move/from16 p2, v4

    move v7, v5

    and-long v4, v15, v17

    long-to-int v5, v4

    .line 29
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x10

    shr-long v15, v0, v5

    move/from16 v19, v6

    and-long v5, v15, v17

    long-to-int v6, v5

    .line 30
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0xc

    shr-long v15, v0, v6

    move/from16 v20, v7

    const/16 v21, 0xc

    and-long v6, v15, v17

    long-to-int v7, v6

    .line 31
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v6

    const/16 v7, 0x8

    shr-long v15, v0, v7

    move/from16 v22, v8

    const/16 v23, 0x8

    and-long v7, v15, v17

    long-to-int v8, v7

    .line 32
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    move-result v7

    const/4 v8, 0x4

    shr-long v15, v0, v8

    move/from16 v24, v9

    const/16 v25, 0x4

    and-long v8, v15, v17

    long-to-int v9, v8

    .line 33
    invoke-virtual {v2, v9}, Ljava/lang/String;->charAt(I)C

    move-result v8

    move v9, v4

    move v15, v5

    and-long v4, v0, v17

    long-to-int v5, v4

    .line 34
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x10

    new-array v4, v4, [C

    const/4 v5, 0x0

    aput-char p2, v4, v5

    const/16 v16, 0x1

    aput-char v20, v4, v16

    const/4 v5, 0x2

    aput-char v22, v4, v5

    const/16 v16, 0x3

    aput-char v24, v4, v16

    aput-char v10, v4, v25

    const/4 v10, 0x5

    aput-char v11, v4, v10

    const/4 v10, 0x6

    aput-char v12, v4, v10

    const/4 v10, 0x7

    aput-char v13, v4, v10

    aput-char v14, v4, v23

    const/16 v10, 0x9

    aput-char v19, v4, v10

    const/16 v10, 0xa

    aput-char v9, v4, v10

    const/16 v9, 0xb

    aput-char v15, v4, v9

    aput-char v6, v4, v21

    const/16 v6, 0xd

    aput-char v7, v4, v6

    const/16 v6, 0xe

    aput-char v8, v4, v6

    const/16 v6, 0xf

    aput-char v2, v4, v6

    .line 35
    invoke-virtual {v3}, Lkotlin/text/HexFormat$NumberHexFormat;->getRemoveLeadingZeros()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 36
    invoke-static {v0, v1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v0

    shr-int/2addr v0, v5

    if-le v0, v6, :cond_1

    goto :goto_1

    :cond_1
    move v6, v0

    :goto_1
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {v4, v6, v1, v5, v0}, Lkotlin/text/StringsKt__StringsJVMKt;->concatToString$default([CIIILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    .line 37
    :cond_2
    invoke-static {v4}, Lkotlin/text/StringsKt__StringsJVMKt;->concatToString([C)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_3
    const/16 v4, 0x40

    .line 38
    invoke-static {v0, v1, v3, v2, v4}, Lkotlin/text/HexExtensionsKt;->toHexStringImpl(JLkotlin/text/HexFormat$NumberHexFormat;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static final toHexStringImpl(JLkotlin/text/HexFormat$NumberHexFormat;Ljava/lang/String;I)Ljava/lang/String;
    .locals 16

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    shr-int/lit8 v1, p4, 0x2

    .line 4
    .line 5
    invoke-virtual/range {p2 .. p2}, Lkotlin/text/HexFormat$NumberHexFormat;->getMinLength()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    sub-int v3, v2, v1

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-gez v3, :cond_0

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    :cond_0
    invoke-virtual/range {p2 .. p2}, Lkotlin/text/HexFormat$NumberHexFormat;->getPrefix()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    invoke-virtual/range {p2 .. p2}, Lkotlin/text/HexFormat$NumberHexFormat;->getSuffix()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    invoke-virtual/range {p2 .. p2}, Lkotlin/text/HexFormat$NumberHexFormat;->getRemoveLeadingZeros()Z

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    int-to-long v8, v8

    .line 32
    int-to-long v10, v3

    .line 33
    add-long/2addr v8, v10

    .line 34
    int-to-long v10, v1

    .line 35
    add-long/2addr v8, v10

    .line 36
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    int-to-long v10, v10

    .line 41
    add-long/2addr v8, v10

    .line 42
    const/4 v10, 0x1

    .line 43
    const-wide/16 v11, 0x0

    .line 44
    .line 45
    cmp-long v13, v11, v8

    .line 46
    .line 47
    if-gtz v13, :cond_a

    .line 48
    .line 49
    const-wide/32 v13, 0x7fffffff

    .line 50
    .line 51
    .line 52
    cmp-long v15, v8, v13

    .line 53
    .line 54
    if-gtz v15, :cond_a

    .line 55
    .line 56
    long-to-int v9, v8

    .line 57
    new-array v8, v9, [C

    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v11

    .line 63
    if-eqz v11, :cond_2

    .line 64
    .line 65
    if-eq v11, v10, :cond_1

    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v11

    .line 71
    invoke-virtual {v5, v4, v11, v8, v4}, Ljava/lang/String;->getChars(II[CI)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 76
    .line 77
    .line 78
    move-result v11

    .line 79
    aput-char v11, v8, v4

    .line 80
    .line 81
    :cond_2
    :goto_0
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-lez v3, :cond_3

    .line 86
    .line 87
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 88
    .line 89
    .line 90
    move-result v11

    .line 91
    add-int/2addr v3, v5

    .line 92
    invoke-static {v8, v5, v3, v11}, Ljava/util/Arrays;->fill([CIIC)V

    .line 93
    .line 94
    .line 95
    move v5, v3

    .line 96
    :cond_3
    move/from16 v3, p4

    .line 97
    .line 98
    const/4 v11, 0x0

    .line 99
    :goto_1
    if-ge v11, v1, :cond_6

    .line 100
    .line 101
    add-int/lit8 v3, v3, -0x4

    .line 102
    .line 103
    shr-long v12, p0, v3

    .line 104
    .line 105
    const-wide/16 v14, 0xf

    .line 106
    .line 107
    and-long/2addr v12, v14

    .line 108
    long-to-int v13, v12

    .line 109
    if-eqz v7, :cond_4

    .line 110
    .line 111
    if-nez v13, :cond_4

    .line 112
    .line 113
    shr-int/lit8 v7, v3, 0x2

    .line 114
    .line 115
    if-lt v7, v2, :cond_4

    .line 116
    .line 117
    const/4 v7, 0x1

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    const/4 v7, 0x0

    .line 120
    :goto_2
    if-nez v7, :cond_5

    .line 121
    .line 122
    add-int/lit8 v12, v5, 0x1

    .line 123
    .line 124
    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    .line 125
    .line 126
    .line 127
    move-result v13

    .line 128
    aput-char v13, v8, v5

    .line 129
    .line 130
    move v5, v12

    .line 131
    :cond_5
    add-int/lit8 v11, v11, 0x1

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_8

    .line 139
    .line 140
    if-eq v0, v10, :cond_7

    .line 141
    .line 142
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    invoke-virtual {v6, v4, v0, v8, v5}, Ljava/lang/String;->getChars(II[CI)V

    .line 147
    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_7
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    aput-char v0, v8, v5

    .line 155
    .line 156
    :cond_8
    :goto_3
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    add-int/2addr v0, v5

    .line 161
    if-ne v0, v9, :cond_9

    .line 162
    .line 163
    invoke-static {v8}, Lkotlin/text/StringsKt__StringsJVMKt;->concatToString([C)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    return-object v0

    .line 168
    :cond_9
    const/4 v1, 0x0

    .line 169
    invoke-static {v8, v4, v0, v10, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->concatToString$default([CIIILjava/lang/Object;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    return-object v0

    .line 174
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 175
    .line 176
    new-instance v1, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    const-string v2, "The resulting string length is too big: "

    .line 179
    .line 180
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    const/16 v2, 0xa

    .line 184
    .line 185
    cmp-long v3, v8, v11

    .line 186
    .line 187
    if-gez v3, :cond_c

    .line 188
    .line 189
    ushr-long v3, v8, v10

    .line 190
    .line 191
    int-to-long v5, v2

    .line 192
    div-long/2addr v3, v5

    .line 193
    shl-long/2addr v3, v10

    .line 194
    mul-long v10, v3, v5

    .line 195
    .line 196
    sub-long/2addr v8, v10

    .line 197
    cmp-long v7, v8, v5

    .line 198
    .line 199
    if-ltz v7, :cond_b

    .line 200
    .line 201
    sub-long/2addr v8, v5

    .line 202
    const-wide/16 v5, 0x1

    .line 203
    .line 204
    add-long/2addr v3, v5

    .line 205
    :cond_b
    invoke-static {v2}, Lkotlin/text/CharsKt;->В(I)V

    .line 206
    .line 207
    .line 208
    invoke-static {v3, v4, v2}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    invoke-static {v2}, Lkotlin/text/CharsKt;->В(I)V

    .line 213
    .line 214
    .line 215
    invoke-static {v8, v9, v2}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    goto :goto_4

    .line 224
    :cond_c
    invoke-static {v2}, Lkotlin/text/CharsKt;->В(I)V

    .line 225
    .line 226
    .line 227
    invoke-static {v8, v9, v2}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    :goto_4
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw v0
.end method

.method private static final wholeElementsPerSet(JJI)J
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p0, v0

    .line 4
    .line 5
    if-lez v2, :cond_1

    .line 6
    .line 7
    cmp-long v2, p2, v0

    .line 8
    .line 9
    if-gtz v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    int-to-long v0, p4

    .line 13
    add-long/2addr p0, v0

    .line 14
    add-long/2addr p2, v0

    .line 15
    div-long/2addr p0, p2

    .line 16
    return-wide p0

    .line 17
    :cond_1
    :goto_0
    return-wide v0
.end method
