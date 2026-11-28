.class public final Lcom/google/android/gms/internal/measurement/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/q;
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/android/gms/internal/measurement/q;",
        "Ljava/lang/Iterable<",
        "Lcom/google/android/gms/internal/measurement/q;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string p1, "StringValue cannot be null."

    .line 12
    .line 13
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p0
.end method


# virtual methods
.method public final c()Lcom/google/android/gms/internal/measurement/q;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/s;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final d()Ljava/lang/Double;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    :try_start_0
    invoke-static {p0}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    .line 17
    .line 18
    .line 19
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    return-object p0

    .line 21
    :catch_0
    const-wide/high16 v0, 0x7ff8000000000000L    # Double.NaN

    .line 22
    .line 23
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/google/android/gms/internal/measurement/s;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, Lcom/google/android/gms/internal/measurement/s;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final f()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    xor-int/lit8 p0, p0, 0x1

    .line 8
    .line 9
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final g()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/google/android/gms/internal/measurement/q;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/v;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/v;-><init>(Lcom/google/android/gms/internal/measurement/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/google/android/gms/internal/measurement/q;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/u;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/u;-><init>(Lcom/google/android/gms/internal/measurement/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final r(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;
    .locals 28

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const-string v6, "trim"

    .line 4
    .line 5
    const-string v7, "concat"

    .line 6
    .line 7
    const-string v11, "charAt"

    .line 8
    .line 9
    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v12

    .line 13
    const-string v13, "toLocaleUpperCase"

    .line 14
    .line 15
    const-string v14, "toString"

    .line 16
    .line 17
    const-string v15, "toLocaleLowerCase"

    .line 18
    .line 19
    const/16 v16, -0x1

    .line 20
    .line 21
    const-string v5, "toLowerCase"

    .line 22
    .line 23
    const-string v4, "substring"

    .line 24
    .line 25
    const-string v10, "split"

    .line 26
    .line 27
    const-string v9, "slice"

    .line 28
    .line 29
    const-string v8, "search"

    .line 30
    .line 31
    move/from16 v20, v12

    .line 32
    .line 33
    const-string v12, "replace"

    .line 34
    .line 35
    const-string v2, "match"

    .line 36
    .line 37
    const-string v3, "lastIndexOf"

    .line 38
    .line 39
    move-object/from16 v21, v11

    .line 40
    .line 41
    const-string v11, "indexOf"

    .line 42
    .line 43
    const-string v0, "hasOwnProperty"

    .line 44
    .line 45
    move-object/from16 v22, v6

    .line 46
    .line 47
    const-string v6, "toUpperCase"

    .line 48
    .line 49
    if-nez v20, :cond_1

    .line 50
    .line 51
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v20

    .line 55
    if-nez v20, :cond_1

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v20

    .line 61
    if-nez v20, :cond_1

    .line 62
    .line 63
    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v20

    .line 67
    if-nez v20, :cond_1

    .line 68
    .line 69
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v20

    .line 73
    if-nez v20, :cond_1

    .line 74
    .line 75
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v20

    .line 79
    if-nez v20, :cond_1

    .line 80
    .line 81
    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v20

    .line 85
    if-nez v20, :cond_1

    .line 86
    .line 87
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v20

    .line 91
    if-nez v20, :cond_1

    .line 92
    .line 93
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v20

    .line 97
    if-nez v20, :cond_1

    .line 98
    .line 99
    invoke-virtual {v10, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v20

    .line 103
    if-nez v20, :cond_1

    .line 104
    .line 105
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v20

    .line 109
    if-nez v20, :cond_1

    .line 110
    .line 111
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v20

    .line 115
    if-nez v20, :cond_1

    .line 116
    .line 117
    invoke-virtual {v15, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v20

    .line 121
    if-nez v20, :cond_1

    .line 122
    .line 123
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v20

    .line 127
    if-nez v20, :cond_1

    .line 128
    .line 129
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v20

    .line 133
    if-nez v20, :cond_1

    .line 134
    .line 135
    invoke-virtual {v13, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v20

    .line 139
    if-nez v20, :cond_1

    .line 140
    .line 141
    move-object/from16 v20, v0

    .line 142
    .line 143
    move-object/from16 v0, v22

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v22

    .line 149
    if-eqz v22, :cond_0

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 153
    .line 154
    const-string v2, " is not a String function"

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw v0

    .line 164
    :cond_1
    move-object/from16 v20, v0

    .line 165
    .line 166
    move-object/from16 v0, v22

    .line 167
    .line 168
    :goto_0
    const-string v22, "undefined"

    .line 169
    .line 170
    move-object/from16 v23, v14

    .line 171
    .line 172
    move-object/from16 v24, v15

    .line 173
    .line 174
    const-wide/16 v25, 0x0

    .line 175
    .line 176
    move-object/from16 v14, p0

    .line 177
    .line 178
    iget-object v15, v14, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 181
    .line 182
    .line 183
    move-result v27

    .line 184
    sparse-switch v27, :sswitch_data_0

    .line 185
    .line 186
    .line 187
    :goto_1
    move/from16 v1, v16

    .line 188
    .line 189
    :goto_2
    move-object/from16 v7, v20

    .line 190
    .line 191
    move-object/from16 v0, v21

    .line 192
    .line 193
    goto/16 :goto_5

    .line 194
    .line 195
    :sswitch_0
    invoke-virtual {v1, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-nez v0, :cond_2

    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_2
    const/16 v0, 0x10

    .line 203
    .line 204
    goto/16 :goto_3

    .line 205
    .line 206
    :sswitch_1
    invoke-virtual {v1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-nez v0, :cond_3

    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_3
    const/16 v0, 0xf

    .line 214
    .line 215
    goto/16 :goto_3

    .line 216
    .line 217
    :sswitch_2
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-nez v0, :cond_4

    .line 222
    .line 223
    goto :goto_1

    .line 224
    :cond_4
    const/16 v0, 0xe

    .line 225
    .line 226
    goto/16 :goto_3

    .line 227
    .line 228
    :sswitch_3
    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-nez v0, :cond_5

    .line 233
    .line 234
    goto :goto_1

    .line 235
    :cond_5
    const/16 v0, 0xd

    .line 236
    .line 237
    goto/16 :goto_3

    .line 238
    .line 239
    :sswitch_4
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-nez v0, :cond_6

    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_6
    const/16 v0, 0xc

    .line 247
    .line 248
    goto :goto_3

    .line 249
    :sswitch_5
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-nez v0, :cond_7

    .line 254
    .line 255
    goto :goto_1

    .line 256
    :cond_7
    const/16 v0, 0xb

    .line 257
    .line 258
    goto :goto_3

    .line 259
    :sswitch_6
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-nez v0, :cond_8

    .line 264
    .line 265
    goto :goto_1

    .line 266
    :cond_8
    const/16 v0, 0xa

    .line 267
    .line 268
    goto :goto_3

    .line 269
    :sswitch_7
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    if-nez v0, :cond_9

    .line 274
    .line 275
    goto :goto_1

    .line 276
    :cond_9
    const/16 v0, 0x9

    .line 277
    .line 278
    goto :goto_3

    .line 279
    :sswitch_8
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-nez v0, :cond_a

    .line 284
    .line 285
    goto :goto_1

    .line 286
    :cond_a
    const/16 v0, 0x8

    .line 287
    .line 288
    goto :goto_3

    .line 289
    :sswitch_9
    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    if-nez v0, :cond_b

    .line 294
    .line 295
    goto :goto_1

    .line 296
    :cond_b
    const/4 v0, 0x7

    .line 297
    goto :goto_3

    .line 298
    :sswitch_a
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    if-nez v0, :cond_c

    .line 303
    .line 304
    goto :goto_1

    .line 305
    :cond_c
    const/4 v0, 0x6

    .line 306
    goto :goto_3

    .line 307
    :sswitch_b
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v0

    .line 311
    if-nez v0, :cond_d

    .line 312
    .line 313
    goto :goto_1

    .line 314
    :cond_d
    const/4 v0, 0x5

    .line 315
    goto :goto_3

    .line 316
    :sswitch_c
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    if-nez v0, :cond_e

    .line 321
    .line 322
    goto/16 :goto_1

    .line 323
    .line 324
    :cond_e
    const/4 v0, 0x4

    .line 325
    :goto_3
    move v1, v0

    .line 326
    goto/16 :goto_2

    .line 327
    .line 328
    :sswitch_d
    move-object/from16 v0, v21

    .line 329
    .line 330
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    if-nez v1, :cond_f

    .line 335
    .line 336
    goto :goto_4

    .line 337
    :cond_f
    move-object/from16 v7, v20

    .line 338
    .line 339
    const/4 v1, 0x3

    .line 340
    goto :goto_5

    .line 341
    :sswitch_e
    move-object/from16 v0, v21

    .line 342
    .line 343
    move-object/from16 v7, v24

    .line 344
    .line 345
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v1

    .line 349
    if-nez v1, :cond_10

    .line 350
    .line 351
    goto :goto_4

    .line 352
    :cond_10
    move-object/from16 v7, v20

    .line 353
    .line 354
    const/4 v1, 0x2

    .line 355
    goto :goto_5

    .line 356
    :sswitch_f
    move-object/from16 v0, v21

    .line 357
    .line 358
    move-object/from16 v7, v23

    .line 359
    .line 360
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    if-nez v1, :cond_11

    .line 365
    .line 366
    :goto_4
    move/from16 v1, v16

    .line 367
    .line 368
    move-object/from16 v7, v20

    .line 369
    .line 370
    goto :goto_5

    .line 371
    :cond_11
    move-object/from16 v7, v20

    .line 372
    .line 373
    const/4 v1, 0x1

    .line 374
    goto :goto_5

    .line 375
    :sswitch_10
    move-object/from16 v7, v20

    .line 376
    .line 377
    move-object/from16 v0, v21

    .line 378
    .line 379
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-nez v1, :cond_12

    .line 384
    .line 385
    move/from16 v1, v16

    .line 386
    .line 387
    goto :goto_5

    .line 388
    :cond_12
    const/4 v1, 0x0

    .line 389
    :goto_5
    packed-switch v1, :pswitch_data_0

    .line 390
    .line 391
    .line 392
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 393
    .line 394
    const-string v1, "Command not supported"

    .line 395
    .line 396
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    throw v0

    .line 400
    :pswitch_0
    move-object/from16 v1, p3

    .line 401
    .line 402
    const/4 v0, 0x2

    .line 403
    invoke-static {v0, v11, v1}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    if-gtz v0, :cond_13

    .line 411
    .line 412
    move-object/from16 v5, p2

    .line 413
    .line 414
    :goto_6
    move-object/from16 v0, v22

    .line 415
    .line 416
    goto :goto_7

    .line 417
    :cond_13
    const/4 v0, 0x0

    .line 418
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 423
    .line 424
    move-object/from16 v5, p2

    .line 425
    .line 426
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 427
    .line 428
    invoke-virtual {v2, v5, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v22

    .line 436
    goto :goto_6

    .line 437
    :goto_7
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 438
    .line 439
    .line 440
    move-result v2

    .line 441
    const/4 v3, 0x2

    .line 442
    if-ge v2, v3, :cond_14

    .line 443
    .line 444
    move-wide/from16 v1, v25

    .line 445
    .line 446
    goto :goto_8

    .line 447
    :cond_14
    const/4 v2, 0x1

    .line 448
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v1

    .line 452
    check-cast v1, Lcom/google/android/gms/internal/measurement/q;

    .line 453
    .line 454
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 455
    .line 456
    invoke-virtual {v2, v5, v1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 465
    .line 466
    .line 467
    move-result-wide v1

    .line 468
    :goto_8
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/measurement/z1;->a(D)D

    .line 469
    .line 470
    .line 471
    move-result-wide v1

    .line 472
    new-instance v3, Lcom/google/android/gms/internal/measurement/j;

    .line 473
    .line 474
    double-to-int v1, v1

    .line 475
    invoke-virtual {v15, v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 476
    .line 477
    .line 478
    move-result v0

    .line 479
    int-to-double v0, v0

    .line 480
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-direct {v3, v0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 485
    .line 486
    .line 487
    return-object v3

    .line 488
    :pswitch_1
    move-object/from16 v5, p2

    .line 489
    .line 490
    move-object/from16 v1, p3

    .line 491
    .line 492
    const/4 v0, 0x2

    .line 493
    invoke-static {v0, v12, v1}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 494
    .line 495
    .line 496
    sget-object v0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 497
    .line 498
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 499
    .line 500
    .line 501
    move-result v2

    .line 502
    if-nez v2, :cond_15

    .line 503
    .line 504
    const/4 v2, 0x0

    .line 505
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    check-cast v3, Lcom/google/android/gms/internal/measurement/q;

    .line 510
    .line 511
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 512
    .line 513
    invoke-virtual {v2, v5, v3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    invoke-interface {v2}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v22

    .line 521
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 522
    .line 523
    .line 524
    move-result v2

    .line 525
    const/4 v3, 0x1

    .line 526
    if-le v2, v3, :cond_15

    .line 527
    .line 528
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 533
    .line 534
    iget-object v1, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 535
    .line 536
    invoke-virtual {v1, v5, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    :cond_15
    move-object/from16 v1, v22

    .line 541
    .line 542
    invoke-virtual {v15, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 543
    .line 544
    .line 545
    move-result v2

    .line 546
    if-gez v2, :cond_16

    .line 547
    .line 548
    goto/16 :goto_1a

    .line 549
    .line 550
    :cond_16
    instance-of v3, v0, Lcom/google/android/gms/internal/measurement/m;

    .line 551
    .line 552
    if-eqz v3, :cond_17

    .line 553
    .line 554
    check-cast v0, Lcom/google/android/gms/internal/measurement/m;

    .line 555
    .line 556
    new-instance v3, Lcom/google/android/gms/internal/measurement/s;

    .line 557
    .line 558
    invoke-direct {v3, v1}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    new-instance v4, Lcom/google/android/gms/internal/measurement/j;

    .line 562
    .line 563
    int-to-double v6, v2

    .line 564
    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 565
    .line 566
    .line 567
    move-result-object v6

    .line 568
    invoke-direct {v4, v6}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 569
    .line 570
    .line 571
    const/4 v6, 0x3

    .line 572
    new-array v6, v6, [Lcom/google/android/gms/internal/measurement/q;

    .line 573
    .line 574
    const/4 v7, 0x0

    .line 575
    aput-object v3, v6, v7

    .line 576
    .line 577
    const/16 v17, 0x1

    .line 578
    .line 579
    aput-object v4, v6, v17

    .line 580
    .line 581
    const/16 v19, 0x2

    .line 582
    .line 583
    aput-object v14, v6, v19

    .line 584
    .line 585
    invoke-static {v6}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 586
    .line 587
    .line 588
    move-result-object v3

    .line 589
    invoke-virtual {v0, v5, v3}, Lcom/google/android/gms/internal/measurement/m;->a(Lcom/google/android/gms/internal/measurement/m2;Ljava/util/List;)Lcom/google/android/gms/internal/measurement/q;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    goto :goto_9

    .line 594
    :cond_17
    const/4 v7, 0x0

    .line 595
    :goto_9
    new-instance v3, Lcom/google/android/gms/internal/measurement/s;

    .line 596
    .line 597
    invoke-virtual {v15, v7, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v4

    .line 601
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 606
    .line 607
    .line 608
    move-result v1

    .line 609
    add-int/2addr v1, v2

    .line 610
    invoke-virtual {v15, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v1

    .line 614
    invoke-static {v4, v0, v1}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    invoke-direct {v3, v0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    return-object v3

    .line 622
    :pswitch_2
    move-object/from16 v5, p2

    .line 623
    .line 624
    move-object/from16 v1, p3

    .line 625
    .line 626
    const/4 v0, 0x2

    .line 627
    const/4 v7, 0x0

    .line 628
    invoke-static {v0, v4, v1}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 629
    .line 630
    .line 631
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 632
    .line 633
    .line 634
    move-result v0

    .line 635
    if-nez v0, :cond_18

    .line 636
    .line 637
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 638
    .line 639
    .line 640
    move-result-object v0

    .line 641
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 642
    .line 643
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 644
    .line 645
    invoke-virtual {v2, v5, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 646
    .line 647
    .line 648
    move-result-object v0

    .line 649
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 650
    .line 651
    .line 652
    move-result-object v0

    .line 653
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 654
    .line 655
    .line 656
    move-result-wide v2

    .line 657
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/measurement/z1;->a(D)D

    .line 658
    .line 659
    .line 660
    move-result-wide v2

    .line 661
    double-to-int v0, v2

    .line 662
    goto :goto_a

    .line 663
    :cond_18
    const/4 v0, 0x0

    .line 664
    :goto_a
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 665
    .line 666
    .line 667
    move-result v2

    .line 668
    const/4 v3, 0x1

    .line 669
    if-le v2, v3, :cond_19

    .line 670
    .line 671
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v1

    .line 675
    check-cast v1, Lcom/google/android/gms/internal/measurement/q;

    .line 676
    .line 677
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 678
    .line 679
    invoke-virtual {v2, v5, v1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 680
    .line 681
    .line 682
    move-result-object v1

    .line 683
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 684
    .line 685
    .line 686
    move-result-object v1

    .line 687
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 688
    .line 689
    .line 690
    move-result-wide v1

    .line 691
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/measurement/z1;->a(D)D

    .line 692
    .line 693
    .line 694
    move-result-wide v1

    .line 695
    double-to-int v1, v1

    .line 696
    :goto_b
    const/4 v2, 0x0

    .line 697
    goto :goto_c

    .line 698
    :cond_19
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 699
    .line 700
    .line 701
    move-result v1

    .line 702
    goto :goto_b

    .line 703
    :goto_c
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 704
    .line 705
    .line 706
    move-result v0

    .line 707
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 708
    .line 709
    .line 710
    move-result v3

    .line 711
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 712
    .line 713
    .line 714
    move-result v0

    .line 715
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 716
    .line 717
    .line 718
    move-result v1

    .line 719
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 720
    .line 721
    .line 722
    move-result v2

    .line 723
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 724
    .line 725
    .line 726
    move-result v1

    .line 727
    new-instance v2, Lcom/google/android/gms/internal/measurement/s;

    .line 728
    .line 729
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 730
    .line 731
    .line 732
    move-result v3

    .line 733
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 734
    .line 735
    .line 736
    move-result v0

    .line 737
    invoke-virtual {v15, v3, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v0

    .line 741
    invoke-direct {v2, v0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 742
    .line 743
    .line 744
    return-object v2

    .line 745
    :pswitch_3
    move-object/from16 v5, p2

    .line 746
    .line 747
    move-object/from16 v1, p3

    .line 748
    .line 749
    const/4 v0, 0x2

    .line 750
    invoke-static {v0, v10, v1}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 751
    .line 752
    .line 753
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 754
    .line 755
    .line 756
    move-result v0

    .line 757
    if-nez v0, :cond_1a

    .line 758
    .line 759
    new-instance v0, Lcom/google/android/gms/internal/measurement/g;

    .line 760
    .line 761
    const/4 v3, 0x1

    .line 762
    new-array v1, v3, [Lcom/google/android/gms/internal/measurement/q;

    .line 763
    .line 764
    const/4 v2, 0x0

    .line 765
    aput-object v14, v1, v2

    .line 766
    .line 767
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/g;-><init>([Lcom/google/android/gms/internal/measurement/q;)V

    .line 768
    .line 769
    .line 770
    return-object v0

    .line 771
    :cond_1a
    const/4 v2, 0x0

    .line 772
    new-instance v0, Ljava/util/ArrayList;

    .line 773
    .line 774
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 775
    .line 776
    .line 777
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 778
    .line 779
    .line 780
    move-result v3

    .line 781
    if-eqz v3, :cond_1b

    .line 782
    .line 783
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 784
    .line 785
    .line 786
    goto/16 :goto_10

    .line 787
    .line 788
    :cond_1b
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    move-result-object v3

    .line 792
    check-cast v3, Lcom/google/android/gms/internal/measurement/q;

    .line 793
    .line 794
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 795
    .line 796
    invoke-virtual {v2, v5, v3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 797
    .line 798
    .line 799
    move-result-object v2

    .line 800
    invoke-interface {v2}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 801
    .line 802
    .line 803
    move-result-object v2

    .line 804
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 805
    .line 806
    .line 807
    move-result v3

    .line 808
    const/4 v4, 0x1

    .line 809
    if-le v3, v4, :cond_1c

    .line 810
    .line 811
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 812
    .line 813
    .line 814
    move-result-object v1

    .line 815
    check-cast v1, Lcom/google/android/gms/internal/measurement/q;

    .line 816
    .line 817
    iget-object v3, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 818
    .line 819
    invoke-virtual {v3, v5, v1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 820
    .line 821
    .line 822
    move-result-object v1

    .line 823
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 824
    .line 825
    .line 826
    move-result-object v1

    .line 827
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 828
    .line 829
    .line 830
    move-result-wide v3

    .line 831
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 832
    .line 833
    .line 834
    move-result v1

    .line 835
    int-to-long v3, v1

    .line 836
    const-wide v5, 0xffffffffL

    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    and-long/2addr v3, v5

    .line 842
    goto :goto_d

    .line 843
    :cond_1c
    const-wide/32 v3, 0x7fffffff

    .line 844
    .line 845
    .line 846
    :goto_d
    const-wide/16 v5, 0x0

    .line 847
    .line 848
    cmp-long v1, v3, v5

    .line 849
    .line 850
    if-nez v1, :cond_1d

    .line 851
    .line 852
    new-instance v0, Lcom/google/android/gms/internal/measurement/g;

    .line 853
    .line 854
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/g;-><init>()V

    .line 855
    .line 856
    .line 857
    return-object v0

    .line 858
    :cond_1d
    invoke-static {v2}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    .line 859
    .line 860
    .line 861
    move-result-object v1

    .line 862
    long-to-int v5, v3

    .line 863
    const/16 v17, 0x1

    .line 864
    .line 865
    add-int/lit8 v5, v5, 0x1

    .line 866
    .line 867
    invoke-virtual {v15, v1, v5}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 868
    .line 869
    .line 870
    move-result-object v1

    .line 871
    array-length v5, v1

    .line 872
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 873
    .line 874
    .line 875
    move-result v2

    .line 876
    if-eqz v2, :cond_1e

    .line 877
    .line 878
    array-length v2, v1

    .line 879
    if-lez v2, :cond_1e

    .line 880
    .line 881
    const/16 v18, 0x0

    .line 882
    .line 883
    aget-object v2, v1, v18

    .line 884
    .line 885
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 886
    .line 887
    .line 888
    move-result v9

    .line 889
    array-length v2, v1

    .line 890
    add-int/lit8 v2, v2, -0x1

    .line 891
    .line 892
    aget-object v2, v1, v2

    .line 893
    .line 894
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 895
    .line 896
    .line 897
    move-result v2

    .line 898
    if-eqz v2, :cond_1f

    .line 899
    .line 900
    array-length v2, v1

    .line 901
    add-int/lit8 v5, v2, -0x1

    .line 902
    .line 903
    goto :goto_e

    .line 904
    :cond_1e
    const/4 v9, 0x0

    .line 905
    :cond_1f
    :goto_e
    array-length v2, v1

    .line 906
    int-to-long v6, v2

    .line 907
    cmp-long v2, v6, v3

    .line 908
    .line 909
    if-lez v2, :cond_20

    .line 910
    .line 911
    add-int/lit8 v5, v5, -0x1

    .line 912
    .line 913
    :cond_20
    :goto_f
    if-ge v9, v5, :cond_21

    .line 914
    .line 915
    new-instance v2, Lcom/google/android/gms/internal/measurement/s;

    .line 916
    .line 917
    aget-object v3, v1, v9

    .line 918
    .line 919
    invoke-direct {v2, v3}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 920
    .line 921
    .line 922
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 923
    .line 924
    .line 925
    const/16 v17, 0x1

    .line 926
    .line 927
    add-int/lit8 v9, v9, 0x1

    .line 928
    .line 929
    goto :goto_f

    .line 930
    :cond_21
    :goto_10
    new-instance v1, Lcom/google/android/gms/internal/measurement/g;

    .line 931
    .line 932
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/measurement/g;-><init>(Ljava/util/List;)V

    .line 933
    .line 934
    .line 935
    return-object v1

    .line 936
    :pswitch_4
    move-object/from16 v5, p2

    .line 937
    .line 938
    move-object/from16 v1, p3

    .line 939
    .line 940
    const/4 v0, 0x2

    .line 941
    invoke-static {v0, v9, v1}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 942
    .line 943
    .line 944
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 945
    .line 946
    .line 947
    move-result v0

    .line 948
    if-nez v0, :cond_22

    .line 949
    .line 950
    const/4 v2, 0x0

    .line 951
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 952
    .line 953
    .line 954
    move-result-object v0

    .line 955
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 956
    .line 957
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 958
    .line 959
    invoke-virtual {v2, v5, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 960
    .line 961
    .line 962
    move-result-object v0

    .line 963
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 964
    .line 965
    .line 966
    move-result-object v0

    .line 967
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 968
    .line 969
    .line 970
    move-result-wide v2

    .line 971
    goto :goto_11

    .line 972
    :cond_22
    move-wide/from16 v2, v25

    .line 973
    .line 974
    :goto_11
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/measurement/z1;->a(D)D

    .line 975
    .line 976
    .line 977
    move-result-wide v2

    .line 978
    cmpg-double v0, v2, v25

    .line 979
    .line 980
    if-gez v0, :cond_23

    .line 981
    .line 982
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 983
    .line 984
    .line 985
    move-result v0

    .line 986
    int-to-double v6, v0

    .line 987
    add-double/2addr v6, v2

    .line 988
    move-wide/from16 v2, v25

    .line 989
    .line 990
    invoke-static {v6, v7, v2, v3}, Ljava/lang/Math;->max(DD)D

    .line 991
    .line 992
    .line 993
    move-result-wide v6

    .line 994
    goto :goto_12

    .line 995
    :cond_23
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 996
    .line 997
    .line 998
    move-result v0

    .line 999
    int-to-double v6, v0

    .line 1000
    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->min(DD)D

    .line 1001
    .line 1002
    .line 1003
    move-result-wide v6

    .line 1004
    :goto_12
    double-to-int v0, v6

    .line 1005
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1006
    .line 1007
    .line 1008
    move-result v2

    .line 1009
    const/4 v3, 0x1

    .line 1010
    if-le v2, v3, :cond_24

    .line 1011
    .line 1012
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v1

    .line 1016
    check-cast v1, Lcom/google/android/gms/internal/measurement/q;

    .line 1017
    .line 1018
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 1019
    .line 1020
    invoke-virtual {v2, v5, v1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v1

    .line 1024
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v1

    .line 1028
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 1029
    .line 1030
    .line 1031
    move-result-wide v1

    .line 1032
    goto :goto_13

    .line 1033
    :cond_24
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 1034
    .line 1035
    .line 1036
    move-result v1

    .line 1037
    int-to-double v1, v1

    .line 1038
    :goto_13
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/measurement/z1;->a(D)D

    .line 1039
    .line 1040
    .line 1041
    move-result-wide v1

    .line 1042
    const-wide/16 v3, 0x0

    .line 1043
    .line 1044
    cmpg-double v5, v1, v3

    .line 1045
    .line 1046
    if-gez v5, :cond_25

    .line 1047
    .line 1048
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 1049
    .line 1050
    .line 1051
    move-result v5

    .line 1052
    int-to-double v5, v5

    .line 1053
    add-double/2addr v5, v1

    .line 1054
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(DD)D

    .line 1055
    .line 1056
    .line 1057
    move-result-wide v1

    .line 1058
    goto :goto_14

    .line 1059
    :cond_25
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 1060
    .line 1061
    .line 1062
    move-result v3

    .line 1063
    int-to-double v3, v3

    .line 1064
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(DD)D

    .line 1065
    .line 1066
    .line 1067
    move-result-wide v1

    .line 1068
    :goto_14
    double-to-int v1, v1

    .line 1069
    sub-int/2addr v1, v0

    .line 1070
    const/4 v7, 0x0

    .line 1071
    invoke-static {v7, v1}, Ljava/lang/Math;->max(II)I

    .line 1072
    .line 1073
    .line 1074
    move-result v1

    .line 1075
    add-int/2addr v1, v0

    .line 1076
    new-instance v2, Lcom/google/android/gms/internal/measurement/s;

    .line 1077
    .line 1078
    invoke-virtual {v15, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v0

    .line 1082
    invoke-direct {v2, v0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 1083
    .line 1084
    .line 1085
    return-object v2

    .line 1086
    :pswitch_5
    move-object/from16 v5, p2

    .line 1087
    .line 1088
    move-object/from16 v1, p3

    .line 1089
    .line 1090
    const/4 v3, 0x1

    .line 1091
    const/4 v7, 0x0

    .line 1092
    invoke-static {v3, v2, v1}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 1093
    .line 1094
    .line 1095
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1096
    .line 1097
    .line 1098
    move-result v0

    .line 1099
    if-gtz v0, :cond_26

    .line 1100
    .line 1101
    const-string v0, ""

    .line 1102
    .line 1103
    goto :goto_15

    .line 1104
    :cond_26
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v0

    .line 1108
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 1109
    .line 1110
    iget-object v1, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 1111
    .line 1112
    invoke-virtual {v1, v5, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v0

    .line 1116
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v0

    .line 1120
    :goto_15
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v0

    .line 1124
    invoke-virtual {v0, v15}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1125
    .line 1126
    .line 1127
    move-result-object v0

    .line 1128
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 1129
    .line 1130
    .line 1131
    move-result v1

    .line 1132
    if-eqz v1, :cond_27

    .line 1133
    .line 1134
    new-instance v1, Lcom/google/android/gms/internal/measurement/g;

    .line 1135
    .line 1136
    new-instance v2, Lcom/google/android/gms/internal/measurement/s;

    .line 1137
    .line 1138
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v0

    .line 1142
    invoke-direct {v2, v0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 1143
    .line 1144
    .line 1145
    const/4 v3, 0x1

    .line 1146
    new-array v0, v3, [Lcom/google/android/gms/internal/measurement/q;

    .line 1147
    .line 1148
    const/4 v7, 0x0

    .line 1149
    aput-object v2, v0, v7

    .line 1150
    .line 1151
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/measurement/g;-><init>([Lcom/google/android/gms/internal/measurement/q;)V

    .line 1152
    .line 1153
    .line 1154
    return-object v1

    .line 1155
    :cond_27
    sget-object v0, Lcom/google/android/gms/internal/measurement/q;->w:Lcom/google/android/gms/internal/measurement/o;

    .line 1156
    .line 1157
    return-object v0

    .line 1158
    :pswitch_6
    move-object/from16 v1, p3

    .line 1159
    .line 1160
    const/4 v7, 0x0

    .line 1161
    invoke-static {v7, v6, v1}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 1162
    .line 1163
    .line 1164
    new-instance v0, Lcom/google/android/gms/internal/measurement/s;

    .line 1165
    .line 1166
    invoke-virtual {v15}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 1167
    .line 1168
    .line 1169
    move-result-object v1

    .line 1170
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 1171
    .line 1172
    .line 1173
    return-object v0

    .line 1174
    :pswitch_7
    move-object/from16 v1, p3

    .line 1175
    .line 1176
    const/4 v7, 0x0

    .line 1177
    invoke-static {v7, v6, v1}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 1178
    .line 1179
    .line 1180
    new-instance v0, Lcom/google/android/gms/internal/measurement/s;

    .line 1181
    .line 1182
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 1183
    .line 1184
    invoke-virtual {v15, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v1

    .line 1188
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 1189
    .line 1190
    .line 1191
    return-object v0

    .line 1192
    :pswitch_8
    move-object/from16 v5, p2

    .line 1193
    .line 1194
    move-object/from16 v1, p3

    .line 1195
    .line 1196
    const/4 v0, 0x2

    .line 1197
    const/4 v7, 0x0

    .line 1198
    invoke-static {v0, v3, v1}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 1199
    .line 1200
    .line 1201
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1202
    .line 1203
    .line 1204
    move-result v0

    .line 1205
    if-gtz v0, :cond_28

    .line 1206
    .line 1207
    :goto_16
    move-object/from16 v0, v22

    .line 1208
    .line 1209
    goto :goto_17

    .line 1210
    :cond_28
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v0

    .line 1214
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 1215
    .line 1216
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 1217
    .line 1218
    invoke-virtual {v2, v5, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v0

    .line 1222
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v22

    .line 1226
    goto :goto_16

    .line 1227
    :goto_17
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1228
    .line 1229
    .line 1230
    move-result v2

    .line 1231
    const/4 v3, 0x2

    .line 1232
    if-ge v2, v3, :cond_29

    .line 1233
    .line 1234
    const-wide/high16 v1, 0x7ff8000000000000L    # Double.NaN

    .line 1235
    .line 1236
    goto :goto_18

    .line 1237
    :cond_29
    const/4 v3, 0x1

    .line 1238
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v1

    .line 1242
    check-cast v1, Lcom/google/android/gms/internal/measurement/q;

    .line 1243
    .line 1244
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 1245
    .line 1246
    invoke-virtual {v2, v5, v1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 1247
    .line 1248
    .line 1249
    move-result-object v1

    .line 1250
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v1

    .line 1254
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 1255
    .line 1256
    .line 1257
    move-result-wide v1

    .line 1258
    :goto_18
    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    .line 1259
    .line 1260
    .line 1261
    move-result v3

    .line 1262
    if-eqz v3, :cond_2a

    .line 1263
    .line 1264
    const-wide/high16 v1, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    .line 1265
    .line 1266
    goto :goto_19

    .line 1267
    :cond_2a
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/measurement/z1;->a(D)D

    .line 1268
    .line 1269
    .line 1270
    move-result-wide v1

    .line 1271
    :goto_19
    new-instance v3, Lcom/google/android/gms/internal/measurement/j;

    .line 1272
    .line 1273
    double-to-int v1, v1

    .line 1274
    invoke-virtual {v15, v0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;I)I

    .line 1275
    .line 1276
    .line 1277
    move-result v0

    .line 1278
    int-to-double v0, v0

    .line 1279
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1280
    .line 1281
    .line 1282
    move-result-object v0

    .line 1283
    invoke-direct {v3, v0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 1284
    .line 1285
    .line 1286
    return-object v3

    .line 1287
    :pswitch_9
    move-object/from16 v1, p3

    .line 1288
    .line 1289
    const/4 v2, 0x0

    .line 1290
    invoke-static {v2, v13, v1}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 1291
    .line 1292
    .line 1293
    new-instance v0, Lcom/google/android/gms/internal/measurement/s;

    .line 1294
    .line 1295
    invoke-virtual {v15}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v1

    .line 1299
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 1300
    .line 1301
    .line 1302
    return-object v0

    .line 1303
    :pswitch_a
    move-object/from16 v5, p2

    .line 1304
    .line 1305
    move-object/from16 v1, p3

    .line 1306
    .line 1307
    const/4 v2, 0x0

    .line 1308
    const/4 v3, 0x1

    .line 1309
    invoke-static {v3, v8, v1}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 1310
    .line 1311
    .line 1312
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1313
    .line 1314
    .line 1315
    move-result v0

    .line 1316
    if-nez v0, :cond_2b

    .line 1317
    .line 1318
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v0

    .line 1322
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 1323
    .line 1324
    iget-object v1, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 1325
    .line 1326
    invoke-virtual {v1, v5, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v0

    .line 1330
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v22

    .line 1334
    :cond_2b
    invoke-static/range {v22 .. v22}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v0

    .line 1338
    invoke-virtual {v0, v15}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v0

    .line 1342
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 1343
    .line 1344
    .line 1345
    move-result v1

    .line 1346
    if-eqz v1, :cond_2c

    .line 1347
    .line 1348
    new-instance v1, Lcom/google/android/gms/internal/measurement/j;

    .line 1349
    .line 1350
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    .line 1351
    .line 1352
    .line 1353
    move-result v0

    .line 1354
    int-to-double v2, v0

    .line 1355
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1356
    .line 1357
    .line 1358
    move-result-object v0

    .line 1359
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 1360
    .line 1361
    .line 1362
    return-object v1

    .line 1363
    :cond_2c
    new-instance v0, Lcom/google/android/gms/internal/measurement/j;

    .line 1364
    .line 1365
    const-wide/high16 v1, -0x4010000000000000L    # -1.0

    .line 1366
    .line 1367
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v1

    .line 1371
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 1372
    .line 1373
    .line 1374
    return-object v0

    .line 1375
    :pswitch_b
    move-object/from16 v1, p3

    .line 1376
    .line 1377
    const/4 v2, 0x0

    .line 1378
    invoke-static {v2, v5, v1}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 1379
    .line 1380
    .line 1381
    new-instance v0, Lcom/google/android/gms/internal/measurement/s;

    .line 1382
    .line 1383
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 1384
    .line 1385
    invoke-virtual {v15, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1386
    .line 1387
    .line 1388
    move-result-object v1

    .line 1389
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 1390
    .line 1391
    .line 1392
    return-object v0

    .line 1393
    :pswitch_c
    move-object/from16 v5, p2

    .line 1394
    .line 1395
    move-object/from16 v1, p3

    .line 1396
    .line 1397
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1398
    .line 1399
    .line 1400
    move-result v0

    .line 1401
    if-eqz v0, :cond_2d

    .line 1402
    .line 1403
    :goto_1a
    return-object v14

    .line 1404
    :cond_2d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1405
    .line 1406
    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1407
    .line 1408
    .line 1409
    const/4 v9, 0x0

    .line 1410
    :goto_1b
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1411
    .line 1412
    .line 1413
    move-result v2

    .line 1414
    if-ge v9, v2, :cond_2e

    .line 1415
    .line 1416
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v2

    .line 1420
    check-cast v2, Lcom/google/android/gms/internal/measurement/q;

    .line 1421
    .line 1422
    iget-object v3, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 1423
    .line 1424
    invoke-virtual {v3, v5, v2}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 1425
    .line 1426
    .line 1427
    move-result-object v2

    .line 1428
    invoke-interface {v2}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 1429
    .line 1430
    .line 1431
    move-result-object v2

    .line 1432
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1433
    .line 1434
    .line 1435
    const/4 v3, 0x1

    .line 1436
    add-int/2addr v9, v3

    .line 1437
    goto :goto_1b

    .line 1438
    :cond_2e
    new-instance v1, Lcom/google/android/gms/internal/measurement/s;

    .line 1439
    .line 1440
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v0

    .line 1444
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 1445
    .line 1446
    .line 1447
    return-object v1

    .line 1448
    :pswitch_d
    move-object/from16 v5, p2

    .line 1449
    .line 1450
    move-object/from16 v1, p3

    .line 1451
    .line 1452
    const/4 v3, 0x1

    .line 1453
    invoke-static {v3, v0, v1}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 1454
    .line 1455
    .line 1456
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1457
    .line 1458
    .line 1459
    move-result v0

    .line 1460
    if-nez v0, :cond_2f

    .line 1461
    .line 1462
    const/4 v2, 0x0

    .line 1463
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v0

    .line 1467
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 1468
    .line 1469
    iget-object v1, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 1470
    .line 1471
    invoke-virtual {v1, v5, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 1472
    .line 1473
    .line 1474
    move-result-object v0

    .line 1475
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v0

    .line 1479
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 1480
    .line 1481
    .line 1482
    move-result-wide v0

    .line 1483
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/measurement/z1;->a(D)D

    .line 1484
    .line 1485
    .line 1486
    move-result-wide v0

    .line 1487
    double-to-int v9, v0

    .line 1488
    goto :goto_1c

    .line 1489
    :cond_2f
    const/4 v9, 0x0

    .line 1490
    :goto_1c
    if-ltz v9, :cond_31

    .line 1491
    .line 1492
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 1493
    .line 1494
    .line 1495
    move-result v0

    .line 1496
    if-lt v9, v0, :cond_30

    .line 1497
    .line 1498
    goto :goto_1d

    .line 1499
    :cond_30
    new-instance v0, Lcom/google/android/gms/internal/measurement/s;

    .line 1500
    .line 1501
    invoke-virtual {v15, v9}, Ljava/lang/String;->charAt(I)C

    .line 1502
    .line 1503
    .line 1504
    move-result v1

    .line 1505
    invoke-static {v1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 1506
    .line 1507
    .line 1508
    move-result-object v1

    .line 1509
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 1510
    .line 1511
    .line 1512
    return-object v0

    .line 1513
    :cond_31
    :goto_1d
    sget-object v0, Lcom/google/android/gms/internal/measurement/q;->E:Lcom/google/android/gms/internal/measurement/s;

    .line 1514
    .line 1515
    return-object v0

    .line 1516
    :pswitch_e
    move-object/from16 v1, p3

    .line 1517
    .line 1518
    move-object/from16 v7, v24

    .line 1519
    .line 1520
    const/4 v2, 0x0

    .line 1521
    invoke-static {v2, v7, v1}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 1522
    .line 1523
    .line 1524
    new-instance v0, Lcom/google/android/gms/internal/measurement/s;

    .line 1525
    .line 1526
    invoke-virtual {v15}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 1527
    .line 1528
    .line 1529
    move-result-object v1

    .line 1530
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 1531
    .line 1532
    .line 1533
    return-object v0

    .line 1534
    :pswitch_f
    move-object/from16 v1, p3

    .line 1535
    .line 1536
    move-object/from16 v7, v23

    .line 1537
    .line 1538
    const/4 v2, 0x0

    .line 1539
    invoke-static {v2, v7, v1}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 1540
    .line 1541
    .line 1542
    return-object v14

    .line 1543
    :pswitch_10
    move-object/from16 v5, p2

    .line 1544
    .line 1545
    move-object/from16 v1, p3

    .line 1546
    .line 1547
    const/4 v2, 0x0

    .line 1548
    const/4 v3, 0x1

    .line 1549
    invoke-static {v3, v7, v1}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 1550
    .line 1551
    .line 1552
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1553
    .line 1554
    .line 1555
    move-result-object v0

    .line 1556
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 1557
    .line 1558
    iget-object v1, v5, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 1559
    .line 1560
    invoke-virtual {v1, v5, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 1561
    .line 1562
    .line 1563
    move-result-object v0

    .line 1564
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v1

    .line 1568
    const-string v2, "length"

    .line 1569
    .line 1570
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1571
    .line 1572
    .line 1573
    move-result v1

    .line 1574
    if-eqz v1, :cond_32

    .line 1575
    .line 1576
    goto :goto_1e

    .line 1577
    :cond_32
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 1578
    .line 1579
    .line 1580
    move-result-object v0

    .line 1581
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 1582
    .line 1583
    .line 1584
    move-result-wide v0

    .line 1585
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 1586
    .line 1587
    .line 1588
    move-result-wide v2

    .line 1589
    cmpl-double v2, v0, v2

    .line 1590
    .line 1591
    if-nez v2, :cond_33

    .line 1592
    .line 1593
    double-to-int v0, v0

    .line 1594
    if-ltz v0, :cond_33

    .line 1595
    .line 1596
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 1597
    .line 1598
    .line 1599
    move-result v1

    .line 1600
    if-ge v0, v1, :cond_33

    .line 1601
    .line 1602
    :goto_1e
    sget-object v0, Lcom/google/android/gms/internal/measurement/q;->C:Lcom/google/android/gms/internal/measurement/h;

    .line 1603
    .line 1604
    return-object v0

    .line 1605
    :cond_33
    sget-object v0, Lcom/google/android/gms/internal/measurement/q;->D:Lcom/google/android/gms/internal/measurement/h;

    .line 1606
    .line 1607
    return-object v0

    .line 1608
    nop

    .line 1609
    :sswitch_data_0
    .sparse-switch
        -0x6aaca37f -> :sswitch_10
        -0x69e9ad94 -> :sswitch_f
        -0x57513364 -> :sswitch_e
        -0x5128e1d7 -> :sswitch_d
        -0x50c088ec -> :sswitch_c
        -0x43ce226a -> :sswitch_b
        -0x36059a58 -> :sswitch_a
        -0x2b53be43 -> :sswitch_9
        -0x1bdda92d -> :sswitch_8
        -0x17d0ad49 -> :sswitch_7
        0x367422 -> :sswitch_6
        0x62dd9c5 -> :sswitch_5
        0x6873d92 -> :sswitch_4
        0x6891b1a -> :sswitch_3
        0x1f9f6e51 -> :sswitch_2
        0x413cb2b4 -> :sswitch_1
        0x73d44649 -> :sswitch_0
    .end sparse-switch

    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    :pswitch_data_0
    .packed-switch 0x0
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

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "\""

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, p0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
