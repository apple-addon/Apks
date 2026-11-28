.class public final Landroidx/paging/I$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/I$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/I$c$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/paging/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/H<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LNj/G;


# direct methods
.method public constructor <init>(Landroidx/paging/H;LNj/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/H<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "LNj/G;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/paging/I$c$a;->a:Landroidx/paging/H;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/paging/I$c$a;->b:LNj/G;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p1, Landroidx/paging/J;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/paging/J;

    .line 7
    .line 8
    iget v1, v0, Landroidx/paging/J;->l:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/J;->l:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/J;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/paging/J;-><init>(Landroidx/paging/I$c$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/paging/J;->j:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Landroidx/paging/J;->l:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    packed-switch v2, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :pswitch_0
    iget-object p0, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, LZj/a;

    .line 47
    .line 48
    iget-object v1, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, Landroidx/paging/N$a;

    .line 51
    .line 52
    iget-object v2, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v2, LNj/G;

    .line 55
    .line 56
    iget-object v0, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Landroidx/paging/H;

    .line 59
    .line 60
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_1b

    .line 64
    .line 65
    :pswitch_1
    iget-object p0, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p0, LT4/D;

    .line 68
    .line 69
    iget-object v2, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v2, LNj/G;

    .line 72
    .line 73
    iget-object v3, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v3, Landroidx/paging/H;

    .line 76
    .line 77
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_19

    .line 81
    .line 82
    :pswitch_2
    iget-object p0, v0, Landroidx/paging/J;->g:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p0, Landroidx/paging/H;

    .line 85
    .line 86
    iget-object v2, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v2, LT4/D;

    .line 89
    .line 90
    iget-object v3, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v3, LZj/a;

    .line 93
    .line 94
    iget-object v5, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v5, Landroidx/paging/N$a;

    .line 97
    .line 98
    iget-object v6, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v6, LT4/D;

    .line 101
    .line 102
    iget-object v7, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v7, LNj/G;

    .line 105
    .line 106
    iget-object v8, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v8, Landroidx/paging/H;

    .line 109
    .line 110
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    goto/16 :goto_17

    .line 114
    .line 115
    :pswitch_3
    iget-object p0, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p0, LZj/a;

    .line 118
    .line 119
    iget-object v2, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v2, LT4/D;

    .line 122
    .line 123
    iget-object v5, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v5, LNj/G;

    .line 126
    .line 127
    iget-object v6, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v6, Landroidx/paging/H;

    .line 130
    .line 131
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    .line 133
    .line 134
    goto/16 :goto_14

    .line 135
    .line 136
    :catchall_0
    move-exception p1

    .line 137
    goto/16 :goto_15

    .line 138
    .line 139
    :pswitch_4
    iget-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast p0, LZj/a;

    .line 142
    .line 143
    iget-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v2, Landroidx/paging/N$a;

    .line 146
    .line 147
    iget-object v5, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast v5, LT4/D;

    .line 150
    .line 151
    iget-object v6, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v6, LNj/G;

    .line 154
    .line 155
    iget-object v7, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v7, Landroidx/paging/H;

    .line 158
    .line 159
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    move-object p1, v5

    .line 163
    move-object v5, v6

    .line 164
    move-object v6, v7

    .line 165
    goto/16 :goto_13

    .line 166
    .line 167
    :pswitch_5
    iget-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast p0, LZj/a;

    .line 170
    .line 171
    iget-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v2, Landroidx/paging/N$a;

    .line 174
    .line 175
    iget-object v5, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v5, LNj/G;

    .line 178
    .line 179
    iget-object v6, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v6, Landroidx/paging/H;

    .line 182
    .line 183
    iget-object v7, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v7, Landroidx/paging/y;

    .line 186
    .line 187
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    goto/16 :goto_11

    .line 191
    .line 192
    :pswitch_6
    iget-object p0, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast p0, LT4/D;

    .line 195
    .line 196
    iget-object v2, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v2, LNj/G;

    .line 199
    .line 200
    iget-object v5, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v5, Landroidx/paging/H;

    .line 203
    .line 204
    iget-object v6, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v6, Landroidx/paging/y;

    .line 207
    .line 208
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    move-object v7, v6

    .line 212
    move-object v6, v5

    .line 213
    move-object v5, v2

    .line 214
    goto/16 :goto_10

    .line 215
    .line 216
    :pswitch_7
    iget-object p0, v0, Landroidx/paging/J;->h:Landroidx/paging/H;

    .line 217
    .line 218
    iget-object v2, v0, Landroidx/paging/J;->g:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v2, LT4/D;

    .line 221
    .line 222
    iget-object v5, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v5, LZj/a;

    .line 225
    .line 226
    iget-object v6, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast v6, Landroidx/paging/N$a;

    .line 229
    .line 230
    iget-object v7, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v7, LT4/D;

    .line 233
    .line 234
    iget-object v8, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 235
    .line 236
    check-cast v8, LNj/G;

    .line 237
    .line 238
    iget-object v9, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v9, Landroidx/paging/H;

    .line 241
    .line 242
    iget-object v10, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v10, Landroidx/paging/y;

    .line 245
    .line 246
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    goto/16 :goto_e

    .line 250
    .line 251
    :pswitch_8
    iget-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast p0, LZj/a;

    .line 254
    .line 255
    iget-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v2, LT4/D;

    .line 258
    .line 259
    iget-object v5, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v5, LNj/G;

    .line 262
    .line 263
    iget-object v6, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v6, Landroidx/paging/H;

    .line 266
    .line 267
    iget-object v7, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast v7, Landroidx/paging/y;

    .line 270
    .line 271
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 272
    .line 273
    .line 274
    goto/16 :goto_b

    .line 275
    .line 276
    :catchall_1
    move-exception p1

    .line 277
    goto/16 :goto_c

    .line 278
    .line 279
    :pswitch_9
    iget-object p0, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 280
    .line 281
    check-cast p0, LZj/a;

    .line 282
    .line 283
    iget-object v2, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast v2, Landroidx/paging/N$a;

    .line 286
    .line 287
    iget-object v5, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 288
    .line 289
    check-cast v5, LT4/D;

    .line 290
    .line 291
    iget-object v6, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 292
    .line 293
    check-cast v6, LNj/G;

    .line 294
    .line 295
    iget-object v7, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 296
    .line 297
    check-cast v7, Landroidx/paging/H;

    .line 298
    .line 299
    iget-object v8, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast v8, Landroidx/paging/y;

    .line 302
    .line 303
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    move-object p1, v5

    .line 307
    move-object v5, v6

    .line 308
    move-object v6, v7

    .line 309
    move-object v7, v8

    .line 310
    goto/16 :goto_a

    .line 311
    .line 312
    :pswitch_a
    iget-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 313
    .line 314
    check-cast p0, LZj/a;

    .line 315
    .line 316
    iget-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 317
    .line 318
    check-cast v2, Landroidx/paging/N$a;

    .line 319
    .line 320
    iget-object v5, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v5, LNj/G;

    .line 323
    .line 324
    iget-object v6, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 325
    .line 326
    check-cast v6, Landroidx/paging/H;

    .line 327
    .line 328
    iget-object v7, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast v7, Landroidx/paging/y;

    .line 331
    .line 332
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    goto/16 :goto_8

    .line 336
    .line 337
    :pswitch_b
    iget-object p0, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 338
    .line 339
    check-cast p0, LT4/D;

    .line 340
    .line 341
    iget-object v2, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 342
    .line 343
    check-cast v2, LNj/G;

    .line 344
    .line 345
    iget-object v5, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 346
    .line 347
    check-cast v5, Landroidx/paging/H;

    .line 348
    .line 349
    iget-object v6, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 350
    .line 351
    check-cast v6, Landroidx/paging/y;

    .line 352
    .line 353
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    move-object v7, v6

    .line 357
    move-object v6, v5

    .line 358
    move-object v5, v2

    .line 359
    goto/16 :goto_7

    .line 360
    .line 361
    :pswitch_c
    iget-object p0, v0, Landroidx/paging/J;->h:Landroidx/paging/H;

    .line 362
    .line 363
    iget-object v2, v0, Landroidx/paging/J;->g:Ljava/lang/Object;

    .line 364
    .line 365
    check-cast v2, LT4/D;

    .line 366
    .line 367
    iget-object v5, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 368
    .line 369
    check-cast v5, LZj/a;

    .line 370
    .line 371
    iget-object v6, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 372
    .line 373
    check-cast v6, Landroidx/paging/N$a;

    .line 374
    .line 375
    iget-object v7, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 376
    .line 377
    check-cast v7, LT4/D;

    .line 378
    .line 379
    iget-object v8, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast v8, LNj/G;

    .line 382
    .line 383
    iget-object v9, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 384
    .line 385
    check-cast v9, Landroidx/paging/H;

    .line 386
    .line 387
    iget-object v10, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 388
    .line 389
    check-cast v10, Landroidx/paging/y;

    .line 390
    .line 391
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    goto/16 :goto_5

    .line 395
    .line 396
    :pswitch_d
    iget-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 397
    .line 398
    check-cast p0, LZj/a;

    .line 399
    .line 400
    iget-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 401
    .line 402
    check-cast v2, LT4/D;

    .line 403
    .line 404
    iget-object v5, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 405
    .line 406
    check-cast v5, LNj/G;

    .line 407
    .line 408
    iget-object v6, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 409
    .line 410
    check-cast v6, Landroidx/paging/H;

    .line 411
    .line 412
    iget-object v7, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 413
    .line 414
    check-cast v7, Landroidx/paging/y;

    .line 415
    .line 416
    :try_start_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 417
    .line 418
    .line 419
    goto :goto_1

    .line 420
    :catchall_2
    move-exception p1

    .line 421
    goto :goto_2

    .line 422
    :pswitch_e
    iget-object p0, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 423
    .line 424
    check-cast p0, LZj/a;

    .line 425
    .line 426
    iget-object v2, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 427
    .line 428
    check-cast v2, Landroidx/paging/N$a;

    .line 429
    .line 430
    iget-object v5, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 431
    .line 432
    check-cast v5, LT4/D;

    .line 433
    .line 434
    iget-object v6, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 435
    .line 436
    check-cast v6, LNj/G;

    .line 437
    .line 438
    iget-object v7, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 439
    .line 440
    check-cast v7, Landroidx/paging/H;

    .line 441
    .line 442
    iget-object v8, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 443
    .line 444
    check-cast v8, Landroidx/paging/y;

    .line 445
    .line 446
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 447
    .line 448
    .line 449
    :try_start_3
    iget-object p1, v2, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 450
    .line 451
    iput-object v8, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 452
    .line 453
    iput-object v7, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 454
    .line 455
    iput-object v6, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 456
    .line 457
    iput-object v5, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 458
    .line 459
    iput-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 460
    .line 461
    iput-object v4, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 462
    .line 463
    const/4 v2, 0x3

    .line 464
    iput v2, v0, Landroidx/paging/J;->l:I

    .line 465
    .line 466
    invoke-virtual {v7, p1, v5, v0}, Landroidx/paging/H;->j(Landroidx/paging/N;LT4/D;Lgi/c;)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object p1

    .line 470
    if-ne p1, v1, :cond_1

    .line 471
    .line 472
    goto/16 :goto_1a

    .line 473
    .line 474
    :cond_1
    move-object v2, v5

    .line 475
    move-object v5, v6

    .line 476
    move-object v6, v7

    .line 477
    move-object v7, v8

    .line 478
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 479
    .line 480
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    move-object v8, v5

    .line 484
    move-object p0, v6

    .line 485
    move-object v10, v7

    .line 486
    goto/16 :goto_4

    .line 487
    .line 488
    :goto_2
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 489
    .line 490
    .line 491
    throw p1

    .line 492
    :pswitch_f
    iget-object p0, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 493
    .line 494
    check-cast p0, LZj/a;

    .line 495
    .line 496
    iget-object v2, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 497
    .line 498
    check-cast v2, Landroidx/paging/H;

    .line 499
    .line 500
    iget-object v5, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 501
    .line 502
    check-cast v5, Landroidx/paging/N$a;

    .line 503
    .line 504
    iget-object v6, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 505
    .line 506
    check-cast v6, Landroidx/paging/I$c$a;

    .line 507
    .line 508
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 509
    .line 510
    .line 511
    goto :goto_3

    .line 512
    :pswitch_10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 513
    .line 514
    .line 515
    iget-object v2, p0, Landroidx/paging/I$c$a;->a:Landroidx/paging/H;

    .line 516
    .line 517
    iget-object v5, v2, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 518
    .line 519
    iget-object p1, v5, Landroidx/paging/N$a;->a:LZj/c;

    .line 520
    .line 521
    iput-object p0, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 522
    .line 523
    iput-object v5, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 524
    .line 525
    iput-object v2, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 526
    .line 527
    iput-object p1, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 528
    .line 529
    iput v3, v0, Landroidx/paging/J;->l:I

    .line 530
    .line 531
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v6

    .line 535
    if-ne v6, v1, :cond_2

    .line 536
    .line 537
    goto/16 :goto_1a

    .line 538
    .line 539
    :cond_2
    move-object v6, p0

    .line 540
    move-object p0, p1

    .line 541
    :goto_3
    :try_start_4
    iget-object p1, v5, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 542
    .line 543
    iget-object v5, p1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 544
    .line 545
    invoke-virtual {v5}, Landroidx/paging/B;->d()Landroidx/paging/y;

    .line 546
    .line 547
    .line 548
    move-result-object v5

    .line 549
    iget-object v2, v2, Landroidx/paging/H;->e:Landroidx/paging/m;

    .line 550
    .line 551
    iget-object v2, v2, Landroidx/paging/m;->a:Landroidx/paging/m$b;

    .line 552
    .line 553
    iget-object v2, v2, Landroidx/paging/m$b;->c:Landroidx/paging/o0$a;

    .line 554
    .line 555
    invoke-virtual {p1, v2}, Landroidx/paging/N;->a(Landroidx/paging/o0$a;)Landroidx/paging/d0;

    .line 556
    .line 557
    .line 558
    move-result-object p1

    .line 559
    new-instance v2, Lkotlin/Pair;

    .line 560
    .line 561
    invoke-direct {v2, v5, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_9

    .line 562
    .line 563
    .line 564
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object p0

    .line 571
    check-cast p0, Landroidx/paging/y;

    .line 572
    .line 573
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object p1

    .line 577
    check-cast p1, Landroidx/paging/d0;

    .line 578
    .line 579
    iget-object p1, v6, Landroidx/paging/I$c$a;->a:Landroidx/paging/H;

    .line 580
    .line 581
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 582
    .line 583
    .line 584
    sget-object p1, LT4/D;->REFRESH:LT4/D;

    .line 585
    .line 586
    iget-object v2, p0, Landroidx/paging/y;->a:Landroidx/paging/x;

    .line 587
    .line 588
    instance-of v2, v2, Landroidx/paging/x$a;

    .line 589
    .line 590
    iget-object v5, v6, Landroidx/paging/I$c$a;->a:Landroidx/paging/H;

    .line 591
    .line 592
    iget-object v6, v6, Landroidx/paging/I$c$a;->b:LNj/G;

    .line 593
    .line 594
    if-eqz v2, :cond_8

    .line 595
    .line 596
    move-object v10, p0

    .line 597
    move-object v2, p1

    .line 598
    move-object p0, v5

    .line 599
    move-object v8, v6

    .line 600
    :goto_4
    sget-object p1, Landroidx/paging/I$c$a$a;->a:[I

    .line 601
    .line 602
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 603
    .line 604
    .line 605
    move-result v5

    .line 606
    aget p1, p1, v5

    .line 607
    .line 608
    if-ne p1, v3, :cond_3

    .line 609
    .line 610
    move-object p1, p0

    .line 611
    move-object v6, v2

    .line 612
    move-object v5, v4

    .line 613
    goto :goto_6

    .line 614
    :cond_3
    iget-object v6, p0, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 615
    .line 616
    iget-object v5, v6, Landroidx/paging/N$a;->a:LZj/c;

    .line 617
    .line 618
    iput-object v10, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 619
    .line 620
    iput-object p0, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 621
    .line 622
    iput-object v8, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 623
    .line 624
    iput-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 625
    .line 626
    iput-object v6, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 627
    .line 628
    iput-object v5, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 629
    .line 630
    iput-object v2, v0, Landroidx/paging/J;->g:Ljava/lang/Object;

    .line 631
    .line 632
    iput-object p0, v0, Landroidx/paging/J;->h:Landroidx/paging/H;

    .line 633
    .line 634
    const/4 p1, 0x4

    .line 635
    iput p1, v0, Landroidx/paging/J;->l:I

    .line 636
    .line 637
    invoke-virtual {v5, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 638
    .line 639
    .line 640
    move-result-object p1

    .line 641
    if-ne p1, v1, :cond_4

    .line 642
    .line 643
    goto/16 :goto_1a

    .line 644
    .line 645
    :cond_4
    move-object v9, p0

    .line 646
    move-object v7, v2

    .line 647
    :goto_5
    :try_start_5
    iget-object p1, v6, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 648
    .line 649
    iget-object p1, p1, Landroidx/paging/N;->k:Ljava/util/LinkedHashMap;

    .line 650
    .line 651
    invoke-virtual {p1, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    move-result-object p1

    .line 655
    check-cast p1, Landroidx/paging/o0;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 656
    .line 657
    invoke-interface {v5, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 658
    .line 659
    .line 660
    move-object v5, p1

    .line 661
    move-object v6, v2

    .line 662
    move-object v2, v7

    .line 663
    move-object p1, p0

    .line 664
    move-object p0, v9

    .line 665
    :goto_6
    iput-object v10, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 666
    .line 667
    iput-object p0, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 668
    .line 669
    iput-object v8, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 670
    .line 671
    iput-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 672
    .line 673
    iput-object v4, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 674
    .line 675
    iput-object v4, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 676
    .line 677
    iput-object v4, v0, Landroidx/paging/J;->g:Ljava/lang/Object;

    .line 678
    .line 679
    iput-object v4, v0, Landroidx/paging/J;->h:Landroidx/paging/H;

    .line 680
    .line 681
    const/4 v7, 0x5

    .line 682
    iput v7, v0, Landroidx/paging/J;->l:I

    .line 683
    .line 684
    invoke-static {p1, v6, v5, v0}, Landroidx/paging/H;->c(Landroidx/paging/H;LT4/D;Landroidx/paging/o0;Landroidx/paging/J;)Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object p1

    .line 688
    if-ne p1, v1, :cond_5

    .line 689
    .line 690
    goto/16 :goto_1a

    .line 691
    .line 692
    :cond_5
    move-object v6, p0

    .line 693
    move-object p0, v2

    .line 694
    move-object v5, v8

    .line 695
    move-object v7, v10

    .line 696
    :goto_7
    sget-object p1, LT4/D;->REFRESH:LT4/D;

    .line 697
    .line 698
    if-ne p0, p1, :cond_7

    .line 699
    .line 700
    iget-object v2, v6, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 701
    .line 702
    iget-object p0, v2, Landroidx/paging/N$a;->a:LZj/c;

    .line 703
    .line 704
    iput-object v7, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 705
    .line 706
    iput-object v6, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 707
    .line 708
    iput-object v5, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 709
    .line 710
    iput-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 711
    .line 712
    iput-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 713
    .line 714
    const/4 p1, 0x6

    .line 715
    iput p1, v0, Landroidx/paging/J;->l:I

    .line 716
    .line 717
    invoke-virtual {p0, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object p1

    .line 721
    if-ne p1, v1, :cond_6

    .line 722
    .line 723
    goto/16 :goto_1a

    .line 724
    .line 725
    :cond_6
    :goto_8
    :try_start_6
    iget-object p1, v2, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 726
    .line 727
    iget-object p1, p1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 728
    .line 729
    sget-object v2, LT4/D;->REFRESH:LT4/D;

    .line 730
    .line 731
    invoke-virtual {p1, v2}, Landroidx/paging/B;->a(LT4/D;)Landroidx/paging/x;

    .line 732
    .line 733
    .line 734
    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 735
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 736
    .line 737
    .line 738
    instance-of p0, p1, Landroidx/paging/x$a;

    .line 739
    .line 740
    if-nez p0, :cond_7

    .line 741
    .line 742
    invoke-static {v6, v5}, Landroidx/paging/H;->d(Landroidx/paging/H;LNj/G;)V

    .line 743
    .line 744
    .line 745
    :cond_7
    move-object p0, v6

    .line 746
    move-object v6, v5

    .line 747
    move-object v5, p0

    .line 748
    move-object p0, v7

    .line 749
    goto :goto_9

    .line 750
    :catchall_3
    move-exception p1

    .line 751
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 752
    .line 753
    .line 754
    throw p1

    .line 755
    :catchall_4
    move-exception p0

    .line 756
    invoke-interface {v5, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 757
    .line 758
    .line 759
    throw p0

    .line 760
    :cond_8
    :goto_9
    sget-object p1, LT4/D;->PREPEND:LT4/D;

    .line 761
    .line 762
    iget-object v2, p0, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 763
    .line 764
    instance-of v2, v2, Landroidx/paging/x$a;

    .line 765
    .line 766
    if-eqz v2, :cond_11

    .line 767
    .line 768
    sget-object v2, LT4/D;->REFRESH:LT4/D;

    .line 769
    .line 770
    if-eq p1, v2, :cond_b

    .line 771
    .line 772
    iget-object v2, v5, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 773
    .line 774
    iget-object v7, v2, Landroidx/paging/N$a;->a:LZj/c;

    .line 775
    .line 776
    iput-object p0, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 777
    .line 778
    iput-object v5, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 779
    .line 780
    iput-object v6, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 781
    .line 782
    iput-object p1, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 783
    .line 784
    iput-object v2, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 785
    .line 786
    iput-object v7, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 787
    .line 788
    const/4 v8, 0x7

    .line 789
    iput v8, v0, Landroidx/paging/J;->l:I

    .line 790
    .line 791
    invoke-virtual {v7, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 792
    .line 793
    .line 794
    move-result-object v8

    .line 795
    if-ne v8, v1, :cond_9

    .line 796
    .line 797
    goto/16 :goto_1a

    .line 798
    .line 799
    :cond_9
    move-object v11, v7

    .line 800
    move-object v7, p0

    .line 801
    move-object p0, v11

    .line 802
    move-object v11, v6

    .line 803
    move-object v6, v5

    .line 804
    move-object v5, v11

    .line 805
    :goto_a
    :try_start_7
    iget-object v2, v2, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 806
    .line 807
    iput-object v7, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 808
    .line 809
    iput-object v6, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 810
    .line 811
    iput-object v5, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 812
    .line 813
    iput-object p1, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 814
    .line 815
    iput-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 816
    .line 817
    iput-object v4, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 818
    .line 819
    const/16 v8, 0x8

    .line 820
    .line 821
    iput v8, v0, Landroidx/paging/J;->l:I

    .line 822
    .line 823
    invoke-virtual {v6, v2, p1, v0}, Landroidx/paging/H;->j(Landroidx/paging/N;LT4/D;Lgi/c;)Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    move-result-object v2

    .line 827
    if-ne v2, v1, :cond_a

    .line 828
    .line 829
    goto/16 :goto_1a

    .line 830
    .line 831
    :cond_a
    move-object v2, p1

    .line 832
    :goto_b
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 833
    .line 834
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 835
    .line 836
    .line 837
    move-object v8, v5

    .line 838
    move-object p0, v6

    .line 839
    move-object v10, v7

    .line 840
    goto :goto_d

    .line 841
    :goto_c
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 842
    .line 843
    .line 844
    throw p1

    .line 845
    :cond_b
    move-object v10, p0

    .line 846
    move-object v2, p1

    .line 847
    move-object p0, v5

    .line 848
    move-object v8, v6

    .line 849
    :goto_d
    sget-object p1, Landroidx/paging/I$c$a$a;->a:[I

    .line 850
    .line 851
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 852
    .line 853
    .line 854
    move-result v5

    .line 855
    aget p1, p1, v5

    .line 856
    .line 857
    if-ne p1, v3, :cond_c

    .line 858
    .line 859
    move-object p1, p0

    .line 860
    move-object v6, v2

    .line 861
    move-object v5, v4

    .line 862
    goto :goto_f

    .line 863
    :cond_c
    iget-object v6, p0, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 864
    .line 865
    iget-object v5, v6, Landroidx/paging/N$a;->a:LZj/c;

    .line 866
    .line 867
    iput-object v10, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 868
    .line 869
    iput-object p0, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 870
    .line 871
    iput-object v8, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 872
    .line 873
    iput-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 874
    .line 875
    iput-object v6, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 876
    .line 877
    iput-object v5, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 878
    .line 879
    iput-object v2, v0, Landroidx/paging/J;->g:Ljava/lang/Object;

    .line 880
    .line 881
    iput-object p0, v0, Landroidx/paging/J;->h:Landroidx/paging/H;

    .line 882
    .line 883
    const/16 p1, 0x9

    .line 884
    .line 885
    iput p1, v0, Landroidx/paging/J;->l:I

    .line 886
    .line 887
    invoke-virtual {v5, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object p1

    .line 891
    if-ne p1, v1, :cond_d

    .line 892
    .line 893
    goto/16 :goto_1a

    .line 894
    .line 895
    :cond_d
    move-object v9, p0

    .line 896
    move-object v7, v2

    .line 897
    :goto_e
    :try_start_8
    iget-object p1, v6, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 898
    .line 899
    iget-object p1, p1, Landroidx/paging/N;->k:Ljava/util/LinkedHashMap;

    .line 900
    .line 901
    invoke-virtual {p1, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 902
    .line 903
    .line 904
    move-result-object p1

    .line 905
    check-cast p1, Landroidx/paging/o0;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 906
    .line 907
    invoke-interface {v5, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 908
    .line 909
    .line 910
    move-object v5, p1

    .line 911
    move-object v6, v2

    .line 912
    move-object v2, v7

    .line 913
    move-object p1, p0

    .line 914
    move-object p0, v9

    .line 915
    :goto_f
    iput-object v10, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 916
    .line 917
    iput-object p0, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 918
    .line 919
    iput-object v8, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 920
    .line 921
    iput-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 922
    .line 923
    iput-object v4, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 924
    .line 925
    iput-object v4, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 926
    .line 927
    iput-object v4, v0, Landroidx/paging/J;->g:Ljava/lang/Object;

    .line 928
    .line 929
    iput-object v4, v0, Landroidx/paging/J;->h:Landroidx/paging/H;

    .line 930
    .line 931
    const/16 v7, 0xa

    .line 932
    .line 933
    iput v7, v0, Landroidx/paging/J;->l:I

    .line 934
    .line 935
    invoke-static {p1, v6, v5, v0}, Landroidx/paging/H;->c(Landroidx/paging/H;LT4/D;Landroidx/paging/o0;Landroidx/paging/J;)Ljava/lang/Object;

    .line 936
    .line 937
    .line 938
    move-result-object p1

    .line 939
    if-ne p1, v1, :cond_e

    .line 940
    .line 941
    goto/16 :goto_1a

    .line 942
    .line 943
    :cond_e
    move-object v6, p0

    .line 944
    move-object p0, v2

    .line 945
    move-object v5, v8

    .line 946
    move-object v7, v10

    .line 947
    :goto_10
    sget-object p1, LT4/D;->REFRESH:LT4/D;

    .line 948
    .line 949
    if-ne p0, p1, :cond_10

    .line 950
    .line 951
    iget-object v2, v6, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 952
    .line 953
    iget-object p0, v2, Landroidx/paging/N$a;->a:LZj/c;

    .line 954
    .line 955
    iput-object v7, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 956
    .line 957
    iput-object v6, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 958
    .line 959
    iput-object v5, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 960
    .line 961
    iput-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 962
    .line 963
    iput-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 964
    .line 965
    const/16 p1, 0xb

    .line 966
    .line 967
    iput p1, v0, Landroidx/paging/J;->l:I

    .line 968
    .line 969
    invoke-virtual {p0, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 970
    .line 971
    .line 972
    move-result-object p1

    .line 973
    if-ne p1, v1, :cond_f

    .line 974
    .line 975
    goto/16 :goto_1a

    .line 976
    .line 977
    :cond_f
    :goto_11
    :try_start_9
    iget-object p1, v2, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 978
    .line 979
    iget-object p1, p1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 980
    .line 981
    sget-object v2, LT4/D;->REFRESH:LT4/D;

    .line 982
    .line 983
    invoke-virtual {p1, v2}, Landroidx/paging/B;->a(LT4/D;)Landroidx/paging/x;

    .line 984
    .line 985
    .line 986
    move-result-object p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 987
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 988
    .line 989
    .line 990
    instance-of p0, p1, Landroidx/paging/x$a;

    .line 991
    .line 992
    if-nez p0, :cond_10

    .line 993
    .line 994
    invoke-static {v6, v5}, Landroidx/paging/H;->d(Landroidx/paging/H;LNj/G;)V

    .line 995
    .line 996
    .line 997
    :cond_10
    move-object p0, v6

    .line 998
    move-object v6, v5

    .line 999
    move-object v5, p0

    .line 1000
    move-object p0, v7

    .line 1001
    goto :goto_12

    .line 1002
    :catchall_5
    move-exception p1

    .line 1003
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1004
    .line 1005
    .line 1006
    throw p1

    .line 1007
    :catchall_6
    move-exception p0

    .line 1008
    invoke-interface {v5, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1009
    .line 1010
    .line 1011
    throw p0

    .line 1012
    :cond_11
    :goto_12
    sget-object p1, LT4/D;->APPEND:LT4/D;

    .line 1013
    .line 1014
    iget-object p0, p0, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 1015
    .line 1016
    instance-of p0, p0, Landroidx/paging/x$a;

    .line 1017
    .line 1018
    if-eqz p0, :cond_19

    .line 1019
    .line 1020
    sget-object p0, LT4/D;->REFRESH:LT4/D;

    .line 1021
    .line 1022
    if-eq p1, p0, :cond_14

    .line 1023
    .line 1024
    iget-object v2, v5, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 1025
    .line 1026
    iget-object p0, v2, Landroidx/paging/N$a;->a:LZj/c;

    .line 1027
    .line 1028
    iput-object v5, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 1029
    .line 1030
    iput-object v6, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 1031
    .line 1032
    iput-object p1, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 1033
    .line 1034
    iput-object v2, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 1035
    .line 1036
    iput-object p0, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 1037
    .line 1038
    const/16 v7, 0xc

    .line 1039
    .line 1040
    iput v7, v0, Landroidx/paging/J;->l:I

    .line 1041
    .line 1042
    invoke-virtual {p0, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v7

    .line 1046
    if-ne v7, v1, :cond_12

    .line 1047
    .line 1048
    goto/16 :goto_1a

    .line 1049
    .line 1050
    :cond_12
    move-object v11, v6

    .line 1051
    move-object v6, v5

    .line 1052
    move-object v5, v11

    .line 1053
    :goto_13
    :try_start_a
    iget-object v2, v2, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 1054
    .line 1055
    iput-object v6, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 1056
    .line 1057
    iput-object v5, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 1058
    .line 1059
    iput-object p1, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 1060
    .line 1061
    iput-object p0, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 1062
    .line 1063
    iput-object v4, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 1064
    .line 1065
    const/16 v7, 0xd

    .line 1066
    .line 1067
    iput v7, v0, Landroidx/paging/J;->l:I

    .line 1068
    .line 1069
    invoke-virtual {v6, v2, p1, v0}, Landroidx/paging/H;->j(Landroidx/paging/N;LT4/D;Lgi/c;)Ljava/lang/Object;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v2

    .line 1073
    if-ne v2, v1, :cond_13

    .line 1074
    .line 1075
    goto/16 :goto_1a

    .line 1076
    .line 1077
    :cond_13
    move-object v2, p1

    .line 1078
    :goto_14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 1079
    .line 1080
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1081
    .line 1082
    .line 1083
    move-object v7, v5

    .line 1084
    move-object p0, v6

    .line 1085
    goto :goto_16

    .line 1086
    :goto_15
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1087
    .line 1088
    .line 1089
    throw p1

    .line 1090
    :cond_14
    move-object v2, p1

    .line 1091
    move-object p0, v5

    .line 1092
    move-object v7, v6

    .line 1093
    :goto_16
    sget-object p1, Landroidx/paging/I$c$a$a;->a:[I

    .line 1094
    .line 1095
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 1096
    .line 1097
    .line 1098
    move-result v5

    .line 1099
    aget p1, p1, v5

    .line 1100
    .line 1101
    if-ne p1, v3, :cond_15

    .line 1102
    .line 1103
    move-object p1, p0

    .line 1104
    move-object v5, v2

    .line 1105
    move-object v3, v4

    .line 1106
    goto :goto_18

    .line 1107
    :cond_15
    iget-object v5, p0, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 1108
    .line 1109
    iget-object v3, v5, Landroidx/paging/N$a;->a:LZj/c;

    .line 1110
    .line 1111
    iput-object p0, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 1112
    .line 1113
    iput-object v7, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 1114
    .line 1115
    iput-object v2, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 1116
    .line 1117
    iput-object v5, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 1118
    .line 1119
    iput-object v3, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 1120
    .line 1121
    iput-object v2, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 1122
    .line 1123
    iput-object p0, v0, Landroidx/paging/J;->g:Ljava/lang/Object;

    .line 1124
    .line 1125
    const/16 p1, 0xe

    .line 1126
    .line 1127
    iput p1, v0, Landroidx/paging/J;->l:I

    .line 1128
    .line 1129
    invoke-virtual {v3, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1130
    .line 1131
    .line 1132
    move-result-object p1

    .line 1133
    if-ne p1, v1, :cond_16

    .line 1134
    .line 1135
    goto :goto_1a

    .line 1136
    :cond_16
    move-object v8, p0

    .line 1137
    move-object v6, v2

    .line 1138
    :goto_17
    :try_start_b
    iget-object p1, v5, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 1139
    .line 1140
    iget-object p1, p1, Landroidx/paging/N;->k:Ljava/util/LinkedHashMap;

    .line 1141
    .line 1142
    invoke-virtual {p1, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1143
    .line 1144
    .line 1145
    move-result-object p1

    .line 1146
    check-cast p1, Landroidx/paging/o0;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 1147
    .line 1148
    invoke-interface {v3, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1149
    .line 1150
    .line 1151
    move-object v3, p1

    .line 1152
    move-object v5, v2

    .line 1153
    move-object v2, v6

    .line 1154
    move-object p1, p0

    .line 1155
    move-object p0, v8

    .line 1156
    :goto_18
    iput-object p0, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 1157
    .line 1158
    iput-object v7, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 1159
    .line 1160
    iput-object v2, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 1161
    .line 1162
    iput-object v4, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 1163
    .line 1164
    iput-object v4, v0, Landroidx/paging/J;->e:Ljava/lang/Object;

    .line 1165
    .line 1166
    iput-object v4, v0, Landroidx/paging/J;->f:Ljava/lang/Object;

    .line 1167
    .line 1168
    iput-object v4, v0, Landroidx/paging/J;->g:Ljava/lang/Object;

    .line 1169
    .line 1170
    const/16 v6, 0xf

    .line 1171
    .line 1172
    iput v6, v0, Landroidx/paging/J;->l:I

    .line 1173
    .line 1174
    invoke-static {p1, v5, v3, v0}, Landroidx/paging/H;->c(Landroidx/paging/H;LT4/D;Landroidx/paging/o0;Landroidx/paging/J;)Ljava/lang/Object;

    .line 1175
    .line 1176
    .line 1177
    move-result-object p1

    .line 1178
    if-ne p1, v1, :cond_17

    .line 1179
    .line 1180
    goto :goto_1a

    .line 1181
    :cond_17
    move-object v3, p0

    .line 1182
    move-object p0, v2

    .line 1183
    move-object v2, v7

    .line 1184
    :goto_19
    sget-object p1, LT4/D;->REFRESH:LT4/D;

    .line 1185
    .line 1186
    if-ne p0, p1, :cond_19

    .line 1187
    .line 1188
    iget-object p0, v3, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 1189
    .line 1190
    iget-object p1, p0, Landroidx/paging/N$a;->a:LZj/c;

    .line 1191
    .line 1192
    iput-object v3, v0, Landroidx/paging/J;->a:Ljava/lang/Object;

    .line 1193
    .line 1194
    iput-object v2, v0, Landroidx/paging/J;->b:Ljava/lang/Object;

    .line 1195
    .line 1196
    iput-object p0, v0, Landroidx/paging/J;->c:Ljava/lang/Object;

    .line 1197
    .line 1198
    iput-object p1, v0, Landroidx/paging/J;->d:Ljava/lang/Object;

    .line 1199
    .line 1200
    const/16 v5, 0x10

    .line 1201
    .line 1202
    iput v5, v0, Landroidx/paging/J;->l:I

    .line 1203
    .line 1204
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v0

    .line 1208
    if-ne v0, v1, :cond_18

    .line 1209
    .line 1210
    :goto_1a
    return-object v1

    .line 1211
    :cond_18
    move-object v1, p0

    .line 1212
    move-object p0, p1

    .line 1213
    move-object v0, v3

    .line 1214
    :goto_1b
    :try_start_c
    iget-object p1, v1, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 1215
    .line 1216
    iget-object p1, p1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 1217
    .line 1218
    sget-object v1, LT4/D;->REFRESH:LT4/D;

    .line 1219
    .line 1220
    invoke-virtual {p1, v1}, Landroidx/paging/B;->a(LT4/D;)Landroidx/paging/x;

    .line 1221
    .line 1222
    .line 1223
    move-result-object p1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 1224
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1225
    .line 1226
    .line 1227
    instance-of p0, p1, Landroidx/paging/x$a;

    .line 1228
    .line 1229
    if-nez p0, :cond_19

    .line 1230
    .line 1231
    invoke-static {v0, v2}, Landroidx/paging/H;->d(Landroidx/paging/H;LNj/G;)V

    .line 1232
    .line 1233
    .line 1234
    goto :goto_1c

    .line 1235
    :catchall_7
    move-exception p1

    .line 1236
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1237
    .line 1238
    .line 1239
    throw p1

    .line 1240
    :catchall_8
    move-exception p0

    .line 1241
    invoke-interface {v3, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1242
    .line 1243
    .line 1244
    throw p0

    .line 1245
    :cond_19
    :goto_1c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1246
    .line 1247
    return-object p0

    .line 1248
    :catchall_9
    move-exception p1

    .line 1249
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1250
    .line 1251
    .line 1252
    throw p1

    .line 1253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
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

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Landroidx/paging/I$c$a;->c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
