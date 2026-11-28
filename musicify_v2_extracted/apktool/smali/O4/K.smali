.class public final LO4/K;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/K$a;
    }
.end annotation


# static fields
.field public static final c:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Landroid/util/TypedValue;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LO4/T;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO4/K;->c:Ljava/lang/ThreadLocal;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LO4/T;)V
    .locals 1

    .line 1
    const-string v0, "navigatorProvider"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LO4/K;->a:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, LO4/K;->b:LO4/T;

    .line 12
    .line 13
    return-void
.end method

.method public static c(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)LO4/r;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x0

    .line 5
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    sget-object v0, LO4/K;->c:Ljava/lang/ThreadLocal;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    check-cast v5, Landroid/util/TypedValue;

    .line 16
    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    new-instance v5, Landroid/util/TypedValue;

    .line 20
    .line 21
    invoke-direct {v5}, Landroid/util/TypedValue;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v5}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 v0, 0x2

    .line 28
    invoke-virtual {v1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    const/4 v7, 0x4

    .line 33
    if-eqz v6, :cond_3

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p2}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    const-string v0, "j$"

    .line 40
    .line 41
    const-string v10, "java"

    .line 42
    .line 43
    invoke-virtual {v6, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    if-nez v10, :cond_1

    .line 48
    .line 49
    :goto_0
    invoke-static {v6, v9}, LO4/N$b;->a(Ljava/lang/String;Ljava/lang/String;)LO4/N;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    :try_start_0
    new-instance v10, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v10, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0, v9}, LO4/N$b;->a(Ljava/lang/String;Ljava/lang/String;)LO4/N;

    .line 71
    .line 72
    .line 73
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    goto :goto_1

    .line 75
    :catch_0
    move-exception v0

    .line 76
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    instance-of v10, v10, Ljava/lang/ClassNotFoundException;

    .line 81
    .line 82
    if-eqz v10, :cond_2

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    throw v0

    .line 86
    :cond_3
    const/4 v0, 0x0

    .line 87
    :goto_1
    const/4 v9, 0x1

    .line 88
    invoke-virtual {v1, v9, v5}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 89
    .line 90
    .line 91
    move-result v10

    .line 92
    sget-object v11, LO4/N;->f:LO4/p;

    .line 93
    .line 94
    sget-object v12, LO4/N;->l:LO4/e;

    .line 95
    .line 96
    sget-object v13, LO4/N;->o:LO4/Y;

    .line 97
    .line 98
    sget-object v14, LO4/N;->b:LO4/m;

    .line 99
    .line 100
    sget-object v15, LO4/N;->i:LO4/i;

    .line 101
    .line 102
    if-eqz v10, :cond_12

    .line 103
    .line 104
    sget-object v10, LO4/N;->c:LO4/N$a;

    .line 105
    .line 106
    move/from16 v16, v3

    .line 107
    .line 108
    const-string v3, "\' for "

    .line 109
    .line 110
    const-string v8, "unsupported value \'"

    .line 111
    .line 112
    const/16 v7, 0x10

    .line 113
    .line 114
    if-ne v0, v10, :cond_6

    .line 115
    .line 116
    iget v1, v5, Landroid/util/TypedValue;->resourceId:I

    .line 117
    .line 118
    if-eqz v1, :cond_4

    .line 119
    .line 120
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    goto/16 :goto_4

    .line 125
    .line 126
    :cond_4
    iget v1, v5, Landroid/util/TypedValue;->type:I

    .line 127
    .line 128
    if-ne v1, v7, :cond_5

    .line 129
    .line 130
    iget v1, v5, Landroid/util/TypedValue;->data:I

    .line 131
    .line 132
    if-nez v1, :cond_5

    .line 133
    .line 134
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    goto/16 :goto_4

    .line 139
    .line 140
    :cond_5
    new-instance v1, Lorg/xmlpull/v1/XmlPullParserException;

    .line 141
    .line 142
    new-instance v2, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget-object v4, v5, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 148
    .line 149
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0}, LO4/N;->b()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v0, ". Must be a reference to a resource."

    .line 163
    .line 164
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-direct {v1, v0}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw v1

    .line 175
    :cond_6
    iget v7, v5, Landroid/util/TypedValue;->resourceId:I

    .line 176
    .line 177
    if-eqz v7, :cond_8

    .line 178
    .line 179
    if-nez v0, :cond_7

    .line 180
    .line 181
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    move-object v0, v10

    .line 186
    goto/16 :goto_4

    .line 187
    .line 188
    :cond_7
    new-instance v1, Lorg/xmlpull/v1/XmlPullParserException;

    .line 189
    .line 190
    new-instance v2, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    iget-object v4, v5, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 196
    .line 197
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0}, LO4/N;->b()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    const-string v0, ". You must use a \"reference\" type to reference other resources."

    .line 211
    .line 212
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-direct {v1, v0}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    throw v1

    .line 223
    :cond_8
    if-ne v0, v13, :cond_9

    .line 224
    .line 225
    invoke-virtual {v1, v9}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    goto/16 :goto_4

    .line 230
    .line 231
    :cond_9
    iget v1, v5, Landroid/util/TypedValue;->type:I

    .line 232
    .line 233
    if-eq v1, v2, :cond_10

    .line 234
    .line 235
    const-string v2, "float"

    .line 236
    .line 237
    const/4 v3, 0x4

    .line 238
    if-eq v1, v3, :cond_f

    .line 239
    .line 240
    const/4 v3, 0x5

    .line 241
    if-eq v1, v3, :cond_e

    .line 242
    .line 243
    const/16 v3, 0x12

    .line 244
    .line 245
    if-eq v1, v3, :cond_c

    .line 246
    .line 247
    const/16 v3, 0x10

    .line 248
    .line 249
    if-lt v1, v3, :cond_b

    .line 250
    .line 251
    const/16 v3, 0x1f

    .line 252
    .line 253
    if-gt v1, v3, :cond_b

    .line 254
    .line 255
    if-ne v0, v15, :cond_a

    .line 256
    .line 257
    invoke-static {v5, v0, v15, v6, v2}, LO4/K$a;->a(Landroid/util/TypedValue;LO4/N;LO4/N;Ljava/lang/String;Ljava/lang/String;)LO4/N;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    iget v1, v5, Landroid/util/TypedValue;->data:I

    .line 262
    .line 263
    int-to-float v1, v1

    .line 264
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    goto/16 :goto_4

    .line 269
    .line 270
    :cond_a
    const-string v1, "integer"

    .line 271
    .line 272
    invoke-static {v5, v0, v14, v6, v1}, LO4/K$a;->a(Landroid/util/TypedValue;LO4/N;LO4/N;Ljava/lang/String;Ljava/lang/String;)LO4/N;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    iget v1, v5, Landroid/util/TypedValue;->data:I

    .line 277
    .line 278
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    goto/16 :goto_4

    .line 283
    .line 284
    :cond_b
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 285
    .line 286
    new-instance v1, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    const-string v2, "unsupported argument type "

    .line 289
    .line 290
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    iget v2, v5, Landroid/util/TypedValue;->type:I

    .line 294
    .line 295
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    throw v0

    .line 306
    :cond_c
    const-string v1, "boolean"

    .line 307
    .line 308
    invoke-static {v5, v0, v12, v6, v1}, LO4/K$a;->a(Landroid/util/TypedValue;LO4/N;LO4/N;Ljava/lang/String;Ljava/lang/String;)LO4/N;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    iget v1, v5, Landroid/util/TypedValue;->data:I

    .line 313
    .line 314
    if-eqz v1, :cond_d

    .line 315
    .line 316
    move v1, v9

    .line 317
    goto :goto_2

    .line 318
    :cond_d
    move/from16 v1, v16

    .line 319
    .line 320
    :goto_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    goto :goto_4

    .line 325
    :cond_e
    const-string v1, "dimension"

    .line 326
    .line 327
    invoke-static {v5, v0, v14, v6, v1}, LO4/K$a;->a(Landroid/util/TypedValue;LO4/N;LO4/N;Ljava/lang/String;Ljava/lang/String;)LO4/N;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    invoke-virtual/range {p1 .. p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    invoke-virtual {v5, v1}, Landroid/util/TypedValue;->getDimension(Landroid/util/DisplayMetrics;)F

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    float-to-int v1, v1

    .line 340
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    goto :goto_4

    .line 345
    :cond_f
    invoke-static {v5, v0, v15, v6, v2}, LO4/K$a;->a(Landroid/util/TypedValue;LO4/N;LO4/N;Ljava/lang/String;Ljava/lang/String;)LO4/N;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-virtual {v5}, Landroid/util/TypedValue;->getFloat()F

    .line 350
    .line 351
    .line 352
    move-result v1

    .line 353
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    goto :goto_4

    .line 358
    :cond_10
    iget-object v1, v5, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 359
    .line 360
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    if-nez v0, :cond_11

    .line 365
    .line 366
    const-string v0, "value"

    .line 367
    .line 368
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    :try_start_1
    invoke-virtual {v14, v1}, LO4/m;->d(Ljava/lang/String;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 372
    .line 373
    .line 374
    move-object v0, v14

    .line 375
    goto :goto_3

    .line 376
    :catch_1
    :try_start_2
    invoke-virtual {v11, v1}, LO4/p;->d(Ljava/lang/String;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 377
    .line 378
    .line 379
    move-object v0, v11

    .line 380
    goto :goto_3

    .line 381
    :catch_2
    :try_start_3
    invoke-virtual {v15, v1}, LO4/i;->d(Ljava/lang/String;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_3

    .line 382
    .line 383
    .line 384
    move-object v0, v15

    .line 385
    goto :goto_3

    .line 386
    :catch_3
    :try_start_4
    invoke-virtual {v12, v1}, LO4/e;->d(Ljava/lang/String;)Ljava/lang/Object;
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_4

    .line 387
    .line 388
    .line 389
    move-object v0, v12

    .line 390
    goto :goto_3

    .line 391
    :catch_4
    move-object v0, v13

    .line 392
    :cond_11
    :goto_3
    invoke-virtual {v0, v1}, LO4/N;->d(Ljava/lang/String;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    goto :goto_4

    .line 397
    :cond_12
    move/from16 v16, v3

    .line 398
    .line 399
    const/4 v1, 0x0

    .line 400
    :goto_4
    if-eqz v1, :cond_13

    .line 401
    .line 402
    move v3, v9

    .line 403
    goto :goto_5

    .line 404
    :cond_13
    move/from16 v3, v16

    .line 405
    .line 406
    const/4 v1, 0x0

    .line 407
    :goto_5
    if-eqz v0, :cond_14

    .line 408
    .line 409
    goto :goto_6

    .line 410
    :cond_14
    const/4 v0, 0x0

    .line 411
    :goto_6
    if-nez v0, :cond_26

    .line 412
    .line 413
    instance-of v0, v1, Ljava/lang/Integer;

    .line 414
    .line 415
    if-eqz v0, :cond_15

    .line 416
    .line 417
    move-object v8, v14

    .line 418
    goto :goto_8

    .line 419
    :cond_15
    instance-of v0, v1, [I

    .line 420
    .line 421
    if-eqz v0, :cond_16

    .line 422
    .line 423
    sget-object v8, LO4/N;->d:LO4/k;

    .line 424
    .line 425
    goto :goto_8

    .line 426
    :cond_16
    instance-of v0, v1, Ljava/lang/Long;

    .line 427
    .line 428
    if-eqz v0, :cond_17

    .line 429
    .line 430
    move-object v8, v11

    .line 431
    goto :goto_8

    .line 432
    :cond_17
    instance-of v0, v1, [J

    .line 433
    .line 434
    if-eqz v0, :cond_18

    .line 435
    .line 436
    sget-object v8, LO4/N;->g:LO4/n;

    .line 437
    .line 438
    goto :goto_8

    .line 439
    :cond_18
    instance-of v0, v1, Ljava/lang/Float;

    .line 440
    .line 441
    if-eqz v0, :cond_19

    .line 442
    .line 443
    move-object v8, v15

    .line 444
    goto :goto_8

    .line 445
    :cond_19
    instance-of v0, v1, [F

    .line 446
    .line 447
    if-eqz v0, :cond_1a

    .line 448
    .line 449
    sget-object v8, LO4/N;->j:LO4/g;

    .line 450
    .line 451
    goto :goto_8

    .line 452
    :cond_1a
    instance-of v0, v1, Ljava/lang/Boolean;

    .line 453
    .line 454
    if-eqz v0, :cond_1b

    .line 455
    .line 456
    move-object v8, v12

    .line 457
    goto :goto_8

    .line 458
    :cond_1b
    instance-of v0, v1, [Z

    .line 459
    .line 460
    if-eqz v0, :cond_1c

    .line 461
    .line 462
    sget-object v8, LO4/N;->m:LO4/c;

    .line 463
    .line 464
    goto :goto_8

    .line 465
    :cond_1c
    instance-of v0, v1, Ljava/lang/String;

    .line 466
    .line 467
    if-nez v0, :cond_1e

    .line 468
    .line 469
    if-nez v1, :cond_1d

    .line 470
    .line 471
    goto :goto_7

    .line 472
    :cond_1d
    const/4 v8, 0x0

    .line 473
    goto :goto_8

    .line 474
    :cond_1e
    :goto_7
    move-object v8, v13

    .line 475
    :goto_8
    if-nez v8, :cond_25

    .line 476
    .line 477
    instance-of v0, v1, [Ljava/lang/Object;

    .line 478
    .line 479
    if-eqz v0, :cond_1f

    .line 480
    .line 481
    move-object v0, v1

    .line 482
    check-cast v0, [Ljava/lang/Object;

    .line 483
    .line 484
    instance-of v0, v0, [Ljava/lang/String;

    .line 485
    .line 486
    if-eqz v0, :cond_1f

    .line 487
    .line 488
    sget-object v0, LO4/N;->p:LO4/W;

    .line 489
    .line 490
    goto/16 :goto_9

    .line 491
    .line 492
    :cond_1f
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    .line 500
    .line 501
    .line 502
    move-result v0

    .line 503
    if-eqz v0, :cond_20

    .line 504
    .line 505
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    invoke-virtual {v0}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    const-class v2, Landroid/os/Parcelable;

    .line 517
    .line 518
    invoke-virtual {v2, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 519
    .line 520
    .line 521
    move-result v0

    .line 522
    if-eqz v0, :cond_20

    .line 523
    .line 524
    new-instance v0, LO4/N$d;

    .line 525
    .line 526
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    invoke-virtual {v2}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    const-string v5, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>"

    .line 535
    .line 536
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 537
    .line 538
    .line 539
    invoke-direct {v0, v2}, LO4/N$d;-><init>(Ljava/lang/Class;)V

    .line 540
    .line 541
    .line 542
    goto/16 :goto_9

    .line 543
    .line 544
    :cond_20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    .line 549
    .line 550
    .line 551
    move-result v0

    .line 552
    if-eqz v0, :cond_21

    .line 553
    .line 554
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    invoke-virtual {v0}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 563
    .line 564
    .line 565
    const-class v2, Ljava/io/Serializable;

    .line 566
    .line 567
    invoke-virtual {v2, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 568
    .line 569
    .line 570
    move-result v0

    .line 571
    if-eqz v0, :cond_21

    .line 572
    .line 573
    new-instance v0, LO4/N$f;

    .line 574
    .line 575
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 576
    .line 577
    .line 578
    move-result-object v2

    .line 579
    invoke-virtual {v2}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 580
    .line 581
    .line 582
    move-result-object v2

    .line 583
    const-string v5, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>"

    .line 584
    .line 585
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 586
    .line 587
    .line 588
    invoke-direct {v0, v2}, LO4/N$f;-><init>(Ljava/lang/Class;)V

    .line 589
    .line 590
    .line 591
    goto :goto_9

    .line 592
    :cond_21
    instance-of v0, v1, Landroid/os/Parcelable;

    .line 593
    .line 594
    if-eqz v0, :cond_22

    .line 595
    .line 596
    new-instance v0, LO4/N$e;

    .line 597
    .line 598
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    invoke-direct {v0, v2}, LO4/N$e;-><init>(Ljava/lang/Class;)V

    .line 603
    .line 604
    .line 605
    goto :goto_9

    .line 606
    :cond_22
    instance-of v0, v1, Ljava/lang/Enum;

    .line 607
    .line 608
    if-eqz v0, :cond_23

    .line 609
    .line 610
    new-instance v0, LO4/N$c;

    .line 611
    .line 612
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 613
    .line 614
    .line 615
    move-result-object v2

    .line 616
    invoke-direct {v0, v2}, LO4/N$c;-><init>(Ljava/lang/Class;)V

    .line 617
    .line 618
    .line 619
    goto :goto_9

    .line 620
    :cond_23
    instance-of v0, v1, Ljava/io/Serializable;

    .line 621
    .line 622
    if-eqz v0, :cond_24

    .line 623
    .line 624
    new-instance v0, LO4/N$g;

    .line 625
    .line 626
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 627
    .line 628
    .line 629
    move-result-object v2

    .line 630
    invoke-direct {v0, v2}, LO4/N$g;-><init>(Ljava/lang/Class;)V

    .line 631
    .line 632
    .line 633
    goto :goto_9

    .line 634
    :cond_24
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 635
    .line 636
    new-instance v2, Ljava/lang/StringBuilder;

    .line 637
    .line 638
    const-string v3, "Object of type "

    .line 639
    .line 640
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 641
    .line 642
    .line 643
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 644
    .line 645
    .line 646
    move-result-object v1

    .line 647
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    const-string v1, " is not supported for navigation arguments."

    .line 655
    .line 656
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    move-result-object v1

    .line 663
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 664
    .line 665
    .line 666
    throw v0

    .line 667
    :cond_25
    move-object v0, v8

    .line 668
    :cond_26
    :goto_9
    new-instance v2, LO4/r;

    .line 669
    .line 670
    invoke-direct {v2, v0, v4, v1, v3}, LO4/r;-><init>(LO4/N;ZLjava/lang/Object;Z)V

    .line 671
    .line 672
    .line 673
    return-object v2
.end method


# virtual methods
.method public final a(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)LO4/G;
    .locals 27
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    const-string v6, "getName(...)"

    .line 15
    .line 16
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v6, v0, LO4/K;->b:LO4/T;

    .line 20
    .line 21
    invoke-virtual {v6, v5}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {v5}, LO4/S;->a()LO4/G;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    iget-object v6, v0, LO4/K;->a:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {v5, v6, v2}, LO4/G;->s(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 32
    .line 33
    .line 34
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    const/4 v8, 0x1

    .line 39
    add-int/2addr v7, v8

    .line 40
    :goto_0
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 41
    .line 42
    .line 43
    move-result v9

    .line 44
    if-eq v9, v8, :cond_1e

    .line 45
    .line 46
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 47
    .line 48
    .line 49
    move-result v10

    .line 50
    const/4 v11, 0x3

    .line 51
    if-ge v10, v7, :cond_0

    .line 52
    .line 53
    if-eq v9, v11, :cond_1e

    .line 54
    .line 55
    :cond_0
    const/4 v12, 0x2

    .line 56
    if-eq v9, v12, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    if-le v10, v7, :cond_2

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    const-string v10, "argument"

    .line 67
    .line 68
    invoke-virtual {v10, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v13

    .line 72
    sget-object v14, LP4/a;->b:[I

    .line 73
    .line 74
    const-string v15, "Arguments must have a name"

    .line 75
    .line 76
    const-string v12, "obtainAttributes(...)"

    .line 77
    .line 78
    iget-object v8, v5, LO4/G;->b:LR4/o;

    .line 79
    .line 80
    if-eqz v13, :cond_4

    .line 81
    .line 82
    invoke-virtual {v1, v2, v14}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    invoke-static {v9, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v9, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    if-eqz v10, :cond_3

    .line 94
    .line 95
    invoke-static {v9, v1, v3}, LO4/K;->c(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)LO4/r;

    .line 96
    .line 97
    .line 98
    move-result-object v11

    .line 99
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    iget-object v8, v8, LR4/o;->d:Ljava/util/LinkedHashMap;

    .line 103
    .line 104
    invoke-interface {v8, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    invoke-virtual {v9}, Landroid/content/res/TypedArray;->recycle()V

    .line 110
    .line 111
    .line 112
    :goto_1
    const/4 v8, 0x1

    .line 113
    goto :goto_0

    .line 114
    :cond_3
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 115
    .line 116
    invoke-direct {v0, v15}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw v0

    .line 120
    :cond_4
    const-string v13, "deepLink"

    .line 121
    .line 122
    invoke-virtual {v13, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v13

    .line 126
    if-eqz v13, :cond_f

    .line 127
    .line 128
    sget-object v9, LP4/a;->c:[I

    .line 129
    .line 130
    invoke-virtual {v1, v2, v9}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    invoke-static {v9, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v9, v11}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    const/4 v11, 0x1

    .line 142
    invoke-virtual {v9, v11}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    const/4 v11, 0x2

    .line 147
    invoke-virtual {v9, v11}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    if-eqz v10, :cond_5

    .line 152
    .line 153
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 154
    .line 155
    .line 156
    move-result v13

    .line 157
    if-nez v13, :cond_7

    .line 158
    .line 159
    :cond_5
    if-eqz v12, :cond_6

    .line 160
    .line 161
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 162
    .line 163
    .line 164
    move-result v13

    .line 165
    if-nez v13, :cond_7

    .line 166
    .line 167
    :cond_6
    if-eqz v11, :cond_e

    .line 168
    .line 169
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 170
    .line 171
    .line 172
    move-result v13

    .line 173
    if-eqz v13, :cond_e

    .line 174
    .line 175
    :cond_7
    const-string v13, "${applicationId}"

    .line 176
    .line 177
    const-string v14, "getPackageName(...)"

    .line 178
    .line 179
    if-eqz v10, :cond_8

    .line 180
    .line 181
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v15

    .line 185
    invoke-static {v15, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-static {v10, v13, v15}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    goto :goto_2

    .line 193
    :cond_8
    const/4 v10, 0x0

    .line 194
    :goto_2
    if-eqz v12, :cond_b

    .line 195
    .line 196
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 197
    .line 198
    .line 199
    move-result v15

    .line 200
    if-nez v15, :cond_9

    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_9
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v15

    .line 207
    invoke-static {v15, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v12, v13, v15}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v12

    .line 214
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 215
    .line 216
    .line 217
    move-result v15

    .line 218
    if-lez v15, :cond_a

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 222
    .line 223
    const-string v1, "The NavDeepLink cannot have an empty action."

    .line 224
    .line 225
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw v0

    .line 229
    :cond_b
    :goto_3
    const/4 v12, 0x0

    .line 230
    :goto_4
    if-eqz v11, :cond_c

    .line 231
    .line 232
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v15

    .line 236
    invoke-static {v15, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-static {v11, v13, v15}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v15

    .line 243
    goto :goto_5

    .line 244
    :cond_c
    const/4 v15, 0x0

    .line 245
    :goto_5
    new-instance v11, LO4/E;

    .line 246
    .line 247
    invoke-direct {v11, v10, v12, v15}, LO4/E;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    iget-object v12, v8, LR4/o;->d:Ljava/util/LinkedHashMap;

    .line 254
    .line 255
    new-instance v13, LR4/n;

    .line 256
    .line 257
    invoke-direct {v13, v11, v4}, LR4/n;-><init>(Ljava/lang/Object;I)V

    .line 258
    .line 259
    .line 260
    invoke-static {v12, v13}, LBi/e;->j(Ljava/util/Map;Loi/l;)Ljava/util/ArrayList;

    .line 261
    .line 262
    .line 263
    move-result-object v12

    .line 264
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 265
    .line 266
    .line 267
    move-result v13

    .line 268
    if-eqz v13, :cond_d

    .line 269
    .line 270
    iget-object v8, v8, LR4/o;->c:Ljava/util/ArrayList;

    .line 271
    .line 272
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    .line 277
    invoke-virtual {v9}, Landroid/content/res/TypedArray;->recycle()V

    .line 278
    .line 279
    .line 280
    goto/16 :goto_1

    .line 281
    .line 282
    :cond_d
    const-string v0, "Deep link "

    .line 283
    .line 284
    const-string v1, " can\'t be used to open destination "

    .line 285
    .line 286
    invoke-static {v0, v10, v1}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    iget-object v1, v8, LR4/o;->a:LO4/G;

    .line 291
    .line 292
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    const-string v1, ".\nFollowing required arguments are missing: "

    .line 296
    .line 297
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 308
    .line 309
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    throw v1

    .line 317
    :cond_e
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 318
    .line 319
    const-string v1, "Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType"

    .line 320
    .line 321
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    throw v0

    .line 325
    :cond_f
    const-string v8, "action"

    .line 326
    .line 327
    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v8

    .line 331
    if-eqz v8, :cond_1b

    .line 332
    .line 333
    sget-object v8, LP4/a;->a:[I

    .line 334
    .line 335
    invoke-virtual {v6, v2, v8, v4, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 336
    .line 337
    .line 338
    move-result-object v8

    .line 339
    invoke-virtual {v8, v4, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 340
    .line 341
    .line 342
    move-result v9

    .line 343
    const/4 v13, 0x1

    .line 344
    invoke-virtual {v8, v13, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 345
    .line 346
    .line 347
    move-result v11

    .line 348
    new-instance v13, LO4/q;

    .line 349
    .line 350
    invoke-direct {v13, v11}, LO4/q;-><init>(I)V

    .line 351
    .line 352
    .line 353
    const/4 v11, 0x4

    .line 354
    invoke-virtual {v8, v11, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 355
    .line 356
    .line 357
    move-result v18

    .line 358
    const/16 v11, 0xa

    .line 359
    .line 360
    invoke-virtual {v8, v11, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 361
    .line 362
    .line 363
    move-result v19

    .line 364
    const/4 v11, 0x7

    .line 365
    const/4 v4, -0x1

    .line 366
    invoke-virtual {v8, v11, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 367
    .line 368
    .line 369
    move-result v20

    .line 370
    const/16 v11, 0x8

    .line 371
    .line 372
    const/4 v4, 0x0

    .line 373
    invoke-virtual {v8, v11, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 374
    .line 375
    .line 376
    move-result v21

    .line 377
    const/16 v11, 0x9

    .line 378
    .line 379
    invoke-virtual {v8, v11, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 380
    .line 381
    .line 382
    move-result v22

    .line 383
    const/4 v4, -0x1

    .line 384
    const/4 v11, 0x2

    .line 385
    invoke-virtual {v8, v11, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 386
    .line 387
    .line 388
    move-result v23

    .line 389
    const/4 v11, 0x3

    .line 390
    invoke-virtual {v8, v11, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 391
    .line 392
    .line 393
    move-result v24

    .line 394
    const/4 v11, 0x5

    .line 395
    invoke-virtual {v8, v11, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 396
    .line 397
    .line 398
    move-result v25

    .line 399
    const/4 v11, 0x6

    .line 400
    invoke-virtual {v8, v11, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 401
    .line 402
    .line 403
    move-result v26

    .line 404
    new-instance v17, LO4/L;

    .line 405
    .line 406
    invoke-direct/range {v17 .. v26}, LO4/L;-><init>(ZZIZZIIII)V

    .line 407
    .line 408
    .line 409
    move-object/from16 v4, v17

    .line 410
    .line 411
    iput-object v4, v13, LO4/q;->b:LO4/L;

    .line 412
    .line 413
    const/4 v4, 0x0

    .line 414
    new-array v11, v4, [Lkotlin/Pair;

    .line 415
    .line 416
    invoke-static {v11, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v11

    .line 420
    check-cast v11, [Lkotlin/Pair;

    .line 421
    .line 422
    invoke-static {v11}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 423
    .line 424
    .line 425
    move-result-object v4

    .line 426
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 427
    .line 428
    .line 429
    move-result v11

    .line 430
    move-object/from16 v17, v6

    .line 431
    .line 432
    const/4 v6, 0x1

    .line 433
    add-int/2addr v11, v6

    .line 434
    move/from16 v16, v7

    .line 435
    .line 436
    :goto_6
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 437
    .line 438
    .line 439
    move-result v7

    .line 440
    if-eq v7, v6, :cond_16

    .line 441
    .line 442
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 443
    .line 444
    .line 445
    move-result v6

    .line 446
    move-object/from16 v19, v8

    .line 447
    .line 448
    if-ge v6, v11, :cond_10

    .line 449
    .line 450
    const/4 v8, 0x3

    .line 451
    if-eq v7, v8, :cond_17

    .line 452
    .line 453
    :cond_10
    const/4 v8, 0x2

    .line 454
    if-eq v7, v8, :cond_11

    .line 455
    .line 456
    :goto_7
    move-object/from16 v8, v19

    .line 457
    .line 458
    const/4 v6, 0x1

    .line 459
    goto :goto_6

    .line 460
    :cond_11
    if-le v6, v11, :cond_12

    .line 461
    .line 462
    goto :goto_7

    .line 463
    :cond_12
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v6

    .line 467
    invoke-virtual {v10, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    move-result v6

    .line 471
    if-eqz v6, :cond_14

    .line 472
    .line 473
    invoke-virtual {v1, v2, v14}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 474
    .line 475
    .line 476
    move-result-object v6

    .line 477
    invoke-static {v6, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    const/4 v7, 0x0

    .line 481
    invoke-virtual {v6, v7}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v8

    .line 485
    if-eqz v8, :cond_15

    .line 486
    .line 487
    invoke-static {v6, v1, v3}, LO4/K;->c(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)LO4/r;

    .line 488
    .line 489
    .line 490
    move-result-object v7

    .line 491
    iget-boolean v3, v7, LO4/r;->c:Z

    .line 492
    .line 493
    if-eqz v3, :cond_13

    .line 494
    .line 495
    if-eqz v3, :cond_13

    .line 496
    .line 497
    iget-object v3, v7, LO4/r;->d:Ljava/lang/Object;

    .line 498
    .line 499
    if-eqz v3, :cond_13

    .line 500
    .line 501
    iget-object v7, v7, LO4/r;->a:LO4/N;

    .line 502
    .line 503
    invoke-virtual {v7, v4, v8, v3}, LO4/N;->e(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 504
    .line 505
    .line 506
    :cond_13
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 507
    .line 508
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 509
    .line 510
    .line 511
    :cond_14
    move/from16 v3, p4

    .line 512
    .line 513
    goto :goto_7

    .line 514
    :cond_15
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 515
    .line 516
    invoke-direct {v0, v15}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    throw v0

    .line 520
    :cond_16
    move-object/from16 v19, v8

    .line 521
    .line 522
    :cond_17
    invoke-virtual {v4}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 523
    .line 524
    .line 525
    move-result v3

    .line 526
    if-nez v3, :cond_18

    .line 527
    .line 528
    iput-object v4, v13, LO4/q;->c:Landroid/os/Bundle;

    .line 529
    .line 530
    :cond_18
    instance-of v3, v5, LO4/b$a;

    .line 531
    .line 532
    if-nez v3, :cond_1a

    .line 533
    .line 534
    if-eqz v9, :cond_19

    .line 535
    .line 536
    iget-object v3, v5, LO4/G;->e:LF/c0;

    .line 537
    .line 538
    invoke-virtual {v3, v9, v13}, LF/c0;->g(ILjava/lang/Object;)V

    .line 539
    .line 540
    .line 541
    invoke-virtual/range {v19 .. v19}, Landroid/content/res/TypedArray;->recycle()V

    .line 542
    .line 543
    .line 544
    move/from16 v3, p4

    .line 545
    .line 546
    move/from16 v7, v16

    .line 547
    .line 548
    move-object/from16 v6, v17

    .line 549
    .line 550
    const/4 v4, 0x0

    .line 551
    goto/16 :goto_1

    .line 552
    .line 553
    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 554
    .line 555
    const-string v1, "Cannot have an action with actionId 0"

    .line 556
    .line 557
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    throw v0

    .line 561
    :cond_1a
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 562
    .line 563
    new-instance v1, Ljava/lang/StringBuilder;

    .line 564
    .line 565
    const-string v2, "Cannot add action "

    .line 566
    .line 567
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 568
    .line 569
    .line 570
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 571
    .line 572
    .line 573
    const-string v2, " to "

    .line 574
    .line 575
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 576
    .line 577
    .line 578
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 579
    .line 580
    .line 581
    const-string v2, " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions."

    .line 582
    .line 583
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 584
    .line 585
    .line 586
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 591
    .line 592
    .line 593
    throw v0

    .line 594
    :cond_1b
    move-object/from16 v17, v6

    .line 595
    .line 596
    move/from16 v16, v7

    .line 597
    .line 598
    const-string v3, "include"

    .line 599
    .line 600
    invoke-virtual {v3, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    move-result v3

    .line 604
    if-eqz v3, :cond_1d

    .line 605
    .line 606
    instance-of v3, v5, LO4/H;

    .line 607
    .line 608
    if-eqz v3, :cond_1d

    .line 609
    .line 610
    sget-object v3, LO4/V;->c:[I

    .line 611
    .line 612
    invoke-virtual {v1, v2, v3}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 613
    .line 614
    .line 615
    move-result-object v3

    .line 616
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    const/4 v4, 0x0

    .line 620
    invoke-virtual {v3, v4, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 621
    .line 622
    .line 623
    move-result v6

    .line 624
    move-object v7, v5

    .line 625
    check-cast v7, LO4/H;

    .line 626
    .line 627
    invoke-virtual {v0, v6}, LO4/K;->b(I)LO4/H;

    .line 628
    .line 629
    .line 630
    move-result-object v6

    .line 631
    iget-object v7, v7, LO4/H;->g:LR4/q;

    .line 632
    .line 633
    invoke-virtual {v7, v6}, LR4/q;->a(LO4/G;)V

    .line 634
    .line 635
    .line 636
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 637
    .line 638
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 639
    .line 640
    .line 641
    :cond_1c
    :goto_8
    move/from16 v3, p4

    .line 642
    .line 643
    move/from16 v7, v16

    .line 644
    .line 645
    move-object/from16 v6, v17

    .line 646
    .line 647
    goto/16 :goto_1

    .line 648
    .line 649
    :cond_1d
    const/4 v4, 0x0

    .line 650
    instance-of v3, v5, LO4/H;

    .line 651
    .line 652
    if-eqz v3, :cond_1c

    .line 653
    .line 654
    move-object v3, v5

    .line 655
    check-cast v3, LO4/H;

    .line 656
    .line 657
    invoke-virtual/range {p0 .. p4}, LO4/K;->a(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)LO4/G;

    .line 658
    .line 659
    .line 660
    move-result-object v6

    .line 661
    iget-object v3, v3, LO4/H;->g:LR4/q;

    .line 662
    .line 663
    invoke-virtual {v3, v6}, LR4/q;->a(LO4/G;)V

    .line 664
    .line 665
    .line 666
    goto :goto_8

    .line 667
    :cond_1e
    return-object v5
.end method

.method public final b(I)LO4/H;
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceType"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO4/K;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "getXml(...)"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    :cond_0
    :try_start_0
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x2

    .line 25
    if-eq v3, v4, :cond_1

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    if-ne v3, v5, :cond_0

    .line 29
    .line 30
    :cond_1
    if-ne v3, v4, :cond_3

    .line 31
    .line 32
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0, v1, v2, p1}, LO4/K;->a(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)LO4/G;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    instance-of v2, p0, LO4/H;

    .line 44
    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    check-cast p0, LO4/H;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :catchall_0
    move-exception p0

    .line 54
    goto :goto_1

    .line 55
    :catch_0
    move-exception p0

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :try_start_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v2, "Root element <"

    .line 63
    .line 64
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, "> did not inflate into a NavGraph"

    .line 71
    .line 72
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-direct {v2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v2

    .line 89
    :cond_3
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 90
    .line 91
    const-string v2, "No start tag found"

    .line 92
    .line 93
    invoke-direct {p0, v2}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    :goto_0
    :try_start_2
    new-instance v2, Ljava/lang/RuntimeException;

    .line 98
    .line 99
    new-instance v3, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    const-string v4, "Exception inflating "

    .line 105
    .line 106
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string p1, " line "

    .line 117
    .line 118
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-direct {v2, p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 133
    .line 134
    .line 135
    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 136
    :goto_1
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V

    .line 137
    .line 138
    .line 139
    throw p0
.end method
