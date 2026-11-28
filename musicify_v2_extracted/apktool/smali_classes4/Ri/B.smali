.class public final LRi/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LRi/B;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRi/B;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LRi/B;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, LRi/B;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LVi/Z$a$a;

    .line 7
    .line 8
    const-string v0, "$this$function"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, LVi/Q;->a:LVi/h;

    .line 14
    .line 15
    filled-new-array {v0}, [LVi/h;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, LRi/B;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, LVi/Q;->b:LVi/h;

    .line 27
    .line 28
    sget-object v1, LVi/Q;->c:LVi/h;

    .line 29
    .line 30
    filled-new-array {v0, v1}, [LVi/h;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object p0, p0, LRi/B;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_0
    check-cast p1, LRi/C$a;

    .line 45
    .line 46
    const-string v0, "request"

    .line 47
    .line 48
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, Ldj/b;

    .line 52
    .line 53
    iget-object v1, p0, LRi/B;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, LRi/C;

    .line 56
    .line 57
    iget-object v2, v1, LRi/C;->o:LRi/z;

    .line 58
    .line 59
    iget-object v2, v2, LHi/P;->e:Ldj/c;

    .line 60
    .line 61
    iget-object v3, p1, LRi/C$a;->a:Ldj/f;

    .line 62
    .line 63
    invoke-direct {v0, v2, v3}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, LRi/B;->c:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, LQi/i;

    .line 69
    .line 70
    iget-object v2, p0, LQi/i;->a:LQi/c;

    .line 71
    .line 72
    iget-object p1, p1, LRi/C$a;->b:LUi/g;

    .line 73
    .line 74
    if-eqz p1, :cond_0

    .line 75
    .line 76
    invoke-virtual {v1}, LRi/C;->w()Lcj/e;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    iget-object v4, v2, LQi/c;->c:LJi/g;

    .line 81
    .line 82
    invoke-virtual {v4, p1, v3}, LJi/g;->b(LUi/g;Lcj/e;)LWi/s$a$b;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    goto :goto_0

    .line 87
    :cond_0
    invoke-virtual {v1}, LRi/C;->w()Lcj/e;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    iget-object v4, v2, LQi/c;->c:LJi/g;

    .line 92
    .line 93
    invoke-virtual {v4, v0, v3}, LJi/g;->a(Ldj/b;Lcj/e;)LWi/s$a$b;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    :goto_0
    const/4 v4, 0x0

    .line 98
    if-eqz v3, :cond_1

    .line 99
    .line 100
    iget-object v3, v3, LWi/s$a$b;->a:LJi/f;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_1
    move-object v3, v4

    .line 104
    :goto_1
    if-eqz v3, :cond_2

    .line 105
    .line 106
    iget-object v5, v3, LJi/f;->a:Ljava/lang/Class;

    .line 107
    .line 108
    invoke-static {v5}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    goto :goto_2

    .line 113
    :cond_2
    move-object v5, v4

    .line 114
    :goto_2
    if-eqz v5, :cond_3

    .line 115
    .line 116
    invoke-virtual {v5}, Ldj/b;->g()Z

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    if-nez v6, :cond_11

    .line 121
    .line 122
    iget-boolean v5, v5, Ldj/b;->c:Z

    .line 123
    .line 124
    if-eqz v5, :cond_3

    .line 125
    .line 126
    goto/16 :goto_8

    .line 127
    .line 128
    :cond_3
    if-nez v3, :cond_4

    .line 129
    .line 130
    sget-object v3, LRi/C$b$b;->a:LRi/C$b$b;

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_4
    iget-object v5, v3, LJi/f;->b:LXi/a;

    .line 134
    .line 135
    iget-object v5, v5, LXi/a;->a:LXi/a$a;

    .line 136
    .line 137
    sget-object v6, LXi/a$a;->CLASS:LXi/a$a;

    .line 138
    .line 139
    if-ne v5, v6, :cond_7

    .line 140
    .line 141
    iget-object v5, v1, LRi/L;->b:LQi/i;

    .line 142
    .line 143
    iget-object v5, v5, LQi/i;->a:LQi/c;

    .line 144
    .line 145
    iget-object v5, v5, LQi/c;->d:LWi/m;

    .line 146
    .line 147
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v5, v3}, LWi/m;->f(LWi/u;)Lqj/h;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    if-nez v6, :cond_5

    .line 155
    .line 156
    move-object v3, v4

    .line 157
    goto :goto_3

    .line 158
    :cond_5
    invoke-virtual {v5}, LWi/m;->c()Lqj/l;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    iget-object v3, v3, LJi/f;->a:Ljava/lang/Class;

    .line 163
    .line 164
    invoke-static {v3}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    iget-object v5, v5, Lqj/l;->t:Lqj/j;

    .line 169
    .line 170
    invoke-virtual {v5, v3, v6}, Lqj/j;->a(Ldj/b;Lqj/h;)LEi/e;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    :goto_3
    if-eqz v3, :cond_6

    .line 175
    .line 176
    new-instance v5, LRi/C$b$a;

    .line 177
    .line 178
    invoke-direct {v5, v3}, LRi/C$b$a;-><init>(LEi/e;)V

    .line 179
    .line 180
    .line 181
    move-object v3, v5

    .line 182
    goto :goto_4

    .line 183
    :cond_6
    sget-object v3, LRi/C$b$b;->a:LRi/C$b$b;

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_7
    sget-object v3, LRi/C$b$c;->a:LRi/C$b$c;

    .line 187
    .line 188
    :goto_4
    instance-of v5, v3, LRi/C$b$a;

    .line 189
    .line 190
    if-eqz v5, :cond_8

    .line 191
    .line 192
    check-cast v3, LRi/C$b$a;

    .line 193
    .line 194
    iget-object v4, v3, LRi/C$b$a;->a:LEi/e;

    .line 195
    .line 196
    goto/16 :goto_8

    .line 197
    .line 198
    :cond_8
    instance-of v5, v3, LRi/C$b$c;

    .line 199
    .line 200
    if-eqz v5, :cond_9

    .line 201
    .line 202
    goto/16 :goto_8

    .line 203
    .line 204
    :cond_9
    instance-of v3, v3, LRi/C$b$b;

    .line 205
    .line 206
    if-eqz v3, :cond_12

    .line 207
    .line 208
    if-nez p1, :cond_c

    .line 209
    .line 210
    iget-object p1, v2, LQi/c;->b:LJi/d;

    .line 211
    .line 212
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    iget-object v3, v0, Ldj/b;->b:Ldj/c;

    .line 216
    .line 217
    iget-object v3, v3, Ldj/c;->a:Ldj/d;

    .line 218
    .line 219
    iget-object v3, v3, Ldj/d;->a:Ljava/lang/String;

    .line 220
    .line 221
    const/16 v5, 0x2e

    .line 222
    .line 223
    const/16 v6, 0x24

    .line 224
    .line 225
    invoke-static {v3, v5, v6}, LGj/w;->C(Ljava/lang/String;CC)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    iget-object v6, v0, Ldj/b;->a:Ldj/c;

    .line 230
    .line 231
    iget-object v7, v6, Ldj/c;->a:Ldj/d;

    .line 232
    .line 233
    invoke-virtual {v7}, Ldj/d;->c()Z

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    if-eqz v7, :cond_a

    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_a
    new-instance v7, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    iget-object v6, v6, Ldj/c;->a:Ldj/d;

    .line 246
    .line 247
    iget-object v6, v6, Ldj/d;->a:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    :goto_5
    iget-object p1, p1, LJi/d;->a:Ljava/lang/Object;

    .line 263
    .line 264
    check-cast p1, Ljava/lang/ClassLoader;

    .line 265
    .line 266
    invoke-static {p1, v3}, LJi/e;->i(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    if-eqz p1, :cond_b

    .line 271
    .line 272
    new-instance v3, LKi/t;

    .line 273
    .line 274
    invoke-direct {v3, p1}, LKi/t;-><init>(Ljava/lang/Class;)V

    .line 275
    .line 276
    .line 277
    move-object p1, v3

    .line 278
    goto :goto_6

    .line 279
    :cond_b
    move-object p1, v4

    .line 280
    :cond_c
    :goto_6
    sget-object v3, LUi/B;->BINARY:LUi/B;

    .line 281
    .line 282
    if-nez v3, :cond_e

    .line 283
    .line 284
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 285
    .line 286
    new-instance v3, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    const-string v5, "Couldn\'t find kotlin binary class for light class created by kotlin binary file\nJavaClass: "

    .line 289
    .line 290
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    const-string v5, "\nClassId: "

    .line 297
    .line 298
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    const-string v5, "\nfindKotlinClass(JavaClass) = "

    .line 305
    .line 306
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v1}, LRi/C;->w()Lcj/e;

    .line 310
    .line 311
    .line 312
    move-result-object v5

    .line 313
    const-string v6, "<this>"

    .line 314
    .line 315
    iget-object v7, v2, LQi/c;->c:LJi/g;

    .line 316
    .line 317
    invoke-static {v7, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    const-string v6, "javaClass"

    .line 321
    .line 322
    invoke-static {p1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    const-string v6, "jvmMetadataVersion"

    .line 326
    .line 327
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v7, p1, v5}, LJi/g;->b(LUi/g;Lcj/e;)LWi/s$a$b;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    if-eqz p1, :cond_d

    .line 335
    .line 336
    iget-object v4, p1, LWi/s$a$b;->a:LJi/f;

    .line 337
    .line 338
    :cond_d
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    const-string p1, "\nfindKotlinClass(ClassId) = "

    .line 342
    .line 343
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1}, LRi/C;->w()Lcj/e;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    iget-object v1, v2, LQi/c;->c:LJi/g;

    .line 351
    .line 352
    invoke-static {v1, v0, p1}, LWi/t;->a(LWi/s;Ldj/b;Lcj/e;)LWi/u;

    .line 353
    .line 354
    .line 355
    move-result-object p1

    .line 356
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    const/16 p1, 0xa

    .line 360
    .line 361
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object p1

    .line 368
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw p0

    .line 372
    :cond_e
    if-eqz p1, :cond_f

    .line 373
    .line 374
    invoke-interface {p1}, LUi/g;->c()Ldj/c;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    goto :goto_7

    .line 379
    :cond_f
    move-object v0, v4

    .line 380
    :goto_7
    if-eqz v0, :cond_11

    .line 381
    .line 382
    iget-object v3, v0, Ldj/c;->a:Ldj/d;

    .line 383
    .line 384
    invoke-virtual {v3}, Ldj/d;->c()Z

    .line 385
    .line 386
    .line 387
    move-result v3

    .line 388
    if-nez v3, :cond_11

    .line 389
    .line 390
    invoke-virtual {v0}, Ldj/c;->b()Ldj/c;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    iget-object v1, v1, LRi/C;->o:LRi/z;

    .line 395
    .line 396
    iget-object v3, v1, LHi/P;->e:Ldj/c;

    .line 397
    .line 398
    invoke-virtual {v0, v3}, Ldj/c;->equals(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    if-nez v0, :cond_10

    .line 403
    .line 404
    goto :goto_8

    .line 405
    :cond_10
    new-instance v0, LRi/n;

    .line 406
    .line 407
    invoke-direct {v0, p0, v1, p1, v4}, LRi/n;-><init>(LQi/i;LEi/k;LUi/g;LEi/e;)V

    .line 408
    .line 409
    .line 410
    iget-object p0, v2, LQi/c;->s:LNi/p;

    .line 411
    .line 412
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 413
    .line 414
    .line 415
    move-object v4, v0

    .line 416
    :cond_11
    :goto_8
    return-object v4

    .line 417
    :cond_12
    new-instance p0, Lai/n;

    .line 418
    .line 419
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 420
    .line 421
    .line 422
    throw p0

    .line 423
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
