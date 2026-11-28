.class public Lwd/f;
.super Lwd/j;
.source "MusicApp"


# virtual methods
.method public a(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lwd/j;->a:LAd/n;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0, v1}, Lwd/f;->c(Ljava/lang/Object;Ljava/lang/Class;LAd/n;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final b(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lwd/j;->a:LAd/n;

    .line 2
    .line 3
    invoke-virtual {p0, p2, p1, v0}, Lwd/f;->c(Ljava/lang/Object;Ljava/lang/Class;LAd/n;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final c(Ljava/lang/Object;Ljava/lang/Class;LAd/n;)Ljava/lang/String;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;",
            "LAd/n;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const-class v1, Ljava/lang/Enum;

    .line 3
    .line 4
    invoke-virtual {v1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Class;->isEnum()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v3, "java.util."

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_14

    .line 31
    .line 32
    instance-of p0, p1, Ljava/util/EnumSet;

    .line 33
    .line 34
    const-string p2, "Cannot create TypeBindings for class "

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    const/4 v4, 0x0

    .line 38
    if-eqz p0, :cond_9

    .line 39
    .line 40
    check-cast p1, Ljava/util/EnumSet;

    .line 41
    .line 42
    sget-object p0, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Ljava/lang/Enum;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eq p1, v1, :cond_2

    .line 69
    .line 70
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    sget-object p0, LBd/g$b;->c:LBd/g$b;

    .line 76
    .line 77
    iget-object p0, p0, LBd/g$b;->a:Ljava/lang/reflect/Field;

    .line 78
    .line 79
    if-eqz p0, :cond_8

    .line 80
    .line 81
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 85
    check-cast p0, Ljava/lang/Class;

    .line 86
    .line 87
    :cond_2
    :goto_0
    sget-object p1, LAd/n;->d:LAd/m;

    .line 88
    .line 89
    invoke-virtual {p3, v4, p0, p1}, LAd/n;->c(LAd/c;Ljava/lang/Class;LAd/m;)Lod/g;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    sget-object p1, LAd/m;->e:[Ljava/lang/String;

    .line 94
    .line 95
    const-class p1, Ljava/util/EnumSet;

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/Class;->getTypeParameters()[Ljava/lang/reflect/TypeVariable;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    if-nez v1, :cond_3

    .line 102
    .line 103
    move v2, v3

    .line 104
    goto :goto_1

    .line 105
    :cond_3
    array-length v2, v1

    .line 106
    :goto_1
    if-nez v2, :cond_4

    .line 107
    .line 108
    sget-object p2, LAd/m;->g:LAd/m;

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_4
    if-ne v2, v0, :cond_7

    .line 112
    .line 113
    new-instance p2, LAd/m;

    .line 114
    .line 115
    aget-object v0, v1, v3

    .line 116
    .line 117
    invoke-interface {v0}, Ljava/lang/reflect/TypeVariable;->getName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    filled-new-array {v0}, [Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    filled-new-array {p0}, [Lod/g;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-direct {p2, v0, v1, v4}, LAd/m;-><init>([Ljava/lang/String;[Lod/g;[Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :goto_2
    invoke-virtual {p3, v4, p1, p2}, LAd/n;->c(LAd/c;Ljava/lang/Class;LAd/m;)Lod/g;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    check-cast p3, LAd/e;

    .line 137
    .line 138
    iget-object p2, p2, LAd/m;->b:[Lod/g;

    .line 139
    .line 140
    array-length p2, p2

    .line 141
    if-nez p2, :cond_6

    .line 142
    .line 143
    const-class p2, Ljava/util/Collection;

    .line 144
    .line 145
    invoke-virtual {p3, p2}, LAd/l;->j1(Ljava/lang/Class;)Lod/g;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {p2}, Lod/g;->l1()Lod/g;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-virtual {p2, p0}, Lod/g;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_5

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_5
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 161
    .line 162
    invoke-static {p1}, LBd/g;->o(Ljava/lang/Class;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    filled-new-array {p1, p0, p2}, [Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    const-string p1, "Non-generic Collection class %s did not resolve to something with element type %s but %s "

    .line 171
    .line 172
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-direct {p3, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw p3

    .line 180
    :cond_6
    :goto_3
    invoke-virtual {p3}, LAd/d;->I1()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0

    .line 185
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 186
    .line 187
    new-instance p3, Ljava/lang/StringBuilder;

    .line 188
    .line 189
    invoke-direct {p3, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string p1, " with 1 type parameter: class expects "

    .line 200
    .line 201
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    throw p0

    .line 215
    :catch_0
    move-exception p0

    .line 216
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 217
    .line 218
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 219
    .line 220
    .line 221
    throw p1

    .line 222
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 223
    .line 224
    const-string p1, "Cannot figure out type for EnumSet (odd JDK platform?)"

    .line 225
    .line 226
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p0

    .line 230
    :cond_9
    instance-of p0, p1, Ljava/util/EnumMap;

    .line 231
    .line 232
    if-eqz p0, :cond_15

    .line 233
    .line 234
    check-cast p1, Ljava/util/EnumMap;

    .line 235
    .line 236
    sget-object p0, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 237
    .line 238
    invoke-virtual {p1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 239
    .line 240
    .line 241
    move-result p0

    .line 242
    if-nez p0, :cond_a

    .line 243
    .line 244
    invoke-virtual {p1}, Ljava/util/EnumMap;->keySet()Ljava/util/Set;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    check-cast p0, Ljava/lang/Enum;

    .line 257
    .line 258
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    if-eq p1, v1, :cond_b

    .line 267
    .line 268
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    goto :goto_4

    .line 273
    :cond_a
    sget-object p0, LBd/g$b;->c:LBd/g$b;

    .line 274
    .line 275
    iget-object p0, p0, LBd/g$b;->b:Ljava/lang/reflect/Field;

    .line 276
    .line 277
    if-eqz p0, :cond_13

    .line 278
    .line 279
    :try_start_1
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 283
    check-cast p0, Ljava/lang/Class;

    .line 284
    .line 285
    :cond_b
    :goto_4
    sget-object p1, LAd/n;->d:LAd/m;

    .line 286
    .line 287
    invoke-virtual {p3, v4, p0, p1}, LAd/n;->c(LAd/c;Ljava/lang/Class;LAd/m;)Lod/g;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    const-class v1, Ljava/lang/Object;

    .line 292
    .line 293
    invoke-virtual {p3, v4, v1, p1}, LAd/n;->c(LAd/c;Ljava/lang/Class;LAd/m;)Lod/g;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    filled-new-array {p0, p1}, [Lod/g;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    sget-object v2, LAd/m;->e:[Ljava/lang/String;

    .line 302
    .line 303
    const-class v2, Ljava/util/EnumMap;

    .line 304
    .line 305
    invoke-virtual {v2}, Ljava/lang/Class;->getTypeParameters()[Ljava/lang/reflect/TypeVariable;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    if-eqz v5, :cond_f

    .line 310
    .line 311
    array-length v6, v5

    .line 312
    if-nez v6, :cond_c

    .line 313
    .line 314
    goto :goto_6

    .line 315
    :cond_c
    array-length v6, v5

    .line 316
    new-array v7, v6, [Ljava/lang/String;

    .line 317
    .line 318
    :goto_5
    if-ge v3, v6, :cond_d

    .line 319
    .line 320
    aget-object v8, v5, v3

    .line 321
    .line 322
    invoke-interface {v8}, Ljava/lang/reflect/TypeVariable;->getName()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v8

    .line 326
    aput-object v8, v7, v3

    .line 327
    .line 328
    add-int/2addr v3, v0

    .line 329
    goto :goto_5

    .line 330
    :cond_d
    const/4 v0, 0x2

    .line 331
    if-ne v6, v0, :cond_e

    .line 332
    .line 333
    new-instance p2, LAd/m;

    .line 334
    .line 335
    invoke-direct {p2, v7, v1, v4}, LAd/m;-><init>([Ljava/lang/String;[Lod/g;[Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    goto :goto_7

    .line 339
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 340
    .line 341
    new-instance p1, Ljava/lang/StringBuilder;

    .line 342
    .line 343
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object p2

    .line 350
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    const-string p2, " with 2 type parameters: class expects "

    .line 354
    .line 355
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object p1

    .line 365
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    throw p0

    .line 369
    :cond_f
    :goto_6
    sget-object p2, LAd/m;->g:LAd/m;

    .line 370
    .line 371
    :goto_7
    invoke-virtual {p3, v4, v2, p2}, LAd/n;->c(LAd/c;Ljava/lang/Class;LAd/m;)Lod/g;

    .line 372
    .line 373
    .line 374
    move-result-object p3

    .line 375
    check-cast p3, LAd/g;

    .line 376
    .line 377
    iget-object p2, p2, LAd/m;->b:[Lod/g;

    .line 378
    .line 379
    array-length p2, p2

    .line 380
    if-nez p2, :cond_12

    .line 381
    .line 382
    const-class p2, Ljava/util/Map;

    .line 383
    .line 384
    invoke-virtual {p3, p2}, LAd/l;->j1(Ljava/lang/Class;)Lod/g;

    .line 385
    .line 386
    .line 387
    move-result-object p2

    .line 388
    invoke-virtual {p2}, Lod/g;->o1()Lod/g;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    invoke-virtual {v0, p0}, Lod/g;->equals(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    if-eqz v1, :cond_11

    .line 397
    .line 398
    invoke-virtual {p2}, Lod/g;->l1()Lod/g;

    .line 399
    .line 400
    .line 401
    move-result-object p0

    .line 402
    invoke-virtual {p0, p1}, Lod/g;->equals(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result p2

    .line 406
    if-eqz p2, :cond_10

    .line 407
    .line 408
    goto :goto_8

    .line 409
    :cond_10
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 410
    .line 411
    invoke-static {v2}, LBd/g;->o(Ljava/lang/Class;)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object p3

    .line 415
    filled-new-array {p3, p1, p0}, [Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object p0

    .line 419
    const-string p1, "Non-generic Map class %s did not resolve to something with value type %s but %s "

    .line 420
    .line 421
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object p0

    .line 425
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    throw p2

    .line 429
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 430
    .line 431
    invoke-static {v2}, LBd/g;->o(Ljava/lang/Class;)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object p2

    .line 435
    filled-new-array {p2, p0, v0}, [Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object p0

    .line 439
    const-string p2, "Non-generic Map class %s did not resolve to something with key type %s but %s "

    .line 440
    .line 441
    invoke-static {p2, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object p0

    .line 445
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    throw p1

    .line 449
    :cond_12
    :goto_8
    invoke-virtual {p3}, LAd/f;->I1()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object p0

    .line 453
    return-object p0

    .line 454
    :catch_1
    move-exception p0

    .line 455
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 456
    .line 457
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 458
    .line 459
    .line 460
    throw p1

    .line 461
    :cond_13
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 462
    .line 463
    const-string p1, "Cannot figure out type for EnumMap (odd JDK platform?)"

    .line 464
    .line 465
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    throw p0

    .line 469
    :cond_14
    const/16 p1, 0x24

    .line 470
    .line 471
    invoke-virtual {v2, p1}, Ljava/lang/String;->indexOf(I)I

    .line 472
    .line 473
    .line 474
    move-result p1

    .line 475
    if-ltz p1, :cond_15

    .line 476
    .line 477
    invoke-static {p2}, LBd/g;->j(Ljava/lang/Class;)Ljava/lang/Class;

    .line 478
    .line 479
    .line 480
    move-result-object p1

    .line 481
    if-eqz p1, :cond_15

    .line 482
    .line 483
    iget-object p0, p0, Lwd/j;->b:Lod/g;

    .line 484
    .line 485
    iget-object p1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 486
    .line 487
    invoke-static {p1}, LBd/g;->j(Ljava/lang/Class;)Ljava/lang/Class;

    .line 488
    .line 489
    .line 490
    move-result-object p1

    .line 491
    if-nez p1, :cond_15

    .line 492
    .line 493
    iget-object p0, p0, Lod/g;->b:Ljava/lang/Class;

    .line 494
    .line 495
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object p0

    .line 499
    return-object p0

    .line 500
    :cond_15
    return-object v2
.end method
