.class public final Lcom/google/android/gms/internal/measurement/M;
.super Lcom/google/android/gms/internal/measurement/y;
.source "MusicApp"


# virtual methods
.method public final a(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;
    .locals 6

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/O;->a:[I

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
    const-wide/high16 v1, -0x4010000000000000L    # -1.0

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
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzbd:Lcom/google/android/gms/internal/measurement/T;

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
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 48
    .line 49
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 50
    .line 51
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 60
    .line 61
    .line 62
    move-result-wide p1

    .line 63
    mul-double/2addr p1, v1

    .line 64
    new-instance p3, Lcom/google/android/gms/internal/measurement/j;

    .line 65
    .line 66
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 71
    .line 72
    .line 73
    move-result-wide v0

    .line 74
    add-double/2addr v0, p1

    .line 75
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-direct {p3, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 80
    .line 81
    .line 82
    return-object p3

    .line 83
    :pswitch_1
    invoke-static {v4, p1, p3}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 91
    .line 92
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 93
    .line 94
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0

    .line 99
    :pswitch_2
    invoke-static {v3, p1, p3}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 107
    .line 108
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 109
    .line 110
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 119
    .line 120
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/measurement/m2;->b(Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 121
    .line 122
    .line 123
    return-object p0

    .line 124
    :pswitch_3
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzar:Lcom/google/android/gms/internal/measurement/T;

    .line 125
    .line 126
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 127
    .line 128
    .line 129
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 134
    .line 135
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 136
    .line 137
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    new-instance p1, Lcom/google/android/gms/internal/measurement/j;

    .line 142
    .line 143
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 148
    .line 149
    .line 150
    move-result-wide p2

    .line 151
    mul-double/2addr p2, v1

    .line 152
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 157
    .line 158
    .line 159
    return-object p1

    .line 160
    :pswitch_4
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzaq:Lcom/google/android/gms/internal/measurement/T;

    .line 161
    .line 162
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 163
    .line 164
    .line 165
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 170
    .line 171
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 172
    .line 173
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 182
    .line 183
    .line 184
    move-result-wide p0

    .line 185
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p3

    .line 189
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 190
    .line 191
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 192
    .line 193
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    invoke-interface {p2}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 202
    .line 203
    .line 204
    move-result-wide p2

    .line 205
    new-instance v0, Lcom/google/android/gms/internal/measurement/j;

    .line 206
    .line 207
    mul-double/2addr p0, p2

    .line 208
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 213
    .line 214
    .line 215
    return-object v0

    .line 216
    :pswitch_5
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzap:Lcom/google/android/gms/internal/measurement/T;

    .line 217
    .line 218
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 219
    .line 220
    .line 221
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 226
    .line 227
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 228
    .line 229
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 238
    .line 239
    .line 240
    move-result-wide p0

    .line 241
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p3

    .line 245
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 246
    .line 247
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 248
    .line 249
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    invoke-interface {p2}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 258
    .line 259
    .line 260
    move-result-wide p2

    .line 261
    new-instance v0, Lcom/google/android/gms/internal/measurement/j;

    .line 262
    .line 263
    rem-double/2addr p0, p2

    .line 264
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 269
    .line 270
    .line 271
    return-object v0

    .line 272
    :pswitch_6
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzu:Lcom/google/android/gms/internal/measurement/T;

    .line 273
    .line 274
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 275
    .line 276
    .line 277
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 282
    .line 283
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 284
    .line 285
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 286
    .line 287
    .line 288
    move-result-object p0

    .line 289
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 294
    .line 295
    .line 296
    move-result-wide p0

    .line 297
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object p3

    .line 301
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 302
    .line 303
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 304
    .line 305
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    invoke-interface {p2}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 310
    .line 311
    .line 312
    move-result-object p2

    .line 313
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 314
    .line 315
    .line 316
    move-result-wide p2

    .line 317
    new-instance v0, Lcom/google/android/gms/internal/measurement/j;

    .line 318
    .line 319
    div-double/2addr p0, p2

    .line 320
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 325
    .line 326
    .line 327
    return-object v0

    .line 328
    :pswitch_7
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zza:Lcom/google/android/gms/internal/measurement/T;

    .line 329
    .line 330
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 331
    .line 332
    .line 333
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object p0

    .line 337
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 338
    .line 339
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 340
    .line 341
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 350
    .line 351
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 352
    .line 353
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 354
    .line 355
    .line 356
    move-result-object p1

    .line 357
    instance-of p2, p0, Lcom/google/android/gms/internal/measurement/l;

    .line 358
    .line 359
    if-nez p2, :cond_1

    .line 360
    .line 361
    instance-of p2, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 362
    .line 363
    if-nez p2, :cond_1

    .line 364
    .line 365
    instance-of p2, p1, Lcom/google/android/gms/internal/measurement/l;

    .line 366
    .line 367
    if-nez p2, :cond_1

    .line 368
    .line 369
    instance-of p2, p1, Lcom/google/android/gms/internal/measurement/s;

    .line 370
    .line 371
    if-eqz p2, :cond_0

    .line 372
    .line 373
    goto :goto_0

    .line 374
    :cond_0
    new-instance p2, Lcom/google/android/gms/internal/measurement/j;

    .line 375
    .line 376
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 381
    .line 382
    .line 383
    move-result-wide v0

    .line 384
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 385
    .line 386
    .line 387
    move-result-object p0

    .line 388
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 389
    .line 390
    .line 391
    move-result-wide p0

    .line 392
    add-double/2addr p0, v0

    .line 393
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 394
    .line 395
    .line 396
    move-result-object p0

    .line 397
    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 398
    .line 399
    .line 400
    return-object p2

    .line 401
    :cond_1
    :goto_0
    new-instance p2, Lcom/google/android/gms/internal/measurement/s;

    .line 402
    .line 403
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object p0

    .line 407
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    invoke-static {p0, p1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object p0

    .line 415
    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    return-object p2

    .line 419
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
