.class public final LC3/l;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "InlinedApi"
    }
.end annotation


# static fields
.field public static final a:[B

.field public static final b:[Ljava/lang/String;

.field public static final c:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, LC3/l;->a:[B

    .line 8
    .line 9
    const-string v0, "B"

    .line 10
    .line 11
    const-string v1, "C"

    .line 12
    .line 13
    const-string v2, ""

    .line 14
    .line 15
    const-string v3, "A"

    .line 16
    .line 17
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LC3/l;->b:[Ljava/lang/String;

    .line 22
    .line 23
    const-string v0, "^\\D?(\\d+)$"

    .line 24
    .line 25
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, LC3/l;->c:Ljava/util/regex/Pattern;

    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x1t
    .end array-data
.end method

.method public static a(IZII[II)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    sget-object v1, LC3/l;->b:[Ljava/lang/String;

    .line 4
    .line 5
    aget-object p0, v1, p0

    .line 6
    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/16 p1, 0x48

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 p1, 0x4c

    .line 21
    .line 22
    :goto_0
    invoke-static {p1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object p5

    .line 30
    filled-new-array {p0, p2, p3, p1, p5}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    sget p1, LC3/d0;->a:I

    .line 35
    .line 36
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 37
    .line 38
    const-string p2, "hvc1.%s%d.%X.%c%d"

    .line 39
    .line 40
    invoke-static {p1, p2, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    array-length p0, p4

    .line 48
    :goto_1
    if-lez p0, :cond_1

    .line 49
    .line 50
    add-int/lit8 p1, p0, -0x1

    .line 51
    .line 52
    aget p1, p4, p1

    .line 53
    .line 54
    if-nez p1, :cond_1

    .line 55
    .line 56
    add-int/lit8 p0, p0, -0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const/4 p1, 0x0

    .line 60
    :goto_2
    if-ge p1, p0, :cond_2

    .line 61
    .line 62
    aget p2, p4, p1

    .line 63
    .line 64
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    const-string p3, ".%02X"

    .line 73
    .line 74
    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    add-int/lit8 p1, p1, 0x1

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0
.end method

.method public static b(Lz3/r;)Landroid/util/Pair;
    .locals 35
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/r;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "07"

    .line 4
    .line 5
    const-string v2, "06"

    .line 6
    .line 7
    const-string v3, "05"

    .line 8
    .line 9
    const-string v4, "04"

    .line 10
    .line 11
    const-string v5, "03"

    .line 12
    .line 13
    const-string v6, "02"

    .line 14
    .line 15
    const-string v7, "01"

    .line 16
    .line 17
    const/4 v14, 0x6

    .line 18
    const/16 v11, 0x8

    .line 19
    .line 20
    const/4 v13, 0x3

    .line 21
    const/16 v16, 0x0

    .line 22
    .line 23
    const/4 v15, 0x1

    .line 24
    const/16 v17, 0x4

    .line 25
    .line 26
    const/16 v18, 0x10

    .line 27
    .line 28
    iget-object v10, v0, Lz3/r;->k:Ljava/lang/String;

    .line 29
    .line 30
    const/16 v19, 0x0

    .line 31
    .line 32
    if-nez v10, :cond_0

    .line 33
    .line 34
    goto/16 :goto_26

    .line 35
    .line 36
    :cond_0
    const-string v12, "\\."

    .line 37
    .line 38
    invoke-virtual {v10, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v10

    .line 42
    const-string v12, "video/dolby-vision"

    .line 43
    .line 44
    iget-object v8, v0, Lz3/r;->o:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v12, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    const/16 v21, 0x800

    .line 51
    .line 52
    const/16 v22, 0x1000

    .line 53
    .line 54
    const/16 v23, 0x200

    .line 55
    .line 56
    const/16 v24, 0x80

    .line 57
    .line 58
    const/16 v25, 0x40

    .line 59
    .line 60
    const/16 v26, 0x20

    .line 61
    .line 62
    const/16 v27, 0x100

    .line 63
    .line 64
    const/16 v28, 0x400

    .line 65
    .line 66
    iget-object v12, v0, Lz3/r;->k:Ljava/lang/String;

    .line 67
    .line 68
    if-eqz v8, :cond_1f

    .line 69
    .line 70
    array-length v0, v10

    .line 71
    const-string v8, "Ignoring malformed Dolby Vision codec string: "

    .line 72
    .line 73
    if-ge v0, v13, :cond_1

    .line 74
    .line 75
    invoke-static {v8, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-object v19

    .line 79
    :cond_1
    sget-object v0, LC3/l;->c:Ljava/util/regex/Pattern;

    .line 80
    .line 81
    const/16 v29, 0x2

    .line 82
    .line 83
    aget-object v9, v10, v15

    .line 84
    .line 85
    invoke-virtual {v0, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 90
    .line 91
    .line 92
    move-result v9

    .line 93
    if-nez v9, :cond_2

    .line 94
    .line 95
    invoke-static {v8, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    return-object v19

    .line 99
    :cond_2
    invoke-virtual {v0, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-nez v0, :cond_3

    .line 104
    .line 105
    :goto_0
    move-object/from16 v8, v19

    .line 106
    .line 107
    goto/16 :goto_3

    .line 108
    .line 109
    :cond_3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    sparse-switch v8, :sswitch_data_0

    .line 114
    .line 115
    .line 116
    :goto_1
    const/4 v8, -0x1

    .line 117
    goto/16 :goto_2

    .line 118
    .line 119
    :sswitch_0
    const-string v8, "10"

    .line 120
    .line 121
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    if-nez v8, :cond_4

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_4
    const/16 v8, 0xa

    .line 129
    .line 130
    goto/16 :goto_2

    .line 131
    .line 132
    :sswitch_1
    const-string v8, "09"

    .line 133
    .line 134
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-nez v8, :cond_5

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_5
    const/16 v8, 0x9

    .line 142
    .line 143
    goto/16 :goto_2

    .line 144
    .line 145
    :sswitch_2
    const-string v8, "08"

    .line 146
    .line 147
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-nez v8, :cond_6

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_6
    move v8, v11

    .line 155
    goto :goto_2

    .line 156
    :sswitch_3
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    if-nez v8, :cond_7

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_7
    const/4 v8, 0x7

    .line 164
    goto :goto_2

    .line 165
    :sswitch_4
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v8

    .line 169
    if-nez v8, :cond_8

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_8
    move v8, v14

    .line 173
    goto :goto_2

    .line 174
    :sswitch_5
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    if-nez v8, :cond_9

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_9
    const/4 v8, 0x5

    .line 182
    goto :goto_2

    .line 183
    :sswitch_6
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v8

    .line 187
    if-nez v8, :cond_a

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_a
    move/from16 v8, v17

    .line 191
    .line 192
    goto :goto_2

    .line 193
    :sswitch_7
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v8

    .line 197
    if-nez v8, :cond_b

    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_b
    move v8, v13

    .line 201
    goto :goto_2

    .line 202
    :sswitch_8
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v8

    .line 206
    if-nez v8, :cond_c

    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_c
    move/from16 v8, v29

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :sswitch_9
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v8

    .line 216
    if-nez v8, :cond_d

    .line 217
    .line 218
    goto :goto_1

    .line 219
    :cond_d
    move v8, v15

    .line 220
    goto :goto_2

    .line 221
    :sswitch_a
    const-string v8, "00"

    .line 222
    .line 223
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v8

    .line 227
    if-nez v8, :cond_e

    .line 228
    .line 229
    goto :goto_1

    .line 230
    :cond_e
    move/from16 v8, v16

    .line 231
    .line 232
    :goto_2
    packed-switch v8, :pswitch_data_0

    .line 233
    .line 234
    .line 235
    goto/16 :goto_0

    .line 236
    .line 237
    :pswitch_0
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v8

    .line 241
    goto :goto_3

    .line 242
    :pswitch_1
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 243
    .line 244
    .line 245
    move-result-object v8

    .line 246
    goto :goto_3

    .line 247
    :pswitch_2
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    goto :goto_3

    .line 252
    :pswitch_3
    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v8

    .line 256
    goto :goto_3

    .line 257
    :pswitch_4
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    goto :goto_3

    .line 262
    :pswitch_5
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    goto :goto_3

    .line 267
    :pswitch_6
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    .line 270
    move-result-object v8

    .line 271
    goto :goto_3

    .line 272
    :pswitch_7
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 273
    .line 274
    .line 275
    move-result-object v8

    .line 276
    goto :goto_3

    .line 277
    :pswitch_8
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 278
    .line 279
    .line 280
    move-result-object v8

    .line 281
    goto :goto_3

    .line 282
    :pswitch_9
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 283
    .line 284
    .line 285
    move-result-object v8

    .line 286
    goto :goto_3

    .line 287
    :pswitch_a
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    :goto_3
    if-nez v8, :cond_f

    .line 292
    .line 293
    const-string v1, "Unknown Dolby Vision profile string: "

    .line 294
    .line 295
    invoke-static {v1, v0}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    return-object v19

    .line 299
    :cond_f
    aget-object v0, v10, v29

    .line 300
    .line 301
    if-nez v0, :cond_10

    .line 302
    .line 303
    :goto_4
    move-object/from16 v1, v19

    .line 304
    .line 305
    goto/16 :goto_7

    .line 306
    .line 307
    :cond_10
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 308
    .line 309
    .line 310
    move-result v9

    .line 311
    sparse-switch v9, :sswitch_data_1

    .line 312
    .line 313
    .line 314
    :goto_5
    const/4 v9, -0x1

    .line 315
    goto/16 :goto_6

    .line 316
    .line 317
    :sswitch_b
    const-string v1, "13"

    .line 318
    .line 319
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    if-nez v1, :cond_11

    .line 324
    .line 325
    goto :goto_5

    .line 326
    :cond_11
    const/16 v9, 0xc

    .line 327
    .line 328
    goto/16 :goto_6

    .line 329
    .line 330
    :sswitch_c
    const-string v1, "12"

    .line 331
    .line 332
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    if-nez v1, :cond_12

    .line 337
    .line 338
    goto :goto_5

    .line 339
    :cond_12
    const/16 v9, 0xb

    .line 340
    .line 341
    goto/16 :goto_6

    .line 342
    .line 343
    :sswitch_d
    const-string v1, "11"

    .line 344
    .line 345
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v1

    .line 349
    if-nez v1, :cond_13

    .line 350
    .line 351
    goto :goto_5

    .line 352
    :cond_13
    const/16 v9, 0xa

    .line 353
    .line 354
    goto/16 :goto_6

    .line 355
    .line 356
    :sswitch_e
    const-string v1, "10"

    .line 357
    .line 358
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    if-nez v1, :cond_14

    .line 363
    .line 364
    goto :goto_5

    .line 365
    :cond_14
    const/16 v9, 0x9

    .line 366
    .line 367
    goto/16 :goto_6

    .line 368
    .line 369
    :sswitch_f
    const-string v1, "09"

    .line 370
    .line 371
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    if-nez v1, :cond_15

    .line 376
    .line 377
    goto :goto_5

    .line 378
    :cond_15
    move v9, v11

    .line 379
    goto :goto_6

    .line 380
    :sswitch_10
    const-string v1, "08"

    .line 381
    .line 382
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    if-nez v1, :cond_16

    .line 387
    .line 388
    goto :goto_5

    .line 389
    :cond_16
    const/4 v9, 0x7

    .line 390
    goto :goto_6

    .line 391
    :sswitch_11
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v1

    .line 395
    if-nez v1, :cond_17

    .line 396
    .line 397
    goto :goto_5

    .line 398
    :cond_17
    move v9, v14

    .line 399
    goto :goto_6

    .line 400
    :sswitch_12
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v1

    .line 404
    if-nez v1, :cond_18

    .line 405
    .line 406
    goto :goto_5

    .line 407
    :cond_18
    const/4 v9, 0x5

    .line 408
    goto :goto_6

    .line 409
    :sswitch_13
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v1

    .line 413
    if-nez v1, :cond_19

    .line 414
    .line 415
    goto :goto_5

    .line 416
    :cond_19
    move/from16 v9, v17

    .line 417
    .line 418
    goto :goto_6

    .line 419
    :sswitch_14
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    if-nez v1, :cond_1a

    .line 424
    .line 425
    goto :goto_5

    .line 426
    :cond_1a
    move v9, v13

    .line 427
    goto :goto_6

    .line 428
    :sswitch_15
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v1

    .line 432
    if-nez v1, :cond_1b

    .line 433
    .line 434
    goto :goto_5

    .line 435
    :cond_1b
    move/from16 v9, v29

    .line 436
    .line 437
    goto :goto_6

    .line 438
    :sswitch_16
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    move-result v1

    .line 442
    if-nez v1, :cond_1c

    .line 443
    .line 444
    goto/16 :goto_5

    .line 445
    .line 446
    :cond_1c
    move v9, v15

    .line 447
    goto :goto_6

    .line 448
    :sswitch_17
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v1

    .line 452
    if-nez v1, :cond_1d

    .line 453
    .line 454
    goto/16 :goto_5

    .line 455
    .line 456
    :cond_1d
    move/from16 v9, v16

    .line 457
    .line 458
    :goto_6
    packed-switch v9, :pswitch_data_1

    .line 459
    .line 460
    .line 461
    goto/16 :goto_4

    .line 462
    .line 463
    :pswitch_b
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    goto :goto_7

    .line 468
    :pswitch_c
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    goto :goto_7

    .line 473
    :pswitch_d
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 474
    .line 475
    .line 476
    move-result-object v1

    .line 477
    goto :goto_7

    .line 478
    :pswitch_e
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 479
    .line 480
    .line 481
    move-result-object v1

    .line 482
    goto :goto_7

    .line 483
    :pswitch_f
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 484
    .line 485
    .line 486
    move-result-object v1

    .line 487
    goto :goto_7

    .line 488
    :pswitch_10
    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    goto :goto_7

    .line 493
    :pswitch_11
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    goto :goto_7

    .line 498
    :pswitch_12
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 499
    .line 500
    .line 501
    move-result-object v1

    .line 502
    goto :goto_7

    .line 503
    :pswitch_13
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    goto :goto_7

    .line 508
    :pswitch_14
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    goto :goto_7

    .line 513
    :pswitch_15
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 514
    .line 515
    .line 516
    move-result-object v1

    .line 517
    goto :goto_7

    .line 518
    :pswitch_16
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 519
    .line 520
    .line 521
    move-result-object v1

    .line 522
    goto :goto_7

    .line 523
    :pswitch_17
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    :goto_7
    if-nez v1, :cond_1e

    .line 528
    .line 529
    const-string v1, "Unknown Dolby Vision level string: "

    .line 530
    .line 531
    invoke-static {v1, v0}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    return-object v19

    .line 535
    :cond_1e
    new-instance v0, Landroid/util/Pair;

    .line 536
    .line 537
    invoke-direct {v0, v8, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    return-object v0

    .line 541
    :cond_1f
    const/16 v29, 0x2

    .line 542
    .line 543
    aget-object v1, v10, v16

    .line 544
    .line 545
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 546
    .line 547
    .line 548
    const/16 v2, 0x14

    .line 549
    .line 550
    const/high16 v4, 0x100000

    .line 551
    .line 552
    const/high16 v5, 0x400000

    .line 553
    .line 554
    const/high16 v6, 0x20000

    .line 555
    .line 556
    const/high16 v7, 0x80000

    .line 557
    .line 558
    const/high16 v8, 0x200000

    .line 559
    .line 560
    const/16 v9, 0x1e

    .line 561
    .line 562
    const/16 v30, 0x4000

    .line 563
    .line 564
    const/high16 v31, 0x10000

    .line 565
    .line 566
    const v32, 0x8000

    .line 567
    .line 568
    .line 569
    const/16 v33, 0x2000

    .line 570
    .line 571
    iget-object v0, v0, Lz3/r;->E:Lz3/l;

    .line 572
    .line 573
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 574
    .line 575
    .line 576
    move-result v34

    .line 577
    sparse-switch v34, :sswitch_data_2

    .line 578
    .line 579
    .line 580
    const/4 v1, -0x1

    .line 581
    const/high16 v34, 0x40000

    .line 582
    .line 583
    goto/16 :goto_9

    .line 584
    .line 585
    :sswitch_18
    const/high16 v34, 0x40000

    .line 586
    .line 587
    const-string v3, "vvi1"

    .line 588
    .line 589
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v1

    .line 593
    if-nez v1, :cond_20

    .line 594
    .line 595
    goto/16 :goto_8

    .line 596
    .line 597
    :cond_20
    const/16 v1, 0xc

    .line 598
    .line 599
    goto/16 :goto_9

    .line 600
    .line 601
    :sswitch_19
    const/high16 v34, 0x40000

    .line 602
    .line 603
    const-string v3, "vvc1"

    .line 604
    .line 605
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 606
    .line 607
    .line 608
    move-result v1

    .line 609
    if-nez v1, :cond_21

    .line 610
    .line 611
    goto/16 :goto_8

    .line 612
    .line 613
    :cond_21
    const/16 v1, 0xb

    .line 614
    .line 615
    goto/16 :goto_9

    .line 616
    .line 617
    :sswitch_1a
    const/high16 v34, 0x40000

    .line 618
    .line 619
    const-string v3, "vp09"

    .line 620
    .line 621
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 622
    .line 623
    .line 624
    move-result v1

    .line 625
    if-nez v1, :cond_22

    .line 626
    .line 627
    goto/16 :goto_8

    .line 628
    .line 629
    :cond_22
    const/16 v1, 0xa

    .line 630
    .line 631
    goto/16 :goto_9

    .line 632
    .line 633
    :sswitch_1b
    const/high16 v34, 0x40000

    .line 634
    .line 635
    const-string v3, "s263"

    .line 636
    .line 637
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 638
    .line 639
    .line 640
    move-result v1

    .line 641
    if-nez v1, :cond_23

    .line 642
    .line 643
    goto/16 :goto_8

    .line 644
    .line 645
    :cond_23
    const/16 v1, 0x9

    .line 646
    .line 647
    goto/16 :goto_9

    .line 648
    .line 649
    :sswitch_1c
    const/high16 v34, 0x40000

    .line 650
    .line 651
    const-string v3, "mp4a"

    .line 652
    .line 653
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 654
    .line 655
    .line 656
    move-result v1

    .line 657
    if-nez v1, :cond_24

    .line 658
    .line 659
    goto/16 :goto_8

    .line 660
    .line 661
    :cond_24
    move v1, v11

    .line 662
    goto/16 :goto_9

    .line 663
    .line 664
    :sswitch_1d
    const/high16 v34, 0x40000

    .line 665
    .line 666
    const-string v3, "iamf"

    .line 667
    .line 668
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 669
    .line 670
    .line 671
    move-result v1

    .line 672
    if-nez v1, :cond_25

    .line 673
    .line 674
    goto/16 :goto_8

    .line 675
    .line 676
    :cond_25
    const/4 v1, 0x7

    .line 677
    goto/16 :goto_9

    .line 678
    .line 679
    :sswitch_1e
    const/high16 v34, 0x40000

    .line 680
    .line 681
    const-string v3, "hvc1"

    .line 682
    .line 683
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 684
    .line 685
    .line 686
    move-result v1

    .line 687
    if-nez v1, :cond_26

    .line 688
    .line 689
    goto :goto_8

    .line 690
    :cond_26
    move v1, v14

    .line 691
    goto :goto_9

    .line 692
    :sswitch_1f
    const/high16 v34, 0x40000

    .line 693
    .line 694
    const-string v3, "hev1"

    .line 695
    .line 696
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 697
    .line 698
    .line 699
    move-result v1

    .line 700
    if-nez v1, :cond_27

    .line 701
    .line 702
    goto :goto_8

    .line 703
    :cond_27
    const/4 v1, 0x5

    .line 704
    goto :goto_9

    .line 705
    :sswitch_20
    const/high16 v34, 0x40000

    .line 706
    .line 707
    const-string v3, "avc2"

    .line 708
    .line 709
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 710
    .line 711
    .line 712
    move-result v1

    .line 713
    if-nez v1, :cond_28

    .line 714
    .line 715
    goto :goto_8

    .line 716
    :cond_28
    move/from16 v1, v17

    .line 717
    .line 718
    goto :goto_9

    .line 719
    :sswitch_21
    const/high16 v34, 0x40000

    .line 720
    .line 721
    const-string v3, "avc1"

    .line 722
    .line 723
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 724
    .line 725
    .line 726
    move-result v1

    .line 727
    if-nez v1, :cond_29

    .line 728
    .line 729
    goto :goto_8

    .line 730
    :cond_29
    move v1, v13

    .line 731
    goto :goto_9

    .line 732
    :sswitch_22
    const/high16 v34, 0x40000

    .line 733
    .line 734
    const-string v3, "av01"

    .line 735
    .line 736
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 737
    .line 738
    .line 739
    move-result v1

    .line 740
    if-nez v1, :cond_2a

    .line 741
    .line 742
    goto :goto_8

    .line 743
    :cond_2a
    move/from16 v1, v29

    .line 744
    .line 745
    goto :goto_9

    .line 746
    :sswitch_23
    const/high16 v34, 0x40000

    .line 747
    .line 748
    const-string v3, "apv1"

    .line 749
    .line 750
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 751
    .line 752
    .line 753
    move-result v1

    .line 754
    if-nez v1, :cond_2b

    .line 755
    .line 756
    goto :goto_8

    .line 757
    :cond_2b
    move v1, v15

    .line 758
    goto :goto_9

    .line 759
    :sswitch_24
    const/high16 v34, 0x40000

    .line 760
    .line 761
    const-string v3, "ac-4"

    .line 762
    .line 763
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 764
    .line 765
    .line 766
    move-result v1

    .line 767
    if-nez v1, :cond_2c

    .line 768
    .line 769
    :goto_8
    const/4 v1, -0x1

    .line 770
    goto :goto_9

    .line 771
    :cond_2c
    move/from16 v1, v16

    .line 772
    .line 773
    :goto_9
    packed-switch v1, :pswitch_data_2

    .line 774
    .line 775
    .line 776
    goto/16 :goto_26

    .line 777
    .line 778
    :pswitch_18
    array-length v1, v10

    .line 779
    const-string v2, "Ignoring malformed VVC codec string: "

    .line 780
    .line 781
    if-ge v1, v13, :cond_2d

    .line 782
    .line 783
    invoke-static {v2, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 784
    .line 785
    .line 786
    return-object v19

    .line 787
    :cond_2d
    :try_start_0
    aget-object v1, v10, v15

    .line 788
    .line 789
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 790
    .line 791
    .line 792
    move-result v1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 793
    if-ne v1, v15, :cond_30

    .line 794
    .line 795
    if-eqz v0, :cond_2e

    .line 796
    .line 797
    iget v1, v0, Lz3/l;->c:I

    .line 798
    .line 799
    if-ne v1, v14, :cond_2e

    .line 800
    .line 801
    move/from16 v0, v22

    .line 802
    .line 803
    goto :goto_a

    .line 804
    :cond_2e
    if-eqz v0, :cond_2f

    .line 805
    .line 806
    iget v0, v0, Lz3/l;->e:I

    .line 807
    .line 808
    if-ne v0, v11, :cond_2f

    .line 809
    .line 810
    move v0, v15

    .line 811
    goto :goto_a

    .line 812
    :cond_2f
    move/from16 v0, v29

    .line 813
    .line 814
    goto :goto_a

    .line 815
    :cond_30
    const/16 v0, 0x41

    .line 816
    .line 817
    if-ne v1, v0, :cond_4a

    .line 818
    .line 819
    move/from16 v0, v17

    .line 820
    .line 821
    :goto_a
    aget-object v1, v10, v29

    .line 822
    .line 823
    if-nez v1, :cond_31

    .line 824
    .line 825
    :goto_b
    move-object/from16 v2, v19

    .line 826
    .line 827
    goto/16 :goto_e

    .line 828
    .line 829
    :cond_31
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 830
    .line 831
    .line 832
    move-result v2

    .line 833
    sparse-switch v2, :sswitch_data_3

    .line 834
    .line 835
    .line 836
    :goto_c
    const/4 v9, -0x1

    .line 837
    goto/16 :goto_d

    .line 838
    .line 839
    :sswitch_25
    const-string v2, "L144"

    .line 840
    .line 841
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    move-result v2

    .line 845
    if-nez v2, :cond_32

    .line 846
    .line 847
    goto :goto_c

    .line 848
    :cond_32
    const/16 v9, 0x16

    .line 849
    .line 850
    goto/16 :goto_d

    .line 851
    .line 852
    :sswitch_26
    const-string v2, "L128"

    .line 853
    .line 854
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 855
    .line 856
    .line 857
    move-result v2

    .line 858
    if-nez v2, :cond_33

    .line 859
    .line 860
    goto :goto_c

    .line 861
    :cond_33
    const/16 v9, 0x15

    .line 862
    .line 863
    goto/16 :goto_d

    .line 864
    .line 865
    :sswitch_27
    const-string v2, "L112"

    .line 866
    .line 867
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 868
    .line 869
    .line 870
    move-result v2

    .line 871
    if-nez v2, :cond_34

    .line 872
    .line 873
    goto :goto_c

    .line 874
    :cond_34
    const/16 v9, 0x14

    .line 875
    .line 876
    goto/16 :goto_d

    .line 877
    .line 878
    :sswitch_28
    const-string v2, "H144"

    .line 879
    .line 880
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 881
    .line 882
    .line 883
    move-result v2

    .line 884
    if-nez v2, :cond_35

    .line 885
    .line 886
    goto :goto_c

    .line 887
    :cond_35
    const/16 v9, 0x13

    .line 888
    .line 889
    goto/16 :goto_d

    .line 890
    .line 891
    :sswitch_29
    const-string v2, "H128"

    .line 892
    .line 893
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 894
    .line 895
    .line 896
    move-result v2

    .line 897
    if-nez v2, :cond_36

    .line 898
    .line 899
    goto :goto_c

    .line 900
    :cond_36
    const/16 v9, 0x12

    .line 901
    .line 902
    goto/16 :goto_d

    .line 903
    .line 904
    :sswitch_2a
    const-string v2, "H112"

    .line 905
    .line 906
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 907
    .line 908
    .line 909
    move-result v2

    .line 910
    if-nez v2, :cond_37

    .line 911
    .line 912
    goto :goto_c

    .line 913
    :cond_37
    const/16 v9, 0x11

    .line 914
    .line 915
    goto/16 :goto_d

    .line 916
    .line 917
    :sswitch_2b
    const-string v2, "L96"

    .line 918
    .line 919
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 920
    .line 921
    .line 922
    move-result v2

    .line 923
    if-nez v2, :cond_38

    .line 924
    .line 925
    goto :goto_c

    .line 926
    :cond_38
    move/from16 v9, v18

    .line 927
    .line 928
    goto/16 :goto_d

    .line 929
    .line 930
    :sswitch_2c
    const-string v2, "L86"

    .line 931
    .line 932
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 933
    .line 934
    .line 935
    move-result v2

    .line 936
    if-nez v2, :cond_39

    .line 937
    .line 938
    goto :goto_c

    .line 939
    :cond_39
    const/16 v9, 0xf

    .line 940
    .line 941
    goto/16 :goto_d

    .line 942
    .line 943
    :sswitch_2d
    const-string v2, "L83"

    .line 944
    .line 945
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 946
    .line 947
    .line 948
    move-result v2

    .line 949
    if-nez v2, :cond_3a

    .line 950
    .line 951
    goto :goto_c

    .line 952
    :cond_3a
    const/16 v9, 0xe

    .line 953
    .line 954
    goto/16 :goto_d

    .line 955
    .line 956
    :sswitch_2e
    const-string v2, "L80"

    .line 957
    .line 958
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 959
    .line 960
    .line 961
    move-result v2

    .line 962
    if-nez v2, :cond_3b

    .line 963
    .line 964
    goto/16 :goto_c

    .line 965
    .line 966
    :cond_3b
    const/16 v9, 0xd

    .line 967
    .line 968
    goto/16 :goto_d

    .line 969
    .line 970
    :sswitch_2f
    const-string v2, "L67"

    .line 971
    .line 972
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 973
    .line 974
    .line 975
    move-result v2

    .line 976
    if-nez v2, :cond_3c

    .line 977
    .line 978
    goto/16 :goto_c

    .line 979
    .line 980
    :cond_3c
    const/16 v9, 0xc

    .line 981
    .line 982
    goto/16 :goto_d

    .line 983
    .line 984
    :sswitch_30
    const-string v2, "L64"

    .line 985
    .line 986
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 987
    .line 988
    .line 989
    move-result v2

    .line 990
    if-nez v2, :cond_3d

    .line 991
    .line 992
    goto/16 :goto_c

    .line 993
    .line 994
    :cond_3d
    const/16 v9, 0xb

    .line 995
    .line 996
    goto/16 :goto_d

    .line 997
    .line 998
    :sswitch_31
    const-string v2, "L51"

    .line 999
    .line 1000
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1001
    .line 1002
    .line 1003
    move-result v2

    .line 1004
    if-nez v2, :cond_3e

    .line 1005
    .line 1006
    goto/16 :goto_c

    .line 1007
    .line 1008
    :cond_3e
    const/16 v9, 0xa

    .line 1009
    .line 1010
    goto/16 :goto_d

    .line 1011
    .line 1012
    :sswitch_32
    const-string v2, "L48"

    .line 1013
    .line 1014
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1015
    .line 1016
    .line 1017
    move-result v2

    .line 1018
    if-nez v2, :cond_3f

    .line 1019
    .line 1020
    goto/16 :goto_c

    .line 1021
    .line 1022
    :cond_3f
    const/16 v9, 0x9

    .line 1023
    .line 1024
    goto/16 :goto_d

    .line 1025
    .line 1026
    :sswitch_33
    const-string v2, "L35"

    .line 1027
    .line 1028
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v2

    .line 1032
    if-nez v2, :cond_40

    .line 1033
    .line 1034
    goto/16 :goto_c

    .line 1035
    .line 1036
    :cond_40
    move v9, v11

    .line 1037
    goto/16 :goto_d

    .line 1038
    .line 1039
    :sswitch_34
    const-string v2, "L32"

    .line 1040
    .line 1041
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1042
    .line 1043
    .line 1044
    move-result v2

    .line 1045
    if-nez v2, :cond_41

    .line 1046
    .line 1047
    goto/16 :goto_c

    .line 1048
    .line 1049
    :cond_41
    const/4 v9, 0x7

    .line 1050
    goto :goto_d

    .line 1051
    :sswitch_35
    const-string v2, "L16"

    .line 1052
    .line 1053
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1054
    .line 1055
    .line 1056
    move-result v2

    .line 1057
    if-nez v2, :cond_42

    .line 1058
    .line 1059
    goto/16 :goto_c

    .line 1060
    .line 1061
    :cond_42
    move v9, v14

    .line 1062
    goto :goto_d

    .line 1063
    :sswitch_36
    const-string v2, "H96"

    .line 1064
    .line 1065
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1066
    .line 1067
    .line 1068
    move-result v2

    .line 1069
    if-nez v2, :cond_43

    .line 1070
    .line 1071
    goto/16 :goto_c

    .line 1072
    .line 1073
    :cond_43
    const/4 v9, 0x5

    .line 1074
    goto :goto_d

    .line 1075
    :sswitch_37
    const-string v2, "H86"

    .line 1076
    .line 1077
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1078
    .line 1079
    .line 1080
    move-result v2

    .line 1081
    if-nez v2, :cond_44

    .line 1082
    .line 1083
    goto/16 :goto_c

    .line 1084
    .line 1085
    :cond_44
    move/from16 v9, v17

    .line 1086
    .line 1087
    goto :goto_d

    .line 1088
    :sswitch_38
    const-string v2, "H83"

    .line 1089
    .line 1090
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1091
    .line 1092
    .line 1093
    move-result v2

    .line 1094
    if-nez v2, :cond_45

    .line 1095
    .line 1096
    goto/16 :goto_c

    .line 1097
    .line 1098
    :cond_45
    move v9, v13

    .line 1099
    goto :goto_d

    .line 1100
    :sswitch_39
    const-string v2, "H80"

    .line 1101
    .line 1102
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1103
    .line 1104
    .line 1105
    move-result v2

    .line 1106
    if-nez v2, :cond_46

    .line 1107
    .line 1108
    goto/16 :goto_c

    .line 1109
    .line 1110
    :cond_46
    move/from16 v9, v29

    .line 1111
    .line 1112
    goto :goto_d

    .line 1113
    :sswitch_3a
    const-string v2, "H67"

    .line 1114
    .line 1115
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1116
    .line 1117
    .line 1118
    move-result v2

    .line 1119
    if-nez v2, :cond_47

    .line 1120
    .line 1121
    goto/16 :goto_c

    .line 1122
    .line 1123
    :cond_47
    move v9, v15

    .line 1124
    goto :goto_d

    .line 1125
    :sswitch_3b
    const-string v2, "H64"

    .line 1126
    .line 1127
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1128
    .line 1129
    .line 1130
    move-result v2

    .line 1131
    if-nez v2, :cond_48

    .line 1132
    .line 1133
    goto/16 :goto_c

    .line 1134
    .line 1135
    :cond_48
    move/from16 v9, v16

    .line 1136
    .line 1137
    :goto_d
    packed-switch v9, :pswitch_data_3

    .line 1138
    .line 1139
    .line 1140
    goto/16 :goto_b

    .line 1141
    .line 1142
    :pswitch_19
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v2

    .line 1146
    goto/16 :goto_e

    .line 1147
    .line 1148
    :pswitch_1a
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v2

    .line 1152
    goto/16 :goto_e

    .line 1153
    .line 1154
    :pswitch_1b
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v2

    .line 1158
    goto/16 :goto_e

    .line 1159
    .line 1160
    :pswitch_1c
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v2

    .line 1164
    goto/16 :goto_e

    .line 1165
    .line 1166
    :pswitch_1d
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1167
    .line 1168
    .line 1169
    move-result-object v2

    .line 1170
    goto :goto_e

    .line 1171
    :pswitch_1e
    invoke-static/range {v34 .. v34}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v2

    .line 1175
    goto :goto_e

    .line 1176
    :pswitch_1f
    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v2

    .line 1180
    goto :goto_e

    .line 1181
    :pswitch_20
    invoke-static/range {v33 .. v33}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v2

    .line 1185
    goto :goto_e

    .line 1186
    :pswitch_21
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v2

    .line 1190
    goto :goto_e

    .line 1191
    :pswitch_22
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v2

    .line 1195
    goto :goto_e

    .line 1196
    :pswitch_23
    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v2

    .line 1200
    goto :goto_e

    .line 1201
    :pswitch_24
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v2

    .line 1205
    goto :goto_e

    .line 1206
    :pswitch_25
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v2

    .line 1210
    goto :goto_e

    .line 1211
    :pswitch_26
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v2

    .line 1215
    goto :goto_e

    .line 1216
    :pswitch_27
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v2

    .line 1220
    goto :goto_e

    .line 1221
    :pswitch_28
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v2

    .line 1225
    goto :goto_e

    .line 1226
    :pswitch_29
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v2

    .line 1230
    goto :goto_e

    .line 1231
    :pswitch_2a
    invoke-static/range {v31 .. v31}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v2

    .line 1235
    goto :goto_e

    .line 1236
    :pswitch_2b
    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v2

    .line 1240
    goto :goto_e

    .line 1241
    :pswitch_2c
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1242
    .line 1243
    .line 1244
    move-result-object v2

    .line 1245
    goto :goto_e

    .line 1246
    :pswitch_2d
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1247
    .line 1248
    .line 1249
    move-result-object v2

    .line 1250
    goto :goto_e

    .line 1251
    :pswitch_2e
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v2

    .line 1255
    goto :goto_e

    .line 1256
    :pswitch_2f
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1257
    .line 1258
    .line 1259
    move-result-object v2

    .line 1260
    :goto_e
    if-nez v2, :cond_49

    .line 1261
    .line 1262
    const-string v0, "Unknown VVC level string: "

    .line 1263
    .line 1264
    invoke-static {v0, v1}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1265
    .line 1266
    .line 1267
    return-object v19

    .line 1268
    :cond_49
    new-instance v1, Landroid/util/Pair;

    .line 1269
    .line 1270
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v0

    .line 1274
    invoke-direct {v1, v0, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1275
    .line 1276
    .line 1277
    return-object v1

    .line 1278
    :cond_4a
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1279
    .line 1280
    const-string v1, "Unknown VVC profile IDC: "

    .line 1281
    .line 1282
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1283
    .line 1284
    .line 1285
    aget-object v1, v10, v15

    .line 1286
    .line 1287
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1288
    .line 1289
    .line 1290
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v0

    .line 1294
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 1295
    .line 1296
    .line 1297
    return-object v19

    .line 1298
    :catch_0
    invoke-static {v2, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1299
    .line 1300
    .line 1301
    goto/16 :goto_26

    .line 1302
    .line 1303
    :pswitch_30
    array-length v0, v10

    .line 1304
    const-string v1, "Ignoring malformed VP9 codec string: "

    .line 1305
    .line 1306
    if-ge v0, v13, :cond_4b

    .line 1307
    .line 1308
    invoke-static {v1, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1309
    .line 1310
    .line 1311
    return-object v19

    .line 1312
    :cond_4b
    :try_start_1
    aget-object v0, v10, v15

    .line 1313
    .line 1314
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1315
    .line 1316
    .line 1317
    move-result v0

    .line 1318
    aget-object v3, v10, v29

    .line 1319
    .line 1320
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1321
    .line 1322
    .line 1323
    move-result v1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 1324
    if-eqz v0, :cond_4f

    .line 1325
    .line 1326
    if-eq v0, v15, :cond_4e

    .line 1327
    .line 1328
    move/from16 v3, v29

    .line 1329
    .line 1330
    if-eq v0, v3, :cond_4d

    .line 1331
    .line 1332
    if-eq v0, v13, :cond_4c

    .line 1333
    .line 1334
    const/4 v3, -0x1

    .line 1335
    :goto_f
    const/4 v4, -0x1

    .line 1336
    goto :goto_10

    .line 1337
    :cond_4c
    move v3, v11

    .line 1338
    goto :goto_f

    .line 1339
    :cond_4d
    move/from16 v3, v17

    .line 1340
    .line 1341
    goto :goto_f

    .line 1342
    :cond_4e
    const/4 v3, 0x2

    .line 1343
    goto :goto_f

    .line 1344
    :cond_4f
    move v3, v15

    .line 1345
    goto :goto_f

    .line 1346
    :goto_10
    if-ne v3, v4, :cond_50

    .line 1347
    .line 1348
    const-string v1, "Unknown VP9 profile: "

    .line 1349
    .line 1350
    invoke-static {v0, v1}, LA3/f;->f(ILjava/lang/String;)V

    .line 1351
    .line 1352
    .line 1353
    return-object v19

    .line 1354
    :cond_50
    const/16 v0, 0xa

    .line 1355
    .line 1356
    if-eq v1, v0, :cond_5a

    .line 1357
    .line 1358
    const/16 v0, 0xb

    .line 1359
    .line 1360
    if-eq v1, v0, :cond_59

    .line 1361
    .line 1362
    if-eq v1, v2, :cond_58

    .line 1363
    .line 1364
    const/16 v0, 0x15

    .line 1365
    .line 1366
    if-eq v1, v0, :cond_57

    .line 1367
    .line 1368
    if-eq v1, v9, :cond_56

    .line 1369
    .line 1370
    const/16 v0, 0x1f

    .line 1371
    .line 1372
    if-eq v1, v0, :cond_55

    .line 1373
    .line 1374
    const/16 v0, 0x28

    .line 1375
    .line 1376
    if-eq v1, v0, :cond_54

    .line 1377
    .line 1378
    const/16 v0, 0x29

    .line 1379
    .line 1380
    if-eq v1, v0, :cond_53

    .line 1381
    .line 1382
    const/16 v0, 0x32

    .line 1383
    .line 1384
    if-eq v1, v0, :cond_52

    .line 1385
    .line 1386
    const/16 v0, 0x33

    .line 1387
    .line 1388
    if-eq v1, v0, :cond_51

    .line 1389
    .line 1390
    packed-switch v1, :pswitch_data_4

    .line 1391
    .line 1392
    .line 1393
    const/4 v4, -0x1

    .line 1394
    const/4 v8, -0x1

    .line 1395
    goto :goto_12

    .line 1396
    :pswitch_31
    move/from16 v8, v33

    .line 1397
    .line 1398
    :goto_11
    const/4 v4, -0x1

    .line 1399
    goto :goto_12

    .line 1400
    :pswitch_32
    move/from16 v8, v22

    .line 1401
    .line 1402
    goto :goto_11

    .line 1403
    :pswitch_33
    move/from16 v8, v21

    .line 1404
    .line 1405
    goto :goto_11

    .line 1406
    :cond_51
    move/from16 v8, v23

    .line 1407
    .line 1408
    goto :goto_11

    .line 1409
    :cond_52
    move/from16 v8, v27

    .line 1410
    .line 1411
    goto :goto_11

    .line 1412
    :cond_53
    move/from16 v8, v24

    .line 1413
    .line 1414
    goto :goto_11

    .line 1415
    :cond_54
    move/from16 v8, v25

    .line 1416
    .line 1417
    goto :goto_11

    .line 1418
    :cond_55
    move/from16 v8, v26

    .line 1419
    .line 1420
    goto :goto_11

    .line 1421
    :cond_56
    move/from16 v8, v18

    .line 1422
    .line 1423
    goto :goto_11

    .line 1424
    :cond_57
    move v8, v11

    .line 1425
    goto :goto_11

    .line 1426
    :cond_58
    move/from16 v8, v17

    .line 1427
    .line 1428
    goto :goto_11

    .line 1429
    :cond_59
    const/4 v4, -0x1

    .line 1430
    const/4 v8, 0x2

    .line 1431
    goto :goto_12

    .line 1432
    :cond_5a
    move v8, v15

    .line 1433
    goto :goto_11

    .line 1434
    :goto_12
    if-ne v8, v4, :cond_5b

    .line 1435
    .line 1436
    const-string v0, "Unknown VP9 level: "

    .line 1437
    .line 1438
    invoke-static {v1, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 1439
    .line 1440
    .line 1441
    return-object v19

    .line 1442
    :cond_5b
    new-instance v0, Landroid/util/Pair;

    .line 1443
    .line 1444
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v1

    .line 1448
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1449
    .line 1450
    .line 1451
    move-result-object v2

    .line 1452
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1453
    .line 1454
    .line 1455
    return-object v0

    .line 1456
    :catch_1
    invoke-static {v1, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1457
    .line 1458
    .line 1459
    goto/16 :goto_26

    .line 1460
    .line 1461
    :pswitch_34
    new-instance v0, Landroid/util/Pair;

    .line 1462
    .line 1463
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v1

    .line 1467
    invoke-direct {v0, v1, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1468
    .line 1469
    .line 1470
    array-length v1, v10

    .line 1471
    const-string v2, "Ignoring malformed H263 codec string: "

    .line 1472
    .line 1473
    if-ge v1, v13, :cond_5c

    .line 1474
    .line 1475
    invoke-static {v2, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1476
    .line 1477
    .line 1478
    return-object v0

    .line 1479
    :cond_5c
    :try_start_2
    aget-object v1, v10, v15

    .line 1480
    .line 1481
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1482
    .line 1483
    .line 1484
    move-result v1

    .line 1485
    const/16 v29, 0x2

    .line 1486
    .line 1487
    aget-object v3, v10, v29

    .line 1488
    .line 1489
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1490
    .line 1491
    .line 1492
    move-result v3

    .line 1493
    new-instance v4, Landroid/util/Pair;

    .line 1494
    .line 1495
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1496
    .line 1497
    .line 1498
    move-result-object v1

    .line 1499
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v3

    .line 1503
    invoke-direct {v4, v1, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 1504
    .line 1505
    .line 1506
    return-object v4

    .line 1507
    :catch_2
    invoke-static {v2, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1508
    .line 1509
    .line 1510
    return-object v0

    .line 1511
    :pswitch_35
    array-length v0, v10

    .line 1512
    const-string v1, "Ignoring malformed MP4A codec string: "

    .line 1513
    .line 1514
    if-eq v0, v13, :cond_5d

    .line 1515
    .line 1516
    invoke-static {v1, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1517
    .line 1518
    .line 1519
    return-object v19

    .line 1520
    :cond_5d
    :try_start_3
    aget-object v0, v10, v15

    .line 1521
    .line 1522
    move/from16 v3, v18

    .line 1523
    .line 1524
    invoke-static {v0, v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 1525
    .line 1526
    .line 1527
    move-result v0

    .line 1528
    invoke-static {v0}, Lz3/A;->e(I)Ljava/lang/String;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v0

    .line 1532
    const-string v3, "audio/mp4a-latm"

    .line 1533
    .line 1534
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1535
    .line 1536
    .line 1537
    move-result v0

    .line 1538
    if-eqz v0, :cond_88

    .line 1539
    .line 1540
    const/16 v29, 0x2

    .line 1541
    .line 1542
    aget-object v0, v10, v29

    .line 1543
    .line 1544
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1545
    .line 1546
    .line 1547
    move-result v0

    .line 1548
    const/16 v3, 0x11

    .line 1549
    .line 1550
    if-eq v0, v3, :cond_5f

    .line 1551
    .line 1552
    if-eq v0, v2, :cond_5e

    .line 1553
    .line 1554
    const/16 v2, 0x17

    .line 1555
    .line 1556
    if-eq v0, v2, :cond_5e

    .line 1557
    .line 1558
    const/16 v2, 0x1d

    .line 1559
    .line 1560
    if-eq v0, v2, :cond_5e

    .line 1561
    .line 1562
    const/16 v2, 0x27

    .line 1563
    .line 1564
    if-eq v0, v2, :cond_5e

    .line 1565
    .line 1566
    const/16 v2, 0x2a

    .line 1567
    .line 1568
    if-eq v0, v2, :cond_5e

    .line 1569
    .line 1570
    packed-switch v0, :pswitch_data_5

    .line 1571
    .line 1572
    .line 1573
    const/4 v4, -0x1

    .line 1574
    const/4 v14, -0x1

    .line 1575
    goto :goto_14

    .line 1576
    :goto_13
    :pswitch_36
    const/4 v4, -0x1

    .line 1577
    goto :goto_14

    .line 1578
    :pswitch_37
    const/4 v4, -0x1

    .line 1579
    const/4 v14, 0x5

    .line 1580
    goto :goto_14

    .line 1581
    :pswitch_38
    move/from16 v14, v17

    .line 1582
    .line 1583
    goto :goto_13

    .line 1584
    :pswitch_39
    move v14, v13

    .line 1585
    goto :goto_13

    .line 1586
    :pswitch_3a
    const/4 v4, -0x1

    .line 1587
    const/4 v14, 0x2

    .line 1588
    goto :goto_14

    .line 1589
    :pswitch_3b
    move v14, v15

    .line 1590
    goto :goto_13

    .line 1591
    :cond_5e
    move v14, v2

    .line 1592
    goto :goto_13

    .line 1593
    :cond_5f
    move v14, v3

    .line 1594
    goto :goto_13

    .line 1595
    :goto_14
    if-eq v14, v4, :cond_88

    .line 1596
    .line 1597
    new-instance v0, Landroid/util/Pair;

    .line 1598
    .line 1599
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1600
    .line 1601
    .line 1602
    move-result-object v2

    .line 1603
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1604
    .line 1605
    .line 1606
    move-result-object v3

    .line 1607
    invoke-direct {v0, v2, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_3

    .line 1608
    .line 1609
    .line 1610
    return-object v0

    .line 1611
    :catch_3
    invoke-static {v1, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1612
    .line 1613
    .line 1614
    goto/16 :goto_26

    .line 1615
    .line 1616
    :pswitch_3c
    array-length v0, v10

    .line 1617
    move/from16 v1, v17

    .line 1618
    .line 1619
    if-ge v0, v1, :cond_60

    .line 1620
    .line 1621
    const-string v0, "Ignoring malformed IAMF codec string: "

    .line 1622
    .line 1623
    invoke-static {v0, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1624
    .line 1625
    .line 1626
    return-object v19

    .line 1627
    :cond_60
    :try_start_4
    aget-object v0, v10, v15

    .line 1628
    .line 1629
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1630
    .line 1631
    .line 1632
    move-result v0
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_4

    .line 1633
    const/16 v18, 0x10

    .line 1634
    .line 1635
    add-int/lit8 v0, v0, 0x10

    .line 1636
    .line 1637
    shl-int v0, v15, v0

    .line 1638
    .line 1639
    aget-object v1, v10, v13

    .line 1640
    .line 1641
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1642
    .line 1643
    .line 1644
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1645
    .line 1646
    .line 1647
    move-result v2

    .line 1648
    sparse-switch v2, :sswitch_data_4

    .line 1649
    .line 1650
    .line 1651
    :goto_15
    const/16 v20, -0x1

    .line 1652
    .line 1653
    goto :goto_16

    .line 1654
    :sswitch_3c
    const-string v2, "mp4a"

    .line 1655
    .line 1656
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1657
    .line 1658
    .line 1659
    move-result v1

    .line 1660
    if-nez v1, :cond_61

    .line 1661
    .line 1662
    goto :goto_15

    .line 1663
    :cond_61
    move/from16 v20, v13

    .line 1664
    .line 1665
    goto :goto_16

    .line 1666
    :sswitch_3d
    const-string v2, "ipcm"

    .line 1667
    .line 1668
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1669
    .line 1670
    .line 1671
    move-result v1

    .line 1672
    if-nez v1, :cond_62

    .line 1673
    .line 1674
    goto :goto_15

    .line 1675
    :cond_62
    const/16 v20, 0x2

    .line 1676
    .line 1677
    goto :goto_16

    .line 1678
    :sswitch_3e
    const-string v2, "fLaC"

    .line 1679
    .line 1680
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1681
    .line 1682
    .line 1683
    move-result v1

    .line 1684
    if-nez v1, :cond_63

    .line 1685
    .line 1686
    goto :goto_15

    .line 1687
    :cond_63
    move/from16 v20, v15

    .line 1688
    .line 1689
    goto :goto_16

    .line 1690
    :sswitch_3f
    const-string v2, "Opus"

    .line 1691
    .line 1692
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1693
    .line 1694
    .line 1695
    move-result v1

    .line 1696
    if-nez v1, :cond_64

    .line 1697
    .line 1698
    goto :goto_15

    .line 1699
    :cond_64
    move/from16 v20, v16

    .line 1700
    .line 1701
    :goto_16
    packed-switch v20, :pswitch_data_6

    .line 1702
    .line 1703
    .line 1704
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1705
    .line 1706
    const-string v1, "Ignoring unknown codec identifier for IAMF auxiliary profile: "

    .line 1707
    .line 1708
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1709
    .line 1710
    .line 1711
    aget-object v1, v10, v13

    .line 1712
    .line 1713
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1714
    .line 1715
    .line 1716
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1717
    .line 1718
    .line 1719
    move-result-object v0

    .line 1720
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 1721
    .line 1722
    .line 1723
    return-object v19

    .line 1724
    :pswitch_3d
    const/4 v9, 0x2

    .line 1725
    goto :goto_17

    .line 1726
    :pswitch_3e
    move v9, v11

    .line 1727
    goto :goto_17

    .line 1728
    :pswitch_3f
    const/4 v9, 0x4

    .line 1729
    goto :goto_17

    .line 1730
    :pswitch_40
    move v9, v15

    .line 1731
    :goto_17
    new-instance v1, Landroid/util/Pair;

    .line 1732
    .line 1733
    const/high16 v2, 0x1000000

    .line 1734
    .line 1735
    or-int/2addr v0, v2

    .line 1736
    or-int/2addr v0, v9

    .line 1737
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1738
    .line 1739
    .line 1740
    move-result-object v0

    .line 1741
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1742
    .line 1743
    .line 1744
    move-result-object v2

    .line 1745
    invoke-direct {v1, v0, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1746
    .line 1747
    .line 1748
    return-object v1

    .line 1749
    :catch_4
    move-exception v0

    .line 1750
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1751
    .line 1752
    const-string v2, "Ignoring malformed primary profile in IAMF codec string: "

    .line 1753
    .line 1754
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1755
    .line 1756
    .line 1757
    aget-object v2, v10, v15

    .line 1758
    .line 1759
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1760
    .line 1761
    .line 1762
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1763
    .line 1764
    .line 1765
    move-result-object v1

    .line 1766
    invoke-static {v1, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1767
    .line 1768
    .line 1769
    goto/16 :goto_26

    .line 1770
    .line 1771
    :pswitch_41
    invoke-static {v12, v10, v0}, LC3/l;->c(Ljava/lang/String;[Ljava/lang/String;Lz3/l;)Landroid/util/Pair;

    .line 1772
    .line 1773
    .line 1774
    move-result-object v0

    .line 1775
    return-object v0

    .line 1776
    :pswitch_42
    array-length v0, v10

    .line 1777
    const-string v1, "Ignoring malformed AVC codec string: "

    .line 1778
    .line 1779
    const/4 v3, 0x2

    .line 1780
    if-ge v0, v3, :cond_65

    .line 1781
    .line 1782
    invoke-static {v1, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1783
    .line 1784
    .line 1785
    return-object v19

    .line 1786
    :cond_65
    :try_start_5
    aget-object v0, v10, v15

    .line 1787
    .line 1788
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1789
    .line 1790
    .line 1791
    move-result v0

    .line 1792
    if-ne v0, v14, :cond_66

    .line 1793
    .line 1794
    aget-object v0, v10, v15

    .line 1795
    .line 1796
    move/from16 v2, v16

    .line 1797
    .line 1798
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1799
    .line 1800
    .line 1801
    move-result-object v0

    .line 1802
    const/16 v3, 0x10

    .line 1803
    .line 1804
    invoke-static {v0, v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 1805
    .line 1806
    .line 1807
    move-result v0

    .line 1808
    aget-object v2, v10, v15

    .line 1809
    .line 1810
    const/4 v4, 0x4

    .line 1811
    invoke-virtual {v2, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 1812
    .line 1813
    .line 1814
    move-result-object v2

    .line 1815
    invoke-static {v2, v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 1816
    .line 1817
    .line 1818
    move-result v1

    .line 1819
    goto :goto_18

    .line 1820
    :cond_66
    const/16 v3, 0x10

    .line 1821
    .line 1822
    array-length v0, v10

    .line 1823
    if-lt v0, v13, :cond_70

    .line 1824
    .line 1825
    aget-object v0, v10, v15

    .line 1826
    .line 1827
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1828
    .line 1829
    .line 1830
    move-result v0

    .line 1831
    const/16 v29, 0x2

    .line 1832
    .line 1833
    aget-object v2, v10, v29

    .line 1834
    .line 1835
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1836
    .line 1837
    .line 1838
    move-result v1
    :try_end_5
    .catch Ljava/lang/NumberFormatException; {:try_start_5 .. :try_end_5} :catch_5

    .line 1839
    :goto_18
    const/16 v2, 0x42

    .line 1840
    .line 1841
    if-eq v0, v2, :cond_6d

    .line 1842
    .line 1843
    const/16 v2, 0x4d

    .line 1844
    .line 1845
    if-eq v0, v2, :cond_6c

    .line 1846
    .line 1847
    const/16 v2, 0x58

    .line 1848
    .line 1849
    if-eq v0, v2, :cond_6b

    .line 1850
    .line 1851
    const/16 v2, 0x64

    .line 1852
    .line 1853
    if-eq v0, v2, :cond_6a

    .line 1854
    .line 1855
    const/16 v2, 0x6e

    .line 1856
    .line 1857
    if-eq v0, v2, :cond_69

    .line 1858
    .line 1859
    const/16 v2, 0x7a

    .line 1860
    .line 1861
    if-eq v0, v2, :cond_68

    .line 1862
    .line 1863
    const/16 v2, 0xf4

    .line 1864
    .line 1865
    if-eq v0, v2, :cond_67

    .line 1866
    .line 1867
    const/4 v2, -0x1

    .line 1868
    :goto_19
    const/4 v4, -0x1

    .line 1869
    goto :goto_1a

    .line 1870
    :cond_67
    move/from16 v2, v25

    .line 1871
    .line 1872
    goto :goto_19

    .line 1873
    :cond_68
    move/from16 v2, v26

    .line 1874
    .line 1875
    goto :goto_19

    .line 1876
    :cond_69
    move v2, v3

    .line 1877
    goto :goto_19

    .line 1878
    :cond_6a
    move v2, v11

    .line 1879
    goto :goto_19

    .line 1880
    :cond_6b
    const/4 v2, 0x4

    .line 1881
    goto :goto_19

    .line 1882
    :cond_6c
    const/4 v2, 0x2

    .line 1883
    goto :goto_19

    .line 1884
    :cond_6d
    move v2, v15

    .line 1885
    goto :goto_19

    .line 1886
    :goto_1a
    if-ne v2, v4, :cond_6e

    .line 1887
    .line 1888
    const-string v1, "Unknown AVC profile: "

    .line 1889
    .line 1890
    invoke-static {v0, v1}, LA3/f;->f(ILjava/lang/String;)V

    .line 1891
    .line 1892
    .line 1893
    return-object v19

    .line 1894
    :cond_6e
    packed-switch v1, :pswitch_data_7

    .line 1895
    .line 1896
    .line 1897
    packed-switch v1, :pswitch_data_8

    .line 1898
    .line 1899
    .line 1900
    packed-switch v1, :pswitch_data_9

    .line 1901
    .line 1902
    .line 1903
    packed-switch v1, :pswitch_data_a

    .line 1904
    .line 1905
    .line 1906
    packed-switch v1, :pswitch_data_b

    .line 1907
    .line 1908
    .line 1909
    const/4 v4, -0x1

    .line 1910
    const/4 v8, -0x1

    .line 1911
    goto :goto_1c

    .line 1912
    :pswitch_43
    move/from16 v8, v31

    .line 1913
    .line 1914
    :goto_1b
    const/4 v4, -0x1

    .line 1915
    goto :goto_1c

    .line 1916
    :pswitch_44
    move/from16 v8, v32

    .line 1917
    .line 1918
    goto :goto_1b

    .line 1919
    :pswitch_45
    move/from16 v8, v30

    .line 1920
    .line 1921
    goto :goto_1b

    .line 1922
    :pswitch_46
    move/from16 v8, v33

    .line 1923
    .line 1924
    goto :goto_1b

    .line 1925
    :pswitch_47
    move/from16 v8, v22

    .line 1926
    .line 1927
    goto :goto_1b

    .line 1928
    :pswitch_48
    move/from16 v8, v21

    .line 1929
    .line 1930
    goto :goto_1b

    .line 1931
    :pswitch_49
    move/from16 v8, v28

    .line 1932
    .line 1933
    goto :goto_1b

    .line 1934
    :pswitch_4a
    move/from16 v8, v23

    .line 1935
    .line 1936
    goto :goto_1b

    .line 1937
    :pswitch_4b
    move/from16 v8, v27

    .line 1938
    .line 1939
    goto :goto_1b

    .line 1940
    :pswitch_4c
    move/from16 v8, v24

    .line 1941
    .line 1942
    goto :goto_1b

    .line 1943
    :pswitch_4d
    move/from16 v8, v25

    .line 1944
    .line 1945
    goto :goto_1b

    .line 1946
    :pswitch_4e
    move/from16 v8, v26

    .line 1947
    .line 1948
    goto :goto_1b

    .line 1949
    :pswitch_4f
    move v8, v3

    .line 1950
    goto :goto_1b

    .line 1951
    :pswitch_50
    move v8, v11

    .line 1952
    goto :goto_1b

    .line 1953
    :pswitch_51
    const/4 v4, -0x1

    .line 1954
    const/4 v8, 0x4

    .line 1955
    goto :goto_1c

    .line 1956
    :pswitch_52
    move v8, v15

    .line 1957
    goto :goto_1b

    .line 1958
    :goto_1c
    if-ne v8, v4, :cond_6f

    .line 1959
    .line 1960
    const-string v0, "Unknown AVC level: "

    .line 1961
    .line 1962
    invoke-static {v1, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 1963
    .line 1964
    .line 1965
    return-object v19

    .line 1966
    :cond_6f
    new-instance v0, Landroid/util/Pair;

    .line 1967
    .line 1968
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v1

    .line 1972
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1973
    .line 1974
    .line 1975
    move-result-object v2

    .line 1976
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1977
    .line 1978
    .line 1979
    return-object v0

    .line 1980
    :cond_70
    :try_start_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1981
    .line 1982
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1983
    .line 1984
    .line 1985
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1986
    .line 1987
    .line 1988
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1989
    .line 1990
    .line 1991
    move-result-object v0

    .line 1992
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/NumberFormatException; {:try_start_6 .. :try_end_6} :catch_5

    .line 1993
    .line 1994
    .line 1995
    return-object v19

    .line 1996
    :catch_5
    invoke-static {v1, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1997
    .line 1998
    .line 1999
    goto/16 :goto_26

    .line 2000
    .line 2001
    :pswitch_53
    move/from16 v3, v18

    .line 2002
    .line 2003
    array-length v1, v10

    .line 2004
    const-string v2, "Ignoring malformed AV1 codec string: "

    .line 2005
    .line 2006
    const/4 v9, 0x4

    .line 2007
    if-ge v1, v9, :cond_71

    .line 2008
    .line 2009
    invoke-static {v2, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 2010
    .line 2011
    .line 2012
    return-object v19

    .line 2013
    :cond_71
    :try_start_7
    aget-object v1, v10, v15

    .line 2014
    .line 2015
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2016
    .line 2017
    .line 2018
    move-result v1

    .line 2019
    const/4 v9, 0x2

    .line 2020
    aget-object v3, v10, v9

    .line 2021
    .line 2022
    const/4 v4, 0x0

    .line 2023
    invoke-virtual {v3, v4, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 2024
    .line 2025
    .line 2026
    move-result-object v3

    .line 2027
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2028
    .line 2029
    .line 2030
    move-result v3

    .line 2031
    aget-object v4, v10, v13

    .line 2032
    .line 2033
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2034
    .line 2035
    .line 2036
    move-result v2
    :try_end_7
    .catch Ljava/lang/NumberFormatException; {:try_start_7 .. :try_end_7} :catch_6

    .line 2037
    if-eqz v1, :cond_72

    .line 2038
    .line 2039
    const-string v0, "Unknown AV1 profile: "

    .line 2040
    .line 2041
    invoke-static {v1, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 2042
    .line 2043
    .line 2044
    return-object v19

    .line 2045
    :cond_72
    if-eq v2, v11, :cond_73

    .line 2046
    .line 2047
    const/16 v1, 0xa

    .line 2048
    .line 2049
    if-eq v2, v1, :cond_73

    .line 2050
    .line 2051
    const-string v0, "Unknown AV1 bit depth: "

    .line 2052
    .line 2053
    invoke-static {v2, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 2054
    .line 2055
    .line 2056
    return-object v19

    .line 2057
    :cond_73
    if-ne v2, v11, :cond_74

    .line 2058
    .line 2059
    move v0, v15

    .line 2060
    goto :goto_1d

    .line 2061
    :cond_74
    if-eqz v0, :cond_76

    .line 2062
    .line 2063
    iget-object v1, v0, Lz3/l;->d:[B

    .line 2064
    .line 2065
    if-nez v1, :cond_75

    .line 2066
    .line 2067
    iget v0, v0, Lz3/l;->c:I

    .line 2068
    .line 2069
    const/4 v1, 0x7

    .line 2070
    if-eq v0, v1, :cond_75

    .line 2071
    .line 2072
    if-ne v0, v14, :cond_76

    .line 2073
    .line 2074
    :cond_75
    move/from16 v0, v22

    .line 2075
    .line 2076
    goto :goto_1d

    .line 2077
    :cond_76
    const/4 v0, 0x2

    .line 2078
    :goto_1d
    packed-switch v3, :pswitch_data_c

    .line 2079
    .line 2080
    .line 2081
    const/4 v4, -0x1

    .line 2082
    const/4 v8, -0x1

    .line 2083
    goto/16 :goto_1f

    .line 2084
    .line 2085
    :pswitch_54
    const/high16 v8, 0x800000

    .line 2086
    .line 2087
    :goto_1e
    :pswitch_55
    const/4 v4, -0x1

    .line 2088
    goto/16 :goto_1f

    .line 2089
    .line 2090
    :pswitch_56
    move v8, v5

    .line 2091
    goto :goto_1e

    .line 2092
    :pswitch_57
    const/4 v4, -0x1

    .line 2093
    const/high16 v8, 0x100000

    .line 2094
    .line 2095
    goto :goto_1f

    .line 2096
    :pswitch_58
    move v8, v7

    .line 2097
    goto :goto_1e

    .line 2098
    :pswitch_59
    move/from16 v8, v34

    .line 2099
    .line 2100
    goto :goto_1e

    .line 2101
    :pswitch_5a
    move v8, v6

    .line 2102
    goto :goto_1e

    .line 2103
    :pswitch_5b
    move/from16 v8, v31

    .line 2104
    .line 2105
    goto :goto_1e

    .line 2106
    :pswitch_5c
    move/from16 v8, v32

    .line 2107
    .line 2108
    goto :goto_1e

    .line 2109
    :pswitch_5d
    move/from16 v8, v30

    .line 2110
    .line 2111
    goto :goto_1e

    .line 2112
    :pswitch_5e
    move/from16 v8, v33

    .line 2113
    .line 2114
    goto :goto_1e

    .line 2115
    :pswitch_5f
    move/from16 v8, v22

    .line 2116
    .line 2117
    goto :goto_1e

    .line 2118
    :pswitch_60
    move/from16 v8, v21

    .line 2119
    .line 2120
    goto :goto_1e

    .line 2121
    :pswitch_61
    move/from16 v8, v28

    .line 2122
    .line 2123
    goto :goto_1e

    .line 2124
    :pswitch_62
    move/from16 v8, v23

    .line 2125
    .line 2126
    goto :goto_1e

    .line 2127
    :pswitch_63
    move/from16 v8, v27

    .line 2128
    .line 2129
    goto :goto_1e

    .line 2130
    :pswitch_64
    move/from16 v8, v24

    .line 2131
    .line 2132
    goto :goto_1e

    .line 2133
    :pswitch_65
    move/from16 v8, v25

    .line 2134
    .line 2135
    goto :goto_1e

    .line 2136
    :pswitch_66
    move/from16 v8, v26

    .line 2137
    .line 2138
    goto :goto_1e

    .line 2139
    :pswitch_67
    const/4 v4, -0x1

    .line 2140
    const/16 v8, 0x10

    .line 2141
    .line 2142
    goto :goto_1f

    .line 2143
    :pswitch_68
    move v8, v11

    .line 2144
    goto :goto_1e

    .line 2145
    :pswitch_69
    const/4 v4, -0x1

    .line 2146
    const/4 v8, 0x4

    .line 2147
    goto :goto_1f

    .line 2148
    :pswitch_6a
    const/4 v4, -0x1

    .line 2149
    const/4 v8, 0x2

    .line 2150
    goto :goto_1f

    .line 2151
    :pswitch_6b
    move v8, v15

    .line 2152
    goto :goto_1e

    .line 2153
    :goto_1f
    if-ne v8, v4, :cond_77

    .line 2154
    .line 2155
    const-string v0, "Unknown AV1 level: "

    .line 2156
    .line 2157
    invoke-static {v3, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 2158
    .line 2159
    .line 2160
    return-object v19

    .line 2161
    :cond_77
    new-instance v1, Landroid/util/Pair;

    .line 2162
    .line 2163
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2164
    .line 2165
    .line 2166
    move-result-object v0

    .line 2167
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2168
    .line 2169
    .line 2170
    move-result-object v2

    .line 2171
    invoke-direct {v1, v0, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2172
    .line 2173
    .line 2174
    return-object v1

    .line 2175
    :catch_6
    invoke-static {v2, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 2176
    .line 2177
    .line 2178
    goto/16 :goto_26

    .line 2179
    .line 2180
    :pswitch_6c
    array-length v0, v10

    .line 2181
    const-string v1, "Ignoring malformed APV codec string: "

    .line 2182
    .line 2183
    const/4 v4, 0x4

    .line 2184
    if-ge v0, v4, :cond_78

    .line 2185
    .line 2186
    invoke-static {v1, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 2187
    .line 2188
    .line 2189
    return-object v19

    .line 2190
    :cond_78
    :try_start_8
    aget-object v0, v10, v15

    .line 2191
    .line 2192
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 2193
    .line 2194
    .line 2195
    move-result-object v0

    .line 2196
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2197
    .line 2198
    .line 2199
    const/16 v29, 0x2

    .line 2200
    .line 2201
    aget-object v0, v10, v29

    .line 2202
    .line 2203
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 2204
    .line 2205
    .line 2206
    move-result-object v0

    .line 2207
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2208
    .line 2209
    .line 2210
    move-result v0

    .line 2211
    aget-object v2, v10, v13

    .line 2212
    .line 2213
    invoke-virtual {v2, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 2214
    .line 2215
    .line 2216
    move-result-object v2

    .line 2217
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2218
    .line 2219
    .line 2220
    move-result v1
    :try_end_8
    .catch Ljava/lang/NumberFormatException; {:try_start_8 .. :try_end_8} :catch_7

    .line 2221
    div-int/lit8 v2, v0, 0x1e

    .line 2222
    .line 2223
    const/16 v29, 0x2

    .line 2224
    .line 2225
    mul-int/lit8 v2, v2, 0x2

    .line 2226
    .line 2227
    rem-int/2addr v0, v9

    .line 2228
    if-nez v0, :cond_79

    .line 2229
    .line 2230
    const/16 v20, -0x1

    .line 2231
    .line 2232
    add-int/lit8 v2, v2, -0x1

    .line 2233
    .line 2234
    :cond_79
    sub-int/2addr v2, v15

    .line 2235
    shl-int v0, v27, v2

    .line 2236
    .line 2237
    shl-int v1, v15, v1

    .line 2238
    .line 2239
    or-int/2addr v0, v1

    .line 2240
    new-instance v1, Landroid/util/Pair;

    .line 2241
    .line 2242
    const/16 v16, 0x0

    .line 2243
    .line 2244
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2245
    .line 2246
    .line 2247
    move-result-object v2

    .line 2248
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2249
    .line 2250
    .line 2251
    move-result-object v0

    .line 2252
    invoke-direct {v1, v2, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2253
    .line 2254
    .line 2255
    return-object v1

    .line 2256
    :catch_7
    move-exception v0

    .line 2257
    new-instance v2, Ljava/lang/StringBuilder;

    .line 2258
    .line 2259
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2260
    .line 2261
    .line 2262
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2263
    .line 2264
    .line 2265
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2266
    .line 2267
    .line 2268
    move-result-object v1

    .line 2269
    invoke-static {v1, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2270
    .line 2271
    .line 2272
    goto/16 :goto_26

    .line 2273
    .line 2274
    :pswitch_6d
    array-length v0, v10

    .line 2275
    const-string v1, "Ignoring malformed AC-4 codec string: "

    .line 2276
    .line 2277
    const/4 v4, 0x4

    .line 2278
    if-eq v0, v4, :cond_7a

    .line 2279
    .line 2280
    invoke-static {v1, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 2281
    .line 2282
    .line 2283
    return-object v19

    .line 2284
    :cond_7a
    :try_start_9
    aget-object v0, v10, v15

    .line 2285
    .line 2286
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2287
    .line 2288
    .line 2289
    move-result v0

    .line 2290
    const/4 v3, 0x2

    .line 2291
    aget-object v2, v10, v3

    .line 2292
    .line 2293
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2294
    .line 2295
    .line 2296
    move-result v2

    .line 2297
    aget-object v4, v10, v13

    .line 2298
    .line 2299
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2300
    .line 2301
    .line 2302
    move-result v1
    :try_end_9
    .catch Ljava/lang/NumberFormatException; {:try_start_9 .. :try_end_9} :catch_8

    .line 2303
    if-eqz v0, :cond_7f

    .line 2304
    .line 2305
    if-eq v0, v15, :cond_7d

    .line 2306
    .line 2307
    if-eq v0, v3, :cond_7b

    .line 2308
    .line 2309
    goto :goto_22

    .line 2310
    :cond_7b
    if-ne v2, v15, :cond_7c

    .line 2311
    .line 2312
    const/16 v4, 0x402

    .line 2313
    .line 2314
    :goto_20
    const/4 v3, -0x1

    .line 2315
    goto :goto_23

    .line 2316
    :cond_7c
    if-ne v2, v3, :cond_80

    .line 2317
    .line 2318
    const/16 v3, 0x404

    .line 2319
    .line 2320
    :goto_21
    move v4, v3

    .line 2321
    goto :goto_20

    .line 2322
    :cond_7d
    if-nez v2, :cond_7e

    .line 2323
    .line 2324
    const/16 v3, 0x201

    .line 2325
    .line 2326
    goto :goto_21

    .line 2327
    :cond_7e
    if-ne v2, v15, :cond_80

    .line 2328
    .line 2329
    const/16 v3, 0x202

    .line 2330
    .line 2331
    goto :goto_21

    .line 2332
    :cond_7f
    if-nez v2, :cond_80

    .line 2333
    .line 2334
    const/16 v3, 0x101

    .line 2335
    .line 2336
    goto :goto_21

    .line 2337
    :cond_80
    :goto_22
    const/4 v3, -0x1

    .line 2338
    const/4 v4, -0x1

    .line 2339
    :goto_23
    if-ne v4, v3, :cond_81

    .line 2340
    .line 2341
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2342
    .line 2343
    const-string v3, "Unknown AC-4 profile: "

    .line 2344
    .line 2345
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2346
    .line 2347
    .line 2348
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2349
    .line 2350
    .line 2351
    const-string v0, "."

    .line 2352
    .line 2353
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2354
    .line 2355
    .line 2356
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2357
    .line 2358
    .line 2359
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2360
    .line 2361
    .line 2362
    move-result-object v0

    .line 2363
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 2364
    .line 2365
    .line 2366
    return-object v19

    .line 2367
    :cond_81
    if-eqz v1, :cond_86

    .line 2368
    .line 2369
    if-eq v1, v15, :cond_85

    .line 2370
    .line 2371
    const/4 v3, 0x2

    .line 2372
    if-eq v1, v3, :cond_84

    .line 2373
    .line 2374
    if-eq v1, v13, :cond_83

    .line 2375
    .line 2376
    const/4 v9, 0x4

    .line 2377
    if-eq v1, v9, :cond_82

    .line 2378
    .line 2379
    const/4 v3, -0x1

    .line 2380
    const/4 v8, -0x1

    .line 2381
    goto :goto_25

    .line 2382
    :cond_82
    const/4 v3, -0x1

    .line 2383
    const/16 v8, 0x10

    .line 2384
    .line 2385
    goto :goto_25

    .line 2386
    :cond_83
    move v8, v11

    .line 2387
    :goto_24
    const/4 v3, -0x1

    .line 2388
    goto :goto_25

    .line 2389
    :cond_84
    const/4 v9, 0x4

    .line 2390
    move v8, v9

    .line 2391
    goto :goto_24

    .line 2392
    :cond_85
    const/4 v3, 0x2

    .line 2393
    move v8, v3

    .line 2394
    goto :goto_24

    .line 2395
    :cond_86
    move v8, v15

    .line 2396
    goto :goto_24

    .line 2397
    :goto_25
    if-ne v8, v3, :cond_87

    .line 2398
    .line 2399
    const-string v0, "Unknown AC-4 level: "

    .line 2400
    .line 2401
    invoke-static {v1, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 2402
    .line 2403
    .line 2404
    return-object v19

    .line 2405
    :cond_87
    new-instance v0, Landroid/util/Pair;

    .line 2406
    .line 2407
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2408
    .line 2409
    .line 2410
    move-result-object v1

    .line 2411
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2412
    .line 2413
    .line 2414
    move-result-object v2

    .line 2415
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2416
    .line 2417
    .line 2418
    return-object v0

    .line 2419
    :catch_8
    invoke-static {v1, v12}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 2420
    .line 2421
    .line 2422
    :cond_88
    :goto_26
    return-object v19

    .line 2423
    :sswitch_data_0
    .sparse-switch
        0x600 -> :sswitch_a
        0x601 -> :sswitch_9
        0x602 -> :sswitch_8
        0x603 -> :sswitch_7
        0x604 -> :sswitch_6
        0x605 -> :sswitch_5
        0x606 -> :sswitch_4
        0x607 -> :sswitch_3
        0x608 -> :sswitch_2
        0x609 -> :sswitch_1
        0x61f -> :sswitch_0
    .end sparse-switch

    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    :sswitch_data_1
    .sparse-switch
        0x601 -> :sswitch_17
        0x602 -> :sswitch_16
        0x603 -> :sswitch_15
        0x604 -> :sswitch_14
        0x605 -> :sswitch_13
        0x606 -> :sswitch_12
        0x607 -> :sswitch_11
        0x608 -> :sswitch_10
        0x609 -> :sswitch_f
        0x61f -> :sswitch_e
        0x620 -> :sswitch_d
        0x621 -> :sswitch_c
        0x622 -> :sswitch_b
    .end sparse-switch

    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
    .end packed-switch

    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    :sswitch_data_2
    .sparse-switch
        0x2d9149 -> :sswitch_24
        0x2dcaea -> :sswitch_23
        0x2dd8f6 -> :sswitch_22
        0x2ddf23 -> :sswitch_21
        0x2ddf24 -> :sswitch_20
        0x30d038 -> :sswitch_1f
        0x310dbc -> :sswitch_1e
        0x3134b1 -> :sswitch_1d
        0x333790 -> :sswitch_1c
        0x35091c -> :sswitch_1b
        0x374e43 -> :sswitch_1a
        0x376aee -> :sswitch_19
        0x376ba8 -> :sswitch_18
    .end sparse-switch

    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_6d
        :pswitch_6c
        :pswitch_53
        :pswitch_42
        :pswitch_42
        :pswitch_41
        :pswitch_41
        :pswitch_3c
        :pswitch_35
        :pswitch_34
        :pswitch_30
        :pswitch_18
        :pswitch_18
    .end packed-switch

    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    :sswitch_data_3
    .sparse-switch
        0x11506 -> :sswitch_3b
        0x11509 -> :sswitch_3a
        0x11540 -> :sswitch_39
        0x11543 -> :sswitch_38
        0x11546 -> :sswitch_37
        0x11565 -> :sswitch_36
        0x12371 -> :sswitch_35
        0x123ab -> :sswitch_34
        0x123ae -> :sswitch_33
        0x123d0 -> :sswitch_32
        0x123e8 -> :sswitch_31
        0x1240a -> :sswitch_30
        0x1240d -> :sswitch_2f
        0x12444 -> :sswitch_2e
        0x12447 -> :sswitch_2d
        0x1244a -> :sswitch_2c
        0x12469 -> :sswitch_2b
        0x2178ca -> :sswitch_2a
        0x2178ef -> :sswitch_29
        0x217929 -> :sswitch_28
        0x234a46 -> :sswitch_27
        0x234a6b -> :sswitch_26
        0x234aa5 -> :sswitch_25
    .end sparse-switch

    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
    .end packed-switch

    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    :pswitch_data_4
    .packed-switch 0x3c
        :pswitch_33
        :pswitch_32
        :pswitch_31
    .end packed-switch

    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    :pswitch_data_5
    .packed-switch 0x1
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
    .end packed-switch

    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    :sswitch_data_4
    .sparse-switch
        0x259c5f -> :sswitch_3f
        0x2f8728 -> :sswitch_3e
        0x316bd1 -> :sswitch_3d
        0x333790 -> :sswitch_3c
    .end sparse-switch

    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    :pswitch_data_6
    .packed-switch 0x0
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
    .end packed-switch

    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    :pswitch_data_7
    .packed-switch 0xa
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
    .end packed-switch

    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    :pswitch_data_8
    .packed-switch 0x14
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
    .end packed-switch

    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    :pswitch_data_9
    .packed-switch 0x1e
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
    .end packed-switch

    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    :pswitch_data_a
    .packed-switch 0x28
        :pswitch_48
        :pswitch_47
        :pswitch_46
    .end packed-switch

    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    :pswitch_data_b
    .packed-switch 0x32
        :pswitch_45
        :pswitch_44
        :pswitch_43
    .end packed-switch

    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    :pswitch_data_c
    .packed-switch 0x0
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_55
        :pswitch_56
        :pswitch_54
    .end packed-switch
.end method

.method public static c(Ljava/lang/String;[Ljava/lang/String;Lz3/l;)Landroid/util/Pair;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            "Lz3/l;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x6

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    array-length v6, p1

    .line 10
    const-string v7, "Ignoring malformed HEVC codec string: "

    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    const/4 v9, 0x4

    .line 14
    if-ge v6, v9, :cond_0

    .line 15
    .line 16
    invoke-static {v7, p0}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object v8

    .line 20
    :cond_0
    aget-object v6, p1, v5

    .line 21
    .line 22
    sget-object v10, LC3/l;->c:Ljava/util/regex/Pattern;

    .line 23
    .line 24
    invoke-virtual {v10, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->matches()Z

    .line 29
    .line 30
    .line 31
    move-result v10

    .line 32
    if-nez v10, :cond_1

    .line 33
    .line 34
    invoke-static {v7, p0}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-object v8

    .line 38
    :cond_1
    invoke-virtual {v6, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-string v6, "1"

    .line 43
    .line 44
    invoke-virtual {v6, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    const/16 v7, 0x1000

    .line 49
    .line 50
    if-eqz v6, :cond_2

    .line 51
    .line 52
    move p0, v5

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const-string v6, "2"

    .line 55
    .line 56
    invoke-virtual {v6, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-eqz v6, :cond_4

    .line 61
    .line 62
    if-eqz p2, :cond_3

    .line 63
    .line 64
    iget p0, p2, Lz3/l;->c:I

    .line 65
    .line 66
    if-ne p0, v3, :cond_3

    .line 67
    .line 68
    move p0, v7

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    move p0, v4

    .line 71
    goto :goto_0

    .line 72
    :cond_4
    const-string p2, "6"

    .line 73
    .line 74
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    if-eqz p2, :cond_21

    .line 79
    .line 80
    move p0, v3

    .line 81
    :goto_0
    aget-object p1, p1, v2

    .line 82
    .line 83
    if-nez p1, :cond_5

    .line 84
    .line 85
    :goto_1
    move-object p2, v8

    .line 86
    goto/16 :goto_4

    .line 87
    .line 88
    :cond_5
    const/4 p2, -0x1

    .line 89
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    sparse-switch v6, :sswitch_data_0

    .line 94
    .line 95
    .line 96
    :goto_2
    move v2, p2

    .line 97
    goto/16 :goto_3

    .line 98
    .line 99
    :sswitch_0
    const-string v2, "L186"

    .line 100
    .line 101
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_6

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    const/16 v2, 0x19

    .line 109
    .line 110
    goto/16 :goto_3

    .line 111
    .line 112
    :sswitch_1
    const-string v2, "L183"

    .line 113
    .line 114
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-nez v2, :cond_7

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_7
    const/16 v2, 0x18

    .line 122
    .line 123
    goto/16 :goto_3

    .line 124
    .line 125
    :sswitch_2
    const-string v2, "L180"

    .line 126
    .line 127
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-nez v2, :cond_8

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_8
    const/16 v2, 0x17

    .line 135
    .line 136
    goto/16 :goto_3

    .line 137
    .line 138
    :sswitch_3
    const-string v2, "L156"

    .line 139
    .line 140
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-nez v2, :cond_9

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_9
    const/16 v2, 0x16

    .line 148
    .line 149
    goto/16 :goto_3

    .line 150
    .line 151
    :sswitch_4
    const-string v2, "L153"

    .line 152
    .line 153
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-nez v2, :cond_a

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_a
    const/16 v2, 0x15

    .line 161
    .line 162
    goto/16 :goto_3

    .line 163
    .line 164
    :sswitch_5
    const-string v2, "L150"

    .line 165
    .line 166
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-nez v2, :cond_b

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_b
    const/16 v2, 0x14

    .line 174
    .line 175
    goto/16 :goto_3

    .line 176
    .line 177
    :sswitch_6
    const-string v2, "L123"

    .line 178
    .line 179
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-nez v2, :cond_c

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_c
    const/16 v2, 0x13

    .line 187
    .line 188
    goto/16 :goto_3

    .line 189
    .line 190
    :sswitch_7
    const-string v2, "L120"

    .line 191
    .line 192
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    if-nez v2, :cond_d

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_d
    const/16 v2, 0x12

    .line 200
    .line 201
    goto/16 :goto_3

    .line 202
    .line 203
    :sswitch_8
    const-string v2, "H186"

    .line 204
    .line 205
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-nez v2, :cond_e

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_e
    const/16 v2, 0x11

    .line 213
    .line 214
    goto/16 :goto_3

    .line 215
    .line 216
    :sswitch_9
    const-string v2, "H183"

    .line 217
    .line 218
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    if-nez v2, :cond_f

    .line 223
    .line 224
    goto/16 :goto_2

    .line 225
    .line 226
    :cond_f
    move v2, v0

    .line 227
    goto/16 :goto_3

    .line 228
    .line 229
    :sswitch_a
    const-string v2, "H180"

    .line 230
    .line 231
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    if-nez v2, :cond_10

    .line 236
    .line 237
    goto/16 :goto_2

    .line 238
    .line 239
    :cond_10
    const/16 v2, 0xf

    .line 240
    .line 241
    goto/16 :goto_3

    .line 242
    .line 243
    :sswitch_b
    const-string v2, "H156"

    .line 244
    .line 245
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    if-nez v2, :cond_11

    .line 250
    .line 251
    goto/16 :goto_2

    .line 252
    .line 253
    :cond_11
    const/16 v2, 0xe

    .line 254
    .line 255
    goto/16 :goto_3

    .line 256
    .line 257
    :sswitch_c
    const-string v2, "H153"

    .line 258
    .line 259
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    if-nez v2, :cond_12

    .line 264
    .line 265
    goto/16 :goto_2

    .line 266
    .line 267
    :cond_12
    const/16 v2, 0xd

    .line 268
    .line 269
    goto/16 :goto_3

    .line 270
    .line 271
    :sswitch_d
    const-string v2, "H150"

    .line 272
    .line 273
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-nez v2, :cond_13

    .line 278
    .line 279
    goto/16 :goto_2

    .line 280
    .line 281
    :cond_13
    const/16 v2, 0xc

    .line 282
    .line 283
    goto/16 :goto_3

    .line 284
    .line 285
    :sswitch_e
    const-string v2, "H123"

    .line 286
    .line 287
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    if-nez v2, :cond_14

    .line 292
    .line 293
    goto/16 :goto_2

    .line 294
    .line 295
    :cond_14
    const/16 v2, 0xb

    .line 296
    .line 297
    goto/16 :goto_3

    .line 298
    .line 299
    :sswitch_f
    const-string v2, "H120"

    .line 300
    .line 301
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    if-nez v2, :cond_15

    .line 306
    .line 307
    goto/16 :goto_2

    .line 308
    .line 309
    :cond_15
    const/16 v2, 0xa

    .line 310
    .line 311
    goto/16 :goto_3

    .line 312
    .line 313
    :sswitch_10
    const-string v2, "L93"

    .line 314
    .line 315
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    if-nez v2, :cond_16

    .line 320
    .line 321
    goto/16 :goto_2

    .line 322
    .line 323
    :cond_16
    const/16 v2, 0x9

    .line 324
    .line 325
    goto/16 :goto_3

    .line 326
    .line 327
    :sswitch_11
    const-string v2, "L90"

    .line 328
    .line 329
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v2

    .line 333
    if-nez v2, :cond_17

    .line 334
    .line 335
    goto/16 :goto_2

    .line 336
    .line 337
    :cond_17
    move v2, v1

    .line 338
    goto/16 :goto_3

    .line 339
    .line 340
    :sswitch_12
    const-string v2, "L63"

    .line 341
    .line 342
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v2

    .line 346
    if-nez v2, :cond_18

    .line 347
    .line 348
    goto/16 :goto_2

    .line 349
    .line 350
    :cond_18
    const/4 v2, 0x7

    .line 351
    goto :goto_3

    .line 352
    :sswitch_13
    const-string v2, "L60"

    .line 353
    .line 354
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v2

    .line 358
    if-nez v2, :cond_19

    .line 359
    .line 360
    goto/16 :goto_2

    .line 361
    .line 362
    :cond_19
    move v2, v3

    .line 363
    goto :goto_3

    .line 364
    :sswitch_14
    const-string v2, "L30"

    .line 365
    .line 366
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v2

    .line 370
    if-nez v2, :cond_1a

    .line 371
    .line 372
    goto/16 :goto_2

    .line 373
    .line 374
    :cond_1a
    const/4 v2, 0x5

    .line 375
    goto :goto_3

    .line 376
    :sswitch_15
    const-string v2, "H93"

    .line 377
    .line 378
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    if-nez v2, :cond_1b

    .line 383
    .line 384
    goto/16 :goto_2

    .line 385
    .line 386
    :cond_1b
    move v2, v9

    .line 387
    goto :goto_3

    .line 388
    :sswitch_16
    const-string v3, "H90"

    .line 389
    .line 390
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v3

    .line 394
    if-nez v3, :cond_1f

    .line 395
    .line 396
    goto/16 :goto_2

    .line 397
    .line 398
    :sswitch_17
    const-string v2, "H63"

    .line 399
    .line 400
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-nez v2, :cond_1c

    .line 405
    .line 406
    goto/16 :goto_2

    .line 407
    .line 408
    :cond_1c
    move v2, v4

    .line 409
    goto :goto_3

    .line 410
    :sswitch_18
    const-string v2, "H60"

    .line 411
    .line 412
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    if-nez v2, :cond_1d

    .line 417
    .line 418
    goto/16 :goto_2

    .line 419
    .line 420
    :cond_1d
    move v2, v5

    .line 421
    goto :goto_3

    .line 422
    :sswitch_19
    const-string v2, "H30"

    .line 423
    .line 424
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    if-nez v2, :cond_1e

    .line 429
    .line 430
    goto/16 :goto_2

    .line 431
    .line 432
    :cond_1e
    const/4 v2, 0x0

    .line 433
    :cond_1f
    :goto_3
    packed-switch v2, :pswitch_data_0

    .line 434
    .line 435
    .line 436
    goto/16 :goto_1

    .line 437
    .line 438
    :pswitch_0
    const/high16 p2, 0x1000000

    .line 439
    .line 440
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 441
    .line 442
    .line 443
    move-result-object p2

    .line 444
    goto/16 :goto_4

    .line 445
    .line 446
    :pswitch_1
    const/high16 p2, 0x400000

    .line 447
    .line 448
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 449
    .line 450
    .line 451
    move-result-object p2

    .line 452
    goto/16 :goto_4

    .line 453
    .line 454
    :pswitch_2
    const/high16 p2, 0x100000

    .line 455
    .line 456
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 457
    .line 458
    .line 459
    move-result-object p2

    .line 460
    goto/16 :goto_4

    .line 461
    .line 462
    :pswitch_3
    const/high16 p2, 0x40000

    .line 463
    .line 464
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 465
    .line 466
    .line 467
    move-result-object p2

    .line 468
    goto/16 :goto_4

    .line 469
    .line 470
    :pswitch_4
    const/high16 p2, 0x10000

    .line 471
    .line 472
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 473
    .line 474
    .line 475
    move-result-object p2

    .line 476
    goto/16 :goto_4

    .line 477
    .line 478
    :pswitch_5
    const/16 p2, 0x4000

    .line 479
    .line 480
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 481
    .line 482
    .line 483
    move-result-object p2

    .line 484
    goto/16 :goto_4

    .line 485
    .line 486
    :pswitch_6
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 487
    .line 488
    .line 489
    move-result-object p2

    .line 490
    goto/16 :goto_4

    .line 491
    .line 492
    :pswitch_7
    const/16 p2, 0x400

    .line 493
    .line 494
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 495
    .line 496
    .line 497
    move-result-object p2

    .line 498
    goto/16 :goto_4

    .line 499
    .line 500
    :pswitch_8
    const/high16 p2, 0x2000000

    .line 501
    .line 502
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 503
    .line 504
    .line 505
    move-result-object p2

    .line 506
    goto/16 :goto_4

    .line 507
    .line 508
    :pswitch_9
    const/high16 p2, 0x800000

    .line 509
    .line 510
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 511
    .line 512
    .line 513
    move-result-object p2

    .line 514
    goto/16 :goto_4

    .line 515
    .line 516
    :pswitch_a
    const/high16 p2, 0x200000

    .line 517
    .line 518
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 519
    .line 520
    .line 521
    move-result-object p2

    .line 522
    goto :goto_4

    .line 523
    :pswitch_b
    const/high16 p2, 0x80000

    .line 524
    .line 525
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 526
    .line 527
    .line 528
    move-result-object p2

    .line 529
    goto :goto_4

    .line 530
    :pswitch_c
    const/high16 p2, 0x20000

    .line 531
    .line 532
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 533
    .line 534
    .line 535
    move-result-object p2

    .line 536
    goto :goto_4

    .line 537
    :pswitch_d
    const p2, 0x8000

    .line 538
    .line 539
    .line 540
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 541
    .line 542
    .line 543
    move-result-object p2

    .line 544
    goto :goto_4

    .line 545
    :pswitch_e
    const/16 p2, 0x2000

    .line 546
    .line 547
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 548
    .line 549
    .line 550
    move-result-object p2

    .line 551
    goto :goto_4

    .line 552
    :pswitch_f
    const/16 p2, 0x800

    .line 553
    .line 554
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 555
    .line 556
    .line 557
    move-result-object p2

    .line 558
    goto :goto_4

    .line 559
    :pswitch_10
    const/16 p2, 0x100

    .line 560
    .line 561
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 562
    .line 563
    .line 564
    move-result-object p2

    .line 565
    goto :goto_4

    .line 566
    :pswitch_11
    const/16 p2, 0x40

    .line 567
    .line 568
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 569
    .line 570
    .line 571
    move-result-object p2

    .line 572
    goto :goto_4

    .line 573
    :pswitch_12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 574
    .line 575
    .line 576
    move-result-object p2

    .line 577
    goto :goto_4

    .line 578
    :pswitch_13
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 579
    .line 580
    .line 581
    move-result-object p2

    .line 582
    goto :goto_4

    .line 583
    :pswitch_14
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 584
    .line 585
    .line 586
    move-result-object p2

    .line 587
    goto :goto_4

    .line 588
    :pswitch_15
    const/16 p2, 0x200

    .line 589
    .line 590
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 591
    .line 592
    .line 593
    move-result-object p2

    .line 594
    goto :goto_4

    .line 595
    :pswitch_16
    const/16 p2, 0x80

    .line 596
    .line 597
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 598
    .line 599
    .line 600
    move-result-object p2

    .line 601
    goto :goto_4

    .line 602
    :pswitch_17
    const/16 p2, 0x20

    .line 603
    .line 604
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 605
    .line 606
    .line 607
    move-result-object p2

    .line 608
    goto :goto_4

    .line 609
    :pswitch_18
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 610
    .line 611
    .line 612
    move-result-object p2

    .line 613
    goto :goto_4

    .line 614
    :pswitch_19
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 615
    .line 616
    .line 617
    move-result-object p2

    .line 618
    :goto_4
    if-nez p2, :cond_20

    .line 619
    .line 620
    const-string p0, "Unknown HEVC level string: "

    .line 621
    .line 622
    invoke-static {p0, p1}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 623
    .line 624
    .line 625
    return-object v8

    .line 626
    :cond_20
    new-instance p1, Landroid/util/Pair;

    .line 627
    .line 628
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 629
    .line 630
    .line 631
    move-result-object p0

    .line 632
    invoke-direct {p1, p0, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 633
    .line 634
    .line 635
    return-object p1

    .line 636
    :cond_21
    const-string p1, "Unknown HEVC profile string: "

    .line 637
    .line 638
    invoke-static {p1, p0}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    return-object v8

    .line 642
    nop

    .line 643
    :sswitch_data_0
    .sparse-switch
        0x114a5 -> :sswitch_19
        0x11502 -> :sswitch_18
        0x11505 -> :sswitch_17
        0x1155f -> :sswitch_16
        0x11562 -> :sswitch_15
        0x123a9 -> :sswitch_14
        0x12406 -> :sswitch_13
        0x12409 -> :sswitch_12
        0x12463 -> :sswitch_11
        0x12466 -> :sswitch_10
        0x2178e7 -> :sswitch_f
        0x2178ea -> :sswitch_e
        0x217944 -> :sswitch_d
        0x217947 -> :sswitch_c
        0x21794a -> :sswitch_b
        0x2179a1 -> :sswitch_a
        0x2179a4 -> :sswitch_9
        0x2179a7 -> :sswitch_8
        0x234a63 -> :sswitch_7
        0x234a66 -> :sswitch_6
        0x234ac0 -> :sswitch_5
        0x234ac3 -> :sswitch_4
        0x234ac6 -> :sswitch_3
        0x234b1d -> :sswitch_2
        0x234b20 -> :sswitch_1
        0x234b23 -> :sswitch_0
    .end sparse-switch

    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
