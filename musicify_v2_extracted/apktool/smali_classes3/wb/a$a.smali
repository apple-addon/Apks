.class public final Lwb/a$a;
.super Lxb/d$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwb/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ")",
            "Ljava/util/List<",
            "Lwb/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "content-type"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v0, 0x1

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const-string v2, "application/json"

    .line 16
    .line 17
    invoke-static {p0, v2, v0}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-ne p0, v0, :cond_0

    .line 22
    .line 23
    new-instance p0, Lcom/google/gson/Gson;

    .line 24
    .line 25
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-class v3, LHb/i;

    .line 33
    .line 34
    invoke-virtual {p0, v2, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, LHb/i;

    .line 39
    .line 40
    move-object p0, v1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p0, Ljava/io/ByteArrayInputStream;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-direct {p0, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 49
    .line 50
    .line 51
    :goto_0
    const-string v2, "set-current-user"

    .line 52
    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    :try_start_0
    invoke-static {p0}, LPb/e;->e(Ljava/io/InputStream;)Ljava/util/Map;

    .line 56
    .line 57
    .line 58
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    goto :goto_1

    .line 60
    :catch_0
    sget-object p0, Lxb/h;->a:Ljava/util/List;

    .line 61
    .line 62
    sget-object p0, Lxb/h;->a:Ljava/util/List;

    .line 63
    .line 64
    move-object p0, v1

    .line 65
    :goto_1
    if-eqz p0, :cond_3

    .line 66
    .line 67
    invoke-interface {p0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-ne v3, v0, :cond_3

    .line 72
    .line 73
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    instance-of v3, p0, Ljava/util/Map;

    .line 78
    .line 79
    if-nez v3, :cond_1

    .line 80
    .line 81
    move-object p0, v1

    .line 82
    :cond_1
    check-cast p0, Ljava/util/Map;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    move-object p0, v1

    .line 86
    :cond_3
    :goto_2
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 87
    .line 88
    if-eqz p0, :cond_1b

    .line 89
    .line 90
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_4

    .line 95
    .line 96
    goto/16 :goto_d

    .line 97
    .line 98
    :cond_4
    const-string v4, "dsPersonId"

    .line 99
    .line 100
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    instance-of v5, v4, Ljava/lang/String;

    .line 105
    .line 106
    if-nez v5, :cond_5

    .line 107
    .line 108
    move-object v4, v1

    .line 109
    :cond_5
    check-cast v4, Ljava/lang/String;

    .line 110
    .line 111
    if-eqz v4, :cond_6

    .line 112
    .line 113
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 114
    .line 115
    .line 116
    move-result-wide v4

    .line 117
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    move-object v8, v4

    .line 122
    goto :goto_3

    .line 123
    :cond_6
    move-object v8, v1

    .line 124
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    if-eqz v5, :cond_8

    .line 137
    .line 138
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    move-object v6, v5

    .line 143
    check-cast v6, Lkotlin/Pair;

    .line 144
    .line 145
    invoke-virtual {v6}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    check-cast v6, Ljava/lang/String;

    .line 150
    .line 151
    const-string v7, "X-Set-Apple-Store-Front"

    .line 152
    .line 153
    invoke-static {v6, v7, v0}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    if-eqz v6, :cond_7

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_8
    move-object v5, v1

    .line 161
    :goto_4
    check-cast v5, Lkotlin/Pair;

    .line 162
    .line 163
    if-eqz v5, :cond_9

    .line 164
    .line 165
    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    goto :goto_5

    .line 170
    :cond_9
    move-object v4, v1

    .line 171
    :goto_5
    instance-of v5, v4, Ljava/lang/String;

    .line 172
    .line 173
    if-eqz v5, :cond_a

    .line 174
    .line 175
    check-cast v4, Ljava/lang/String;

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_a
    move-object v4, v1

    .line 179
    :goto_6
    if-nez v4, :cond_f

    .line 180
    .line 181
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    :cond_b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    if-eqz v4, :cond_c

    .line 194
    .line 195
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    move-object v5, v4

    .line 200
    check-cast v5, Lkotlin/Pair;

    .line 201
    .line 202
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    check-cast v5, Ljava/lang/String;

    .line 207
    .line 208
    const-string v6, "X-Apple-Request-Store-Front"

    .line 209
    .line 210
    invoke-static {v5, v6, v0}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    if-eqz v5, :cond_b

    .line 215
    .line 216
    goto :goto_7

    .line 217
    :cond_c
    move-object v4, v1

    .line 218
    :goto_7
    check-cast v4, Lkotlin/Pair;

    .line 219
    .line 220
    if-eqz v4, :cond_d

    .line 221
    .line 222
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    goto :goto_8

    .line 227
    :cond_d
    move-object p1, v1

    .line 228
    :goto_8
    instance-of v0, p1, Ljava/lang/String;

    .line 229
    .line 230
    if-eqz v0, :cond_e

    .line 231
    .line 232
    check-cast p1, Ljava/lang/String;

    .line 233
    .line 234
    move-object v4, p1

    .line 235
    goto :goto_9

    .line 236
    :cond_e
    move-object v4, v1

    .line 237
    :cond_f
    :goto_9
    move-object v9, v4

    .line 238
    const-string p1, "xToken"

    .line 239
    .line 240
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    instance-of v0, p1, Ljava/lang/String;

    .line 245
    .line 246
    if-nez v0, :cond_10

    .line 247
    .line 248
    move-object p1, v1

    .line 249
    :cond_10
    check-cast p1, Ljava/lang/String;

    .line 250
    .line 251
    if-nez p1, :cond_12

    .line 252
    .line 253
    const-string p1, "passwordToken"

    .line 254
    .line 255
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    instance-of v0, p1, Ljava/lang/String;

    .line 260
    .line 261
    if-nez v0, :cond_11

    .line 262
    .line 263
    move-object p1, v1

    .line 264
    :cond_11
    check-cast p1, Ljava/lang/String;

    .line 265
    .line 266
    :cond_12
    move-object v10, p1

    .line 267
    const-string p1, "accountFlags"

    .line 268
    .line 269
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    instance-of v0, p1, Ljava/util/Map;

    .line 274
    .line 275
    if-nez v0, :cond_13

    .line 276
    .line 277
    move-object p1, v1

    .line 278
    :cond_13
    check-cast p1, Ljava/util/Map;

    .line 279
    .line 280
    if-eqz p1, :cond_14

    .line 281
    .line 282
    new-instance v0, Lcom/google/gson/Gson;

    .line 283
    .line 284
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    move-object v11, p1

    .line 292
    goto :goto_a

    .line 293
    :cond_14
    move-object v11, v1

    .line 294
    :goto_a
    const-string p1, "accountInfo"

    .line 295
    .line 296
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    instance-of v4, v0, Ljava/util/Map;

    .line 301
    .line 302
    if-nez v4, :cond_15

    .line 303
    .line 304
    move-object v0, v1

    .line 305
    :cond_15
    check-cast v0, Ljava/util/Map;

    .line 306
    .line 307
    if-nez v0, :cond_19

    .line 308
    .line 309
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    instance-of v4, v2, Ljava/util/Map;

    .line 314
    .line 315
    if-nez v4, :cond_16

    .line 316
    .line 317
    move-object v2, v1

    .line 318
    :cond_16
    check-cast v2, Ljava/util/Map;

    .line 319
    .line 320
    if-eqz v2, :cond_18

    .line 321
    .line 322
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    instance-of v0, p1, Ljava/util/Map;

    .line 327
    .line 328
    if-nez v0, :cond_17

    .line 329
    .line 330
    move-object p1, v1

    .line 331
    :cond_17
    move-object v0, p1

    .line 332
    check-cast v0, Ljava/util/Map;

    .line 333
    .line 334
    :cond_18
    move-object v6, v0

    .line 335
    move-object v7, v2

    .line 336
    goto :goto_b

    .line 337
    :cond_19
    move-object v6, v0

    .line 338
    move-object v7, v1

    .line 339
    :goto_b
    const-string p1, "privacyAcknowledgement"

    .line 340
    .line 341
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    instance-of v0, p1, Ljava/util/Map;

    .line 346
    .line 347
    if-nez v0, :cond_1a

    .line 348
    .line 349
    goto :goto_c

    .line 350
    :cond_1a
    move-object v1, p1

    .line 351
    :goto_c
    check-cast v1, Ljava/util/Map;

    .line 352
    .line 353
    new-instance p1, Lcom/google/gson/Gson;

    .line 354
    .line 355
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 356
    .line 357
    .line 358
    invoke-virtual {p1, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v12

    .line 362
    const-string p1, "subscriptionStatus"

    .line 363
    .line 364
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object p0

    .line 368
    new-instance p1, Lcom/google/gson/Gson;

    .line 369
    .line 370
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 371
    .line 372
    .line 373
    invoke-virtual {p1, p0}, Lcom/google/gson/Gson;->toJsonTree(Ljava/lang/Object;)Lcom/google/gson/JsonElement;

    .line 374
    .line 375
    .line 376
    move-result-object p0

    .line 377
    new-instance p1, Lcom/google/gson/Gson;

    .line 378
    .line 379
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 380
    .line 381
    .line 382
    const-class v0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 383
    .line 384
    invoke-virtual {p1, p0, v0}, Lcom/google/gson/Gson;->fromJson(Lcom/google/gson/JsonElement;Ljava/lang/Class;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object p0

    .line 388
    move-object v13, p0

    .line 389
    check-cast v13, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 390
    .line 391
    if-eqz v6, :cond_1b

    .line 392
    .line 393
    new-instance v5, Lwb/a;

    .line 394
    .line 395
    invoke-direct/range {v5 .. v13}, Lwb/a;-><init>(Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V

    .line 396
    .line 397
    .line 398
    invoke-static {v5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 399
    .line 400
    .line 401
    move-result-object p0

    .line 402
    return-object p0

    .line 403
    :cond_1b
    :goto_d
    return-object v3
.end method
