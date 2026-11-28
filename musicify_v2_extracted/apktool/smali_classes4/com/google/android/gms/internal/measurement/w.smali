.class public final Lcom/google/android/gms/internal/measurement/w;
.super Lcom/google/android/gms/internal/measurement/y;
.source "MusicApp"


# virtual methods
.method public final a(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;
    .locals 7

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/z;->a:[I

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
    const-wide/16 v1, 0x1f

    .line 14
    .line 15
    const/4 v3, 0x2

    .line 16
    const/4 v4, 0x1

    .line 17
    const/4 v5, 0x0

    .line 18
    packed-switch v0, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/y;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    throw p0

    .line 26
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzk:Lcom/google/android/gms/internal/measurement/T;

    .line 27
    .line 28
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 36
    .line 37
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 38
    .line 39
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 48
    .line 49
    .line 50
    move-result-wide p0

    .line 51
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 60
    .line 61
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 62
    .line 63
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 72
    .line 73
    .line 74
    move-result-wide p1

    .line 75
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    new-instance p2, Lcom/google/android/gms/internal/measurement/j;

    .line 80
    .line 81
    xor-int/2addr p0, p1

    .line 82
    int-to-double p0, p0

    .line 83
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 88
    .line 89
    .line 90
    return-object p2

    .line 91
    :pswitch_1
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzj:Lcom/google/android/gms/internal/measurement/T;

    .line 92
    .line 93
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 101
    .line 102
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 103
    .line 104
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 113
    .line 114
    .line 115
    move-result-wide p0

    .line 116
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    int-to-long p0, p0

    .line 121
    const-wide v5, 0xffffffffL

    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    and-long/2addr p0, v5

    .line 127
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 132
    .line 133
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 134
    .line 135
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-interface {p2}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 144
    .line 145
    .line 146
    move-result-wide p2

    .line 147
    invoke-static {p2, p3}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    int-to-long p2, p2

    .line 152
    and-long/2addr p2, v1

    .line 153
    long-to-int p2, p2

    .line 154
    new-instance p3, Lcom/google/android/gms/internal/measurement/j;

    .line 155
    .line 156
    ushr-long/2addr p0, p2

    .line 157
    long-to-double p0, p0

    .line 158
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-direct {p3, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 163
    .line 164
    .line 165
    return-object p3

    .line 166
    :pswitch_2
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzi:Lcom/google/android/gms/internal/measurement/T;

    .line 167
    .line 168
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 169
    .line 170
    .line 171
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 176
    .line 177
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 178
    .line 179
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 188
    .line 189
    .line 190
    move-result-wide p0

    .line 191
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 192
    .line 193
    .line 194
    move-result p0

    .line 195
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 200
    .line 201
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 202
    .line 203
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 212
    .line 213
    .line 214
    move-result-wide p1

    .line 215
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    int-to-long p1, p1

    .line 220
    and-long/2addr p1, v1

    .line 221
    long-to-int p1, p1

    .line 222
    new-instance p2, Lcom/google/android/gms/internal/measurement/j;

    .line 223
    .line 224
    shr-int/2addr p0, p1

    .line 225
    int-to-double p0, p0

    .line 226
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 231
    .line 232
    .line 233
    return-object p2

    .line 234
    :pswitch_3
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzh:Lcom/google/android/gms/internal/measurement/T;

    .line 235
    .line 236
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 237
    .line 238
    .line 239
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 244
    .line 245
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 246
    .line 247
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 256
    .line 257
    .line 258
    move-result-wide p0

    .line 259
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 260
    .line 261
    .line 262
    move-result p0

    .line 263
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 268
    .line 269
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 270
    .line 271
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 280
    .line 281
    .line 282
    move-result-wide p1

    .line 283
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    new-instance p2, Lcom/google/android/gms/internal/measurement/j;

    .line 288
    .line 289
    or-int/2addr p0, p1

    .line 290
    int-to-double p0, p0

    .line 291
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 296
    .line 297
    .line 298
    return-object p2

    .line 299
    :pswitch_4
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzg:Lcom/google/android/gms/internal/measurement/T;

    .line 300
    .line 301
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 302
    .line 303
    .line 304
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 309
    .line 310
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 311
    .line 312
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 313
    .line 314
    .line 315
    move-result-object p0

    .line 316
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 321
    .line 322
    .line 323
    move-result-wide p0

    .line 324
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 325
    .line 326
    .line 327
    move-result p0

    .line 328
    new-instance p1, Lcom/google/android/gms/internal/measurement/j;

    .line 329
    .line 330
    not-int p0, p0

    .line 331
    int-to-double p2, p0

    .line 332
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 337
    .line 338
    .line 339
    return-object p1

    .line 340
    :pswitch_5
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzf:Lcom/google/android/gms/internal/measurement/T;

    .line 341
    .line 342
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 343
    .line 344
    .line 345
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 350
    .line 351
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 352
    .line 353
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 354
    .line 355
    .line 356
    move-result-object p0

    .line 357
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 358
    .line 359
    .line 360
    move-result-object p0

    .line 361
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 362
    .line 363
    .line 364
    move-result-wide p0

    .line 365
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 366
    .line 367
    .line 368
    move-result p0

    .line 369
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 374
    .line 375
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 376
    .line 377
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 386
    .line 387
    .line 388
    move-result-wide p1

    .line 389
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 390
    .line 391
    .line 392
    move-result p1

    .line 393
    int-to-long p1, p1

    .line 394
    and-long/2addr p1, v1

    .line 395
    long-to-int p1, p1

    .line 396
    new-instance p2, Lcom/google/android/gms/internal/measurement/j;

    .line 397
    .line 398
    shl-int/2addr p0, p1

    .line 399
    int-to-double p0, p0

    .line 400
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 401
    .line 402
    .line 403
    move-result-object p0

    .line 404
    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 405
    .line 406
    .line 407
    return-object p2

    .line 408
    :pswitch_6
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zze:Lcom/google/android/gms/internal/measurement/T;

    .line 409
    .line 410
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 411
    .line 412
    .line 413
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object p0

    .line 417
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 418
    .line 419
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 420
    .line 421
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 422
    .line 423
    .line 424
    move-result-object p0

    .line 425
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 426
    .line 427
    .line 428
    move-result-object p0

    .line 429
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 430
    .line 431
    .line 432
    move-result-wide p0

    .line 433
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 434
    .line 435
    .line 436
    move-result p0

    .line 437
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object p1

    .line 441
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 442
    .line 443
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 444
    .line 445
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 446
    .line 447
    .line 448
    move-result-object p1

    .line 449
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 450
    .line 451
    .line 452
    move-result-object p1

    .line 453
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 454
    .line 455
    .line 456
    move-result-wide p1

    .line 457
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 458
    .line 459
    .line 460
    move-result p1

    .line 461
    new-instance p2, Lcom/google/android/gms/internal/measurement/j;

    .line 462
    .line 463
    and-int/2addr p0, p1

    .line 464
    int-to-double p0, p0

    .line 465
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 466
    .line 467
    .line 468
    move-result-object p0

    .line 469
    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 470
    .line 471
    .line 472
    return-object p2

    .line 473
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
