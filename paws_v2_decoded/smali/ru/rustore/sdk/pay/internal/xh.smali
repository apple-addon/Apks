.class public final Lru/rustore/sdk/pay/internal/xh;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/gh;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/xh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lru/rustore/sdk/pay/internal/q5;

    .line 4
    .line 5
    if-eqz v0, :cond_10

    .line 6
    .line 7
    move-object/from16 v1, p0

    .line 8
    .line 9
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/xh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 10
    .line 11
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 12
    .line 13
    iget-object v3, v3, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v3, Lru/rustore/sdk/pay/internal/fh;

    .line 16
    .line 17
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/fh$a;

    .line 18
    .line 19
    const-string v5, "originalPrice"

    .line 20
    .line 21
    const-string v6, "amountLabel"

    .line 22
    .line 23
    const-string v7, "icon"

    .line 24
    .line 25
    const-string v8, "priceInfoUi"

    .line 26
    .line 27
    const-string v9, "info"

    .line 28
    .line 29
    const-string v10, "-"

    .line 30
    .line 31
    if-eqz v4, :cond_6

    .line 32
    .line 33
    move-object v14, v3

    .line 34
    check-cast v14, Lru/rustore/sdk/pay/internal/fh$a;

    .line 35
    .line 36
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 37
    .line 38
    iget-object v4, v2, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 39
    .line 40
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->J1:Lkotlin/Lazy;

    .line 41
    .line 42
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Lru/rustore/sdk/pay/internal/w4;

    .line 47
    .line 48
    iget-object v15, v14, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 49
    .line 50
    invoke-virtual {v4, v0, v15}, Lru/rustore/sdk/pay/internal/w4;->a(Lru/rustore/sdk/pay/internal/q5;Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;

    .line 51
    .line 52
    .line 53
    move-result-object v16

    .line 54
    invoke-virtual {v2, v0}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/q5;)Lru/rustore/sdk/pay/internal/t3;

    .line 55
    .line 56
    .line 57
    move-result-object v17

    .line 58
    iget-object v4, v2, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 59
    .line 60
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->L1:Lkotlin/Lazy;

    .line 61
    .line 62
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Lru/rustore/sdk/pay/internal/ed;

    .line 67
    .line 68
    iget-object v15, v0, Lru/rustore/sdk/pay/internal/q5;->c:Lru/rustore/sdk/pay/internal/c6;

    .line 69
    .line 70
    const-wide/16 v24, 0x0

    .line 71
    .line 72
    iget-object v11, v14, Lru/rustore/sdk/pay/internal/fh$a;->d:Lru/rustore/sdk/pay/internal/dd;

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {v15, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v11, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-wide v8, v15, Lru/rustore/sdk/pay/internal/c6;->d:J

    .line 84
    .line 85
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v12

    .line 89
    cmp-long v18, v8, v24

    .line 90
    .line 91
    if-lez v18, :cond_0

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    const/4 v12, 0x0

    .line 95
    :goto_0
    if-eqz v12, :cond_1

    .line 96
    .line 97
    invoke-virtual {v12}, Ljava/lang/Number;->longValue()J

    .line 98
    .line 99
    .line 100
    move-result-wide v8

    .line 101
    new-instance v12, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v12, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object v13, v4, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 107
    .line 108
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-static {v8, v9}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    move-object/from16 v19, v8

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_1
    const/16 v19, 0x0

    .line 126
    .line 127
    :goto_1
    iget-wide v8, v15, Lru/rustore/sdk/pay/internal/c6;->e:J

    .line 128
    .line 129
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 130
    .line 131
    .line 132
    move-result-object v12

    .line 133
    cmp-long v13, v8, v24

    .line 134
    .line 135
    if-lez v13, :cond_2

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_2
    const/4 v12, 0x0

    .line 139
    :goto_2
    if-eqz v12, :cond_3

    .line 140
    .line 141
    invoke-virtual {v12}, Ljava/lang/Number;->longValue()J

    .line 142
    .line 143
    .line 144
    move-result-wide v8

    .line 145
    new-instance v12, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v12, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    iget-object v10, v4, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 151
    .line 152
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    invoke-static {v8, v9}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    move-object/from16 v20, v8

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_3
    const/16 v20, 0x0

    .line 170
    .line 171
    :goto_3
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 172
    .line 173
    iget-wide v8, v15, Lru/rustore/sdk/pay/internal/c6;->b:J

    .line 174
    .line 175
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    invoke-static {v8, v9}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v21

    .line 182
    const/16 v22, 0x0

    .line 183
    .line 184
    const/16 v23, 0x11

    .line 185
    .line 186
    move-object/from16 v18, v11

    .line 187
    .line 188
    invoke-static/range {v18 .. v23}, Lru/rustore/sdk/pay/internal/dd;->a(Lru/rustore/sdk/pay/internal/dd;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)Lru/rustore/sdk/pay/internal/dd;

    .line 189
    .line 190
    .line 191
    move-result-object v18

    .line 192
    const/16 v19, 0x0

    .line 193
    .line 194
    const/16 v20, 0xf1

    .line 195
    .line 196
    const/4 v15, 0x0

    .line 197
    invoke-static/range {v14 .. v20}, Lru/rustore/sdk/pay/internal/fh$a;->a(Lru/rustore/sdk/pay/internal/fh$a;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;I)Lru/rustore/sdk/pay/internal/fh$a;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/q5;->c:Lru/rustore/sdk/pay/internal/c6;

    .line 205
    .line 206
    iget-wide v3, v3, Lru/rustore/sdk/pay/internal/c6;->b:J

    .line 207
    .line 208
    cmp-long v8, v3, v24

    .line 209
    .line 210
    if-eqz v8, :cond_5

    .line 211
    .line 212
    new-instance v14, Lru/rustore/sdk/pay/model/Price;

    .line 213
    .line 214
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q5;->c:Lru/rustore/sdk/pay/internal/c6;

    .line 215
    .line 216
    iget-wide v3, v0, Lru/rustore/sdk/pay/internal/c6;->b:J

    .line 217
    .line 218
    long-to-int v0, v3

    .line 219
    invoke-direct {v14, v0}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 220
    .line 221
    .line 222
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 223
    .line 224
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->F2:Lkotlin/Lazy;

    .line 225
    .line 226
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    check-cast v0, Lru/rustore/sdk/pay/internal/ft;

    .line 231
    .line 232
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/ft;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 236
    .line 237
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 238
    .line 239
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 240
    .line 241
    if-nez v3, :cond_4

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_4
    iget-object v4, v3, Lru/rustore/sdk/pay/internal/v0;->e:Lru/rustore/sdk/pay/internal/u0;

    .line 245
    .line 246
    iget-object v10, v4, Lru/rustore/sdk/pay/internal/u0;->a:Lru/rustore/sdk/pay/model/Url;

    .line 247
    .line 248
    iget-object v11, v4, Lru/rustore/sdk/pay/internal/u0;->b:Lru/rustore/sdk/pay/model/Description;

    .line 249
    .line 250
    iget-object v12, v4, Lru/rustore/sdk/pay/internal/u0;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 251
    .line 252
    iget-object v13, v4, Lru/rustore/sdk/pay/internal/u0;->d:Lru/rustore/sdk/pay/model/Price;

    .line 253
    .line 254
    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    const-string v4, "description"

    .line 258
    .line 259
    invoke-static {v11, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v12, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    new-instance v9, Lru/rustore/sdk/pay/internal/u0;

    .line 269
    .line 270
    invoke-direct/range {v9 .. v14}, Lru/rustore/sdk/pay/internal/u0;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Description;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;)V

    .line 271
    .line 272
    .line 273
    const/16 v4, 0xf

    .line 274
    .line 275
    const/4 v5, 0x0

    .line 276
    invoke-static {v3, v5, v9, v4}, Lru/rustore/sdk/pay/internal/v0;->a(Lru/rustore/sdk/pay/internal/v0;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/internal/u0;I)Lru/rustore/sdk/pay/internal/v0;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ft;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 281
    .line 282
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 283
    .line 284
    .line 285
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 286
    .line 287
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    iput-object v3, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 291
    .line 292
    :cond_5
    :goto_4
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/gh;->d()V

    .line 293
    .line 294
    .line 295
    goto/16 :goto_b

    .line 296
    .line 297
    :cond_6
    const-wide/16 v24, 0x0

    .line 298
    .line 299
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/fh$b;

    .line 300
    .line 301
    if-eqz v4, :cond_f

    .line 302
    .line 303
    move-object v11, v3

    .line 304
    check-cast v11, Lru/rustore/sdk/pay/internal/fh$b;

    .line 305
    .line 306
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 307
    .line 308
    iget-object v4, v2, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 309
    .line 310
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->J1:Lkotlin/Lazy;

    .line 311
    .line 312
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v4

    .line 316
    check-cast v4, Lru/rustore/sdk/pay/internal/w4;

    .line 317
    .line 318
    iget-object v12, v11, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 319
    .line 320
    invoke-virtual {v4, v0, v12}, Lru/rustore/sdk/pay/internal/w4;->a(Lru/rustore/sdk/pay/internal/q5;Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;

    .line 321
    .line 322
    .line 323
    move-result-object v13

    .line 324
    invoke-virtual {v2, v0}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/q5;)Lru/rustore/sdk/pay/internal/t3;

    .line 325
    .line 326
    .line 327
    move-result-object v14

    .line 328
    iget-object v4, v2, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 329
    .line 330
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->L1:Lkotlin/Lazy;

    .line 331
    .line 332
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v4

    .line 336
    check-cast v4, Lru/rustore/sdk/pay/internal/ed;

    .line 337
    .line 338
    iget-object v12, v0, Lru/rustore/sdk/pay/internal/q5;->c:Lru/rustore/sdk/pay/internal/c6;

    .line 339
    .line 340
    iget-object v15, v11, Lru/rustore/sdk/pay/internal/fh$b;->d:Lru/rustore/sdk/pay/internal/dd;

    .line 341
    .line 342
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    invoke-static {v15, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    iget-wide v8, v12, Lru/rustore/sdk/pay/internal/c6;->d:J

    .line 352
    .line 353
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 354
    .line 355
    .line 356
    move-result-object v16

    .line 357
    cmp-long v17, v8, v24

    .line 358
    .line 359
    if-lez v17, :cond_7

    .line 360
    .line 361
    goto :goto_5

    .line 362
    :cond_7
    const/16 v16, 0x0

    .line 363
    .line 364
    :goto_5
    if-eqz v16, :cond_8

    .line 365
    .line 366
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->longValue()J

    .line 367
    .line 368
    .line 369
    move-result-wide v8

    .line 370
    new-instance v1, Ljava/lang/StringBuilder;

    .line 371
    .line 372
    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    move-wide/from16 v16, v8

    .line 376
    .line 377
    iget-object v8, v4, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 378
    .line 379
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 380
    .line 381
    .line 382
    invoke-static/range {v16 .. v17}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v8

    .line 386
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    move-object/from16 v16, v1

    .line 394
    .line 395
    goto :goto_6

    .line 396
    :cond_8
    const/16 v16, 0x0

    .line 397
    .line 398
    :goto_6
    iget-wide v8, v12, Lru/rustore/sdk/pay/internal/c6;->e:J

    .line 399
    .line 400
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    cmp-long v17, v8, v24

    .line 405
    .line 406
    if-lez v17, :cond_9

    .line 407
    .line 408
    goto :goto_7

    .line 409
    :cond_9
    const/4 v1, 0x0

    .line 410
    :goto_7
    if-eqz v1, :cond_a

    .line 411
    .line 412
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 413
    .line 414
    .line 415
    move-result-wide v8

    .line 416
    new-instance v1, Ljava/lang/StringBuilder;

    .line 417
    .line 418
    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    iget-object v10, v4, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 422
    .line 423
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 424
    .line 425
    .line 426
    invoke-static {v8, v9}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v8

    .line 430
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    move-object/from16 v17, v1

    .line 438
    .line 439
    goto :goto_8

    .line 440
    :cond_a
    const/16 v17, 0x0

    .line 441
    .line 442
    :goto_8
    iget-object v1, v4, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 443
    .line 444
    iget-wide v8, v12, Lru/rustore/sdk/pay/internal/c6;->b:J

    .line 445
    .line 446
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 447
    .line 448
    .line 449
    invoke-static {v8, v9}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v18

    .line 453
    const/16 v19, 0x0

    .line 454
    .line 455
    const/16 v20, 0x11

    .line 456
    .line 457
    invoke-static/range {v15 .. v20}, Lru/rustore/sdk/pay/internal/dd;->a(Lru/rustore/sdk/pay/internal/dd;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)Lru/rustore/sdk/pay/internal/dd;

    .line 458
    .line 459
    .line 460
    move-result-object v15

    .line 461
    const/16 v17, 0x0

    .line 462
    .line 463
    const/16 v18, 0xff1

    .line 464
    .line 465
    const/4 v12, 0x0

    .line 466
    const/16 v16, 0x0

    .line 467
    .line 468
    invoke-static/range {v11 .. v18}, Lru/rustore/sdk/pay/internal/fh$b;->a(Lru/rustore/sdk/pay/internal/fh$b;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$b;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    invoke-virtual {v3, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 473
    .line 474
    .line 475
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/q5;->c:Lru/rustore/sdk/pay/internal/c6;

    .line 476
    .line 477
    iget-wide v3, v1, Lru/rustore/sdk/pay/internal/c6;->b:J

    .line 478
    .line 479
    cmp-long v1, v3, v24

    .line 480
    .line 481
    if-eqz v1, :cond_e

    .line 482
    .line 483
    new-instance v15, Lru/rustore/sdk/pay/model/Price;

    .line 484
    .line 485
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q5;->c:Lru/rustore/sdk/pay/internal/c6;

    .line 486
    .line 487
    iget-wide v0, v0, Lru/rustore/sdk/pay/internal/c6;->b:J

    .line 488
    .line 489
    long-to-int v1, v0

    .line 490
    invoke-direct {v15, v1}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 491
    .line 492
    .line 493
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 494
    .line 495
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->G2:Lkotlin/Lazy;

    .line 496
    .line 497
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    check-cast v0, Lru/rustore/sdk/pay/internal/lt;

    .line 502
    .line 503
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 504
    .line 505
    .line 506
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lt;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 507
    .line 508
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 509
    .line 510
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 511
    .line 512
    if-nez v1, :cond_b

    .line 513
    .line 514
    goto :goto_a

    .line 515
    :cond_b
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 516
    .line 517
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/wi$a;

    .line 518
    .line 519
    if-eqz v4, :cond_c

    .line 520
    .line 521
    check-cast v3, Lru/rustore/sdk/pay/internal/wi$a;

    .line 522
    .line 523
    goto :goto_9

    .line 524
    :cond_c
    const/4 v3, 0x0

    .line 525
    :goto_9
    if-nez v3, :cond_d

    .line 526
    .line 527
    goto :goto_a

    .line 528
    :cond_d
    iget-object v9, v3, Lru/rustore/sdk/pay/internal/wi$a;->a:Lru/rustore/sdk/pay/model/Url;

    .line 529
    .line 530
    iget-object v10, v3, Lru/rustore/sdk/pay/internal/wi$a;->b:Lru/rustore/sdk/pay/model/Title;

    .line 531
    .line 532
    iget-object v11, v3, Lru/rustore/sdk/pay/internal/wi$a;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 533
    .line 534
    iget-object v12, v3, Lru/rustore/sdk/pay/internal/wi$a;->d:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 535
    .line 536
    iget-object v13, v3, Lru/rustore/sdk/pay/internal/wi$a;->e:Lru/rustore/sdk/pay/model/Quantity;

    .line 537
    .line 538
    iget-object v14, v3, Lru/rustore/sdk/pay/internal/wi$a;->f:Lru/rustore/sdk/pay/model/Price;

    .line 539
    .line 540
    invoke-static {v9, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 541
    .line 542
    .line 543
    const-string v3, "title"

    .line 544
    .line 545
    invoke-static {v10, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    invoke-static {v11, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 549
    .line 550
    .line 551
    const-string v3, "status"

    .line 552
    .line 553
    invoke-static {v12, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    const-string v3, "quantity"

    .line 557
    .line 558
    invoke-static {v13, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    invoke-static {v14, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    new-instance v8, Lru/rustore/sdk/pay/internal/wi$a;

    .line 565
    .line 566
    invoke-direct/range {v8 .. v15}, Lru/rustore/sdk/pay/internal/wi$a;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Title;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/ProductPurchaseStatus;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;)V

    .line 567
    .line 568
    .line 569
    const/16 v3, 0x1bf

    .line 570
    .line 571
    const/4 v5, 0x0

    .line 572
    invoke-static {v1, v5, v8, v3}, Lru/rustore/sdk/pay/internal/rd;->a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/internal/wi$a;I)Lru/rustore/sdk/pay/internal/rd;

    .line 573
    .line 574
    .line 575
    move-result-object v1

    .line 576
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/lt;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 577
    .line 578
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 579
    .line 580
    .line 581
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 582
    .line 583
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 584
    .line 585
    .line 586
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 587
    .line 588
    :cond_e
    :goto_a
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/gh;->d()V

    .line 589
    .line 590
    .line 591
    goto :goto_b

    .line 592
    :cond_f
    instance-of v1, v3, Lru/rustore/sdk/pay/internal/fh$d;

    .line 593
    .line 594
    if-eqz v1, :cond_10

    .line 595
    .line 596
    move-object v4, v3

    .line 597
    check-cast v4, Lru/rustore/sdk/pay/internal/fh$d;

    .line 598
    .line 599
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 600
    .line 601
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 602
    .line 603
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->J1:Lkotlin/Lazy;

    .line 604
    .line 605
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v3

    .line 609
    check-cast v3, Lru/rustore/sdk/pay/internal/w4;

    .line 610
    .line 611
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 612
    .line 613
    invoke-virtual {v3, v0, v5}, Lru/rustore/sdk/pay/internal/w4;->a(Lru/rustore/sdk/pay/internal/q5;Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;

    .line 614
    .line 615
    .line 616
    move-result-object v6

    .line 617
    invoke-virtual {v2, v0}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/q5;)Lru/rustore/sdk/pay/internal/t3;

    .line 618
    .line 619
    .line 620
    move-result-object v7

    .line 621
    const/4 v10, 0x0

    .line 622
    const/16 v11, 0xff9

    .line 623
    .line 624
    const/4 v5, 0x0

    .line 625
    const/4 v8, 0x0

    .line 626
    const/4 v9, 0x0

    .line 627
    invoke-static/range {v4 .. v11}, Lru/rustore/sdk/pay/internal/fh$d;->a(Lru/rustore/sdk/pay/internal/fh$d;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/qb;ZLru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$d;

    .line 628
    .line 629
    .line 630
    move-result-object v0

    .line 631
    invoke-virtual {v1, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/gh;->d()V

    .line 635
    .line 636
    .line 637
    :cond_10
    :goto_b
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 638
    .line 639
    return-object v0
.end method
