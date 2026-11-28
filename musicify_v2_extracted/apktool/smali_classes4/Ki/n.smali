.class public final LKi/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LKi/n;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LKi/n;->a:I

    iput-object p1, p0, LKi/n;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, LKi/n;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lm1/A;

    .line 7
    .line 8
    const-string v0, "coordinates"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-wide/16 v0, 0x0

    .line 14
    .line 15
    invoke-interface {p1, v0, v1}, Lm1/A;->I(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    const-wide v2, 0xffffffffL

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    and-long/2addr v0, v2

    .line 25
    long-to-int p1, v0

    .line 26
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iget-object p0, p0, LKi/n;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lz0/q0;

    .line 33
    .line 34
    invoke-interface {p0, p1}, Lz0/q0;->o(F)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_0
    check-cast p1, Lqj/j$a;

    .line 41
    .line 42
    const-string v0, "key"

    .line 43
    .line 44
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, LKi/n;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p0, Lqj/j;

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lqj/j;->a:Lqj/l;

    .line 55
    .line 56
    iget-object v1, v0, Lqj/l;->k:Ljava/lang/Iterable;

    .line 57
    .line 58
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    iget-object v3, p1, Lqj/j$a;->a:Ldj/b;

    .line 67
    .line 68
    if-eqz v2, :cond_1

    .line 69
    .line 70
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, LGi/b;

    .line 75
    .line 76
    invoke-interface {v2, v3}, LGi/b;->c(Ldj/b;)LEi/e;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-eqz v2, :cond_0

    .line 81
    .line 82
    goto/16 :goto_4

    .line 83
    .line 84
    :cond_1
    sget-object v1, Lqj/j;->c:Ljava/util/Set;

    .line 85
    .line 86
    invoke-interface {v1, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    const/4 v2, 0x0

    .line 91
    if-eqz v1, :cond_2

    .line 92
    .line 93
    goto/16 :goto_4

    .line 94
    .line 95
    :cond_2
    iget-object p1, p1, Lqj/j$a;->b:Lqj/h;

    .line 96
    .line 97
    if-nez p1, :cond_3

    .line 98
    .line 99
    iget-object p1, v0, Lqj/l;->d:Lqj/i;

    .line 100
    .line 101
    invoke-interface {p1, v3}, Lqj/i;->a(Ldj/b;)Lqj/h;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-nez p1, :cond_3

    .line 106
    .line 107
    goto/16 :goto_4

    .line 108
    .line 109
    :cond_3
    invoke-virtual {v3}, Ldj/b;->e()Ldj/b;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iget-object v6, p1, Lqj/h;->a:Laj/c;

    .line 114
    .line 115
    iget-object v11, p1, Lqj/h;->b:LYi/b;

    .line 116
    .line 117
    iget-object v8, p1, Lqj/h;->c:Laj/a;

    .line 118
    .line 119
    if-eqz v1, :cond_7

    .line 120
    .line 121
    invoke-virtual {p0, v1, v2}, Lqj/j;->a(Ldj/b;Lqj/h;)LEi/e;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    instance-of v0, p0, Lsj/j;

    .line 126
    .line 127
    if-eqz v0, :cond_4

    .line 128
    .line 129
    check-cast p0, Lsj/j;

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_4
    move-object p0, v2

    .line 133
    :goto_0
    if-nez p0, :cond_5

    .line 134
    .line 135
    goto/16 :goto_4

    .line 136
    .line 137
    :cond_5
    invoke-virtual {v3}, Ldj/b;->f()Ldj/f;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {p0}, Lsj/j;->U()Lsj/j$a;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v1}, Lsj/q;->m()Ljava/util/Set;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-nez v0, :cond_6

    .line 154
    .line 155
    goto/16 :goto_4

    .line 156
    .line 157
    :cond_6
    iget-object p0, p0, Lsj/j;->x:Lqj/n;

    .line 158
    .line 159
    :goto_1
    move-object v5, p0

    .line 160
    goto :goto_3

    .line 161
    :cond_7
    iget-object v1, v3, Ldj/b;->a:Ldj/c;

    .line 162
    .line 163
    iget-object v0, v0, Lqj/l;->f:LEi/O;

    .line 164
    .line 165
    invoke-static {v0, v1}, LEi/N;->g(LEi/J;Ldj/c;)Ljava/util/ArrayList;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    :cond_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-eqz v1, :cond_9

    .line 178
    .line 179
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    move-object v4, v1

    .line 184
    check-cast v4, LEi/I;

    .line 185
    .line 186
    instance-of v5, v4, Lqj/o;

    .line 187
    .line 188
    if-eqz v5, :cond_a

    .line 189
    .line 190
    check-cast v4, Lqj/o;

    .line 191
    .line 192
    invoke-virtual {v3}, Ldj/b;->f()Ldj/f;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    check-cast v4, Lqj/p;

    .line 200
    .line 201
    invoke-virtual {v4}, Lqj/p;->l()Lnj/l;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    check-cast v4, Lsj/q;

    .line 206
    .line 207
    invoke-virtual {v4}, Lsj/q;->m()Ljava/util/Set;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    invoke-interface {v4, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    if-eqz v4, :cond_8

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_9
    move-object v1, v2

    .line 219
    :cond_a
    :goto_2
    move-object v5, v1

    .line 220
    check-cast v5, LEi/I;

    .line 221
    .line 222
    if-nez v5, :cond_b

    .line 223
    .line 224
    goto :goto_4

    .line 225
    :cond_b
    new-instance v7, Laj/g;

    .line 226
    .line 227
    iget-object v0, v11, LYi/b;->g0:LYi/s;

    .line 228
    .line 229
    const-string v1, "getTypeTable(...)"

    .line 230
    .line 231
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-direct {v7, v0}, Laj/g;-><init>(LYi/s;)V

    .line 235
    .line 236
    .line 237
    sget-object v0, Laj/h;->b:Laj/h;

    .line 238
    .line 239
    iget-object v0, v11, LYi/b;->i0:LYi/v;

    .line 240
    .line 241
    const-string v1, "getVersionRequirementTable(...)"

    .line 242
    .line 243
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-static {v0}, Laj/h$a;->a(LYi/v;)Laj/h;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    const/4 v10, 0x0

    .line 251
    iget-object v4, p0, Lqj/j;->a:Lqj/l;

    .line 252
    .line 253
    move-object v9, v8

    .line 254
    move-object v8, v0

    .line 255
    invoke-virtual/range {v4 .. v10}, Lqj/l;->a(LEi/I;Laj/c;Laj/g;Laj/h;Laj/a;LWi/p;)Lqj/n;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    move-object v8, v9

    .line 260
    goto :goto_1

    .line 261
    :goto_3
    new-instance v4, Lsj/j;

    .line 262
    .line 263
    iget-object v9, p1, Lqj/h;->d:LEi/b0;

    .line 264
    .line 265
    move-object v7, v6

    .line 266
    move-object v6, v11

    .line 267
    invoke-direct/range {v4 .. v9}, Lsj/j;-><init>(Lqj/n;LYi/b;Laj/c;Laj/a;LEi/b0;)V

    .line 268
    .line 269
    .line 270
    move-object v2, v4

    .line 271
    :goto_4
    return-object v2

    .line 272
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 273
    .line 274
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 275
    .line 276
    .line 277
    move-result p1

    .line 278
    iget-object p0, p0, LKi/n;->b:Ljava/lang/Object;

    .line 279
    .line 280
    check-cast p0, Li1/F;

    .line 281
    .line 282
    if-eqz p0, :cond_c

    .line 283
    .line 284
    iput-boolean p1, p0, Li1/F;->c:Z

    .line 285
    .line 286
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 287
    .line 288
    return-object p0

    .line 289
    :pswitch_2
    check-cast p1, LVi/Z$a$a;

    .line 290
    .line 291
    const-string v0, "$this$function"

    .line 292
    .line 293
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    sget-object v0, LVi/Q;->b:LVi/h;

    .line 297
    .line 298
    filled-new-array {v0}, [LVi/h;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    iget-object p0, p0, LKi/n;->b:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast p0, Ljava/lang/String;

    .line 305
    .line 306
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 307
    .line 308
    .line 309
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 310
    .line 311
    return-object p0

    .line 312
    :pswitch_3
    check-cast p1, Ljava/lang/reflect/Method;

    .line 313
    .line 314
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->isSynthetic()Z

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    const/4 v1, 0x0

    .line 319
    if-eqz v0, :cond_d

    .line 320
    .line 321
    goto :goto_6

    .line 322
    :cond_d
    iget-object p0, p0, LKi/n;->b:Ljava/lang/Object;

    .line 323
    .line 324
    check-cast p0, LKi/t;

    .line 325
    .line 326
    iget-object p0, p0, LKi/t;->a:Ljava/lang/Class;

    .line 327
    .line 328
    invoke-virtual {p0}, Ljava/lang/Class;->isEnum()Z

    .line 329
    .line 330
    .line 331
    move-result p0

    .line 332
    const/4 v0, 0x1

    .line 333
    if-eqz p0, :cond_10

    .line 334
    .line 335
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    const-string v2, "values"

    .line 340
    .line 341
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    if-eqz v2, :cond_f

    .line 346
    .line 347
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 348
    .line 349
    .line 350
    move-result-object p0

    .line 351
    const-string p1, "getParameterTypes(...)"

    .line 352
    .line 353
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    array-length p0, p0

    .line 357
    if-nez p0, :cond_e

    .line 358
    .line 359
    move p0, v0

    .line 360
    goto :goto_5

    .line 361
    :cond_e
    move p0, v1

    .line 362
    goto :goto_5

    .line 363
    :cond_f
    const-string v2, "valueOf"

    .line 364
    .line 365
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result p0

    .line 369
    if-eqz p0, :cond_e

    .line 370
    .line 371
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    const-class p1, Ljava/lang/String;

    .line 376
    .line 377
    filled-new-array {p1}, [Ljava/lang/Class;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    invoke-static {p0, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    move-result p0

    .line 385
    :goto_5
    if-nez p0, :cond_11

    .line 386
    .line 387
    :cond_10
    move v1, v0

    .line 388
    :cond_11
    :goto_6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 389
    .line 390
    .line 391
    move-result-object p0

    .line 392
    return-object p0

    .line 393
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
