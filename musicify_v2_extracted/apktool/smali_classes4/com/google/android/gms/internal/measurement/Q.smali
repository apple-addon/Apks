.class public final Lcom/google/android/gms/internal/measurement/Q;
.super Lcom/google/android/gms/internal/measurement/y;
.source "MusicApp"


# virtual methods
.method public final a(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;
    .locals 4

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/P;->a:[I

    .line 2
    .line 3
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/z1;->b(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/T;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/y;->b(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    throw p0

    .line 24
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzbi:Lcom/google/android/gms/internal/measurement/T;

    .line 25
    .line 26
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->k(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 44
    .line 45
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 46
    .line 47
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    instance-of p3, p1, Lcom/google/android/gms/internal/measurement/s;

    .line 52
    .line 53
    if-eqz p3, :cond_0

    .line 54
    .line 55
    check-cast p1, Lcom/google/android/gms/internal/measurement/s;

    .line 56
    .line 57
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 58
    .line 59
    sget-object p3, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 60
    .line 61
    invoke-virtual {p2, p1, p3}, Lcom/google/android/gms/internal/measurement/m2;->e(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const-string p2, "Expected string for var name. got "

    .line 76
    .line 77
    invoke-static {p2, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_1
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 86
    .line 87
    return-object p0

    .line 88
    :pswitch_1
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzbh:Lcom/google/android/gms/internal/measurement/T;

    .line 89
    .line 90
    invoke-static {p0, v2, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 91
    .line 92
    .line 93
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 94
    .line 95
    return-object p0

    .line 96
    :pswitch_2
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzbg:Lcom/google/android/gms/internal/measurement/T;

    .line 97
    .line 98
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 106
    .line 107
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 108
    .line 109
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/x;

    .line 114
    .line 115
    if-eqz p1, :cond_2

    .line 116
    .line 117
    const-string p0, "undefined"

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_2
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/h;

    .line 121
    .line 122
    if-eqz p1, :cond_3

    .line 123
    .line 124
    const-string p0, "boolean"

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_3
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/j;

    .line 128
    .line 129
    if-eqz p1, :cond_4

    .line 130
    .line 131
    const-string p0, "number"

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_4
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 135
    .line 136
    if-eqz p1, :cond_5

    .line 137
    .line 138
    const-string p0, "string"

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_5
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/r;

    .line 142
    .line 143
    if-eqz p1, :cond_6

    .line 144
    .line 145
    const-string p0, "function"

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_6
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/t;

    .line 149
    .line 150
    if-nez p1, :cond_7

    .line 151
    .line 152
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/k;

    .line 153
    .line 154
    if-nez p1, :cond_7

    .line 155
    .line 156
    const-string p0, "object"

    .line 157
    .line 158
    :goto_1
    new-instance p1, Lcom/google/android/gms/internal/measurement/s;

    .line 159
    .line 160
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    return-object p1

    .line 164
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 165
    .line 166
    const-string p2, "Unsupported value type %s in typeof"

    .line 167
    .line 168
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-static {p2, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw p1

    .line 180
    :pswitch_3
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzbc:Lcom/google/android/gms/internal/measurement/T;

    .line 181
    .line 182
    const/4 p1, 0x3

    .line 183
    invoke-static {p0, p1, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 191
    .line 192
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 193
    .line 194
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    invoke-interface {p3, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 203
    .line 204
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 205
    .line 206
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p3

    .line 214
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 215
    .line 216
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 217
    .line 218
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    sget-object p3, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 223
    .line 224
    if-eq p0, p3, :cond_a

    .line 225
    .line 226
    sget-object p3, Lcom/google/android/gms/internal/measurement/q;->w:Lcom/google/android/gms/internal/measurement/o;

    .line 227
    .line 228
    if-eq p0, p3, :cond_a

    .line 229
    .line 230
    instance-of p3, p0, Lcom/google/android/gms/internal/measurement/g;

    .line 231
    .line 232
    if-eqz p3, :cond_8

    .line 233
    .line 234
    instance-of p3, p1, Lcom/google/android/gms/internal/measurement/j;

    .line 235
    .line 236
    if-eqz p3, :cond_8

    .line 237
    .line 238
    check-cast p0, Lcom/google/android/gms/internal/measurement/g;

    .line 239
    .line 240
    check-cast p1, Lcom/google/android/gms/internal/measurement/j;

    .line 241
    .line 242
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/j;->a:Ljava/lang/Double;

    .line 243
    .line 244
    invoke-virtual {p1}, Ljava/lang/Double;->intValue()I

    .line 245
    .line 246
    .line 247
    move-result p1

    .line 248
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/g;->E(ILcom/google/android/gms/internal/measurement/q;)V

    .line 249
    .line 250
    .line 251
    return-object p2

    .line 252
    :cond_8
    instance-of p3, p0, Lcom/google/android/gms/internal/measurement/l;

    .line 253
    .line 254
    if-eqz p3, :cond_9

    .line 255
    .line 256
    check-cast p0, Lcom/google/android/gms/internal/measurement/l;

    .line 257
    .line 258
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    invoke-interface {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/l;->s(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 263
    .line 264
    .line 265
    :cond_9
    return-object p2

    .line 266
    :cond_a
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 267
    .line 268
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    const-string p3, "Can\'t set property "

    .line 277
    .line 278
    const-string v0, " of "

    .line 279
    .line 280
    invoke-static {p3, p1, v0, p0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    invoke-direct {p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    throw p2

    .line 288
    :pswitch_4
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzau:Lcom/google/android/gms/internal/measurement/T;

    .line 289
    .line 290
    invoke-static {p0, v2, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 291
    .line 292
    .line 293
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->w:Lcom/google/android/gms/internal/measurement/o;

    .line 294
    .line 295
    return-object p0

    .line 296
    :pswitch_5
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzah:Lcom/google/android/gms/internal/measurement/T;

    .line 297
    .line 298
    invoke-static {p0, v1, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 299
    .line 300
    .line 301
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 306
    .line 307
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 308
    .line 309
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    invoke-interface {p3, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 318
    .line 319
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 320
    .line 321
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    instance-of p2, p0, Lcom/google/android/gms/internal/measurement/g;

    .line 326
    .line 327
    if-eqz p2, :cond_b

    .line 328
    .line 329
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/z1;->l(Lcom/google/android/gms/internal/measurement/q;)Z

    .line 330
    .line 331
    .line 332
    move-result p2

    .line 333
    if-eqz p2, :cond_b

    .line 334
    .line 335
    check-cast p0, Lcom/google/android/gms/internal/measurement/g;

    .line 336
    .line 337
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    invoke-virtual {p1}, Ljava/lang/Double;->intValue()I

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/g;->u(I)Lcom/google/android/gms/internal/measurement/q;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    return-object p0

    .line 350
    :cond_b
    instance-of p2, p0, Lcom/google/android/gms/internal/measurement/l;

    .line 351
    .line 352
    if-eqz p2, :cond_c

    .line 353
    .line 354
    check-cast p0, Lcom/google/android/gms/internal/measurement/l;

    .line 355
    .line 356
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    invoke-interface {p0, p1}, Lcom/google/android/gms/internal/measurement/l;->n(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q;

    .line 361
    .line 362
    .line 363
    move-result-object p0

    .line 364
    return-object p0

    .line 365
    :cond_c
    instance-of p2, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 366
    .line 367
    if-eqz p2, :cond_e

    .line 368
    .line 369
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object p2

    .line 373
    const-string p3, "length"

    .line 374
    .line 375
    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result p2

    .line 379
    if-eqz p2, :cond_d

    .line 380
    .line 381
    new-instance p1, Lcom/google/android/gms/internal/measurement/j;

    .line 382
    .line 383
    check-cast p0, Lcom/google/android/gms/internal/measurement/s;

    .line 384
    .line 385
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 386
    .line 387
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 388
    .line 389
    .line 390
    move-result p0

    .line 391
    int-to-double p2, p0

    .line 392
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 393
    .line 394
    .line 395
    move-result-object p0

    .line 396
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 397
    .line 398
    .line 399
    return-object p1

    .line 400
    :cond_d
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/z1;->l(Lcom/google/android/gms/internal/measurement/q;)Z

    .line 401
    .line 402
    .line 403
    move-result p2

    .line 404
    if-eqz p2, :cond_e

    .line 405
    .line 406
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 407
    .line 408
    .line 409
    move-result-object p2

    .line 410
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 411
    .line 412
    .line 413
    move-result-wide p2

    .line 414
    check-cast p0, Lcom/google/android/gms/internal/measurement/s;

    .line 415
    .line 416
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 417
    .line 418
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    int-to-double v0, v0

    .line 423
    cmpg-double p2, p2, v0

    .line 424
    .line 425
    if-gez p2, :cond_e

    .line 426
    .line 427
    new-instance p2, Lcom/google/android/gms/internal/measurement/s;

    .line 428
    .line 429
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 430
    .line 431
    .line 432
    move-result-object p1

    .line 433
    invoke-virtual {p1}, Ljava/lang/Double;->intValue()I

    .line 434
    .line 435
    .line 436
    move-result p1

    .line 437
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 438
    .line 439
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 440
    .line 441
    .line 442
    move-result p0

    .line 443
    invoke-static {p0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object p0

    .line 447
    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    return-object p2

    .line 451
    :cond_e
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 452
    .line 453
    return-object p0

    .line 454
    :pswitch_6
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzaf:Lcom/google/android/gms/internal/measurement/T;

    .line 455
    .line 456
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 457
    .line 458
    .line 459
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object p0

    .line 463
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 464
    .line 465
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 466
    .line 467
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 468
    .line 469
    .line 470
    move-result-object p0

    .line 471
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 472
    .line 473
    if-eqz p1, :cond_f

    .line 474
    .line 475
    check-cast p0, Lcom/google/android/gms/internal/measurement/s;

    .line 476
    .line 477
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 478
    .line 479
    invoke-virtual {p2, p0}, Lcom/google/android/gms/internal/measurement/m2;->c(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q;

    .line 480
    .line 481
    .line 482
    move-result-object p0

    .line 483
    return-object p0

    .line 484
    :cond_f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 485
    .line 486
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 487
    .line 488
    .line 489
    move-result-object p0

    .line 490
    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object p0

    .line 494
    const-string p2, "Expected string for get var. got "

    .line 495
    .line 496
    invoke-static {p2, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object p0

    .line 500
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    throw p1

    .line 504
    :pswitch_7
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzw:Lcom/google/android/gms/internal/measurement/T;

    .line 505
    .line 506
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->k(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 507
    .line 508
    .line 509
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 510
    .line 511
    :goto_2
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 512
    .line 513
    .line 514
    move-result p1

    .line 515
    if-ge v2, p1, :cond_11

    .line 516
    .line 517
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object p0

    .line 521
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 522
    .line 523
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 524
    .line 525
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 526
    .line 527
    .line 528
    move-result-object p0

    .line 529
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/k;

    .line 530
    .line 531
    if-nez p1, :cond_10

    .line 532
    .line 533
    add-int/lit8 v2, v2, 0x1

    .line 534
    .line 535
    goto :goto_2

    .line 536
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 537
    .line 538
    const-string p1, "ControlValue cannot be in an expression list"

    .line 539
    .line 540
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 541
    .line 542
    .line 543
    throw p0

    .line 544
    :cond_11
    return-object p0

    .line 545
    :pswitch_8
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 546
    .line 547
    .line 548
    move-result p0

    .line 549
    if-eqz p0, :cond_12

    .line 550
    .line 551
    new-instance p0, Lcom/google/android/gms/internal/measurement/p;

    .line 552
    .line 553
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/p;-><init>()V

    .line 554
    .line 555
    .line 556
    return-object p0

    .line 557
    :cond_12
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 558
    .line 559
    .line 560
    move-result p0

    .line 561
    rem-int/2addr p0, v1

    .line 562
    if-nez p0, :cond_15

    .line 563
    .line 564
    new-instance p0, Lcom/google/android/gms/internal/measurement/p;

    .line 565
    .line 566
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/p;-><init>()V

    .line 567
    .line 568
    .line 569
    :goto_3
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 570
    .line 571
    .line 572
    move-result p1

    .line 573
    sub-int/2addr p1, v3

    .line 574
    if-ge v2, p1, :cond_14

    .line 575
    .line 576
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move-result-object p1

    .line 580
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 581
    .line 582
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 583
    .line 584
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 585
    .line 586
    .line 587
    move-result-object p1

    .line 588
    add-int/lit8 v0, v2, 0x1

    .line 589
    .line 590
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 595
    .line 596
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 597
    .line 598
    invoke-virtual {v1, p2, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    instance-of v1, p1, Lcom/google/android/gms/internal/measurement/k;

    .line 603
    .line 604
    if-nez v1, :cond_13

    .line 605
    .line 606
    instance-of v1, v0, Lcom/google/android/gms/internal/measurement/k;

    .line 607
    .line 608
    if-nez v1, :cond_13

    .line 609
    .line 610
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object p1

    .line 614
    invoke-virtual {p0, p1, v0}, Lcom/google/android/gms/internal/measurement/p;->s(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 615
    .line 616
    .line 617
    add-int/lit8 v2, v2, 0x2

    .line 618
    .line 619
    goto :goto_3

    .line 620
    :cond_13
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 621
    .line 622
    const-string p1, "Failed to evaluate map entry"

    .line 623
    .line 624
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    throw p0

    .line 628
    :cond_14
    return-object p0

    .line 629
    :cond_15
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 630
    .line 631
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 632
    .line 633
    .line 634
    move-result p1

    .line 635
    const-string p2, "CREATE_OBJECT requires an even number of arguments, found "

    .line 636
    .line 637
    invoke-static {p1, p2}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object p1

    .line 641
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 642
    .line 643
    .line 644
    throw p0

    .line 645
    :pswitch_9
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 646
    .line 647
    .line 648
    move-result p0

    .line 649
    if-eqz p0, :cond_16

    .line 650
    .line 651
    new-instance p0, Lcom/google/android/gms/internal/measurement/g;

    .line 652
    .line 653
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/g;-><init>()V

    .line 654
    .line 655
    .line 656
    return-object p0

    .line 657
    :cond_16
    new-instance p0, Lcom/google/android/gms/internal/measurement/g;

    .line 658
    .line 659
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/g;-><init>()V

    .line 660
    .line 661
    .line 662
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 663
    .line 664
    .line 665
    move-result-object p1

    .line 666
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 667
    .line 668
    .line 669
    move-result p3

    .line 670
    if-eqz p3, :cond_18

    .line 671
    .line 672
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 673
    .line 674
    .line 675
    move-result-object p3

    .line 676
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 677
    .line 678
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 679
    .line 680
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 681
    .line 682
    .line 683
    move-result-object p3

    .line 684
    instance-of v0, p3, Lcom/google/android/gms/internal/measurement/k;

    .line 685
    .line 686
    if-nez v0, :cond_17

    .line 687
    .line 688
    add-int/lit8 v0, v2, 0x1

    .line 689
    .line 690
    invoke-virtual {p0, v2, p3}, Lcom/google/android/gms/internal/measurement/g;->E(ILcom/google/android/gms/internal/measurement/q;)V

    .line 691
    .line 692
    .line 693
    move v2, v0

    .line 694
    goto :goto_4

    .line 695
    :cond_17
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 696
    .line 697
    const-string p1, "Failed to evaluate array element"

    .line 698
    .line 699
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 700
    .line 701
    .line 702
    throw p0

    .line 703
    :cond_18
    return-object p0

    .line 704
    :pswitch_a
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzo:Lcom/google/android/gms/internal/measurement/T;

    .line 705
    .line 706
    invoke-static {p0, v1, p3}, Lcom/google/android/gms/internal/measurement/z1;->k(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 707
    .line 708
    .line 709
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 710
    .line 711
    .line 712
    move-result p0

    .line 713
    rem-int/2addr p0, v1

    .line 714
    if-nez p0, :cond_1b

    .line 715
    .line 716
    :goto_5
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 717
    .line 718
    .line 719
    move-result p0

    .line 720
    sub-int/2addr p0, v3

    .line 721
    if-ge v2, p0, :cond_1a

    .line 722
    .line 723
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object p0

    .line 727
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 728
    .line 729
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 730
    .line 731
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 732
    .line 733
    .line 734
    move-result-object p0

    .line 735
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 736
    .line 737
    if-eqz p1, :cond_19

    .line 738
    .line 739
    check-cast p0, Lcom/google/android/gms/internal/measurement/s;

    .line 740
    .line 741
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 742
    .line 743
    add-int/lit8 p1, v2, 0x1

    .line 744
    .line 745
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object p1

    .line 749
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 750
    .line 751
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 752
    .line 753
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 754
    .line 755
    .line 756
    move-result-object p1

    .line 757
    invoke-virtual {p2, p0, p1}, Lcom/google/android/gms/internal/measurement/m2;->e(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 758
    .line 759
    .line 760
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->d:Ljava/util/HashMap;

    .line 761
    .line 762
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 763
    .line 764
    invoke-virtual {p1, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    add-int/lit8 v2, v2, 0x2

    .line 768
    .line 769
    goto :goto_5

    .line 770
    :cond_19
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 771
    .line 772
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 773
    .line 774
    .line 775
    move-result-object p0

    .line 776
    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 777
    .line 778
    .line 779
    move-result-object p0

    .line 780
    const-string p2, "Expected string for const name. got "

    .line 781
    .line 782
    invoke-static {p2, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 783
    .line 784
    .line 785
    move-result-object p0

    .line 786
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 787
    .line 788
    .line 789
    throw p1

    .line 790
    :cond_1a
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 791
    .line 792
    return-object p0

    .line 793
    :cond_1b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 794
    .line 795
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 796
    .line 797
    .line 798
    move-result p1

    .line 799
    const-string p2, "CONST requires an even number of arguments, found "

    .line 800
    .line 801
    invoke-static {p1, p2}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object p1

    .line 805
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 806
    .line 807
    .line 808
    throw p0

    .line 809
    :pswitch_b
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzd:Lcom/google/android/gms/internal/measurement/T;

    .line 810
    .line 811
    invoke-static {p0, v1, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 812
    .line 813
    .line 814
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 815
    .line 816
    .line 817
    move-result-object p0

    .line 818
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 819
    .line 820
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 821
    .line 822
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 823
    .line 824
    .line 825
    move-result-object p0

    .line 826
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 827
    .line 828
    if-eqz p1, :cond_1d

    .line 829
    .line 830
    check-cast p0, Lcom/google/android/gms/internal/measurement/s;

    .line 831
    .line 832
    iget-object p1, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 833
    .line 834
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/measurement/m2;->f(Ljava/lang/String;)Z

    .line 835
    .line 836
    .line 837
    move-result p1

    .line 838
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/s;->a:Ljava/lang/String;

    .line 839
    .line 840
    if-eqz p1, :cond_1c

    .line 841
    .line 842
    invoke-interface {p3, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 843
    .line 844
    .line 845
    move-result-object p1

    .line 846
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 847
    .line 848
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 849
    .line 850
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 851
    .line 852
    .line 853
    move-result-object p1

    .line 854
    invoke-virtual {p2, p0, p1}, Lcom/google/android/gms/internal/measurement/m2;->g(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 855
    .line 856
    .line 857
    return-object p1

    .line 858
    :cond_1c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 859
    .line 860
    const-string p2, "Attempting to assign undefined value "

    .line 861
    .line 862
    invoke-static {p2, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    move-result-object p0

    .line 866
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 867
    .line 868
    .line 869
    throw p1

    .line 870
    :cond_1d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 871
    .line 872
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 873
    .line 874
    .line 875
    move-result-object p0

    .line 876
    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 877
    .line 878
    .line 879
    move-result-object p0

    .line 880
    const-string p2, "Expected string for assign var. got "

    .line 881
    .line 882
    invoke-static {p2, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object p0

    .line 886
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 887
    .line 888
    .line 889
    throw p1

    .line 890
    nop

    .line 891
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
