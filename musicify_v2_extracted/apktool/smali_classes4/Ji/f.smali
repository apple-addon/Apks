.class public final LJi/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWi/u;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJi/f$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:LXi/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/Class;LXi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LJi/f;->a:Ljava/lang/Class;

    .line 3
    iput-object p2, p0, LJi/f;->b:LXi/a;

    return-void
.end method


# virtual methods
.method public final a(LWi/u$c;)V
    .locals 1

    .line 1
    const-string v0, "klass"

    .line 2
    .line 3
    iget-object p0, p0, LJi/f;->a:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-virtual {p0}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/annotation/Annotation;

    .line 27
    .line 28
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, v0}, LJi/c;->b(LWi/u$c;Ljava/lang/annotation/Annotation;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {p1}, LWi/u$c;->a()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final b()LXi/a;
    .locals 0

    .line 1
    iget-object p0, p0, LJi/f;->b:LXi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c(LWi/d;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v1, v1, LJi/f;->a:Ljava/lang/Class;

    .line 6
    .line 7
    const-string v2, "klass"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {v2}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    :goto_0
    invoke-virtual {v2}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const-string v5, "toString(...)"

    .line 25
    .line 26
    const-string v6, "("

    .line 27
    .line 28
    if-eqz v3, :cond_5

    .line 29
    .line 30
    invoke-virtual {v2}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Ljava/lang/reflect/Method;

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    invoke-static {v7}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    new-instance v8, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v8, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    invoke-static {v6}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    :goto_1
    invoke-virtual {v6}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    if-eqz v9, :cond_0

    .line 62
    .line 63
    invoke-virtual {v6}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    check-cast v9, Ljava/lang/Class;

    .line 68
    .line 69
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v9}, LKi/f;->b(Ljava/lang/Class;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_0
    const-string v6, ")"

    .line 81
    .line 82
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    const-string v9, "getReturnType(...)"

    .line 90
    .line 91
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v6}, LKi/f;->b(Ljava/lang/Class;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    invoke-static {v6, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v7, v6}, LWi/d;->a(Ldj/f;Ljava/lang/String;)LWi/d$a;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-static {v6}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    :goto_2
    invoke-virtual {v6}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    if-eqz v7, :cond_1

    .line 125
    .line 126
    invoke-virtual {v6}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    check-cast v7, Ljava/lang/annotation/Annotation;

    .line 131
    .line 132
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v5, v7}, LJi/c;->b(LWi/u$c;Ljava/lang/annotation/Annotation;)V

    .line 136
    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_1
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    const-string v6, "getParameterAnnotations(...)"

    .line 144
    .line 145
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    check-cast v3, [[Ljava/lang/annotation/Annotation;

    .line 149
    .line 150
    array-length v6, v3

    .line 151
    const/4 v4, 0x0

    .line 152
    :goto_3
    if-ge v4, v6, :cond_4

    .line 153
    .line 154
    aget-object v7, v3, v4

    .line 155
    .line 156
    invoke-static {v7}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    :cond_2
    :goto_4
    invoke-virtual {v7}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    if-eqz v8, :cond_3

    .line 165
    .line 166
    invoke-virtual {v7}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    check-cast v8, Ljava/lang/annotation/Annotation;

    .line 171
    .line 172
    invoke-static {v8}, Lni/a;->f(Ljava/lang/annotation/Annotation;)Lvi/d;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    invoke-static {v9}, Lni/a;->h(Lvi/d;)Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    move-result-object v9

    .line 180
    invoke-static {v9}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 181
    .line 182
    .line 183
    move-result-object v10

    .line 184
    new-instance v11, LJi/b;

    .line 185
    .line 186
    invoke-direct {v11, v8}, LJi/b;-><init>(Ljava/lang/annotation/Annotation;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v5, v4, v10, v11}, LWi/d$a;->c(ILdj/b;LJi/b;)LWi/k;

    .line 190
    .line 191
    .line 192
    move-result-object v10

    .line 193
    if-eqz v10, :cond_2

    .line 194
    .line 195
    invoke-static {v10, v8, v9}, LJi/c;->c(LWi/u$a;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    .line 196
    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_4
    invoke-virtual {v5}, LWi/d$b;->a()V

    .line 203
    .line 204
    .line 205
    goto/16 :goto_0

    .line 206
    .line 207
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-static {v2}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    :goto_5
    invoke-virtual {v2}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    if-eqz v3, :cond_c

    .line 220
    .line 221
    invoke-virtual {v2}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    check-cast v3, Ljava/lang/reflect/Constructor;

    .line 226
    .line 227
    sget-object v7, Ldj/h;->e:Ldj/f;

    .line 228
    .line 229
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    new-instance v8, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v8, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v3}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 238
    .line 239
    .line 240
    move-result-object v9

    .line 241
    invoke-static {v9}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 242
    .line 243
    .line 244
    move-result-object v9

    .line 245
    :goto_6
    invoke-virtual {v9}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 246
    .line 247
    .line 248
    move-result v10

    .line 249
    if-eqz v10, :cond_6

    .line 250
    .line 251
    invoke-virtual {v9}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v10

    .line 255
    check-cast v10, Ljava/lang/Class;

    .line 256
    .line 257
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    invoke-static {v10}, LKi/f;->b(Ljava/lang/Class;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v10

    .line 264
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    goto :goto_6

    .line 268
    :cond_6
    const-string v9, ")V"

    .line 269
    .line 270
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v8

    .line 277
    invoke-static {v8, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0, v7, v8}, LWi/d;->a(Ldj/f;Ljava/lang/String;)LWi/d$a;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    invoke-virtual {v3}, Ljava/lang/reflect/Constructor;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 285
    .line 286
    .line 287
    move-result-object v8

    .line 288
    invoke-static {v8}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    :goto_7
    invoke-virtual {v8}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 293
    .line 294
    .line 295
    move-result v9

    .line 296
    if-eqz v9, :cond_7

    .line 297
    .line 298
    invoke-virtual {v8}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v9

    .line 302
    check-cast v9, Ljava/lang/annotation/Annotation;

    .line 303
    .line 304
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    invoke-static {v7, v9}, LJi/c;->b(LWi/u$c;Ljava/lang/annotation/Annotation;)V

    .line 308
    .line 309
    .line 310
    goto :goto_7

    .line 311
    :cond_7
    invoke-virtual {v3}, Ljava/lang/reflect/Constructor;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 312
    .line 313
    .line 314
    move-result-object v8

    .line 315
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    array-length v9, v8

    .line 319
    if-nez v9, :cond_8

    .line 320
    .line 321
    goto :goto_a

    .line 322
    :cond_8
    invoke-virtual {v3}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    array-length v3, v3

    .line 327
    array-length v9, v8

    .line 328
    sub-int/2addr v3, v9

    .line 329
    array-length v9, v8

    .line 330
    const/4 v10, 0x0

    .line 331
    :goto_8
    if-ge v10, v9, :cond_b

    .line 332
    .line 333
    aget-object v11, v8, v10

    .line 334
    .line 335
    invoke-static {v11}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 336
    .line 337
    .line 338
    move-result-object v11

    .line 339
    :cond_9
    :goto_9
    invoke-virtual {v11}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 340
    .line 341
    .line 342
    move-result v12

    .line 343
    if-eqz v12, :cond_a

    .line 344
    .line 345
    invoke-virtual {v11}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v12

    .line 349
    check-cast v12, Ljava/lang/annotation/Annotation;

    .line 350
    .line 351
    invoke-static {v12}, Lni/a;->f(Ljava/lang/annotation/Annotation;)Lvi/d;

    .line 352
    .line 353
    .line 354
    move-result-object v13

    .line 355
    invoke-static {v13}, Lni/a;->h(Lvi/d;)Ljava/lang/Class;

    .line 356
    .line 357
    .line 358
    move-result-object v13

    .line 359
    add-int v14, v10, v3

    .line 360
    .line 361
    invoke-static {v13}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 362
    .line 363
    .line 364
    move-result-object v15

    .line 365
    new-instance v4, LJi/b;

    .line 366
    .line 367
    invoke-direct {v4, v12}, LJi/b;-><init>(Ljava/lang/annotation/Annotation;)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v7, v14, v15, v4}, LWi/d$a;->c(ILdj/b;LJi/b;)LWi/k;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    if-eqz v4, :cond_9

    .line 375
    .line 376
    invoke-static {v4, v12, v13}, LJi/c;->c(LWi/u$a;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    .line 377
    .line 378
    .line 379
    goto :goto_9

    .line 380
    :cond_a
    add-int/lit8 v10, v10, 0x1

    .line 381
    .line 382
    goto :goto_8

    .line 383
    :cond_b
    :goto_a
    invoke-virtual {v7}, LWi/d$b;->a()V

    .line 384
    .line 385
    .line 386
    goto/16 :goto_5

    .line 387
    .line 388
    :cond_c
    invoke-virtual {v1}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    invoke-static {v1}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    :cond_d
    :goto_b
    invoke-virtual {v1}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    if-eqz v2, :cond_10

    .line 401
    .line 402
    invoke-virtual {v1}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v2

    .line 406
    check-cast v2, Ljava/lang/reflect/Field;

    .line 407
    .line 408
    invoke-virtual {v2}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v3

    .line 412
    invoke-static {v3}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    invoke-virtual {v2}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 417
    .line 418
    .line 419
    move-result-object v4

    .line 420
    const-string v5, "getType(...)"

    .line 421
    .line 422
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    invoke-static {v4}, LKi/f;->b(Ljava/lang/Class;)Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    const-string v5, "desc"

    .line 430
    .line 431
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v3}, Ldj/f;->e()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v3

    .line 438
    const-string v5, "asString(...)"

    .line 439
    .line 440
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    new-instance v5, LWi/x;

    .line 444
    .line 445
    new-instance v6, Ljava/lang/StringBuilder;

    .line 446
    .line 447
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 451
    .line 452
    .line 453
    const/16 v3, 0x23

    .line 454
    .line 455
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 456
    .line 457
    .line 458
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 459
    .line 460
    .line 461
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v3

    .line 465
    invoke-direct {v5, v3}, LWi/x;-><init>(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    new-instance v3, Ljava/util/ArrayList;

    .line 469
    .line 470
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v2}, Ljava/lang/reflect/Field;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 474
    .line 475
    .line 476
    move-result-object v2

    .line 477
    invoke-static {v2}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 478
    .line 479
    .line 480
    move-result-object v2

    .line 481
    :cond_e
    :goto_c
    invoke-virtual {v2}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 482
    .line 483
    .line 484
    move-result v4

    .line 485
    if-eqz v4, :cond_f

    .line 486
    .line 487
    invoke-virtual {v2}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v4

    .line 491
    check-cast v4, Ljava/lang/annotation/Annotation;

    .line 492
    .line 493
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 494
    .line 495
    .line 496
    invoke-static {v4}, Lni/a;->f(Ljava/lang/annotation/Annotation;)Lvi/d;

    .line 497
    .line 498
    .line 499
    move-result-object v6

    .line 500
    invoke-static {v6}, Lni/a;->h(Lvi/d;)Ljava/lang/Class;

    .line 501
    .line 502
    .line 503
    move-result-object v6

    .line 504
    invoke-static {v6}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 505
    .line 506
    .line 507
    move-result-object v7

    .line 508
    new-instance v8, LJi/b;

    .line 509
    .line 510
    invoke-direct {v8, v4}, LJi/b;-><init>(Ljava/lang/annotation/Annotation;)V

    .line 511
    .line 512
    .line 513
    iget-object v9, v0, LWi/d;->a:LWi/e;

    .line 514
    .line 515
    invoke-virtual {v9, v7, v8, v3}, LWi/f;->q(Ldj/b;LJi/b;Ljava/util/List;)LWi/k;

    .line 516
    .line 517
    .line 518
    move-result-object v7

    .line 519
    if-eqz v7, :cond_e

    .line 520
    .line 521
    invoke-static {v7, v4, v6}, LJi/c;->c(LWi/u$a;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    .line 522
    .line 523
    .line 524
    goto :goto_c

    .line 525
    :cond_f
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 526
    .line 527
    .line 528
    move-result v2

    .line 529
    if-nez v2, :cond_d

    .line 530
    .line 531
    iget-object v2, v0, LWi/d;->b:Ljava/util/HashMap;

    .line 532
    .line 533
    invoke-interface {v2, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    goto/16 :goto_b

    .line 537
    .line 538
    :cond_10
    return-void
.end method

.method public final e()Ldj/b;
    .locals 0

    .line 1
    iget-object p0, p0, LJi/f;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-static {p0}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LJi/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LJi/f;

    .line 6
    .line 7
    iget-object p1, p1, LJi/f;->a:Ljava/lang/Class;

    .line 8
    .line 9
    iget-object p0, p0, LJi/f;->a:Ljava/lang/Class;

    .line 10
    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final getLocation()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, LJi/f;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/16 v0, 0x2e

    .line 8
    .line 9
    const/16 v1, 0x2f

    .line 10
    .line 11
    invoke-static {p0, v0, v1}, LGj/w;->C(Ljava/lang/String;CC)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, ".class"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LJi/f;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, LJi/f;

    .line 7
    .line 8
    const-string v2, ": "

    .line 9
    .line 10
    invoke-static {v1, v0, v2}, LJ3/I;->b(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LJi/f;->a:Ljava/lang/Class;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
