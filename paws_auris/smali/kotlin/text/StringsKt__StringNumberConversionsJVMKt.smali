.class abstract Lkotlin/text/StringsKt__StringNumberConversionsJVMKt;
.super Lkotlin/text/StringsKt__StringBuilderKt;
.source "_"


# direct methods
.method private static final isValidBigDecimal$StringsKt__StringNumberConversionsJVMKt(Ljava/lang/String;)Z
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_6

    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/16 v2, 0x2b

    .line 15
    .line 16
    const/16 v3, 0x2d

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    if-eq v0, v3, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-ne v0, v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 31
    :goto_1
    move v5, v0

    .line 32
    :goto_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-ge v5, v6, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    invoke-static {v6}, Ljava/lang/Character;->isDigit(C)Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_3

    .line 47
    .line 48
    add-int/lit8 v5, v5, 0x1

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-ne v5, v6, :cond_4

    .line 56
    .line 57
    sub-int/2addr v5, v0

    .line 58
    if-lez v5, :cond_e

    .line 59
    .line 60
    goto/16 :goto_5

    .line 61
    .line 62
    :cond_4
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    const/16 v7, 0x2e

    .line 67
    .line 68
    if-ne v6, v7, :cond_6

    .line 69
    .line 70
    add-int/lit8 v5, v5, 0x1

    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-ne v5, v6, :cond_5

    .line 77
    .line 78
    sub-int/2addr v5, v0

    .line 79
    if-le v5, v4, :cond_e

    .line 80
    .line 81
    goto :goto_5

    .line 82
    :cond_5
    :goto_3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-ge v5, v0, :cond_6

    .line 87
    .line 88
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-static {v0}, Ljava/lang/Character;->isDigit(C)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_6

    .line 97
    .line 98
    add-int/lit8 v5, v5, 0x1

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_6
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-ne v5, v0, :cond_7

    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_7
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    const/16 v6, 0x65

    .line 113
    .line 114
    if-eq v0, v6, :cond_8

    .line 115
    .line 116
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    const/16 v6, 0x45

    .line 121
    .line 122
    if-eq v0, v6, :cond_8

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_8
    add-int/lit8 v0, v5, 0x1

    .line 126
    .line 127
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    if-ne v0, v6, :cond_9

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_9
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-eq v6, v2, :cond_a

    .line 139
    .line 140
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-ne v2, v3, :cond_b

    .line 145
    .line 146
    :cond_a
    add-int/lit8 v0, v5, 0x2

    .line 147
    .line 148
    :cond_b
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-ne v0, v2, :cond_c

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_c
    :goto_4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    if-ge v0, v2, :cond_d

    .line 160
    .line 161
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    invoke-static {v2}, Ljava/lang/Character;->isDigit(C)Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-eqz v2, :cond_d

    .line 170
    .line 171
    add-int/lit8 v0, v0, 0x1

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_d
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 175
    .line 176
    .line 177
    move-result p0

    .line 178
    if-ne v0, p0, :cond_e

    .line 179
    .line 180
    :goto_5
    return v4

    .line 181
    :cond_e
    :goto_6
    return v1
.end method

.method private static final isValidFloat$StringsKt__StringNumberConversionsJVMKt(Ljava/lang/String;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    sub-int/2addr v1, v2

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    :goto_0
    const/16 v5, 0x20

    .line 12
    .line 13
    if-gt v4, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    if-gt v6, v5, :cond_0

    .line 20
    .line 21
    add-int/lit8 v4, v4, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    if-le v4, v1, :cond_1

    .line 25
    .line 26
    goto/16 :goto_14

    .line 27
    .line 28
    :cond_1
    :goto_1
    if-le v1, v4, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-gt v6, v5, :cond_2

    .line 35
    .line 36
    add-int/lit8 v1, v1, -0x1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    const/16 v7, 0x2d

    .line 44
    .line 45
    const/16 v8, 0x2b

    .line 46
    .line 47
    if-eq v6, v8, :cond_3

    .line 48
    .line 49
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-ne v6, v7, :cond_4

    .line 54
    .line 55
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 56
    .line 57
    :cond_4
    if-le v4, v1, :cond_5

    .line 58
    .line 59
    goto/16 :goto_14

    .line 60
    .line 61
    :cond_5
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    const/16 v9, 0x2e

    .line 66
    .line 67
    const/16 v10, 0xa

    .line 68
    .line 69
    const/16 v11, 0x30

    .line 70
    .line 71
    const v12, 0xffff

    .line 72
    .line 73
    .line 74
    const/4 v13, -0x1

    .line 75
    if-ne v6, v11, :cond_13

    .line 76
    .line 77
    add-int/lit8 v6, v4, 0x1

    .line 78
    .line 79
    if-le v6, v1, :cond_6

    .line 80
    .line 81
    const/16 v17, 0x1

    .line 82
    .line 83
    goto/16 :goto_13

    .line 84
    .line 85
    :cond_6
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    or-int/2addr v6, v5

    .line 90
    const/16 v14, 0x78

    .line 91
    .line 92
    if-ne v6, v14, :cond_13

    .line 93
    .line 94
    add-int/lit8 v4, v4, 0x2

    .line 95
    .line 96
    move v6, v4

    .line 97
    :goto_2
    const/4 v14, 0x6

    .line 98
    if-gt v6, v1, :cond_8

    .line 99
    .line 100
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 101
    .line 102
    .line 103
    move-result v15

    .line 104
    add-int/lit8 v16, v15, -0x30

    .line 105
    .line 106
    const/16 v17, 0x1

    .line 107
    .line 108
    and-int v2, v16, v12

    .line 109
    .line 110
    if-ge v2, v10, :cond_7

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_7
    or-int/lit8 v2, v15, 0x20

    .line 114
    .line 115
    add-int/lit8 v2, v2, -0x61

    .line 116
    .line 117
    and-int/2addr v2, v12

    .line 118
    if-ge v2, v14, :cond_9

    .line 119
    .line 120
    :goto_3
    add-int/lit8 v6, v6, 0x1

    .line 121
    .line 122
    const/4 v2, 0x1

    .line 123
    goto :goto_2

    .line 124
    :cond_8
    const/16 v17, 0x1

    .line 125
    .line 126
    :cond_9
    if-eq v4, v6, :cond_a

    .line 127
    .line 128
    const/4 v2, 0x1

    .line 129
    goto :goto_4

    .line 130
    :cond_a
    const/4 v2, 0x0

    .line 131
    :goto_4
    if-le v6, v1, :cond_b

    .line 132
    .line 133
    const/4 v4, -0x1

    .line 134
    const/16 v18, 0x20

    .line 135
    .line 136
    goto :goto_9

    .line 137
    :cond_b
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    if-ne v4, v9, :cond_10

    .line 142
    .line 143
    add-int/lit8 v6, v6, 0x1

    .line 144
    .line 145
    move v4, v6

    .line 146
    :goto_5
    if-gt v4, v1, :cond_d

    .line 147
    .line 148
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 149
    .line 150
    .line 151
    move-result v15

    .line 152
    add-int/lit8 v16, v15, -0x30

    .line 153
    .line 154
    const/16 v18, 0x20

    .line 155
    .line 156
    and-int v5, v16, v12

    .line 157
    .line 158
    if-ge v5, v10, :cond_c

    .line 159
    .line 160
    goto :goto_6

    .line 161
    :cond_c
    or-int/lit8 v5, v15, 0x20

    .line 162
    .line 163
    add-int/lit8 v5, v5, -0x61

    .line 164
    .line 165
    and-int/2addr v5, v12

    .line 166
    if-ge v5, v14, :cond_e

    .line 167
    .line 168
    :goto_6
    add-int/lit8 v4, v4, 0x1

    .line 169
    .line 170
    const/16 v5, 0x20

    .line 171
    .line 172
    goto :goto_5

    .line 173
    :cond_d
    const/16 v18, 0x20

    .line 174
    .line 175
    :cond_e
    if-eq v6, v4, :cond_f

    .line 176
    .line 177
    const/4 v5, 0x1

    .line 178
    goto :goto_7

    .line 179
    :cond_f
    const/4 v5, 0x0

    .line 180
    :goto_7
    move v6, v4

    .line 181
    goto :goto_8

    .line 182
    :cond_10
    const/16 v18, 0x20

    .line 183
    .line 184
    const/4 v5, 0x0

    .line 185
    :goto_8
    if-nez v2, :cond_11

    .line 186
    .line 187
    if-nez v5, :cond_11

    .line 188
    .line 189
    const/4 v4, -0x1

    .line 190
    goto :goto_9

    .line 191
    :cond_11
    move v4, v6

    .line 192
    :goto_9
    if-eq v4, v13, :cond_2a

    .line 193
    .line 194
    if-le v4, v1, :cond_12

    .line 195
    .line 196
    goto/16 :goto_14

    .line 197
    .line 198
    :cond_12
    const/4 v2, 0x1

    .line 199
    goto :goto_a

    .line 200
    :cond_13
    const/16 v17, 0x1

    .line 201
    .line 202
    const/16 v18, 0x20

    .line 203
    .line 204
    const/4 v2, 0x0

    .line 205
    :goto_a
    if-nez v2, :cond_20

    .line 206
    .line 207
    move v5, v4

    .line 208
    :goto_b
    if-gt v5, v1, :cond_14

    .line 209
    .line 210
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    sub-int/2addr v6, v11

    .line 215
    and-int/2addr v6, v12

    .line 216
    if-ge v6, v10, :cond_14

    .line 217
    .line 218
    add-int/lit8 v5, v5, 0x1

    .line 219
    .line 220
    goto :goto_b

    .line 221
    :cond_14
    if-eq v4, v5, :cond_15

    .line 222
    .line 223
    const/4 v4, 0x1

    .line 224
    goto :goto_c

    .line 225
    :cond_15
    const/4 v4, 0x0

    .line 226
    :goto_c
    if-le v5, v1, :cond_16

    .line 227
    .line 228
    move v4, v5

    .line 229
    goto :goto_10

    .line 230
    :cond_16
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 231
    .line 232
    .line 233
    move-result v6

    .line 234
    if-ne v6, v9, :cond_18

    .line 235
    .line 236
    add-int/lit8 v5, v5, 0x1

    .line 237
    .line 238
    move v6, v5

    .line 239
    :goto_d
    if-gt v6, v1, :cond_17

    .line 240
    .line 241
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 242
    .line 243
    .line 244
    move-result v9

    .line 245
    sub-int/2addr v9, v11

    .line 246
    and-int/2addr v9, v12

    .line 247
    if-ge v9, v10, :cond_17

    .line 248
    .line 249
    add-int/lit8 v6, v6, 0x1

    .line 250
    .line 251
    goto :goto_d

    .line 252
    :cond_17
    if-eq v5, v6, :cond_19

    .line 253
    .line 254
    const/4 v5, 0x1

    .line 255
    goto :goto_e

    .line 256
    :cond_18
    move v6, v5

    .line 257
    :cond_19
    const/4 v5, 0x0

    .line 258
    :goto_e
    if-nez v4, :cond_1e

    .line 259
    .line 260
    if-nez v5, :cond_1e

    .line 261
    .line 262
    add-int/lit8 v4, v6, 0x2

    .line 263
    .line 264
    if-ne v1, v4, :cond_1a

    .line 265
    .line 266
    const-string v4, "NaN"

    .line 267
    .line 268
    goto :goto_f

    .line 269
    :cond_1a
    add-int/lit8 v4, v6, 0x7

    .line 270
    .line 271
    if-ne v1, v4, :cond_1b

    .line 272
    .line 273
    const-string v4, "Infinity"

    .line 274
    .line 275
    goto :goto_f

    .line 276
    :cond_1b
    const/4 v4, 0x0

    .line 277
    :goto_f
    if-nez v4, :cond_1d

    .line 278
    .line 279
    :cond_1c
    const/4 v4, -0x1

    .line 280
    goto :goto_10

    .line 281
    :cond_1d
    invoke-static {v0, v4, v6, v3}, Lkotlin/text/StringsKt__StringsKt;->indexOf(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I

    .line 282
    .line 283
    .line 284
    move-result v4

    .line 285
    if-ne v4, v6, :cond_1c

    .line 286
    .line 287
    add-int/lit8 v4, v1, 0x1

    .line 288
    .line 289
    goto :goto_10

    .line 290
    :cond_1e
    move v4, v6

    .line 291
    :goto_10
    if-ne v4, v13, :cond_1f

    .line 292
    .line 293
    goto :goto_14

    .line 294
    :cond_1f
    if-le v4, v1, :cond_20

    .line 295
    .line 296
    goto :goto_13

    .line 297
    :cond_20
    add-int/lit8 v5, v4, 0x1

    .line 298
    .line 299
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 300
    .line 301
    .line 302
    move-result v6

    .line 303
    or-int/lit8 v6, v6, 0x20

    .line 304
    .line 305
    if-eqz v2, :cond_21

    .line 306
    .line 307
    const/16 v9, 0x70

    .line 308
    .line 309
    goto :goto_11

    .line 310
    :cond_21
    const/16 v9, 0x65

    .line 311
    .line 312
    :goto_11
    const/16 v13, 0x64

    .line 313
    .line 314
    const/16 v14, 0x66

    .line 315
    .line 316
    if-eq v6, v9, :cond_23

    .line 317
    .line 318
    if-nez v2, :cond_2a

    .line 319
    .line 320
    if-eq v6, v14, :cond_22

    .line 321
    .line 322
    if-ne v6, v13, :cond_2a

    .line 323
    .line 324
    :cond_22
    if-le v5, v1, :cond_2a

    .line 325
    .line 326
    goto :goto_13

    .line 327
    :cond_23
    if-le v5, v1, :cond_24

    .line 328
    .line 329
    goto :goto_14

    .line 330
    :cond_24
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    if-eq v2, v8, :cond_25

    .line 335
    .line 336
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    if-ne v2, v7, :cond_26

    .line 341
    .line 342
    :cond_25
    add-int/lit8 v5, v4, 0x2

    .line 343
    .line 344
    if-le v5, v1, :cond_26

    .line 345
    .line 346
    goto :goto_14

    .line 347
    :cond_26
    :goto_12
    if-gt v5, v1, :cond_27

    .line 348
    .line 349
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 350
    .line 351
    .line 352
    move-result v2

    .line 353
    sub-int/2addr v2, v11

    .line 354
    and-int/2addr v2, v12

    .line 355
    if-ge v2, v10, :cond_27

    .line 356
    .line 357
    add-int/lit8 v5, v5, 0x1

    .line 358
    .line 359
    goto :goto_12

    .line 360
    :cond_27
    if-le v5, v1, :cond_28

    .line 361
    .line 362
    goto :goto_13

    .line 363
    :cond_28
    if-ne v5, v1, :cond_2a

    .line 364
    .line 365
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    or-int/lit8 v0, v0, 0x20

    .line 370
    .line 371
    if-eq v0, v14, :cond_29

    .line 372
    .line 373
    if-ne v0, v13, :cond_2a

    .line 374
    .line 375
    :cond_29
    :goto_13
    return v17

    .line 376
    :cond_2a
    :goto_14
    return v3
.end method

.method public static final toBigDecimalOrNull(Ljava/lang/String;)Ljava/math/BigDecimal;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    :try_start_0
    invoke-static {p0}, Lkotlin/text/StringsKt__StringNumberConversionsJVMKt;->isValidBigDecimal$StringsKt__StringNumberConversionsJVMKt(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 2
    new-instance v1, Ljava/math/BigDecimal;

    .line 3
    invoke-direct {v1, p0}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    :cond_0
    return-object v0
.end method

.method public static final toBigDecimalOrNull(Ljava/lang/String;Ljava/math/MathContext;)Ljava/math/BigDecimal;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mathContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 4
    :try_start_0
    invoke-static {p0}, Lkotlin/text/StringsKt__StringNumberConversionsJVMKt;->isValidBigDecimal$StringsKt__StringNumberConversionsJVMKt(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    new-instance v1, Ljava/math/BigDecimal;

    .line 6
    invoke-direct {v1, p0, p1}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;Ljava/math/MathContext;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    :cond_0
    return-object v0
.end method

.method public static final toBigIntegerOrNull(Ljava/lang/String;)Ljava/math/BigInteger;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0xa

    .line 1
    invoke-static {p0, v0}, Lkotlin/text/StringsKt__StringNumberConversionsJVMKt;->toBigIntegerOrNull(Ljava/lang/String;I)Ljava/math/BigInteger;

    move-result-object p0

    return-object p0
.end method

.method public static final toBigIntegerOrNull(Ljava/lang/String;I)Ljava/math/BigInteger;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lkotlin/text/CharsKt;->В(I)V

    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_4

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_2

    .line 4
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/16 v4, 0x2d

    if-ne v3, v4, :cond_0

    const/4 v1, 0x1

    :cond_0
    :goto_0
    if-ge v1, v0, :cond_3

    .line 5
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    .line 6
    invoke-static {v2, p1}, Ljava/lang/Character;->digit(II)I

    move-result v2

    if-gez v2, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 7
    :cond_2
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Character;->digit(II)I

    move-result v0

    if-gez v0, :cond_3

    goto :goto_1

    .line 9
    :cond_3
    new-instance v0, Ljava/math/BigInteger;

    .line 10
    invoke-static {p1}, Lkotlin/text/CharsKt;->В(I)V

    invoke-direct {v0, p0, p1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    return-object v0

    :cond_4
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final toDoubleOrNull(Ljava/lang/String;)Ljava/lang/Double;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    invoke-static {p0}, Lkotlin/text/StringsKt__StringNumberConversionsJVMKt;->isValidFloat$StringsKt__StringNumberConversionsJVMKt(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-object p0

    .line 22
    :catch_0
    :cond_0
    return-object v0
.end method

.method public static final toFloatOrNull(Ljava/lang/String;)Ljava/lang/Float;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    invoke-static {p0}, Lkotlin/text/StringsKt__StringNumberConversionsJVMKt;->isValidFloat$StringsKt__StringNumberConversionsJVMKt(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-object p0

    .line 22
    :catch_0
    :cond_0
    return-object v0
.end method
