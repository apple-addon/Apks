.class public final Lׅ/ke1;
.super Lׅ/ej1;
.source "_"


# instance fields
.field public final synthetic B:I

.field public final synthetic А:Lׅ/he;


# direct methods
.method public synthetic constructor <init>(Lׅ/he;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ke1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lׅ/ej1;-><init>(Lׅ/aj1;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final G0(Ljava/lang/String;)Lׅ/aj1;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ke1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "files"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 15
    .line 16
    check-cast p1, Lׅ/wj1;

    .line 17
    .line 18
    iget-object p1, p1, Lׅ/wj1;->К:Lkotlin/Lazy;

    .line 19
    .line 20
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lׅ/yj1;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    return-object p1

    .line 29
    :pswitch_0
    iget-object v0, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 30
    .line 31
    check-cast v0, Lׅ/vj1;

    .line 32
    .line 33
    const-string v1, "albums"

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-object p1, v0, Lׅ/vj1;->Х:Lkotlin/Lazy;

    .line 42
    .line 43
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lׅ/wj1;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const-string v1, "files"

    .line 51
    .line 52
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    iget-object p1, v0, Lׅ/vj1;->X:Lkotlin/Lazy;

    .line 59
    .line 60
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Lׅ/zj1;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const/4 p1, 0x0

    .line 68
    :goto_1
    return-object p1

    .line 69
    :pswitch_1
    const-string v0, "files"

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    iget-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 78
    .line 79
    check-cast p1, Lׅ/ri1;

    .line 80
    .line 81
    invoke-virtual {p1}, Lׅ/ri1;->Z0()Lׅ/si1;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    goto :goto_2

    .line 86
    :cond_3
    const/4 p1, 0x0

    .line 87
    :goto_2
    return-object p1

    .line 88
    :pswitch_2
    const-string v0, "files"

    .line 89
    .line 90
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    iget-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 97
    .line 98
    check-cast p1, Lׅ/gg1;

    .line 99
    .line 100
    iget-object p1, p1, Lׅ/gg1;->К:Lkotlin/Lazy;

    .line 101
    .line 102
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, Lׅ/hg1;

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    const/4 p1, 0x0

    .line 110
    :goto_3
    return-object p1

    .line 111
    :pswitch_3
    iget-object v0, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 112
    .line 113
    check-cast v0, Lׅ/eg1;

    .line 114
    .line 115
    const-string v1, "albums"

    .line 116
    .line 117
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_5

    .line 122
    .line 123
    invoke-virtual {v0}, Lׅ/eg1;->Z0()Lׅ/gg1;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    goto :goto_4

    .line 128
    :cond_5
    const-string v1, "files"

    .line 129
    .line 130
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-eqz p1, :cond_6

    .line 135
    .line 136
    iget-object p1, v0, Lׅ/eg1;->X:Lkotlin/Lazy;

    .line 137
    .line 138
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    check-cast p1, Lׅ/ig1;

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_6
    const/4 p1, 0x0

    .line 146
    :goto_4
    return-object p1

    .line 147
    :pswitch_4
    iget-object v0, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 148
    .line 149
    check-cast v0, Lׅ/cg1;

    .line 150
    .line 151
    const-string v1, "files"

    .line 152
    .line 153
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_7

    .line 158
    .line 159
    invoke-virtual {v0}, Lׅ/cg1;->d1()Lׅ/dg1;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    goto :goto_5

    .line 164
    :cond_7
    const-string v1, "subfolders"

    .line 165
    .line 166
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    if-eqz p1, :cond_8

    .line 171
    .line 172
    iget-object p1, v0, Lׅ/cg1;->X:Lׅ/bg1;

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_8
    const/4 p1, 0x0

    .line 176
    :goto_5
    return-object p1

    .line 177
    :pswitch_5
    const-string v0, "files"

    .line 178
    .line 179
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    if-eqz p1, :cond_9

    .line 184
    .line 185
    iget-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 186
    .line 187
    check-cast p1, Lׅ/yf1;

    .line 188
    .line 189
    iget-object p1, p1, Lׅ/yf1;->x:Lkotlin/Lazy;

    .line 190
    .line 191
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    check-cast p1, Lׅ/ag1;

    .line 196
    .line 197
    goto :goto_6

    .line 198
    :cond_9
    const/4 p1, 0x0

    .line 199
    :goto_6
    return-object p1

    .line 200
    :pswitch_6
    const-string v0, "files"

    .line 201
    .line 202
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    if-eqz p1, :cond_a

    .line 207
    .line 208
    iget-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 209
    .line 210
    check-cast p1, Lׅ/if1;

    .line 211
    .line 212
    iget-object p1, p1, Lׅ/if1;->К:Lkotlin/Lazy;

    .line 213
    .line 214
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    check-cast p1, Lׅ/jf1;

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_a
    const/4 p1, 0x0

    .line 222
    :goto_7
    return-object p1

    .line 223
    :pswitch_7
    iget-object v0, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 224
    .line 225
    check-cast v0, Lׅ/hf1;

    .line 226
    .line 227
    const-string v1, "albums"

    .line 228
    .line 229
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-eqz v1, :cond_b

    .line 234
    .line 235
    iget-object p1, v0, Lׅ/hf1;->Х:Lkotlin/Lazy;

    .line 236
    .line 237
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    check-cast p1, Lׅ/if1;

    .line 242
    .line 243
    goto :goto_8

    .line 244
    :cond_b
    const-string v1, "files"

    .line 245
    .line 246
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result p1

    .line 250
    if-eqz p1, :cond_c

    .line 251
    .line 252
    iget-object p1, v0, Lׅ/hf1;->X:Lkotlin/Lazy;

    .line 253
    .line 254
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    check-cast p1, Lׅ/kf1;

    .line 259
    .line 260
    goto :goto_8

    .line 261
    :cond_c
    const/4 p1, 0x0

    .line 262
    :goto_8
    return-object p1

    .line 263
    :pswitch_8
    const-string v0, "files"

    .line 264
    .line 265
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    if-eqz p1, :cond_d

    .line 270
    .line 271
    iget-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 272
    .line 273
    check-cast p1, Lׅ/af1;

    .line 274
    .line 275
    iget-object p1, p1, Lׅ/af1;->К:Lkotlin/Lazy;

    .line 276
    .line 277
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    check-cast p1, Lׅ/bf1;

    .line 282
    .line 283
    goto :goto_9

    .line 284
    :cond_d
    const/4 p1, 0x0

    .line 285
    :goto_9
    return-object p1

    .line 286
    :pswitch_9
    iget-object v0, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 287
    .line 288
    check-cast v0, Lׅ/ze1;

    .line 289
    .line 290
    const-string v1, "albums"

    .line 291
    .line 292
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    if-eqz v1, :cond_e

    .line 297
    .line 298
    invoke-virtual {v0}, Lׅ/ze1;->a1()Lׅ/af1;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    goto :goto_a

    .line 303
    :cond_e
    const-string v1, "files"

    .line 304
    .line 305
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result p1

    .line 309
    if-eqz p1, :cond_f

    .line 310
    .line 311
    iget-object p1, v0, Lׅ/ze1;->x:Lkotlin/Lazy;

    .line 312
    .line 313
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    check-cast p1, Lׅ/df1;

    .line 318
    .line 319
    goto :goto_a

    .line 320
    :cond_f
    const/4 p1, 0x0

    .line 321
    :goto_a
    return-object p1

    .line 322
    :pswitch_a
    const-string v0, "files"

    .line 323
    .line 324
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    if-eqz p1, :cond_10

    .line 329
    .line 330
    iget-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 331
    .line 332
    check-cast p1, Lׅ/ue1;

    .line 333
    .line 334
    iget-object p1, p1, Lׅ/ue1;->y:Lkotlin/Lazy;

    .line 335
    .line 336
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    check-cast p1, Lׅ/ve1;

    .line 341
    .line 342
    goto :goto_b

    .line 343
    :cond_10
    const/4 p1, 0x0

    .line 344
    :goto_b
    return-object p1

    .line 345
    :pswitch_b
    const-string v0, "files"

    .line 346
    .line 347
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result p1

    .line 351
    if-eqz p1, :cond_11

    .line 352
    .line 353
    iget-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 354
    .line 355
    check-cast p1, Lׅ/se1;

    .line 356
    .line 357
    iget-object p1, p1, Lׅ/se1;->y:Lkotlin/Lazy;

    .line 358
    .line 359
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    check-cast p1, Lׅ/we1;

    .line 364
    .line 365
    goto :goto_c

    .line 366
    :cond_11
    const/4 p1, 0x0

    .line 367
    :goto_c
    return-object p1

    .line 368
    :pswitch_c
    const-string v0, "files"

    .line 369
    .line 370
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result p1

    .line 374
    if-eqz p1, :cond_12

    .line 375
    .line 376
    iget-object p1, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 377
    .line 378
    check-cast p1, Lׅ/ne1;

    .line 379
    .line 380
    iget-object p1, p1, Lׅ/ne1;->К:Lkotlin/Lazy;

    .line 381
    .line 382
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object p1

    .line 386
    check-cast p1, Lׅ/pe1;

    .line 387
    .line 388
    goto :goto_d

    .line 389
    :cond_12
    const/4 p1, 0x0

    .line 390
    :goto_d
    return-object p1

    .line 391
    :pswitch_d
    iget-object v0, p0, Lׅ/ke1;->А:Lׅ/he;

    .line 392
    .line 393
    check-cast v0, Lׅ/le1;

    .line 394
    .line 395
    const-string v1, "albums"

    .line 396
    .line 397
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    if-eqz v1, :cond_13

    .line 402
    .line 403
    iget-object p1, v0, Lׅ/le1;->y:Lkotlin/Lazy;

    .line 404
    .line 405
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object p1

    .line 409
    check-cast p1, Lׅ/ne1;

    .line 410
    .line 411
    goto :goto_e

    .line 412
    :cond_13
    const-string v1, "files"

    .line 413
    .line 414
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    move-result p1

    .line 418
    if-eqz p1, :cond_14

    .line 419
    .line 420
    iget-object p1, v0, Lׅ/le1;->x:Lkotlin/Lazy;

    .line 421
    .line 422
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object p1

    .line 426
    check-cast p1, Lׅ/qe1;

    .line 427
    .line 428
    goto :goto_e

    .line 429
    :cond_14
    const/4 p1, 0x0

    .line 430
    :goto_e
    return-object p1

    .line 431
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic c0()Lׅ/ej1;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ke1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/ej1;->c0()Lׅ/ej1;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_0
    .end packed-switch
.end method
