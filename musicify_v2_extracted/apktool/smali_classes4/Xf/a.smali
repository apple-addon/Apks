.class public final LXf/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final f:LUf/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/F<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:LTf/c$a;

.field public static final h:Ljava/util/HashMap;

.field public static final i:LXf/a;

.field public static final j:LTf/f$a;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:LUf/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/F<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/String;

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    sget-object v0, LTf/d;->a:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LFi/i;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, LUf/s;->a()LUf/s;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "charset"

    .line 16
    .line 17
    invoke-static {v2, v0}, LFi/i;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, LUf/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Ljava/util/Collection;

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    new-instance v3, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v2, v3}, LUf/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-interface {v3, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, LUf/s;->entrySet()Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    move-object v1, v0

    .line 44
    check-cast v1, Ljava/util/AbstractCollection;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    sget-object v0, LUf/x;->g:LUf/x;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    new-instance v1, LUf/G$a;

    .line 56
    .line 57
    check-cast v0, LUf/s$a;

    .line 58
    .line 59
    iget-object v2, v0, LUf/s$a;->a:LUf/s;

    .line 60
    .line 61
    invoke-virtual {v2}, LUf/s;->size()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-direct {v1, v2}, LUf/G$a;-><init>(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, LUf/s$a;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const/4 v2, 0x0

    .line 73
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    check-cast v3, Ljava/util/Map$Entry;

    .line 84
    .line 85
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Ljava/util/Collection;

    .line 94
    .line 95
    invoke-static {v3}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-nez v5, :cond_2

    .line 104
    .line 105
    invoke-virtual {v1, v4, v3}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    add-int/2addr v3, v2

    .line 113
    move v2, v3

    .line 114
    goto :goto_0

    .line 115
    :cond_3
    new-instance v0, LUf/F;

    .line 116
    .line 117
    const/4 v3, 0x1

    .line 118
    invoke-virtual {v1, v3}, LUf/G$a;->a(Z)LUf/m0;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-direct {v0, v1, v2}, LUf/I;-><init>(LUf/m0;I)V

    .line 123
    .line 124
    .line 125
    :goto_1
    sput-object v0, LXf/a;->f:LUf/F;

    .line 126
    .line 127
    sget-object v0, LTf/c$d;->b:LTf/c$d;

    .line 128
    .line 129
    sget-object v1, LTf/c$i;->b:LTf/c$i;

    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    new-instance v2, LTf/c$l;

    .line 135
    .line 136
    invoke-direct {v2, v1}, LTf/c$k;-><init>(LTf/c;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    new-instance v1, LTf/c$a;

    .line 143
    .line 144
    invoke-direct {v1, v0, v2}, LTf/c$a;-><init>(LTf/c;LTf/c;)V

    .line 145
    .line 146
    .line 147
    new-instance v2, LTf/c$h;

    .line 148
    .line 149
    const/16 v3, 0x20

    .line 150
    .line 151
    invoke-direct {v2, v3}, LTf/c$h;-><init>(C)V

    .line 152
    .line 153
    .line 154
    new-instance v3, LTf/c$a;

    .line 155
    .line 156
    invoke-direct {v3, v1, v2}, LTf/c$a;-><init>(LTf/c;LTf/c;)V

    .line 157
    .line 158
    .line 159
    const-string v1, "()<>@,;:\\\"/[]?="

    .line 160
    .line 161
    invoke-static {v1}, LTf/c;->b(Ljava/lang/String;)LTf/c;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v1}, LTf/c;->d()LTf/c;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    new-instance v2, LTf/c$a;

    .line 170
    .line 171
    invoke-direct {v2, v3, v1}, LTf/c$a;-><init>(LTf/c;LTf/c;)V

    .line 172
    .line 173
    .line 174
    sput-object v2, LXf/a;->g:LTf/c$a;

    .line 175
    .line 176
    const-string v1, "\"\\\r"

    .line 177
    .line 178
    invoke-static {v1}, LTf/c;->b(Ljava/lang/String;)LTf/c;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {v1}, LTf/c;->d()LTf/c;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    new-instance v2, LTf/c$a;

    .line 187
    .line 188
    invoke-direct {v2, v0, v1}, LTf/c$a;-><init>(LTf/c;LTf/c;)V

    .line 189
    .line 190
    .line 191
    const-string v0, " \t\r\n"

    .line 192
    .line 193
    invoke-static {v0}, LTf/c;->b(Ljava/lang/String;)LTf/c;

    .line 194
    .line 195
    .line 196
    new-instance v0, Ljava/util/HashMap;

    .line 197
    .line 198
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 199
    .line 200
    .line 201
    sput-object v0, LXf/a;->h:Ljava/util/HashMap;

    .line 202
    .line 203
    const-string v0, "*"

    .line 204
    .line 205
    invoke-static {v0, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    const-string v1, "text"

    .line 209
    .line 210
    invoke-static {v1, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    const-string v2, "image"

    .line 214
    .line 215
    invoke-static {v2, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    const-string v3, "audio"

    .line 219
    .line 220
    invoke-static {v3, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    const-string v4, "video"

    .line 224
    .line 225
    invoke-static {v4, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    const-string v5, "application"

    .line 229
    .line 230
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    const-string v6, "font"

    .line 234
    .line 235
    invoke-static {v6, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    const-string v0, "cache-manifest"

    .line 239
    .line 240
    invoke-static {v1, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 241
    .line 242
    .line 243
    const-string v0, "css"

    .line 244
    .line 245
    invoke-static {v1, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 246
    .line 247
    .line 248
    const-string v0, "csv"

    .line 249
    .line 250
    invoke-static {v1, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 251
    .line 252
    .line 253
    const-string v0, "html"

    .line 254
    .line 255
    invoke-static {v1, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 256
    .line 257
    .line 258
    const-string v0, "calendar"

    .line 259
    .line 260
    invoke-static {v1, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 261
    .line 262
    .line 263
    const-string v0, "plain"

    .line 264
    .line 265
    invoke-static {v1, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 266
    .line 267
    .line 268
    const-string v0, "javascript"

    .line 269
    .line 270
    invoke-static {v1, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 271
    .line 272
    .line 273
    const-string v7, "tab-separated-values"

    .line 274
    .line 275
    invoke-static {v1, v7}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 276
    .line 277
    .line 278
    const-string v7, "vcard"

    .line 279
    .line 280
    invoke-static {v1, v7}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 281
    .line 282
    .line 283
    const-string v7, "vnd.wap.wml"

    .line 284
    .line 285
    invoke-static {v1, v7}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 286
    .line 287
    .line 288
    const-string v7, "xml"

    .line 289
    .line 290
    invoke-static {v1, v7}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 291
    .line 292
    .line 293
    const-string v8, "vtt"

    .line 294
    .line 295
    invoke-static {v1, v8}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 296
    .line 297
    .line 298
    const-string v1, "bmp"

    .line 299
    .line 300
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    const-string v1, "x-canon-crw"

    .line 304
    .line 305
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    const-string v1, "gif"

    .line 309
    .line 310
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    const-string v1, "vnd.microsoft.icon"

    .line 314
    .line 315
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    const-string v1, "jpeg"

    .line 319
    .line 320
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    const-string v1, "png"

    .line 324
    .line 325
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    const-string v1, "vnd.adobe.photoshop"

    .line 329
    .line 330
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    const-string v1, "svg+xml"

    .line 334
    .line 335
    invoke-static {v2, v1}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 336
    .line 337
    .line 338
    const-string v1, "tiff"

    .line 339
    .line 340
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    const-string v1, "webp"

    .line 344
    .line 345
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    const-string v1, "heif"

    .line 349
    .line 350
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    const-string v1, "jp2"

    .line 354
    .line 355
    invoke-static {v2, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    const-string v1, "mp4"

    .line 359
    .line 360
    invoke-static {v3, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    const-string v2, "mpeg"

    .line 364
    .line 365
    invoke-static {v3, v2}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    const-string v8, "ogg"

    .line 369
    .line 370
    invoke-static {v3, v8}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    const-string v9, "webm"

    .line 374
    .line 375
    invoke-static {v3, v9}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    const-string v10, "l16"

    .line 379
    .line 380
    invoke-static {v3, v10}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    const-string v10, "l24"

    .line 384
    .line 385
    invoke-static {v3, v10}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    const-string v10, "basic"

    .line 389
    .line 390
    invoke-static {v3, v10}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    const-string v10, "aac"

    .line 394
    .line 395
    invoke-static {v3, v10}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    const-string v10, "vorbis"

    .line 399
    .line 400
    invoke-static {v3, v10}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    const-string v10, "x-ms-wma"

    .line 404
    .line 405
    invoke-static {v3, v10}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    const-string v10, "x-ms-wax"

    .line 409
    .line 410
    invoke-static {v3, v10}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    const-string v10, "vnd.rn-realaudio"

    .line 414
    .line 415
    invoke-static {v3, v10}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    const-string v10, "vnd.wave"

    .line 419
    .line 420
    invoke-static {v3, v10}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    invoke-static {v4, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    invoke-static {v4, v2}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    invoke-static {v4, v8}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    const-string v1, "quicktime"

    .line 433
    .line 434
    invoke-static {v4, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    invoke-static {v4, v9}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    const-string v1, "x-ms-wmv"

    .line 441
    .line 442
    invoke-static {v4, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    const-string v1, "x-flv"

    .line 446
    .line 447
    invoke-static {v4, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    const-string v1, "3gpp"

    .line 451
    .line 452
    invoke-static {v4, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    const-string v1, "3gpp2"

    .line 456
    .line 457
    invoke-static {v4, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    invoke-static {v5, v7}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 461
    .line 462
    .line 463
    const-string v1, "atom+xml"

    .line 464
    .line 465
    invoke-static {v5, v1}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 466
    .line 467
    .line 468
    const-string v1, "x-bzip2"

    .line 469
    .line 470
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    const-string v1, "dart"

    .line 474
    .line 475
    invoke-static {v5, v1}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 476
    .line 477
    .line 478
    const-string v1, "vnd.apple.pkpass"

    .line 479
    .line 480
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    const-string v1, "vnd.ms-fontobject"

    .line 484
    .line 485
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    const-string v1, "epub+zip"

    .line 489
    .line 490
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    const-string v1, "x-www-form-urlencoded"

    .line 494
    .line 495
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    const-string v1, "pkcs12"

    .line 499
    .line 500
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    const-string v1, "binary"

    .line 504
    .line 505
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    const-string v1, "geo+json"

    .line 509
    .line 510
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    const-string v1, "x-gzip"

    .line 514
    .line 515
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    const-string v1, "hal+json"

    .line 519
    .line 520
    invoke-static {v5, v1}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    invoke-static {v5, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 524
    .line 525
    .line 526
    const-string v0, "jose"

    .line 527
    .line 528
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    const-string v0, "jose+json"

    .line 532
    .line 533
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    const-string v0, "json"

    .line 537
    .line 538
    invoke-static {v5, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 539
    .line 540
    .line 541
    move-result-object v0

    .line 542
    sput-object v0, LXf/a;->i:LXf/a;

    .line 543
    .line 544
    const-string v0, "manifest+json"

    .line 545
    .line 546
    invoke-static {v5, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 547
    .line 548
    .line 549
    const-string v0, "vnd.google-earth.kml+xml"

    .line 550
    .line 551
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 552
    .line 553
    .line 554
    const-string v0, "vnd.google-earth.kmz"

    .line 555
    .line 556
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    const-string v0, "mbox"

    .line 560
    .line 561
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    const-string v0, "x-apple-aspen-config"

    .line 565
    .line 566
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    const-string v0, "vnd.ms-excel"

    .line 570
    .line 571
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    const-string v0, "vnd.ms-outlook"

    .line 575
    .line 576
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 577
    .line 578
    .line 579
    const-string v0, "vnd.ms-powerpoint"

    .line 580
    .line 581
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 582
    .line 583
    .line 584
    const-string v0, "msword"

    .line 585
    .line 586
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    const-string v0, "dash+xml"

    .line 590
    .line 591
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 592
    .line 593
    .line 594
    const-string v0, "wasm"

    .line 595
    .line 596
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    const-string v0, "x-nacl"

    .line 600
    .line 601
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    const-string v0, "x-pnacl"

    .line 605
    .line 606
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 607
    .line 608
    .line 609
    const-string v0, "octet-stream"

    .line 610
    .line 611
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    invoke-static {v5, v8}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    const-string v0, "vnd.openxmlformats-officedocument.wordprocessingml.document"

    .line 618
    .line 619
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    const-string v0, "vnd.openxmlformats-officedocument.presentationml.presentation"

    .line 623
    .line 624
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    const-string v0, "vnd.openxmlformats-officedocument.spreadsheetml.sheet"

    .line 628
    .line 629
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 630
    .line 631
    .line 632
    const-string v0, "vnd.oasis.opendocument.graphics"

    .line 633
    .line 634
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    const-string v0, "vnd.oasis.opendocument.presentation"

    .line 638
    .line 639
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    const-string v0, "vnd.oasis.opendocument.spreadsheet"

    .line 643
    .line 644
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    const-string v0, "vnd.oasis.opendocument.text"

    .line 648
    .line 649
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 650
    .line 651
    .line 652
    const-string v0, "opensearchdescription+xml"

    .line 653
    .line 654
    invoke-static {v5, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 655
    .line 656
    .line 657
    const-string v0, "pdf"

    .line 658
    .line 659
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    const-string v0, "postscript"

    .line 663
    .line 664
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 665
    .line 666
    .line 667
    const-string v0, "protobuf"

    .line 668
    .line 669
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 670
    .line 671
    .line 672
    const-string v0, "rdf+xml"

    .line 673
    .line 674
    invoke-static {v5, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 675
    .line 676
    .line 677
    const-string v0, "rtf"

    .line 678
    .line 679
    invoke-static {v5, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 680
    .line 681
    .line 682
    const-string v0, "font-sfnt"

    .line 683
    .line 684
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 685
    .line 686
    .line 687
    const-string v0, "x-shockwave-flash"

    .line 688
    .line 689
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    const-string v0, "vnd.sketchup.skp"

    .line 693
    .line 694
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 695
    .line 696
    .line 697
    const-string v0, "soap+xml"

    .line 698
    .line 699
    invoke-static {v5, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 700
    .line 701
    .line 702
    const-string v0, "x-tar"

    .line 703
    .line 704
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 705
    .line 706
    .line 707
    const-string v0, "font-woff"

    .line 708
    .line 709
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    const-string v0, "font-woff2"

    .line 713
    .line 714
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 715
    .line 716
    .line 717
    const-string v0, "xhtml+xml"

    .line 718
    .line 719
    invoke-static {v5, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 720
    .line 721
    .line 722
    const-string v0, "xrd+xml"

    .line 723
    .line 724
    invoke-static {v5, v0}, LXf/a;->b(Ljava/lang/String;Ljava/lang/String;)LXf/a;

    .line 725
    .line 726
    .line 727
    const-string v0, "zip"

    .line 728
    .line 729
    invoke-static {v5, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    const-string v0, "collection"

    .line 733
    .line 734
    invoke-static {v6, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 735
    .line 736
    .line 737
    const-string v0, "otf"

    .line 738
    .line 739
    invoke-static {v6, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 740
    .line 741
    .line 742
    const-string v0, "sfnt"

    .line 743
    .line 744
    invoke-static {v6, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 745
    .line 746
    .line 747
    const-string v0, "ttf"

    .line 748
    .line 749
    invoke-static {v6, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 750
    .line 751
    .line 752
    const-string v0, "woff"

    .line 753
    .line 754
    invoke-static {v6, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 755
    .line 756
    .line 757
    const-string v0, "woff2"

    .line 758
    .line 759
    invoke-static {v6, v0}, LXf/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    new-instance v0, LTf/f;

    .line 763
    .line 764
    const-string v1, "; "

    .line 765
    .line 766
    invoke-direct {v0, v1}, LTf/f;-><init>(Ljava/lang/String;)V

    .line 767
    .line 768
    .line 769
    new-instance v1, LTf/f$a;

    .line 770
    .line 771
    invoke-direct {v1, v0}, LTf/f$a;-><init>(LTf/f;)V

    .line 772
    .line 773
    .line 774
    sput-object v1, LXf/a;->j:LTf/f$a;

    .line 775
    .line 776
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;LUf/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LUf/F<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXf/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LXf/a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LXf/a;->c:LUf/F;

    .line 9
    .line 10
    return-void
.end method

.method public static a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, LXf/a;

    .line 2
    .line 3
    sget-object v1, LUf/x;->g:LUf/x;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, LXf/a;-><init>(Ljava/lang/String;Ljava/lang/String;LUf/F;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, LXf/a;->h:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {p0, v0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    sget-object p0, LTf/a;->a:LTf/a;

    .line 14
    .line 15
    return-void
.end method

.method public static b(Ljava/lang/String;Ljava/lang/String;)LXf/a;
    .locals 2

    .line 1
    new-instance v0, LXf/a;

    .line 2
    .line 3
    sget-object v1, LXf/a;->f:LUf/F;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, LXf/a;-><init>(Ljava/lang/String;Ljava/lang/String;LUf/F;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, LXf/a;->h:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {p0, v0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    sget-object p0, LTf/d;->a:Ljava/nio/charset/Charset;

    .line 14
    .line 15
    new-instance p1, LTf/m;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-direct {p1, p0}, LTf/m;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method


# virtual methods
.method public final c()LUf/Y$e;
    .locals 2

    .line 1
    iget-object p0, p0, LXf/a;->c:LUf/F;

    .line 2
    .line 3
    iget-object p0, p0, LUf/I;->e:LUf/m0;

    .line 4
    .line 5
    new-instance v0, LHd/a;

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {v0, v1}, LHd/a;-><init>(I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, LUf/X;

    .line 12
    .line 13
    invoke-direct {v1, v0}, LUf/X;-><init>(LTf/e;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LUf/Y$e;

    .line 17
    .line 18
    invoke-direct {v0, p0, v1}, LUf/Y$e;-><init>(Ljava/util/Map;LUf/Y$b;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, LXf/a;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    check-cast p1, LXf/a;

    .line 9
    .line 10
    iget-object v0, p1, LXf/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v1, p0, LXf/a;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, LXf/a;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p1, LXf/a;->b:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, LXf/a;->c()LUf/Y$e;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p1}, LXf/a;->c()LUf/Y$e;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p1}, Ljava/util/AbstractMap;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_1

    .line 43
    .line 44
    :goto_0
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_1
    const/4 p0, 0x0

    .line 47
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, LXf/a;->e:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LXf/a;->c()LUf/Y$e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LXf/a;->a:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v2, p0, LXf/a;->b:Ljava/lang/String;

    .line 12
    .line 13
    filled-new-array {v1, v2, v0}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, LXf/a;->e:I

    .line 22
    .line 23
    :cond_0
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, LXf/a;->d:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LXf/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const/16 v1, 0x2f

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LXf/a;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LXf/a;->c:LUf/F;

    .line 26
    .line 27
    iget v2, v1, LUf/I;->f:I

    .line 28
    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string v2, "; "

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    new-instance v2, LA3/f;

    .line 38
    .line 39
    const/4 v3, 0x4

    .line 40
    invoke-direct {v2, v3}, LA3/f;-><init>(I)V

    .line 41
    .line 42
    .line 43
    new-instance v3, LUf/X;

    .line 44
    .line 45
    invoke-direct {v3, v2}, LUf/X;-><init>(LTf/e;)V

    .line 46
    .line 47
    .line 48
    new-instance v2, LUf/d0;

    .line 49
    .line 50
    invoke-direct {v2, v1, v3}, LUf/e0;-><init>(LUf/Z;LUf/X;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, LUf/j;->a()Ljava/util/Collection;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sget-object v2, LXf/a;->j:LTf/f$a;

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    :try_start_0
    invoke-virtual {v2, v0, v1}, LTf/f$a;->a(Ljava/lang/StringBuilder;Ljava/util/Iterator;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, p0, LXf/a;->d:Ljava/lang/String;

    .line 74
    .line 75
    return-object v0

    .line 76
    :catch_0
    move-exception p0

    .line 77
    new-instance v0, Ljava/lang/AssertionError;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    throw v0

    .line 83
    :cond_1
    return-object v0
.end method
