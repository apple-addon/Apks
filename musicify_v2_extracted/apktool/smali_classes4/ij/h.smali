.class public final Lij/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lij/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lij/h;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lij/h;->a:Lij/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LHi/N;LBi/p;)Lij/b;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Iterable;

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {p0, v2, v1}, Lij/h;->b(LHi/N;Ljava/lang/Object;)Lij/g;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    if-eqz p2, :cond_2

    .line 40
    .line 41
    new-instance p0, Lij/y;

    .line 42
    .line 43
    iget-object p1, p2, LHi/N;->d:LBi/m;

    .line 44
    .line 45
    invoke-virtual {p1, p3}, LBi/m;->r(LBi/p;)Luj/H;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {p0, v0, p1}, Lij/y;-><init>(Ljava/util/List;Luj/z;)V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_2
    new-instance p0, Lij/b;

    .line 54
    .line 55
    new-instance p1, LAj/B;

    .line 56
    .line 57
    const/4 p2, 0x1

    .line 58
    invoke-direct {p1, p3, p2}, LAj/B;-><init>(Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    invoke-direct {p0, v0, p1}, Lij/b;-><init>(Ljava/util/List;Loi/l;)V

    .line 62
    .line 63
    .line 64
    return-object p0
.end method

.method public final b(LHi/N;Ljava/lang/Object;)Lij/g;
    .locals 6

    .line 1
    instance-of v0, p2, Ljava/lang/Byte;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lij/d;

    .line 6
    .line 7
    check-cast p2, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Number;->byteValue()B

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-direct {p0, p1}, Lij/d;-><init>(B)V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    instance-of v0, p2, Ljava/lang/Short;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    new-instance p0, Lij/w;

    .line 22
    .line 23
    check-cast p2, Ljava/lang/Number;

    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/Number;->shortValue()S

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-direct {p0, p1}, Lij/w;-><init>(S)V

    .line 30
    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    instance-of v0, p2, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    new-instance p0, Lij/m;

    .line 38
    .line 39
    check-cast p2, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-direct {p0, p1}, Lij/m;-><init>(I)V

    .line 46
    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_2
    instance-of v0, p2, Ljava/lang/Long;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    new-instance p0, Lij/u;

    .line 54
    .line 55
    check-cast p2, Ljava/lang/Number;

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 58
    .line 59
    .line 60
    move-result-wide p1

    .line 61
    invoke-direct {p0, p1, p2}, Lij/u;-><init>(J)V

    .line 62
    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_3
    instance-of v0, p2, Ljava/lang/Character;

    .line 66
    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    new-instance p0, Lij/e;

    .line 70
    .line 71
    check-cast p2, Ljava/lang/Character;

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-direct {p0, p2}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_4
    instance-of v0, p2, Ljava/lang/Float;

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    new-instance p0, Lij/l;

    .line 85
    .line 86
    check-cast p2, Ljava/lang/Number;

    .line 87
    .line 88
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    invoke-direct {p0, p1}, Lij/l;-><init>(F)V

    .line 93
    .line 94
    .line 95
    return-object p0

    .line 96
    :cond_5
    instance-of v0, p2, Ljava/lang/Double;

    .line 97
    .line 98
    if-eqz v0, :cond_6

    .line 99
    .line 100
    new-instance p0, Lij/i;

    .line 101
    .line 102
    check-cast p2, Ljava/lang/Number;

    .line 103
    .line 104
    invoke-virtual {p2}, Ljava/lang/Number;->doubleValue()D

    .line 105
    .line 106
    .line 107
    move-result-wide p1

    .line 108
    invoke-direct {p0, p1, p2}, Lij/i;-><init>(D)V

    .line 109
    .line 110
    .line 111
    return-object p0

    .line 112
    :cond_6
    instance-of v0, p2, Ljava/lang/Boolean;

    .line 113
    .line 114
    if-eqz v0, :cond_7

    .line 115
    .line 116
    new-instance p0, Lij/c;

    .line 117
    .line 118
    check-cast p2, Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    invoke-direct {p0, p2}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    return-object p0

    .line 127
    :cond_7
    instance-of v0, p2, Ljava/lang/String;

    .line 128
    .line 129
    if-eqz v0, :cond_8

    .line 130
    .line 131
    new-instance p0, Lij/x;

    .line 132
    .line 133
    check-cast p2, Ljava/lang/String;

    .line 134
    .line 135
    const-string p1, "value"

    .line 136
    .line 137
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-direct {p0, p2}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    return-object p0

    .line 144
    :cond_8
    instance-of v0, p2, [B

    .line 145
    .line 146
    if-eqz v0, :cond_9

    .line 147
    .line 148
    check-cast p2, [B

    .line 149
    .line 150
    invoke-static {p2}, Lbi/n;->i0([B)Ljava/util/List;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    sget-object v0, LBi/p;->BYTE:LBi/p;

    .line 155
    .line 156
    invoke-virtual {p0, p2, p1, v0}, Lij/h;->a(Ljava/util/List;LHi/N;LBi/p;)Lij/b;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    return-object p0

    .line 161
    :cond_9
    instance-of v0, p2, [S

    .line 162
    .line 163
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 164
    .line 165
    const/4 v2, 0x1

    .line 166
    const/4 v3, 0x0

    .line 167
    const-string v4, "<this>"

    .line 168
    .line 169
    if-eqz v0, :cond_c

    .line 170
    .line 171
    check-cast p2, [S

    .line 172
    .line 173
    invoke-static {p2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    array-length v0, p2

    .line 177
    if-eqz v0, :cond_b

    .line 178
    .line 179
    if-eq v0, v2, :cond_a

    .line 180
    .line 181
    new-instance v1, Ljava/util/ArrayList;

    .line 182
    .line 183
    array-length v0, p2

    .line 184
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 185
    .line 186
    .line 187
    array-length v0, p2

    .line 188
    :goto_0
    if-ge v3, v0, :cond_b

    .line 189
    .line 190
    aget-short v2, p2, v3

    .line 191
    .line 192
    invoke-static {v2}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    add-int/lit8 v3, v3, 0x1

    .line 200
    .line 201
    goto :goto_0

    .line 202
    :cond_a
    aget-short p2, p2, v3

    .line 203
    .line 204
    invoke-static {p2}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    invoke-static {p2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    :cond_b
    sget-object p2, LBi/p;->SHORT:LBi/p;

    .line 213
    .line 214
    invoke-virtual {p0, v1, p1, p2}, Lij/h;->a(Ljava/util/List;LHi/N;LBi/p;)Lij/b;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    return-object p0

    .line 219
    :cond_c
    instance-of v0, p2, [I

    .line 220
    .line 221
    if-eqz v0, :cond_d

    .line 222
    .line 223
    check-cast p2, [I

    .line 224
    .line 225
    invoke-static {p2}, Lbi/n;->k0([I)Ljava/util/List;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    sget-object v0, LBi/p;->INT:LBi/p;

    .line 230
    .line 231
    invoke-virtual {p0, p2, p1, v0}, Lij/h;->a(Ljava/util/List;LHi/N;LBi/p;)Lij/b;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    return-object p0

    .line 236
    :cond_d
    instance-of v0, p2, [J

    .line 237
    .line 238
    if-eqz v0, :cond_e

    .line 239
    .line 240
    check-cast p2, [J

    .line 241
    .line 242
    invoke-static {p2}, Lbi/n;->l0([J)Ljava/util/List;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    sget-object v0, LBi/p;->LONG:LBi/p;

    .line 247
    .line 248
    invoke-virtual {p0, p2, p1, v0}, Lij/h;->a(Ljava/util/List;LHi/N;LBi/p;)Lij/b;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    return-object p0

    .line 253
    :cond_e
    instance-of v0, p2, [C

    .line 254
    .line 255
    if-eqz v0, :cond_11

    .line 256
    .line 257
    check-cast p2, [C

    .line 258
    .line 259
    invoke-static {p2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    array-length v0, p2

    .line 263
    if-eqz v0, :cond_10

    .line 264
    .line 265
    if-eq v0, v2, :cond_f

    .line 266
    .line 267
    new-instance v1, Ljava/util/ArrayList;

    .line 268
    .line 269
    array-length v0, p2

    .line 270
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 271
    .line 272
    .line 273
    array-length v0, p2

    .line 274
    :goto_1
    if-ge v3, v0, :cond_10

    .line 275
    .line 276
    aget-char v2, p2, v3

    .line 277
    .line 278
    invoke-static {v2}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    add-int/lit8 v3, v3, 0x1

    .line 286
    .line 287
    goto :goto_1

    .line 288
    :cond_f
    aget-char p2, p2, v3

    .line 289
    .line 290
    invoke-static {p2}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 291
    .line 292
    .line 293
    move-result-object p2

    .line 294
    invoke-static {p2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    :cond_10
    sget-object p2, LBi/p;->CHAR:LBi/p;

    .line 299
    .line 300
    invoke-virtual {p0, v1, p1, p2}, Lij/h;->a(Ljava/util/List;LHi/N;LBi/p;)Lij/b;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    return-object p0

    .line 305
    :cond_11
    instance-of v0, p2, [F

    .line 306
    .line 307
    if-eqz v0, :cond_12

    .line 308
    .line 309
    check-cast p2, [F

    .line 310
    .line 311
    invoke-static {p2}, Lbi/n;->j0([F)Ljava/util/List;

    .line 312
    .line 313
    .line 314
    move-result-object p2

    .line 315
    sget-object v0, LBi/p;->FLOAT:LBi/p;

    .line 316
    .line 317
    invoke-virtual {p0, p2, p1, v0}, Lij/h;->a(Ljava/util/List;LHi/N;LBi/p;)Lij/b;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    return-object p0

    .line 322
    :cond_12
    instance-of v0, p2, [D

    .line 323
    .line 324
    if-eqz v0, :cond_15

    .line 325
    .line 326
    check-cast p2, [D

    .line 327
    .line 328
    invoke-static {p2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    array-length v0, p2

    .line 332
    if-eqz v0, :cond_14

    .line 333
    .line 334
    if-eq v0, v2, :cond_13

    .line 335
    .line 336
    new-instance v1, Ljava/util/ArrayList;

    .line 337
    .line 338
    array-length v0, p2

    .line 339
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 340
    .line 341
    .line 342
    array-length v0, p2

    .line 343
    :goto_2
    if-ge v3, v0, :cond_14

    .line 344
    .line 345
    aget-wide v4, p2, v3

    .line 346
    .line 347
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    add-int/lit8 v3, v3, 0x1

    .line 355
    .line 356
    goto :goto_2

    .line 357
    :cond_13
    aget-wide v0, p2, v3

    .line 358
    .line 359
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 360
    .line 361
    .line 362
    move-result-object p2

    .line 363
    invoke-static {p2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    :cond_14
    sget-object p2, LBi/p;->DOUBLE:LBi/p;

    .line 368
    .line 369
    invoke-virtual {p0, v1, p1, p2}, Lij/h;->a(Ljava/util/List;LHi/N;LBi/p;)Lij/b;

    .line 370
    .line 371
    .line 372
    move-result-object p0

    .line 373
    return-object p0

    .line 374
    :cond_15
    instance-of v0, p2, [Z

    .line 375
    .line 376
    if-eqz v0, :cond_16

    .line 377
    .line 378
    check-cast p2, [Z

    .line 379
    .line 380
    invoke-static {p2}, Lbi/n;->n0([Z)Ljava/util/List;

    .line 381
    .line 382
    .line 383
    move-result-object p2

    .line 384
    sget-object v0, LBi/p;->BOOLEAN:LBi/p;

    .line 385
    .line 386
    invoke-virtual {p0, p2, p1, v0}, Lij/h;->a(Ljava/util/List;LHi/N;LBi/p;)Lij/b;

    .line 387
    .line 388
    .line 389
    move-result-object p0

    .line 390
    return-object p0

    .line 391
    :cond_16
    const/4 p0, 0x0

    .line 392
    if-nez p2, :cond_17

    .line 393
    .line 394
    new-instance p1, Lij/v;

    .line 395
    .line 396
    invoke-direct {p1, p0}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    return-object p1

    .line 400
    :cond_17
    return-object p0
.end method
