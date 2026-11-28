.class public abstract Lxd/b;
.super Luj/g;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final a:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lod/l<",
            "*>;>;"
        }
    .end annotation
.end field

.field public static final b:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "+",
            "Lod/l<",
            "*>;>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    const-class v2, Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, Lzd/V;

    .line 18
    .line 19
    const-class v4, Ljava/lang/String;

    .line 20
    .line 21
    invoke-direct {v3, v4}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    sget-object v2, Lzd/X;->c:Lzd/X;

    .line 28
    .line 29
    const-class v3, Ljava/lang/StringBuffer;

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    const-class v3, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    const-class v3, Ljava/lang/Character;

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    sget-object v3, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    const-class v2, Ljava/lang/Integer;

    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    new-instance v4, Lzd/B;

    .line 72
    .line 73
    invoke-direct {v4, v2}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    new-instance v4, Lzd/B;

    .line 86
    .line 87
    invoke-direct {v4, v2}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    const-class v2, Ljava/lang/Long;

    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    new-instance v4, Lzd/C;

    .line 100
    .line 101
    invoke-direct {v4, v2}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    sget-object v2, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    new-instance v4, Lzd/C;

    .line 114
    .line 115
    invoke-direct {v4, v2}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    const-class v2, Ljava/lang/Byte;

    .line 122
    .line 123
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    sget-object v3, Lzd/A;->c:Lzd/A;

    .line 128
    .line 129
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    sget-object v2, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    .line 133
    .line 134
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    const-class v2, Ljava/lang/Short;

    .line 142
    .line 143
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    sget-object v3, Lzd/D;->c:Lzd/D;

    .line 148
    .line 149
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    sget-object v2, Ljava/lang/Short;->TYPE:Ljava/lang/Class;

    .line 153
    .line 154
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    const-class v2, Ljava/lang/Double;

    .line 162
    .line 163
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    new-instance v4, Lzd/y;

    .line 168
    .line 169
    invoke-direct {v4, v2}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    sget-object v2, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    new-instance v4, Lzd/y;

    .line 182
    .line 183
    invoke-direct {v4, v2}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    const-class v2, Ljava/lang/Float;

    .line 190
    .line 191
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    sget-object v3, Lzd/z;->c:Lzd/z;

    .line 196
    .line 197
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 201
    .line 202
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 210
    .line 211
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    new-instance v3, Lzd/e;

    .line 216
    .line 217
    const/4 v4, 0x1

    .line 218
    invoke-direct {v3, v4}, Lzd/e;-><init>(Z)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    const-class v2, Ljava/lang/Boolean;

    .line 225
    .line 226
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    new-instance v3, Lzd/e;

    .line 231
    .line 232
    const/4 v4, 0x0

    .line 233
    invoke-direct {v3, v4}, Lzd/e;-><init>(Z)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    const-class v2, Ljava/math/BigInteger;

    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    new-instance v5, Lzd/v;

    .line 246
    .line 247
    invoke-direct {v5, v2}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    const-class v2, Ljava/math/BigDecimal;

    .line 254
    .line 255
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    new-instance v5, Lzd/v;

    .line 260
    .line 261
    invoke-direct {v5, v2}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v1, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    const-class v2, Ljava/util/Calendar;

    .line 268
    .line 269
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    sget-object v3, Lzd/h;->f:Lzd/h;

    .line 274
    .line 275
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    const-class v2, Ljava/util/Date;

    .line 279
    .line 280
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    sget-object v3, Lzd/k;->f:Lzd/k;

    .line 285
    .line 286
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    new-instance v2, Ljava/util/HashMap;

    .line 290
    .line 291
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 292
    .line 293
    .line 294
    new-instance v5, Lzd/X;

    .line 295
    .line 296
    const-class v6, Ljava/net/URL;

    .line 297
    .line 298
    invoke-direct {v5, v4, v6}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    new-instance v5, Lzd/X;

    .line 305
    .line 306
    const-class v6, Ljava/net/URI;

    .line 307
    .line 308
    invoke-direct {v5, v4, v6}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    new-instance v5, Lzd/X;

    .line 315
    .line 316
    const-class v6, Ljava/util/Currency;

    .line 317
    .line 318
    invoke-direct {v5, v4, v6}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    new-instance v5, Lzd/Z;

    .line 325
    .line 326
    const-class v6, Ljava/util/UUID;

    .line 327
    .line 328
    invoke-direct {v5, v6}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 329
    .line 330
    .line 331
    const-class v6, Ljava/util/UUID;

    .line 332
    .line 333
    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    new-instance v5, Lzd/X;

    .line 337
    .line 338
    const-class v6, Ljava/util/regex/Pattern;

    .line 339
    .line 340
    invoke-direct {v5, v4, v6}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    new-instance v5, Lzd/X;

    .line 347
    .line 348
    const-class v6, Ljava/util/Locale;

    .line 349
    .line 350
    invoke-direct {v5, v4, v6}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    const-class v4, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 357
    .line 358
    const-class v5, Lzd/N;

    .line 359
    .line 360
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    const-class v4, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 364
    .line 365
    const-class v5, Lzd/O;

    .line 366
    .line 367
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    const-class v4, Ljava/util/concurrent/atomic/AtomicLong;

    .line 371
    .line 372
    const-class v5, Lzd/P;

    .line 373
    .line 374
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    const-class v4, Ljava/io/File;

    .line 378
    .line 379
    const-class v5, Lzd/o;

    .line 380
    .line 381
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    const-class v4, Ljava/lang/Class;

    .line 385
    .line 386
    const-class v5, Lzd/i;

    .line 387
    .line 388
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    sget-object v4, Lzd/u;->c:Lzd/u;

    .line 392
    .line 393
    const-class v5, Ljava/lang/Void;

    .line 394
    .line 395
    invoke-virtual {v2, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    sget-object v5, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 399
    .line 400
    invoke-virtual {v2, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    :try_start_0
    const-class v4, Ljava/sql/Timestamp;

    .line 404
    .line 405
    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    const-class v3, Ljava/sql/Date;

    .line 409
    .line 410
    const-class v4, Lzd/I;

    .line 411
    .line 412
    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    const-class v3, Ljava/sql/Time;

    .line 416
    .line 417
    const-class v4, Lzd/J;

    .line 418
    .line 419
    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    .line 420
    .line 421
    .line 422
    :catch_0
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 427
    .line 428
    .line 429
    move-result-object v2

    .line 430
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 431
    .line 432
    .line 433
    move-result v3

    .line 434
    if-eqz v3, :cond_1

    .line 435
    .line 436
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v3

    .line 440
    check-cast v3, Ljava/util/Map$Entry;

    .line 441
    .line 442
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    instance-of v5, v4, Lod/l;

    .line 447
    .line 448
    if-eqz v5, :cond_0

    .line 449
    .line 450
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v3

    .line 454
    check-cast v3, Ljava/lang/Class;

    .line 455
    .line 456
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v3

    .line 460
    check-cast v4, Lod/l;

    .line 461
    .line 462
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    goto :goto_0

    .line 466
    :cond_0
    check-cast v4, Ljava/lang/Class;

    .line 467
    .line 468
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v3

    .line 472
    check-cast v3, Ljava/lang/Class;

    .line 473
    .line 474
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v3

    .line 478
    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    goto :goto_0

    .line 482
    :cond_1
    const-class v2, LBd/s;

    .line 483
    .line 484
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v2

    .line 488
    const-class v3, Lzd/Y;

    .line 489
    .line 490
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    sput-object v1, Lxd/b;->a:Ljava/util/HashMap;

    .line 494
    .line 495
    sput-object v0, Lxd/b;->b:Ljava/util/HashMap;

    .line 496
    .line 497
    return-void
.end method

.method public static d(Lod/w;Lud/n;Lod/g;Ljava/lang/Class;)Lhd/p$b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lod/w;->a:Lod/u;

    .line 2
    .line 3
    iget-object v0, p0, Lqd/g;->h:Lqd/d;

    .line 4
    .line 5
    iget-object v0, v0, Lqd/d;->a:Lhd/p$b;

    .line 6
    .line 7
    iget-object v1, p1, Lud/n;->d:Lod/a;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    iget-object p1, p1, Lud/n;->e:Lud/a;

    .line 12
    .line 13
    invoke-virtual {v1, p1}, Lod/a;->y(Lde/f;)Lhd/p$b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    move-object v0, p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0, p1}, Lhd/p$b;->a(Lhd/p$b;)Lhd/p$b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_1
    :goto_0
    invoke-virtual {p0, p3}, Lqd/g;->h(Ljava/lang/Class;)Lqd/c;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-object p1, p2, Lod/g;->b:Ljava/lang/Class;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lqd/g;->h(Ljava/lang/Class;)Lqd/c;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public static f(Lod/w;Lod/g;Lud/n;)Lzd/U;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object p1, p1, Lod/g;->b:Ljava/lang/Class;

    .line 2
    .line 3
    const-class v0, Lod/k;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    sget-object p0, Lzd/H;->c:Lzd/H;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p2}, Lud/n;->c()Lud/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    iget-object p2, p0, Lod/w;->a:Lod/u;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    sget-object v0, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 26
    .line 27
    invoke-virtual {p2, v0}, Lqd/f;->g(Lod/n;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Lud/g;->j1()Ljava/lang/reflect/Member;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v1, Lod/n;->OVERRIDE_PUBLIC_ACCESS_MODIFIERS:Lod/n;

    .line 38
    .line 39
    invoke-virtual {p2, v1}, Lqd/f;->g(Lod/n;)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    invoke-static {v0, p2}, LBd/g;->c(Ljava/lang/reflect/Member;Z)V

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-static {p0, p1}, Lxd/b;->g(Lod/w;Lde/f;)Lod/l;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    new-instance p2, Lzd/s;

    .line 51
    .line 52
    invoke-direct {p2, p1, p0}, Lzd/s;-><init>(Lud/g;Lod/l;)V

    .line 53
    .line 54
    .line 55
    return-object p2

    .line 56
    :cond_2
    const/4 p0, 0x0

    .line 57
    return-object p0
.end method

.method public static g(Lod/w;Lde/f;)Lod/l;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lod/w;->a:Lod/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Lqd/f;->c()Lod/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Lod/a;->I(Lde/f;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    return-object v2

    .line 15
    :cond_0
    invoke-virtual {p0, p1, v1}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0}, Lqd/f;->c()Lod/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, p1}, Lod/a;->E(Lde/f;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p0, p1}, Lod/d;->b(Ljava/lang/Object;)LBd/h;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    :goto_0
    if-nez v2, :cond_2

    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_2
    invoke-virtual {p0}, Lod/w;->o()LAd/n;

    .line 38
    .line 39
    .line 40
    invoke-interface {v2}, LBd/h;->a()Lod/g;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    new-instance p1, Lzd/M;

    .line 45
    .line 46
    invoke-direct {p1, v2, p0, v1}, Lzd/M;-><init>(LBd/h;Lod/g;Lod/l;)V

    .line 47
    .line 48
    .line 49
    return-object p1
.end method

.method public static h(Lod/u;Lud/n;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lqd/f;->c()Lod/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p1, p1, Lud/n;->e:Lud/a;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lod/a;->H(Lde/f;)Lpd/e$b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    sget-object v0, Lpd/e$b;->DEFAULT_TYPING:Lpd/e$b;

    .line 14
    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    sget-object p0, Lpd/e$b;->STATIC:Lpd/e$b;

    .line 18
    .line 19
    if-ne p1, p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0

    .line 25
    :cond_1
    sget-object p1, Lod/n;->USE_STATIC_TYPING:Lod/n;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lqd/f;->g(Lod/n;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0
.end method


# virtual methods
.method public final e(Lod/u;Lod/g;)Lvd/d;
    .locals 6

    .line 1
    iget-object p0, p2, Lod/g;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lqd/f;->b(Ljava/lang/Class;)Lod/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1, p0}, Lqd/f;->f(Lod/g;)Lud/n;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p1}, Lqd/f;->c()Lod/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object p0, p0, Lud/n;->e:Lud/a;

    .line 16
    .line 17
    invoke-virtual {v0, p2, p1, p0}, Lod/a;->M(Lod/g;Lod/u;Lud/a;)Lvd/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object p0, p1, Lqd/f;->b:Lqd/a;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    move-object p0, v1

    .line 30
    move-object v0, p0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v2, p1, Lqd/g;->e:Lwd/h;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Lqd/f;->c()Lod/a;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    new-instance v3, Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v4, Lvd/a;

    .line 47
    .line 48
    iget-object v5, p0, Lud/a;->c:Ljava/lang/Class;

    .line 49
    .line 50
    invoke-direct {v4, v5, v1}, Lvd/a;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p0, v4, p1, v2, v3}, Lwd/h;->d(Lud/a;Lvd/a;Lqd/f;Lod/a;Ljava/util/HashMap;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-direct {p0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    if-nez v0, :cond_1

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_1
    invoke-interface {v0, p1, p2, p0}, Lvd/c;->a(Lod/u;Lod/g;Ljava/util/ArrayList;)Lwd/l;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method
