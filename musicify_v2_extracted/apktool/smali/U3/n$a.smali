.class public final LU3/n$a;
.super LU3/n$g;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU3/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LU3/n$g<",
        "LU3/n$a;",
        ">;",
        "Ljava/lang/Comparable<",
        "LU3/n$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final H:Z

.field public final L:Z

.field public final M:I

.field public final Q:I

.field public final T:Z

.field public final U:I

.field public final V:I

.field public final W:I

.field public final X:I

.field public final Y:Z

.field public final Z:Z

.field public final a0:Z

.field public final e:I

.field public final f:Z

.field public final g:Ljava/lang/String;

.field public final h:LU3/n$d;

.field public final j:Z

.field public final k:I

.field public final l:I

.field public final x:I

.field public final y:I


# direct methods
.method public constructor <init>(ILz3/N;ILU3/n$d;IZLU3/e;I)V
    .locals 7

    .line 1
    const/16 p8, 0x40

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    const/4 v1, -0x1

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {p0, p1, p2, p3}, LU3/n$g;-><init>(ILz3/N;I)V

    .line 8
    .line 9
    .line 10
    iput-object p4, p0, LU3/n$a;->h:LU3/n$d;

    .line 11
    .line 12
    iget-boolean p1, p4, LU3/n$d;->z0:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/16 p1, 0x18

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/16 p1, 0x10

    .line 20
    .line 21
    :goto_0
    iput-boolean v2, p0, LU3/n$a;->H:Z

    .line 22
    .line 23
    iget-object p2, p0, LU3/n$g;->d:Lz3/r;

    .line 24
    .line 25
    iget-object p2, p2, Lz3/r;->d:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {p2}, LU3/n;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iput-object p2, p0, LU3/n$a;->g:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {p5, v2}, Landroidx/media3/exoplayer/k;->c(IZ)Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    iput-boolean p2, p0, LU3/n$a;->j:Z

    .line 38
    .line 39
    move p2, v2

    .line 40
    :goto_1
    iget-object p3, p4, Lz3/P;->q:LUf/l0;

    .line 41
    .line 42
    iget v4, p3, LUf/l0;->d:I

    .line 43
    .line 44
    const v5, 0x7fffffff

    .line 45
    .line 46
    .line 47
    if-ge p2, v4, :cond_2

    .line 48
    .line 49
    iget-object v4, p0, LU3/n$g;->d:Lz3/r;

    .line 50
    .line 51
    invoke-virtual {p3, p2}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    check-cast p3, Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {v4, p3, v2}, LU3/n;->n(Lz3/r;Ljava/lang/String;Z)I

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    if-lez p3, :cond_1

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_1
    add-int/2addr p2, v3

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move p3, v2

    .line 67
    move p2, v5

    .line 68
    :goto_2
    iput p2, p0, LU3/n$a;->l:I

    .line 69
    .line 70
    iput p3, p0, LU3/n$a;->k:I

    .line 71
    .line 72
    iget-object p2, p0, LU3/n$g;->d:Lz3/r;

    .line 73
    .line 74
    iget p2, p2, Lz3/r;->f:I

    .line 75
    .line 76
    iget p3, p4, Lz3/P;->s:I

    .line 77
    .line 78
    if-eqz p2, :cond_3

    .line 79
    .line 80
    if-ne p2, p3, :cond_3

    .line 81
    .line 82
    move p2, v5

    .line 83
    goto :goto_3

    .line 84
    :cond_3
    and-int/2addr p2, p3

    .line 85
    invoke-static {p2}, Ljava/lang/Integer;->bitCount(I)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    :goto_3
    iput p2, p0, LU3/n$a;->x:I

    .line 90
    .line 91
    iget-object p2, p0, LU3/n$g;->d:Lz3/r;

    .line 92
    .line 93
    iget-object p3, p4, Lz3/P;->r:LUf/l0;

    .line 94
    .line 95
    invoke-static {p2, p3}, LU3/n;->h(Lz3/r;LUf/l0;)I

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    iput p2, p0, LU3/n$a;->y:I

    .line 100
    .line 101
    iget-object p2, p0, LU3/n$g;->d:Lz3/r;

    .line 102
    .line 103
    iget p3, p2, Lz3/r;->f:I

    .line 104
    .line 105
    if-eqz p3, :cond_5

    .line 106
    .line 107
    and-int/2addr p3, v3

    .line 108
    if-eqz p3, :cond_4

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_4
    move p3, v2

    .line 112
    goto :goto_5

    .line 113
    :cond_5
    :goto_4
    move p3, v3

    .line 114
    :goto_5
    iput-boolean p3, p0, LU3/n$a;->L:Z

    .line 115
    .line 116
    iget p3, p2, Lz3/r;->e:I

    .line 117
    .line 118
    and-int/2addr p3, v3

    .line 119
    if-eqz p3, :cond_6

    .line 120
    .line 121
    move p3, v3

    .line 122
    goto :goto_6

    .line 123
    :cond_6
    move p3, v2

    .line 124
    :goto_6
    iput-boolean p3, p0, LU3/n$a;->T:Z

    .line 125
    .line 126
    iget-object p3, p2, Lz3/r;->o:Ljava/lang/String;

    .line 127
    .line 128
    if-nez p3, :cond_7

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_7
    invoke-virtual {p3}, Ljava/lang/String;->hashCode()I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    sparse-switch v4, :sswitch_data_0

    .line 136
    .line 137
    .line 138
    :goto_7
    move p3, v1

    .line 139
    goto :goto_8

    .line 140
    :sswitch_0
    const-string v4, "audio/iamf"

    .line 141
    .line 142
    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result p3

    .line 146
    if-nez p3, :cond_8

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_8
    move p3, v0

    .line 150
    goto :goto_8

    .line 151
    :sswitch_1
    const-string v4, "audio/ac4"

    .line 152
    .line 153
    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p3

    .line 157
    if-nez p3, :cond_9

    .line 158
    .line 159
    goto :goto_7

    .line 160
    :cond_9
    move p3, v3

    .line 161
    goto :goto_8

    .line 162
    :sswitch_2
    const-string v4, "audio/eac3-joc"

    .line 163
    .line 164
    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p3

    .line 168
    if-nez p3, :cond_a

    .line 169
    .line 170
    goto :goto_7

    .line 171
    :cond_a
    move p3, v2

    .line 172
    :goto_8
    packed-switch p3, :pswitch_data_0

    .line 173
    .line 174
    .line 175
    :goto_9
    move p3, v2

    .line 176
    goto :goto_a

    .line 177
    :pswitch_0
    move p3, v3

    .line 178
    :goto_a
    iput-boolean p3, p0, LU3/n$a;->a0:Z

    .line 179
    .line 180
    iget p3, p2, Lz3/r;->G:I

    .line 181
    .line 182
    iput p3, p0, LU3/n$a;->U:I

    .line 183
    .line 184
    iget v4, p2, Lz3/r;->H:I

    .line 185
    .line 186
    iput v4, p0, LU3/n$a;->V:I

    .line 187
    .line 188
    iget v4, p2, Lz3/r;->j:I

    .line 189
    .line 190
    iput v4, p0, LU3/n$a;->W:I

    .line 191
    .line 192
    if-eq v4, v1, :cond_b

    .line 193
    .line 194
    iget v6, p4, Lz3/P;->u:I

    .line 195
    .line 196
    if-gt v4, v6, :cond_d

    .line 197
    .line 198
    :cond_b
    if-eq p3, v1, :cond_c

    .line 199
    .line 200
    iget v4, p4, Lz3/P;->t:I

    .line 201
    .line 202
    if-gt p3, v4, :cond_d

    .line 203
    .line 204
    :cond_c
    invoke-virtual {p7, p2}, LU3/e;->apply(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result p2

    .line 208
    if-eqz p2, :cond_d

    .line 209
    .line 210
    move p2, v3

    .line 211
    goto :goto_b

    .line 212
    :cond_d
    move p2, v2

    .line 213
    :goto_b
    iput-boolean p2, p0, LU3/n$a;->f:Z

    .line 214
    .line 215
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 216
    .line 217
    .line 218
    move-result-object p2

    .line 219
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    invoke-virtual {p2}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    invoke-virtual {p2}, Landroid/os/LocaleList;->toLanguageTags()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p2

    .line 231
    const-string p3, ","

    .line 232
    .line 233
    invoke-virtual {p2, p3, v1}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    move p3, v2

    .line 238
    :goto_c
    array-length p7, p2

    .line 239
    if-ge p3, p7, :cond_e

    .line 240
    .line 241
    aget-object p7, p2, p3

    .line 242
    .line 243
    invoke-static {p7}, LC3/d0;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p7

    .line 247
    aput-object p7, p2, p3

    .line 248
    .line 249
    add-int/2addr p3, v3

    .line 250
    goto :goto_c

    .line 251
    :cond_e
    move p3, v2

    .line 252
    :goto_d
    array-length p7, p2

    .line 253
    if-ge p3, p7, :cond_10

    .line 254
    .line 255
    iget-object p7, p0, LU3/n$g;->d:Lz3/r;

    .line 256
    .line 257
    aget-object v4, p2, p3

    .line 258
    .line 259
    invoke-static {p7, v4, v2}, LU3/n;->n(Lz3/r;Ljava/lang/String;Z)I

    .line 260
    .line 261
    .line 262
    move-result p7

    .line 263
    if-lez p7, :cond_f

    .line 264
    .line 265
    goto :goto_e

    .line 266
    :cond_f
    add-int/2addr p3, v3

    .line 267
    goto :goto_d

    .line 268
    :cond_10
    move p7, v2

    .line 269
    move p3, v5

    .line 270
    :goto_e
    iput p3, p0, LU3/n$a;->M:I

    .line 271
    .line 272
    iput p7, p0, LU3/n$a;->Q:I

    .line 273
    .line 274
    move p2, v2

    .line 275
    :goto_f
    iget-object p3, p4, Lz3/P;->v:LUf/l0;

    .line 276
    .line 277
    iget p7, p3, LUf/l0;->d:I

    .line 278
    .line 279
    if-ge p2, p7, :cond_12

    .line 280
    .line 281
    iget-object p7, p0, LU3/n$g;->d:Lz3/r;

    .line 282
    .line 283
    iget-object p7, p7, Lz3/r;->o:Ljava/lang/String;

    .line 284
    .line 285
    if-eqz p7, :cond_11

    .line 286
    .line 287
    invoke-virtual {p3, p2}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object p3

    .line 291
    invoke-virtual {p7, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result p3

    .line 295
    if-eqz p3, :cond_11

    .line 296
    .line 297
    move v5, p2

    .line 298
    goto :goto_10

    .line 299
    :cond_11
    add-int/2addr p2, v3

    .line 300
    goto :goto_f

    .line 301
    :cond_12
    :goto_10
    iput v5, p0, LU3/n$a;->X:I

    .line 302
    .line 303
    and-int/lit16 p2, p5, 0x180

    .line 304
    .line 305
    const/16 p3, 0x80

    .line 306
    .line 307
    if-ne p2, p3, :cond_13

    .line 308
    .line 309
    move p2, v3

    .line 310
    goto :goto_11

    .line 311
    :cond_13
    move p2, v2

    .line 312
    :goto_11
    iput-boolean p2, p0, LU3/n$a;->Y:Z

    .line 313
    .line 314
    and-int/lit8 p2, p5, 0x40

    .line 315
    .line 316
    if-ne p2, p8, :cond_14

    .line 317
    .line 318
    move p2, v3

    .line 319
    goto :goto_12

    .line 320
    :cond_14
    move p2, v2

    .line 321
    :goto_12
    iput-boolean p2, p0, LU3/n$a;->Z:Z

    .line 322
    .line 323
    iget p2, p4, Lz3/P;->p:I

    .line 324
    .line 325
    and-int/lit16 p2, p2, 0x4000

    .line 326
    .line 327
    if-eqz p2, :cond_15

    .line 328
    .line 329
    :goto_13
    move v0, v2

    .line 330
    goto :goto_14

    .line 331
    :cond_15
    iget-object p2, p0, LU3/n$a;->h:LU3/n$d;

    .line 332
    .line 333
    iget-boolean p3, p2, LU3/n$d;->B0:Z

    .line 334
    .line 335
    invoke-static {p5, p3}, Landroidx/media3/exoplayer/k;->c(IZ)Z

    .line 336
    .line 337
    .line 338
    move-result p3

    .line 339
    if-nez p3, :cond_16

    .line 340
    .line 341
    goto :goto_13

    .line 342
    :cond_16
    iget-boolean p3, p0, LU3/n$a;->f:Z

    .line 343
    .line 344
    if-nez p3, :cond_17

    .line 345
    .line 346
    iget-boolean p4, p2, LU3/n$d;->y0:Z

    .line 347
    .line 348
    if-nez p4, :cond_17

    .line 349
    .line 350
    goto :goto_13

    .line 351
    :cond_17
    iget-object p4, p2, Lz3/P;->w:Lz3/P$a;

    .line 352
    .line 353
    iget p7, p4, Lz3/P$a;->a:I

    .line 354
    .line 355
    iget-object p8, p0, LU3/n$g;->d:Lz3/r;

    .line 356
    .line 357
    if-ne p7, v0, :cond_18

    .line 358
    .line 359
    invoke-static {p2, p5, p8}, LU3/n;->q(LU3/n$d;ILz3/r;)Z

    .line 360
    .line 361
    .line 362
    move-result p7

    .line 363
    if-nez p7, :cond_18

    .line 364
    .line 365
    goto :goto_13

    .line 366
    :cond_18
    invoke-static {p5, v2}, Landroidx/media3/exoplayer/k;->c(IZ)Z

    .line 367
    .line 368
    .line 369
    move-result p7

    .line 370
    if-eqz p7, :cond_1a

    .line 371
    .line 372
    if-eqz p3, :cond_1a

    .line 373
    .line 374
    iget p3, p8, Lz3/r;->j:I

    .line 375
    .line 376
    if-eq p3, v1, :cond_1a

    .line 377
    .line 378
    iget-boolean p3, p2, Lz3/P;->G:Z

    .line 379
    .line 380
    if-nez p3, :cond_1a

    .line 381
    .line 382
    iget-boolean p3, p2, Lz3/P;->F:Z

    .line 383
    .line 384
    if-nez p3, :cond_1a

    .line 385
    .line 386
    iget-boolean p2, p2, LU3/n$d;->C0:Z

    .line 387
    .line 388
    if-nez p2, :cond_19

    .line 389
    .line 390
    if-nez p6, :cond_1a

    .line 391
    .line 392
    :cond_19
    iget p2, p4, Lz3/P$a;->a:I

    .line 393
    .line 394
    if-eq p2, v0, :cond_1a

    .line 395
    .line 396
    and-int/2addr p1, p5

    .line 397
    if-eqz p1, :cond_1a

    .line 398
    .line 399
    goto :goto_14

    .line 400
    :cond_1a
    move v0, v3

    .line 401
    :goto_14
    iput v0, p0, LU3/n$a;->e:I

    .line 402
    .line 403
    return-void

    .line 404
    nop

    .line 405
    :sswitch_data_0
    .sparse-switch
        -0x7e929daa -> :sswitch_2
        0xb269699 -> :sswitch_1
        0x59afdf4a -> :sswitch_0
    .end sparse-switch

    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LU3/n$a;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LU3/n$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU3/n$a;->g(LU3/n$a;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final e(LU3/n$g;)Z
    .locals 5

    .line 1
    check-cast p1, LU3/n$a;

    .line 2
    .line 3
    iget-object v0, p0, LU3/n$a;->h:LU3/n$d;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LU3/n$g;->d:Lz3/r;

    .line 9
    .line 10
    iget v1, v0, Lz3/r;->G:I

    .line 11
    .line 12
    const/4 v2, -0x1

    .line 13
    if-eq v1, v2, :cond_1

    .line 14
    .line 15
    iget-object v3, p1, LU3/n$g;->d:Lz3/r;

    .line 16
    .line 17
    iget v4, v3, Lz3/r;->G:I

    .line 18
    .line 19
    if-ne v1, v4, :cond_1

    .line 20
    .line 21
    iget-boolean v1, p0, LU3/n$a;->H:Z

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    iget-object v1, v0, Lz3/r;->o:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iget-object v4, v3, Lz3/r;->o:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v1, v4}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    :cond_0
    iget v0, v0, Lz3/r;->H:I

    .line 38
    .line 39
    if-eq v0, v2, :cond_1

    .line 40
    .line 41
    iget v1, v3, Lz3/r;->H:I

    .line 42
    .line 43
    if-ne v0, v1, :cond_1

    .line 44
    .line 45
    iget-boolean v0, p1, LU3/n$a;->Y:Z

    .line 46
    .line 47
    iget-boolean v1, p0, LU3/n$a;->Y:Z

    .line 48
    .line 49
    if-ne v1, v0, :cond_1

    .line 50
    .line 51
    iget-boolean p0, p0, LU3/n$a;->Z:Z

    .line 52
    .line 53
    iget-boolean p1, p1, LU3/n$a;->Z:Z

    .line 54
    .line 55
    if-ne p0, p1, :cond_1

    .line 56
    .line 57
    const/4 p0, 0x1

    .line 58
    return p0

    .line 59
    :cond_1
    const/4 p0, 0x0

    .line 60
    return p0
.end method

.method public final g(LU3/n$a;)I
    .locals 7

    .line 1
    iget-boolean v0, p0, LU3/n$a;->j:Z

    .line 2
    .line 3
    iget-boolean v1, p0, LU3/n$a;->f:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v2, LU3/n;->k:LUf/j0;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v2, LU3/n;->k:LUf/j0;

    .line 13
    .line 14
    invoke-virtual {v2}, LUf/j0;->a()LUf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    :goto_0
    sget-object v3, LUf/v;->a:LUf/v$a;

    .line 19
    .line 20
    iget-boolean v4, p1, LU3/n$a;->j:Z

    .line 21
    .line 22
    invoke-virtual {v3, v0, v4}, LUf/v$a;->c(ZZ)LUf/v;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget v3, p0, LU3/n$a;->l:I

    .line 27
    .line 28
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    iget v4, p1, LU3/n$a;->l:I

    .line 33
    .line 34
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    sget-object v5, LUf/h0;->a:LUf/h0;

    .line 39
    .line 40
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    sget-object v5, LUf/p0;->a:LUf/p0;

    .line 44
    .line 45
    invoke-virtual {v0, v3, v4, v5}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget v3, p0, LU3/n$a;->k:I

    .line 50
    .line 51
    iget v4, p1, LU3/n$a;->k:I

    .line 52
    .line 53
    invoke-virtual {v0, v3, v4}, LUf/v;->a(II)LUf/v;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget v3, p0, LU3/n$a;->x:I

    .line 58
    .line 59
    iget v4, p1, LU3/n$a;->x:I

    .line 60
    .line 61
    invoke-virtual {v0, v3, v4}, LUf/v;->a(II)LUf/v;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget v3, p0, LU3/n$a;->y:I

    .line 66
    .line 67
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    iget v4, p1, LU3/n$a;->y:I

    .line 72
    .line 73
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v0, v3, v4, v5}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-boolean v3, p0, LU3/n$a;->T:Z

    .line 82
    .line 83
    iget-boolean v4, p1, LU3/n$a;->T:Z

    .line 84
    .line 85
    invoke-virtual {v0, v3, v4}, LUf/v;->c(ZZ)LUf/v;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-boolean v3, p0, LU3/n$a;->L:Z

    .line 90
    .line 91
    iget-boolean v4, p1, LU3/n$a;->L:Z

    .line 92
    .line 93
    invoke-virtual {v0, v3, v4}, LUf/v;->c(ZZ)LUf/v;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iget v3, p0, LU3/n$a;->M:I

    .line 98
    .line 99
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    iget v4, p1, LU3/n$a;->M:I

    .line 104
    .line 105
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v0, v3, v4, v5}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    iget v3, p0, LU3/n$a;->Q:I

    .line 114
    .line 115
    iget v4, p1, LU3/n$a;->Q:I

    .line 116
    .line 117
    invoke-virtual {v0, v3, v4}, LUf/v;->a(II)LUf/v;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    iget-boolean v3, p1, LU3/n$a;->f:Z

    .line 122
    .line 123
    invoke-virtual {v0, v1, v3}, LUf/v;->c(ZZ)LUf/v;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iget v1, p0, LU3/n$a;->X:I

    .line 128
    .line 129
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    iget v3, p1, LU3/n$a;->X:I

    .line 134
    .line 135
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v0, v1, v3, v5}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object v1, p0, LU3/n$a;->h:LU3/n$d;

    .line 144
    .line 145
    iget-boolean v1, v1, Lz3/P;->F:Z

    .line 146
    .line 147
    iget v3, p0, LU3/n$a;->W:I

    .line 148
    .line 149
    iget v4, p1, LU3/n$a;->W:I

    .line 150
    .line 151
    if-eqz v1, :cond_1

    .line 152
    .line 153
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    sget-object v6, LU3/n;->k:LUf/j0;

    .line 162
    .line 163
    invoke-virtual {v6}, LUf/j0;->a()LUf/j0;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    invoke-virtual {v0, v1, v5, v6}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    :cond_1
    iget-boolean v1, p0, LU3/n$a;->Y:Z

    .line 172
    .line 173
    iget-boolean v5, p1, LU3/n$a;->Y:Z

    .line 174
    .line 175
    invoke-virtual {v0, v1, v5}, LUf/v;->c(ZZ)LUf/v;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    iget-boolean v1, p0, LU3/n$a;->Z:Z

    .line 180
    .line 181
    iget-boolean v5, p1, LU3/n$a;->Z:Z

    .line 182
    .line 183
    invoke-virtual {v0, v1, v5}, LUf/v;->c(ZZ)LUf/v;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iget-boolean v1, p0, LU3/n$a;->a0:Z

    .line 188
    .line 189
    iget-boolean v5, p1, LU3/n$a;->a0:Z

    .line 190
    .line 191
    invoke-virtual {v0, v1, v5}, LUf/v;->c(ZZ)LUf/v;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    iget v1, p0, LU3/n$a;->U:I

    .line 196
    .line 197
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    iget v5, p1, LU3/n$a;->U:I

    .line 202
    .line 203
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    invoke-virtual {v0, v1, v5, v2}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    iget v1, p0, LU3/n$a;->V:I

    .line 212
    .line 213
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    iget v5, p1, LU3/n$a;->V:I

    .line 218
    .line 219
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    invoke-virtual {v0, v1, v5, v2}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iget-object p0, p0, LU3/n$a;->g:Ljava/lang/String;

    .line 228
    .line 229
    iget-object p1, p1, LU3/n$a;->g:Ljava/lang/String;

    .line 230
    .line 231
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result p0

    .line 235
    if-eqz p0, :cond_2

    .line 236
    .line 237
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {v0, p0, p1, v2}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    :cond_2
    invoke-virtual {v0}, LUf/v;->e()I

    .line 250
    .line 251
    .line 252
    move-result p0

    .line 253
    return p0
.end method
