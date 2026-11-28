.class public final Lcg/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    new-instance v2, Lcg/c;

    .line 4
    .line 5
    const-class v3, Lbg/a;

    .line 6
    .line 7
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    new-array v4, v1, [Lbg/f$b;

    .line 11
    .line 12
    aput-object v2, v4, v0

    .line 13
    .line 14
    new-instance v2, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    move v5, v0

    .line 20
    :goto_0
    const-string v6, "KeyTypeManager constructed with duplicate factories for primitive "

    .line 21
    .line 22
    if-ge v5, v1, :cond_1

    .line 23
    .line 24
    aget-object v7, v4, v5

    .line 25
    .line 26
    iget-object v8, v7, Lbg/f$b;->a:Ljava/lang/Class;

    .line 27
    .line 28
    invoke-virtual {v2, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v8

    .line 32
    iget-object v9, v7, Lbg/f$b;->a:Ljava/lang/Class;

    .line 33
    .line 34
    if-nez v8, :cond_0

    .line 35
    .line 36
    invoke-virtual {v2, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    add-int/2addr v5, v1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    new-instance v1, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v9, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_1
    aget-object v4, v4, v0

    .line 57
    .line 58
    iget-object v4, v4, Lbg/f$b;->a:Ljava/lang/Class;

    .line 59
    .line 60
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    new-instance v2, Lcg/h;

    .line 64
    .line 65
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 66
    .line 67
    .line 68
    new-array v4, v1, [Lbg/f$b;

    .line 69
    .line 70
    aput-object v2, v4, v0

    .line 71
    .line 72
    new-instance v2, Ljava/util/HashMap;

    .line 73
    .line 74
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 75
    .line 76
    .line 77
    aget-object v5, v4, v0

    .line 78
    .line 79
    iget-object v7, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 80
    .line 81
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    iget-object v8, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 86
    .line 87
    if-nez v7, :cond_8

    .line 88
    .line 89
    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    aget-object v4, v4, v0

    .line 93
    .line 94
    iget-object v4, v4, Lbg/f$b;->a:Ljava/lang/Class;

    .line 95
    .line 96
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 97
    .line 98
    .line 99
    new-instance v2, Lcg/j;

    .line 100
    .line 101
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 102
    .line 103
    .line 104
    new-array v4, v1, [Lbg/f$b;

    .line 105
    .line 106
    aput-object v2, v4, v0

    .line 107
    .line 108
    new-instance v2, Ljava/util/HashMap;

    .line 109
    .line 110
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 111
    .line 112
    .line 113
    aget-object v5, v4, v0

    .line 114
    .line 115
    iget-object v7, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 116
    .line 117
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    iget-object v8, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 122
    .line 123
    if-nez v7, :cond_7

    .line 124
    .line 125
    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    aget-object v4, v4, v0

    .line 129
    .line 130
    iget-object v4, v4, Lbg/f$b;->a:Ljava/lang/Class;

    .line 131
    .line 132
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 133
    .line 134
    .line 135
    new-instance v2, Lcg/f;

    .line 136
    .line 137
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 138
    .line 139
    .line 140
    new-array v4, v1, [Lbg/f$b;

    .line 141
    .line 142
    aput-object v2, v4, v0

    .line 143
    .line 144
    new-instance v2, Ljava/util/HashMap;

    .line 145
    .line 146
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 147
    .line 148
    .line 149
    aget-object v5, v4, v0

    .line 150
    .line 151
    iget-object v7, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 152
    .line 153
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v7

    .line 157
    iget-object v8, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 158
    .line 159
    if-nez v7, :cond_6

    .line 160
    .line 161
    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    aget-object v4, v4, v0

    .line 165
    .line 166
    iget-object v4, v4, Lbg/f$b;->a:Ljava/lang/Class;

    .line 167
    .line 168
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 169
    .line 170
    .line 171
    new-instance v2, Lcg/n;

    .line 172
    .line 173
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 174
    .line 175
    .line 176
    new-array v4, v1, [Lbg/f$b;

    .line 177
    .line 178
    aput-object v2, v4, v0

    .line 179
    .line 180
    new-instance v2, Ljava/util/HashMap;

    .line 181
    .line 182
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 183
    .line 184
    .line 185
    aget-object v5, v4, v0

    .line 186
    .line 187
    iget-object v7, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 188
    .line 189
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    iget-object v8, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 194
    .line 195
    if-nez v7, :cond_5

    .line 196
    .line 197
    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    aget-object v4, v4, v0

    .line 201
    .line 202
    iget-object v4, v4, Lbg/f$b;->a:Ljava/lang/Class;

    .line 203
    .line 204
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 205
    .line 206
    .line 207
    new-instance v2, Lcg/q;

    .line 208
    .line 209
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 210
    .line 211
    .line 212
    new-array v4, v1, [Lbg/f$b;

    .line 213
    .line 214
    aput-object v2, v4, v0

    .line 215
    .line 216
    new-instance v2, Ljava/util/HashMap;

    .line 217
    .line 218
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 219
    .line 220
    .line 221
    aget-object v5, v4, v0

    .line 222
    .line 223
    iget-object v7, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 224
    .line 225
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    iget-object v8, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 230
    .line 231
    if-nez v7, :cond_4

    .line 232
    .line 233
    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    aget-object v4, v4, v0

    .line 237
    .line 238
    iget-object v4, v4, Lbg/f$b;->a:Ljava/lang/Class;

    .line 239
    .line 240
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 241
    .line 242
    .line 243
    new-instance v2, Lcg/l;

    .line 244
    .line 245
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 246
    .line 247
    .line 248
    new-array v4, v1, [Lbg/f$b;

    .line 249
    .line 250
    aput-object v2, v4, v0

    .line 251
    .line 252
    new-instance v2, Ljava/util/HashMap;

    .line 253
    .line 254
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 255
    .line 256
    .line 257
    aget-object v5, v4, v0

    .line 258
    .line 259
    iget-object v7, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 260
    .line 261
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v7

    .line 265
    iget-object v8, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 266
    .line 267
    if-nez v7, :cond_3

    .line 268
    .line 269
    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    aget-object v4, v4, v0

    .line 273
    .line 274
    iget-object v4, v4, Lbg/f$b;->a:Ljava/lang/Class;

    .line 275
    .line 276
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 277
    .line 278
    .line 279
    new-instance v2, Lcg/s;

    .line 280
    .line 281
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 282
    .line 283
    .line 284
    new-array v1, v1, [Lbg/f$b;

    .line 285
    .line 286
    aput-object v2, v1, v0

    .line 287
    .line 288
    new-instance v2, Ljava/util/HashMap;

    .line 289
    .line 290
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 291
    .line 292
    .line 293
    aget-object v3, v1, v0

    .line 294
    .line 295
    iget-object v4, v3, Lbg/f$b;->a:Ljava/lang/Class;

    .line 296
    .line 297
    invoke-virtual {v2, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    move-result v4

    .line 301
    iget-object v5, v3, Lbg/f$b;->a:Ljava/lang/Class;

    .line 302
    .line 303
    if-nez v4, :cond_2

    .line 304
    .line 305
    invoke-virtual {v2, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    aget-object v0, v1, v0

    .line 309
    .line 310
    iget-object v0, v0, Lbg/f$b;->a:Ljava/lang/Class;

    .line 311
    .line 312
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 313
    .line 314
    .line 315
    sget v0, Lig/J;->CONFIG_NAME_FIELD_NUMBER:I

    .line 316
    .line 317
    :try_start_0
    invoke-static {}, Lcg/a;->a()V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 318
    .line 319
    .line 320
    return-void

    .line 321
    :catch_0
    move-exception v0

    .line 322
    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    .line 323
    .line 324
    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    .line 325
    .line 326
    .line 327
    throw v1

    .line 328
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 329
    .line 330
    new-instance v1, Ljava/lang/StringBuilder;

    .line 331
    .line 332
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    invoke-static {v5, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    throw v0

    .line 343
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 344
    .line 345
    new-instance v1, Ljava/lang/StringBuilder;

    .line 346
    .line 347
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    invoke-static {v8, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    throw v0

    .line 358
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 359
    .line 360
    new-instance v1, Ljava/lang/StringBuilder;

    .line 361
    .line 362
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    invoke-static {v8, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    throw v0

    .line 373
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 374
    .line 375
    new-instance v1, Ljava/lang/StringBuilder;

    .line 376
    .line 377
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    invoke-static {v8, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw v0

    .line 388
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 389
    .line 390
    new-instance v1, Ljava/lang/StringBuilder;

    .line 391
    .line 392
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    invoke-static {v8, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    throw v0

    .line 403
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 404
    .line 405
    new-instance v1, Ljava/lang/StringBuilder;

    .line 406
    .line 407
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    invoke-static {v8, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw v0

    .line 418
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 419
    .line 420
    new-instance v1, Ljava/lang/StringBuilder;

    .line 421
    .line 422
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    invoke-static {v8, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    throw v0
.end method

.method public static a()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {}, Lgg/d;->a()V

    .line 4
    .line 5
    .line 6
    new-instance v2, Lcg/d;

    .line 7
    .line 8
    new-instance v3, Lcg/c;

    .line 9
    .line 10
    const-class v4, Lbg/a;

    .line 11
    .line 12
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 13
    .line 14
    .line 15
    new-array v5, v1, [Lbg/f$b;

    .line 16
    .line 17
    aput-object v3, v5, v0

    .line 18
    .line 19
    const-class v3, Lig/d;

    .line 20
    .line 21
    invoke-direct {v2, v3, v5}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v2, v1}, Lbg/p;->f(Lbg/f;Z)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Lcg/g;

    .line 28
    .line 29
    new-instance v3, Lcg/f;

    .line 30
    .line 31
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    new-array v5, v1, [Lbg/f$b;

    .line 35
    .line 36
    aput-object v3, v5, v0

    .line 37
    .line 38
    const-class v3, Lig/i;

    .line 39
    .line 40
    invoke-direct {v2, v3, v5}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v2, v1}, Lbg/p;->f(Lbg/f;Z)V

    .line 44
    .line 45
    .line 46
    new-instance v2, Lcg/i;

    .line 47
    .line 48
    new-instance v3, Lcg/h;

    .line 49
    .line 50
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    new-array v5, v1, [Lbg/f$b;

    .line 54
    .line 55
    aput-object v3, v5, v0

    .line 56
    .line 57
    const-class v3, Lig/l;

    .line 58
    .line 59
    invoke-direct {v2, v3, v5}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v2, v1}, Lbg/p;->f(Lbg/f;Z)V

    .line 63
    .line 64
    .line 65
    :try_start_0
    const-string v2, "AES/GCM-SIV/NoPadding"

    .line 66
    .line 67
    invoke-static {v2}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    new-instance v2, Lcg/k;

    .line 71
    .line 72
    new-instance v3, Lcg/j;

    .line 73
    .line 74
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 75
    .line 76
    .line 77
    new-array v5, v1, [Lbg/f$b;

    .line 78
    .line 79
    aput-object v3, v5, v0

    .line 80
    .line 81
    const-class v3, Lig/n;

    .line 82
    .line 83
    invoke-direct {v2, v3, v5}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v2, v1}, Lbg/p;->f(Lbg/f;Z)V

    .line 87
    .line 88
    .line 89
    :catch_0
    new-instance v2, Lcg/m;

    .line 90
    .line 91
    new-instance v3, Lcg/l;

    .line 92
    .line 93
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 94
    .line 95
    .line 96
    new-array v5, v1, [Lbg/f$b;

    .line 97
    .line 98
    aput-object v3, v5, v0

    .line 99
    .line 100
    const-class v3, Lig/r;

    .line 101
    .line 102
    invoke-direct {v2, v3, v5}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v2, v1}, Lbg/p;->f(Lbg/f;Z)V

    .line 106
    .line 107
    .line 108
    new-instance v2, Lcg/o;

    .line 109
    .line 110
    new-instance v3, Lcg/n;

    .line 111
    .line 112
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 113
    .line 114
    .line 115
    new-array v5, v1, [Lbg/f$b;

    .line 116
    .line 117
    aput-object v3, v5, v0

    .line 118
    .line 119
    const-class v3, Lig/E;

    .line 120
    .line 121
    invoke-direct {v2, v3, v5}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v2, v1}, Lbg/p;->f(Lbg/f;Z)V

    .line 125
    .line 126
    .line 127
    new-instance v2, Lcg/r;

    .line 128
    .line 129
    new-instance v3, Lcg/q;

    .line 130
    .line 131
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 132
    .line 133
    .line 134
    new-array v5, v1, [Lbg/f$b;

    .line 135
    .line 136
    aput-object v3, v5, v0

    .line 137
    .line 138
    const-class v3, Lig/G;

    .line 139
    .line 140
    invoke-direct {v2, v3, v5}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v2, v1}, Lbg/p;->f(Lbg/f;Z)V

    .line 144
    .line 145
    .line 146
    new-instance v2, Lcg/t;

    .line 147
    .line 148
    new-instance v3, Lcg/s;

    .line 149
    .line 150
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 151
    .line 152
    .line 153
    new-array v4, v1, [Lbg/f$b;

    .line 154
    .line 155
    aput-object v3, v4, v0

    .line 156
    .line 157
    const-class v0, Lig/K;

    .line 158
    .line 159
    invoke-direct {v2, v0, v4}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v2, v1}, Lbg/p;->f(Lbg/f;Z)V

    .line 163
    .line 164
    .line 165
    new-instance v0, Lcg/b;

    .line 166
    .line 167
    invoke-direct {v0}, Lcg/b;-><init>()V

    .line 168
    .line 169
    .line 170
    invoke-static {v0}, Lbg/p;->g(Lbg/m;)V

    .line 171
    .line 172
    .line 173
    return-void
.end method
