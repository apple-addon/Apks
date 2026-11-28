.class public final Lf2/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lf2/l;",
        ">;"
    }
.end annotation


# instance fields
.field public H:F

.field public L:F

.field public M:F

.field public final Q:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/widget/a;",
            ">;"
        }
    .end annotation
.end field

.field public a:F

.field public b:I

.field public c:I

.field public d:F

.field public e:F

.field public f:F

.field public g:F

.field public h:F

.field public j:F

.field public k:F

.field public l:F

.field public x:F

.field public y:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput v0, p0, Lf2/l;->a:F

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput v1, p0, Lf2/l;->b:I

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput v1, p0, Lf2/l;->d:F

    .line 13
    .line 14
    iput v1, p0, Lf2/l;->e:F

    .line 15
    .line 16
    iput v1, p0, Lf2/l;->f:F

    .line 17
    .line 18
    iput v1, p0, Lf2/l;->g:F

    .line 19
    .line 20
    iput v0, p0, Lf2/l;->h:F

    .line 21
    .line 22
    iput v0, p0, Lf2/l;->j:F

    .line 23
    .line 24
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 25
    .line 26
    iput v0, p0, Lf2/l;->k:F

    .line 27
    .line 28
    iput v0, p0, Lf2/l;->l:F

    .line 29
    .line 30
    iput v1, p0, Lf2/l;->x:F

    .line 31
    .line 32
    iput v1, p0, Lf2/l;->y:F

    .line 33
    .line 34
    iput v1, p0, Lf2/l;->H:F

    .line 35
    .line 36
    iput v0, p0, Lf2/l;->L:F

    .line 37
    .line 38
    iput v0, p0, Lf2/l;->M:F

    .line 39
    .line 40
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lf2/l;->Q:Ljava/util/LinkedHashMap;

    .line 46
    .line 47
    return-void
.end method

.method public static g(FF)Z
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sub-float/2addr p0, p1

    .line 15
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    const p1, 0x358637bd    # 1.0E-6f

    .line 20
    .line 21
    .line 22
    cmpl-float p0, p0, p1

    .line 23
    .line 24
    if-lez p0, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eq p0, p1, :cond_2

    .line 36
    .line 37
    :goto_1
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_2
    const/4 p0, 0x0

    .line 40
    return p0
.end method


# virtual methods
.method public final a(Ljava/util/HashMap;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Le2/d;",
            ">;I)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1e

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Le2/d;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const/high16 v4, 0x3f800000    # 1.0f

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, -0x1

    .line 35
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    sparse-switch v7, :sswitch_data_0

    .line 40
    .line 41
    .line 42
    goto/16 :goto_1

    .line 43
    .line 44
    :sswitch_0
    const-string v7, "alpha"

    .line 45
    .line 46
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-nez v7, :cond_1

    .line 51
    .line 52
    goto/16 :goto_1

    .line 53
    .line 54
    :cond_1
    const/16 v6, 0xd

    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :sswitch_1
    const-string v7, "transitionPathRotate"

    .line 59
    .line 60
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    if-nez v7, :cond_2

    .line 65
    .line 66
    goto/16 :goto_1

    .line 67
    .line 68
    :cond_2
    const/16 v6, 0xc

    .line 69
    .line 70
    goto/16 :goto_1

    .line 71
    .line 72
    :sswitch_2
    const-string v7, "elevation"

    .line 73
    .line 74
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-nez v7, :cond_3

    .line 79
    .line 80
    goto/16 :goto_1

    .line 81
    .line 82
    :cond_3
    const/16 v6, 0xb

    .line 83
    .line 84
    goto/16 :goto_1

    .line 85
    .line 86
    :sswitch_3
    const-string v7, "rotation"

    .line 87
    .line 88
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-nez v7, :cond_4

    .line 93
    .line 94
    goto/16 :goto_1

    .line 95
    .line 96
    :cond_4
    const/16 v6, 0xa

    .line 97
    .line 98
    goto/16 :goto_1

    .line 99
    .line 100
    :sswitch_4
    const-string v7, "transformPivotY"

    .line 101
    .line 102
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    if-nez v7, :cond_5

    .line 107
    .line 108
    goto/16 :goto_1

    .line 109
    .line 110
    :cond_5
    const/16 v6, 0x9

    .line 111
    .line 112
    goto/16 :goto_1

    .line 113
    .line 114
    :sswitch_5
    const-string v7, "transformPivotX"

    .line 115
    .line 116
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    if-nez v7, :cond_6

    .line 121
    .line 122
    goto/16 :goto_1

    .line 123
    .line 124
    :cond_6
    const/16 v6, 0x8

    .line 125
    .line 126
    goto/16 :goto_1

    .line 127
    .line 128
    :sswitch_6
    const-string v7, "scaleY"

    .line 129
    .line 130
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    if-nez v7, :cond_7

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_7
    const/4 v6, 0x7

    .line 138
    goto :goto_1

    .line 139
    :sswitch_7
    const-string v7, "scaleX"

    .line 140
    .line 141
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    if-nez v7, :cond_8

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_8
    const/4 v6, 0x6

    .line 149
    goto :goto_1

    .line 150
    :sswitch_8
    const-string v7, "progress"

    .line 151
    .line 152
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    if-nez v7, :cond_9

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_9
    const/4 v6, 0x5

    .line 160
    goto :goto_1

    .line 161
    :sswitch_9
    const-string v7, "translationZ"

    .line 162
    .line 163
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-nez v7, :cond_a

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_a
    const/4 v6, 0x4

    .line 171
    goto :goto_1

    .line 172
    :sswitch_a
    const-string v7, "translationY"

    .line 173
    .line 174
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    if-nez v7, :cond_b

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_b
    const/4 v6, 0x3

    .line 182
    goto :goto_1

    .line 183
    :sswitch_b
    const-string v7, "translationX"

    .line 184
    .line 185
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    if-nez v7, :cond_c

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_c
    const/4 v6, 0x2

    .line 193
    goto :goto_1

    .line 194
    :sswitch_c
    const-string v7, "rotationY"

    .line 195
    .line 196
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v7

    .line 200
    if-nez v7, :cond_d

    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_d
    move v6, v0

    .line 204
    goto :goto_1

    .line 205
    :sswitch_d
    const-string v7, "rotationX"

    .line 206
    .line 207
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v7

    .line 211
    if-nez v7, :cond_e

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_e
    const/4 v6, 0x0

    .line 215
    :goto_1
    packed-switch v6, :pswitch_data_0

    .line 216
    .line 217
    .line 218
    const-string v4, "CUSTOM"

    .line 219
    .line 220
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 221
    .line 222
    .line 223
    move-result v4

    .line 224
    if-eqz v4, :cond_0

    .line 225
    .line 226
    const-string v4, ","

    .line 227
    .line 228
    invoke-virtual {v2, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    aget-object v2, v2, v0

    .line 233
    .line 234
    iget-object v4, p0, Lf2/l;->Q:Ljava/util/LinkedHashMap;

    .line 235
    .line 236
    invoke-virtual {v4, v2}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    if-eqz v5, :cond_0

    .line 241
    .line 242
    invoke-virtual {v4, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    check-cast v2, Landroidx/constraintlayout/widget/a;

    .line 247
    .line 248
    instance-of v4, v3, Le2/d$b;

    .line 249
    .line 250
    if-eqz v4, :cond_f

    .line 251
    .line 252
    check-cast v3, Le2/d$b;

    .line 253
    .line 254
    iget-object v3, v3, Le2/d$b;->f:Landroid/util/SparseArray;

    .line 255
    .line 256
    invoke-virtual {v3, p2, v2}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    goto/16 :goto_0

    .line 260
    .line 261
    :cond_f
    invoke-virtual {v2}, Landroidx/constraintlayout/widget/a;->a()F

    .line 262
    .line 263
    .line 264
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    goto/16 :goto_0

    .line 268
    .line 269
    :pswitch_0
    iget v2, p0, Lf2/l;->a:F

    .line 270
    .line 271
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    if-eqz v2, :cond_10

    .line 276
    .line 277
    goto :goto_2

    .line 278
    :cond_10
    iget v4, p0, Lf2/l;->a:F

    .line 279
    .line 280
    :goto_2
    invoke-virtual {v3, v4, p2}, LX1/j;->b(FI)V

    .line 281
    .line 282
    .line 283
    goto/16 :goto_0

    .line 284
    .line 285
    :pswitch_1
    iget v2, p0, Lf2/l;->L:F

    .line 286
    .line 287
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    if-eqz v2, :cond_11

    .line 292
    .line 293
    goto :goto_3

    .line 294
    :cond_11
    iget v5, p0, Lf2/l;->L:F

    .line 295
    .line 296
    :goto_3
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 297
    .line 298
    .line 299
    goto/16 :goto_0

    .line 300
    .line 301
    :pswitch_2
    iget v2, p0, Lf2/l;->d:F

    .line 302
    .line 303
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    if-eqz v2, :cond_12

    .line 308
    .line 309
    goto :goto_4

    .line 310
    :cond_12
    iget v5, p0, Lf2/l;->d:F

    .line 311
    .line 312
    :goto_4
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 313
    .line 314
    .line 315
    goto/16 :goto_0

    .line 316
    .line 317
    :pswitch_3
    iget v2, p0, Lf2/l;->e:F

    .line 318
    .line 319
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    if-eqz v2, :cond_13

    .line 324
    .line 325
    goto :goto_5

    .line 326
    :cond_13
    iget v5, p0, Lf2/l;->e:F

    .line 327
    .line 328
    :goto_5
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 329
    .line 330
    .line 331
    goto/16 :goto_0

    .line 332
    .line 333
    :pswitch_4
    iget v2, p0, Lf2/l;->l:F

    .line 334
    .line 335
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 336
    .line 337
    .line 338
    move-result v2

    .line 339
    if-eqz v2, :cond_14

    .line 340
    .line 341
    goto :goto_6

    .line 342
    :cond_14
    iget v5, p0, Lf2/l;->l:F

    .line 343
    .line 344
    :goto_6
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 345
    .line 346
    .line 347
    goto/16 :goto_0

    .line 348
    .line 349
    :pswitch_5
    iget v2, p0, Lf2/l;->k:F

    .line 350
    .line 351
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    if-eqz v2, :cond_15

    .line 356
    .line 357
    goto :goto_7

    .line 358
    :cond_15
    iget v5, p0, Lf2/l;->k:F

    .line 359
    .line 360
    :goto_7
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 361
    .line 362
    .line 363
    goto/16 :goto_0

    .line 364
    .line 365
    :pswitch_6
    iget v2, p0, Lf2/l;->j:F

    .line 366
    .line 367
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    if-eqz v2, :cond_16

    .line 372
    .line 373
    goto :goto_8

    .line 374
    :cond_16
    iget v4, p0, Lf2/l;->j:F

    .line 375
    .line 376
    :goto_8
    invoke-virtual {v3, v4, p2}, LX1/j;->b(FI)V

    .line 377
    .line 378
    .line 379
    goto/16 :goto_0

    .line 380
    .line 381
    :pswitch_7
    iget v2, p0, Lf2/l;->h:F

    .line 382
    .line 383
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 384
    .line 385
    .line 386
    move-result v2

    .line 387
    if-eqz v2, :cond_17

    .line 388
    .line 389
    goto :goto_9

    .line 390
    :cond_17
    iget v4, p0, Lf2/l;->h:F

    .line 391
    .line 392
    :goto_9
    invoke-virtual {v3, v4, p2}, LX1/j;->b(FI)V

    .line 393
    .line 394
    .line 395
    goto/16 :goto_0

    .line 396
    .line 397
    :pswitch_8
    iget v2, p0, Lf2/l;->M:F

    .line 398
    .line 399
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 400
    .line 401
    .line 402
    move-result v2

    .line 403
    if-eqz v2, :cond_18

    .line 404
    .line 405
    goto :goto_a

    .line 406
    :cond_18
    iget v5, p0, Lf2/l;->M:F

    .line 407
    .line 408
    :goto_a
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 409
    .line 410
    .line 411
    goto/16 :goto_0

    .line 412
    .line 413
    :pswitch_9
    iget v2, p0, Lf2/l;->H:F

    .line 414
    .line 415
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    if-eqz v2, :cond_19

    .line 420
    .line 421
    goto :goto_b

    .line 422
    :cond_19
    iget v5, p0, Lf2/l;->H:F

    .line 423
    .line 424
    :goto_b
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 425
    .line 426
    .line 427
    goto/16 :goto_0

    .line 428
    .line 429
    :pswitch_a
    iget v2, p0, Lf2/l;->y:F

    .line 430
    .line 431
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    if-eqz v2, :cond_1a

    .line 436
    .line 437
    goto :goto_c

    .line 438
    :cond_1a
    iget v5, p0, Lf2/l;->y:F

    .line 439
    .line 440
    :goto_c
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 441
    .line 442
    .line 443
    goto/16 :goto_0

    .line 444
    .line 445
    :pswitch_b
    iget v2, p0, Lf2/l;->x:F

    .line 446
    .line 447
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 448
    .line 449
    .line 450
    move-result v2

    .line 451
    if-eqz v2, :cond_1b

    .line 452
    .line 453
    goto :goto_d

    .line 454
    :cond_1b
    iget v5, p0, Lf2/l;->x:F

    .line 455
    .line 456
    :goto_d
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 457
    .line 458
    .line 459
    goto/16 :goto_0

    .line 460
    .line 461
    :pswitch_c
    iget v2, p0, Lf2/l;->g:F

    .line 462
    .line 463
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 464
    .line 465
    .line 466
    move-result v2

    .line 467
    if-eqz v2, :cond_1c

    .line 468
    .line 469
    goto :goto_e

    .line 470
    :cond_1c
    iget v5, p0, Lf2/l;->g:F

    .line 471
    .line 472
    :goto_e
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 473
    .line 474
    .line 475
    goto/16 :goto_0

    .line 476
    .line 477
    :pswitch_d
    iget v2, p0, Lf2/l;->f:F

    .line 478
    .line 479
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 480
    .line 481
    .line 482
    move-result v2

    .line 483
    if-eqz v2, :cond_1d

    .line 484
    .line 485
    goto :goto_f

    .line 486
    :cond_1d
    iget v5, p0, Lf2/l;->f:F

    .line 487
    .line 488
    :goto_f
    invoke-virtual {v3, v5, p2}, LX1/j;->b(FI)V

    .line 489
    .line 490
    .line 491
    goto/16 :goto_0

    .line 492
    .line 493
    :cond_1e
    return-void

    .line 494
    nop

    .line 495
    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_d
        -0x4a771f65 -> :sswitch_c
        -0x490b9c39 -> :sswitch_b
        -0x490b9c38 -> :sswitch_a
        -0x490b9c37 -> :sswitch_9
        -0x3bab3dd3 -> :sswitch_8
        -0x3621dfb2 -> :sswitch_7
        -0x3621dfb1 -> :sswitch_6
        -0x2d5a2d1e -> :sswitch_5
        -0x2d5a2d1d -> :sswitch_4
        -0x266f082 -> :sswitch_3
        -0x42d1a3 -> :sswitch_2
        0x2382115 -> :sswitch_1
        0x589b15e -> :sswitch_0
    .end sparse-switch

    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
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

.method public final compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lf2/l;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    invoke-static {p0, p0}, Ljava/lang/Float;->compare(FF)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final e(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lf2/l;->c:I

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    :goto_0
    iput v0, p0, Lf2/l;->a:F

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getElevation()F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput v0, p0, Lf2/l;->d:F

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getRotation()F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lf2/l;->e:F

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getRotationX()F

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput v0, p0, Lf2/l;->f:F

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/view/View;->getRotationY()F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, Lf2/l;->g:F

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getScaleX()F

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iput v0, p0, Lf2/l;->h:F

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iput v0, p0, Lf2/l;->j:F

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/view/View;->getPivotX()F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iput v0, p0, Lf2/l;->k:F

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/view/View;->getPivotY()F

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    iput v0, p0, Lf2/l;->l:F

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput v0, p0, Lf2/l;->x:F

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iput v0, p0, Lf2/l;->y:F

    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/view/View;->getTranslationZ()F

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    iput p1, p0, Lf2/l;->H:F

    .line 86
    .line 87
    return-void
.end method

.method public final n(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/c;II)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2, p4}, Landroidx/constraintlayout/widget/c;->i(I)Landroidx/constraintlayout/widget/c$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p1, Landroidx/constraintlayout/widget/c$a;->c:Landroidx/constraintlayout/widget/c$d;

    .line 12
    .line 13
    iget p4, p2, Landroidx/constraintlayout/widget/c$d;->c:I

    .line 14
    .line 15
    iput p4, p0, Lf2/l;->b:I

    .line 16
    .line 17
    iget v0, p2, Landroidx/constraintlayout/widget/c$d;->b:I

    .line 18
    .line 19
    iput v0, p0, Lf2/l;->c:I

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    if-nez p4, :cond_0

    .line 24
    .line 25
    const/4 p2, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget p2, p2, Landroidx/constraintlayout/widget/c$d;->d:F

    .line 28
    .line 29
    :goto_0
    iput p2, p0, Lf2/l;->a:F

    .line 30
    .line 31
    iget-object p2, p1, Landroidx/constraintlayout/widget/c$a;->f:Landroidx/constraintlayout/widget/c$e;

    .line 32
    .line 33
    iget-boolean p4, p2, Landroidx/constraintlayout/widget/c$e;->m:Z

    .line 34
    .line 35
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->n:F

    .line 36
    .line 37
    iput p4, p0, Lf2/l;->d:F

    .line 38
    .line 39
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->b:F

    .line 40
    .line 41
    iput p4, p0, Lf2/l;->e:F

    .line 42
    .line 43
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->c:F

    .line 44
    .line 45
    iput p4, p0, Lf2/l;->f:F

    .line 46
    .line 47
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->d:F

    .line 48
    .line 49
    iput p4, p0, Lf2/l;->g:F

    .line 50
    .line 51
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->e:F

    .line 52
    .line 53
    iput p4, p0, Lf2/l;->h:F

    .line 54
    .line 55
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->f:F

    .line 56
    .line 57
    iput p4, p0, Lf2/l;->j:F

    .line 58
    .line 59
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->g:F

    .line 60
    .line 61
    iput p4, p0, Lf2/l;->k:F

    .line 62
    .line 63
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->h:F

    .line 64
    .line 65
    iput p4, p0, Lf2/l;->l:F

    .line 66
    .line 67
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->j:F

    .line 68
    .line 69
    iput p4, p0, Lf2/l;->x:F

    .line 70
    .line 71
    iget p4, p2, Landroidx/constraintlayout/widget/c$e;->k:F

    .line 72
    .line 73
    iput p4, p0, Lf2/l;->y:F

    .line 74
    .line 75
    iget p2, p2, Landroidx/constraintlayout/widget/c$e;->l:F

    .line 76
    .line 77
    iput p2, p0, Lf2/l;->H:F

    .line 78
    .line 79
    iget-object p2, p1, Landroidx/constraintlayout/widget/c$a;->d:Landroidx/constraintlayout/widget/c$c;

    .line 80
    .line 81
    iget-object p4, p2, Landroidx/constraintlayout/widget/c$c;->d:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {p4}, LX1/c;->c(Ljava/lang/String;)LX1/c;

    .line 84
    .line 85
    .line 86
    iget p2, p2, Landroidx/constraintlayout/widget/c$c;->h:F

    .line 87
    .line 88
    iput p2, p0, Lf2/l;->L:F

    .line 89
    .line 90
    iget-object p2, p1, Landroidx/constraintlayout/widget/c$a;->c:Landroidx/constraintlayout/widget/c$d;

    .line 91
    .line 92
    iget p2, p2, Landroidx/constraintlayout/widget/c$d;->e:F

    .line 93
    .line 94
    iput p2, p0, Lf2/l;->M:F

    .line 95
    .line 96
    iget-object p2, p1, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    :cond_1
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result p4

    .line 110
    const/4 v0, 0x3

    .line 111
    const/4 v1, 0x2

    .line 112
    const/4 v2, 0x1

    .line 113
    if-eqz p4, :cond_2

    .line 114
    .line 115
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p4

    .line 119
    check-cast p4, Ljava/lang/String;

    .line 120
    .line 121
    iget-object v3, p1, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 122
    .line 123
    invoke-virtual {v3, p4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    check-cast v3, Landroidx/constraintlayout/widget/a;

    .line 128
    .line 129
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    sget-object v4, Landroidx/constraintlayout/widget/a$a;->a:[I

    .line 133
    .line 134
    iget-object v5, v3, Landroidx/constraintlayout/widget/a;->c:Landroidx/constraintlayout/widget/a$b;

    .line 135
    .line 136
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    aget v4, v4, v5

    .line 141
    .line 142
    if-eq v4, v2, :cond_1

    .line 143
    .line 144
    if-eq v4, v1, :cond_1

    .line 145
    .line 146
    if-eq v4, v0, :cond_1

    .line 147
    .line 148
    iget-object v0, p0, Lf2/l;->Q:Ljava/util/LinkedHashMap;

    .line 149
    .line 150
    invoke-virtual {v0, p4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_2
    const/high16 p1, 0x42b40000    # 90.0f

    .line 155
    .line 156
    if-eq p3, v2, :cond_5

    .line 157
    .line 158
    if-eq p3, v1, :cond_3

    .line 159
    .line 160
    if-eq p3, v0, :cond_5

    .line 161
    .line 162
    const/4 p2, 0x4

    .line 163
    if-eq p3, p2, :cond_3

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_3
    iget p2, p0, Lf2/l;->e:F

    .line 167
    .line 168
    add-float/2addr p2, p1

    .line 169
    iput p2, p0, Lf2/l;->e:F

    .line 170
    .line 171
    const/high16 p1, 0x43340000    # 180.0f

    .line 172
    .line 173
    cmpl-float p1, p2, p1

    .line 174
    .line 175
    if-lez p1, :cond_4

    .line 176
    .line 177
    const/high16 p1, 0x43b40000    # 360.0f

    .line 178
    .line 179
    sub-float/2addr p2, p1

    .line 180
    iput p2, p0, Lf2/l;->e:F

    .line 181
    .line 182
    :cond_4
    :goto_2
    return-void

    .line 183
    :cond_5
    iget p2, p0, Lf2/l;->e:F

    .line 184
    .line 185
    sub-float/2addr p2, p1

    .line 186
    iput p2, p0, Lf2/l;->e:F

    .line 187
    .line 188
    return-void
.end method
