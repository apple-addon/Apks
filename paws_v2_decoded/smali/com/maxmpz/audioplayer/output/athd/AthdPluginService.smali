.class public final Lcom/maxmpz/audioplayer/output/athd/AthdPluginService;
.super Lׅ/jg0;
.source "_"


# instance fields
.field public x:Lׅ/c7;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/jg0;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    .line 1
    const v0, 0x7f0202d9

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final А()I
    .locals 1

    .line 1
    const v0, 0x7f020277

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Х(ILׅ/d51;)V
    .locals 1

    .line 1
    instance-of v0, p2, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p2, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p()Lׅ/pz0;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iget-object p2, p2, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/jg0;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 14
    .line 15
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget-object p2, p0, Lcom/maxmpz/audioplayer/output/athd/AthdPluginService;->x:Lׅ/c7;

    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    new-instance p2, Lׅ/c7;

    .line 26
    .line 27
    iget-object v0, p0, Lׅ/jg0;->B:Landroid/content/Context;

    .line 28
    .line 29
    invoke-direct {p2, v0}, Lׅ/c7;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, Lcom/maxmpz/audioplayer/output/athd/AthdPluginService;->x:Lׅ/c7;

    .line 33
    .line 34
    :cond_0
    const/4 v0, 0x1

    .line 35
    invoke-virtual {p2, p1, v0}, Lׅ/c7;->A(IZ)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final у(Landroid/content/Context;)Ljava/lang/String;
    .locals 5

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->В()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/high16 v2, -0x100000000000000L

    .line 8
    .line 9
    and-long/2addr v0, v2

    .line 10
    const-wide/high16 v2, 0x200000000000000L

    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    const v0, 0x7f0800e9

    .line 17
    .line 18
    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :cond_0
    const-wide/high16 v2, 0x100000000000000L

    .line 22
    .line 23
    cmp-long v4, v0, v2

    .line 24
    .line 25
    if-nez v4, :cond_1

    .line 26
    .line 27
    const v0, 0x7f0800ea

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    const-wide/high16 v2, 0x1000000000000000L

    .line 33
    .line 34
    cmp-long v4, v0, v2

    .line 35
    .line 36
    if-nez v4, :cond_2

    .line 37
    .line 38
    const v0, 0x7f0800eb

    .line 39
    .line 40
    .line 41
    goto/16 :goto_1

    .line 42
    .line 43
    :cond_2
    const-wide/high16 v2, 0xd00000000000000L

    .line 44
    .line 45
    cmp-long v4, v0, v2

    .line 46
    .line 47
    if-nez v4, :cond_3

    .line 48
    .line 49
    const v0, 0x7f0800e8

    .line 50
    .line 51
    .line 52
    goto/16 :goto_1

    .line 53
    .line 54
    :cond_3
    const-wide/high16 v2, 0x400000000000000L

    .line 55
    .line 56
    cmp-long v4, v0, v2

    .line 57
    .line 58
    if-nez v4, :cond_5

    .line 59
    .line 60
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 61
    .line 62
    const/16 v1, 0x1a

    .line 63
    .line 64
    if-lt v0, v1, :cond_4

    .line 65
    .line 66
    const v0, 0x7f0800ed

    .line 67
    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_4
    const v0, 0x7f0800ee

    .line 72
    .line 73
    .line 74
    goto/16 :goto_1

    .line 75
    .line 76
    :cond_5
    const-wide/high16 v2, 0x500000000000000L

    .line 77
    .line 78
    cmp-long v4, v0, v2

    .line 79
    .line 80
    if-nez v4, :cond_6

    .line 81
    .line 82
    const v0, 0x7f0800e5

    .line 83
    .line 84
    .line 85
    goto/16 :goto_1

    .line 86
    .line 87
    :cond_6
    const-wide/high16 v2, 0x600000000000000L

    .line 88
    .line 89
    cmp-long v4, v0, v2

    .line 90
    .line 91
    if-nez v4, :cond_7

    .line 92
    .line 93
    const v0, 0x7f0800e6

    .line 94
    .line 95
    .line 96
    goto/16 :goto_1

    .line 97
    .line 98
    :cond_7
    const-wide/high16 v2, 0x700000000000000L

    .line 99
    .line 100
    cmp-long v4, v0, v2

    .line 101
    .line 102
    if-nez v4, :cond_8

    .line 103
    .line 104
    const v0, 0x7f0800ec

    .line 105
    .line 106
    .line 107
    goto/16 :goto_1

    .line 108
    .line 109
    :cond_8
    const-wide/high16 v2, 0x800000000000000L

    .line 110
    .line 111
    cmp-long v4, v0, v2

    .line 112
    .line 113
    if-nez v4, :cond_9

    .line 114
    .line 115
    const v0, 0x7f0802f5

    .line 116
    .line 117
    .line 118
    goto/16 :goto_1

    .line 119
    .line 120
    :cond_9
    const-wide/high16 v2, 0xc00000000000000L

    .line 121
    .line 122
    cmp-long v4, v0, v2

    .line 123
    .line 124
    if-nez v4, :cond_a

    .line 125
    .line 126
    const v0, 0x7f0802fd

    .line 127
    .line 128
    .line 129
    goto/16 :goto_1

    .line 130
    .line 131
    :cond_a
    const-wide/high16 v2, 0xe00000000000000L    # 2.999393627791262E-241

    .line 132
    .line 133
    cmp-long v4, v0, v2

    .line 134
    .line 135
    if-nez v4, :cond_b

    .line 136
    .line 137
    const v0, 0x7f0802fa

    .line 138
    .line 139
    .line 140
    goto/16 :goto_1

    .line 141
    .line 142
    :cond_b
    const-wide/high16 v2, 0x1100000000000000L    # 8.442542515286355E-227

    .line 143
    .line 144
    cmp-long v4, v0, v2

    .line 145
    .line 146
    if-nez v4, :cond_c

    .line 147
    .line 148
    const v0, 0x7f0802fb

    .line 149
    .line 150
    .line 151
    goto/16 :goto_1

    .line 152
    .line 153
    :cond_c
    const-wide/high16 v2, 0x1200000000000000L

    .line 154
    .line 155
    cmp-long v4, v0, v2

    .line 156
    .line 157
    if-nez v4, :cond_d

    .line 158
    .line 159
    const v0, 0x7f0802fc

    .line 160
    .line 161
    .line 162
    goto/16 :goto_1

    .line 163
    .line 164
    :cond_d
    const-wide/high16 v2, 0xf00000000000000L

    .line 165
    .line 166
    cmp-long v4, v0, v2

    .line 167
    .line 168
    if-nez v4, :cond_e

    .line 169
    .line 170
    const v0, 0x7f0802f7

    .line 171
    .line 172
    .line 173
    goto/16 :goto_1

    .line 174
    .line 175
    :cond_e
    const-wide/high16 v2, 0x900000000000000L

    .line 176
    .line 177
    cmp-long v4, v0, v2

    .line 178
    .line 179
    if-nez v4, :cond_f

    .line 180
    .line 181
    const v0, 0x7f080303

    .line 182
    .line 183
    .line 184
    goto/16 :goto_1

    .line 185
    .line 186
    :cond_f
    const-wide/high16 v2, 0xa00000000000000L

    .line 187
    .line 188
    cmp-long v4, v0, v2

    .line 189
    .line 190
    if-nez v4, :cond_10

    .line 191
    .line 192
    const v0, 0x7f0802f8

    .line 193
    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :cond_10
    const-wide/high16 v2, 0xb00000000000000L

    .line 198
    .line 199
    cmp-long v4, v0, v2

    .line 200
    .line 201
    if-nez v4, :cond_11

    .line 202
    .line 203
    const v0, 0x7f080302

    .line 204
    .line 205
    .line 206
    goto/16 :goto_1

    .line 207
    .line 208
    :cond_11
    const-wide/high16 v2, 0x300000000000000L    # 3.13151306251402E-294

    .line 209
    .line 210
    cmp-long v4, v0, v2

    .line 211
    .line 212
    if-nez v4, :cond_12

    .line 213
    .line 214
    const v0, 0x7f080300

    .line 215
    .line 216
    .line 217
    goto/16 :goto_1

    .line 218
    .line 219
    :cond_12
    const-wide/high16 v2, 0x1300000000000000L

    .line 220
    .line 221
    cmp-long v4, v0, v2

    .line 222
    .line 223
    if-eqz v4, :cond_22

    .line 224
    .line 225
    const-wide/high16 v2, 0x1400000000000000L

    .line 226
    .line 227
    cmp-long v4, v0, v2

    .line 228
    .line 229
    if-nez v4, :cond_13

    .line 230
    .line 231
    goto/16 :goto_0

    .line 232
    .line 233
    :cond_13
    const-wide/high16 v2, 0x2000000000000000L

    .line 234
    .line 235
    cmp-long v4, v0, v2

    .line 236
    .line 237
    if-nez v4, :cond_14

    .line 238
    .line 239
    const v0, 0x7f0802ed

    .line 240
    .line 241
    .line 242
    goto/16 :goto_1

    .line 243
    .line 244
    :cond_14
    const-wide/high16 v2, 0x2100000000000000L    # 9.775796363198735E-150

    .line 245
    .line 246
    cmp-long v4, v0, v2

    .line 247
    .line 248
    if-nez v4, :cond_15

    .line 249
    .line 250
    const v0, 0x7f0802e8

    .line 251
    .line 252
    .line 253
    goto/16 :goto_1

    .line 254
    .line 255
    :cond_15
    const-wide/high16 v2, 0x2200000000000000L    # 6.406665904585923E-145

    .line 256
    .line 257
    cmp-long v4, v0, v2

    .line 258
    .line 259
    if-nez v4, :cond_16

    .line 260
    .line 261
    const v0, 0x7f0802eb

    .line 262
    .line 263
    .line 264
    goto/16 :goto_1

    .line 265
    .line 266
    :cond_16
    const-wide/high16 v2, 0x2300000000000000L

    .line 267
    .line 268
    cmp-long v4, v0, v2

    .line 269
    .line 270
    if-nez v4, :cond_17

    .line 271
    .line 272
    const v0, 0x7f0802e7

    .line 273
    .line 274
    .line 275
    goto/16 :goto_1

    .line 276
    .line 277
    :cond_17
    const-wide/high16 v2, 0x2400000000000000L

    .line 278
    .line 279
    cmp-long v4, v0, v2

    .line 280
    .line 281
    if-nez v4, :cond_18

    .line 282
    .line 283
    const v0, 0x7f0802f2

    .line 284
    .line 285
    .line 286
    goto :goto_1

    .line 287
    :cond_18
    const-wide/high16 v2, 0x2500000000000000L

    .line 288
    .line 289
    cmp-long v4, v0, v2

    .line 290
    .line 291
    if-nez v4, :cond_19

    .line 292
    .line 293
    const v0, 0x7f0802e6

    .line 294
    .line 295
    .line 296
    goto :goto_1

    .line 297
    :cond_19
    const-wide/high16 v2, 0x2600000000000000L

    .line 298
    .line 299
    cmp-long v4, v0, v2

    .line 300
    .line 301
    if-nez v4, :cond_1a

    .line 302
    .line 303
    const v0, 0x7f0802e5

    .line 304
    .line 305
    .line 306
    goto :goto_1

    .line 307
    :cond_1a
    const-wide/high16 v2, 0x2700000000000000L

    .line 308
    .line 309
    cmp-long v4, v0, v2

    .line 310
    .line 311
    if-nez v4, :cond_1b

    .line 312
    .line 313
    const v0, 0x7f0802ef

    .line 314
    .line 315
    .line 316
    goto :goto_1

    .line 317
    :cond_1b
    const-wide/high16 v2, 0x2800000000000000L

    .line 318
    .line 319
    cmp-long v4, v0, v2

    .line 320
    .line 321
    if-nez v4, :cond_1c

    .line 322
    .line 323
    const v0, 0x7f0802f3

    .line 324
    .line 325
    .line 326
    goto :goto_1

    .line 327
    :cond_1c
    const-wide/high16 v2, 0x2900000000000000L

    .line 328
    .line 329
    cmp-long v4, v0, v2

    .line 330
    .line 331
    if-nez v4, :cond_1d

    .line 332
    .line 333
    const v0, 0x7f0802f4

    .line 334
    .line 335
    .line 336
    goto :goto_1

    .line 337
    :cond_1d
    const-wide/high16 v2, 0x3000000000000000L    # 1.727233711018889E-77

    .line 338
    .line 339
    cmp-long v4, v0, v2

    .line 340
    .line 341
    if-nez v4, :cond_1e

    .line 342
    .line 343
    const v0, 0x7f0802ee

    .line 344
    .line 345
    .line 346
    goto :goto_1

    .line 347
    :cond_1e
    const-wide/high16 v2, 0x3100000000000000L    # 1.131959884853339E-72

    .line 348
    .line 349
    cmp-long v4, v0, v2

    .line 350
    .line 351
    if-nez v4, :cond_1f

    .line 352
    .line 353
    const v0, 0x7f0802f0

    .line 354
    .line 355
    .line 356
    goto :goto_1

    .line 357
    :cond_1f
    const-wide/high16 v2, 0x3200000000000000L

    .line 358
    .line 359
    cmp-long v4, v0, v2

    .line 360
    .line 361
    if-nez v4, :cond_20

    .line 362
    .line 363
    const v0, 0x7f0802f1

    .line 364
    .line 365
    .line 366
    goto :goto_1

    .line 367
    :cond_20
    const-wide/16 v2, 0x0

    .line 368
    .line 369
    cmp-long v4, v0, v2

    .line 370
    .line 371
    if-nez v4, :cond_21

    .line 372
    .line 373
    const/4 p1, 0x0

    .line 374
    return-object p1

    .line 375
    :cond_21
    const v0, 0x7f080301

    .line 376
    .line 377
    .line 378
    goto :goto_1

    .line 379
    :cond_22
    :goto_0
    const v0, 0x7f0802f9

    .line 380
    .line 381
    .line 382
    :goto_1
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object p1

    .line 386
    return-object p1
.end method
