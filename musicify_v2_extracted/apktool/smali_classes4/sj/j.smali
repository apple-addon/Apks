.class public final Lsj/j;
.super LHi/d;
.source "MusicApp"

# interfaces
.implements LEi/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsj/j$a;,
        Lsj/j$b;,
        Lsj/j$c;
    }
.end annotation


# instance fields
.field public final H:Lsj/j$b;

.field public final L:LEi/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LEi/Z<",
            "Lsj/j$a;",
            ">;"
        }
    .end annotation
.end field

.field public final M:Lsj/j$c;

.field public final Q:LEi/k;

.field public final T:Ltj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/j<",
            "LEi/d;",
            ">;"
        }
    .end annotation
.end field

.field public final U:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/Collection<",
            "LEi/d;",
            ">;>;"
        }
    .end annotation
.end field

.field public final V:Ltj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/j<",
            "LEi/e;",
            ">;"
        }
    .end annotation
.end field

.field public final W:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/Collection<",
            "LEi/e;",
            ">;>;"
        }
    .end annotation
.end field

.field public final X:Ltj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/j<",
            "LEi/l0<",
            "Luj/H;",
            ">;>;"
        }
    .end annotation
.end field

.field public final Y:Lqj/H$a;

.field public final Z:LFi/g;

.field public final e:LYi/b;

.field public final f:Laj/a;

.field public final g:LEi/b0;

.field public final h:Ldj/b;

.field public final j:LEi/B;

.field public final k:LEi/p;

.field public final l:LEi/f;

.field public final x:Lqj/n;

.field public final y:Lnj/m;


# direct methods
.method public constructor <init>(Lqj/n;LYi/b;Laj/c;Laj/a;LEi/b0;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v7, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v6, p4

    .line 10
    .line 11
    move-object/from16 v8, p5

    .line 12
    .line 13
    const-string v2, "outerContext"

    .line 14
    .line 15
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v2, "classProto"

    .line 19
    .line 20
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v2, "nameResolver"

    .line 24
    .line 25
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v2, "metadataVersion"

    .line 29
    .line 30
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v2, "sourceElement"

    .line 34
    .line 35
    invoke-static {v8, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, v0, Lqj/n;->a:Lqj/l;

    .line 39
    .line 40
    iget-object v2, v2, Lqj/l;->a:Ltj/c;

    .line 41
    .line 42
    iget v4, v7, LYi/b;->e:I

    .line 43
    .line 44
    invoke-static {v3, v4}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v4}, Ldj/b;->f()Ldj/f;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-direct {v1, v2, v4}, LHi/d;-><init>(Ltj/c;Ldj/f;)V

    .line 53
    .line 54
    .line 55
    iput-object v7, v1, Lsj/j;->e:LYi/b;

    .line 56
    .line 57
    iput-object v6, v1, Lsj/j;->f:Laj/a;

    .line 58
    .line 59
    iput-object v8, v1, Lsj/j;->g:LEi/b0;

    .line 60
    .line 61
    iget v2, v7, LYi/b;->e:I

    .line 62
    .line 63
    invoke-static {v3, v2}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iput-object v2, v1, Lsj/j;->h:Ldj/b;

    .line 68
    .line 69
    sget-object v2, Laj/b;->e:Laj/b$b;

    .line 70
    .line 71
    iget v4, v7, LYi/b;->d:I

    .line 72
    .line 73
    invoke-virtual {v2, v4}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, LYi/j;

    .line 78
    .line 79
    invoke-static {v2}, Lqj/I;->a(LYi/j;)LEi/B;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    iput-object v2, v1, Lsj/j;->j:LEi/B;

    .line 84
    .line 85
    sget-object v2, Laj/b;->d:Laj/b$b;

    .line 86
    .line 87
    iget v4, v7, LYi/b;->d:I

    .line 88
    .line 89
    invoke-virtual {v2, v4}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, LYi/w;

    .line 94
    .line 95
    invoke-static {v2}, Lqj/J;->a(LYi/w;)LEi/p;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    iput-object v2, v1, Lsj/j;->k:LEi/p;

    .line 100
    .line 101
    sget-object v2, Laj/b;->f:Laj/b$b;

    .line 102
    .line 103
    iget v4, v7, LYi/b;->d:I

    .line 104
    .line 105
    invoke-virtual {v2, v4}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    check-cast v2, LYi/b$c;

    .line 110
    .line 111
    if-nez v2, :cond_0

    .line 112
    .line 113
    const/4 v2, -0x1

    .line 114
    goto :goto_0

    .line 115
    :cond_0
    sget-object v4, Lqj/I$a;->b:[I

    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    aget v2, v4, v2

    .line 122
    .line 123
    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 124
    .line 125
    .line 126
    sget-object v2, LEi/f;->CLASS:LEi/f;

    .line 127
    .line 128
    :goto_1
    move-object v11, v2

    .line 129
    goto :goto_2

    .line 130
    :pswitch_0
    sget-object v2, LEi/f;->OBJECT:LEi/f;

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :pswitch_1
    sget-object v2, LEi/f;->ANNOTATION_CLASS:LEi/f;

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :pswitch_2
    sget-object v2, LEi/f;->ENUM_ENTRY:LEi/f;

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :pswitch_3
    sget-object v2, LEi/f;->ENUM_CLASS:LEi/f;

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :pswitch_4
    sget-object v2, LEi/f;->INTERFACE:LEi/f;

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :pswitch_5
    sget-object v2, LEi/f;->CLASS:LEi/f;

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :goto_2
    iput-object v11, v1, Lsj/j;->l:LEi/f;

    .line 149
    .line 150
    iget-object v2, v7, LYi/b;->g:Ljava/util/List;

    .line 151
    .line 152
    const-string v4, "getTypeParameterList(...)"

    .line 153
    .line 154
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    new-instance v4, Laj/g;

    .line 158
    .line 159
    iget-object v5, v7, LYi/b;->g0:LYi/s;

    .line 160
    .line 161
    const-string v12, "getTypeTable(...)"

    .line 162
    .line 163
    invoke-static {v5, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-direct {v4, v5}, Laj/g;-><init>(LYi/s;)V

    .line 167
    .line 168
    .line 169
    sget-object v5, Laj/h;->b:Laj/h;

    .line 170
    .line 171
    iget-object v5, v7, LYi/b;->i0:LYi/v;

    .line 172
    .line 173
    const-string v12, "getVersionRequirementTable(...)"

    .line 174
    .line 175
    invoke-static {v5, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-static {v5}, Laj/h$a;->a(LYi/v;)Laj/h;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    invoke-virtual/range {v0 .. v6}, Lqj/n;->a(LEi/k;Ljava/util/List;Laj/c;Laj/g;Laj/h;Laj/a;)Lqj/n;

    .line 183
    .line 184
    .line 185
    move-result-object v12

    .line 186
    move-object v13, v0

    .line 187
    iput-object v12, v1, Lsj/j;->x:Lqj/n;

    .line 188
    .line 189
    sget-object v0, Laj/b;->m:Laj/b$a;

    .line 190
    .line 191
    iget v2, v7, LYi/b;->d:I

    .line 192
    .line 193
    invoke-virtual {v0, v2}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    sget-object v14, LEi/f;->ENUM_CLASS:LEi/f;

    .line 202
    .line 203
    iget-object v15, v12, Lqj/n;->a:Lqj/l;

    .line 204
    .line 205
    if-ne v11, v14, :cond_3

    .line 206
    .line 207
    if-nez v0, :cond_2

    .line 208
    .line 209
    iget-object v0, v15, Lqj/l;->s:Lqj/q;

    .line 210
    .line 211
    invoke-interface {v0}, Lqj/q;->a()Ljava/lang/Boolean;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 216
    .line 217
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-eqz v0, :cond_1

    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_1
    const/4 v0, 0x0

    .line 225
    goto :goto_4

    .line 226
    :cond_2
    :goto_3
    const/4 v0, 0x1

    .line 227
    :goto_4
    new-instance v2, Lnj/q;

    .line 228
    .line 229
    iget-object v3, v15, Lqj/l;->a:Ltj/c;

    .line 230
    .line 231
    invoke-direct {v2, v3, v1, v0}, Lnj/q;-><init>(Ltj/c;Lsj/j;Z)V

    .line 232
    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_3
    sget-object v2, Lnj/l$b;->b:Lnj/l$b;

    .line 236
    .line 237
    :goto_5
    iput-object v2, v1, Lsj/j;->y:Lnj/m;

    .line 238
    .line 239
    new-instance v0, Lsj/j$b;

    .line 240
    .line 241
    invoke-direct {v0, v1}, Lsj/j$b;-><init>(Lsj/j;)V

    .line 242
    .line 243
    .line 244
    iput-object v0, v1, Lsj/j;->H:Lsj/j$b;

    .line 245
    .line 246
    sget-object v16, LEi/Z;->e:LEi/Z$a;

    .line 247
    .line 248
    iget-object v0, v15, Lqj/l;->a:Ltj/c;

    .line 249
    .line 250
    iget-object v2, v15, Lqj/l;->q:Lvj/n;

    .line 251
    .line 252
    invoke-interface {v2}, Lvj/n;->b()Lvj/g;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    move-object v3, v0

    .line 257
    new-instance v0, Lsj/j$d;

    .line 258
    .line 259
    const-string v5, "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V"

    .line 260
    .line 261
    const/4 v6, 0x0

    .line 262
    const/4 v1, 0x1

    .line 263
    move-object v4, v3

    .line 264
    const-class v3, Lsj/j$a;

    .line 265
    .line 266
    move-object/from16 v17, v4

    .line 267
    .line 268
    const-string v4, "<init>"

    .line 269
    .line 270
    move-object v9, v2

    .line 271
    move-object/from16 v10, v17

    .line 272
    .line 273
    move-object/from16 v2, p0

    .line 274
    .line 275
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 276
    .line 277
    .line 278
    move-object v6, v2

    .line 279
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 280
    .line 281
    .line 282
    const-string v1, "storageManager"

    .line 283
    .line 284
    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    const-string v1, "kotlinTypeRefinerForOwnerModule"

    .line 288
    .line 289
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    new-instance v1, LEi/Z;

    .line 293
    .line 294
    invoke-direct {v1, v6, v10, v0, v9}, LEi/Z;-><init>(LHi/d;Ltj/c;Loi/l;Lvj/g;)V

    .line 295
    .line 296
    .line 297
    iput-object v1, v6, Lsj/j;->L:LEi/Z;

    .line 298
    .line 299
    const/4 v0, 0x0

    .line 300
    if-ne v11, v14, :cond_4

    .line 301
    .line 302
    new-instance v1, Lsj/j$c;

    .line 303
    .line 304
    invoke-direct {v1, v6}, Lsj/j$c;-><init>(Lsj/j;)V

    .line 305
    .line 306
    .line 307
    goto :goto_6

    .line 308
    :cond_4
    move-object v1, v0

    .line 309
    :goto_6
    iput-object v1, v6, Lsj/j;->M:Lsj/j$c;

    .line 310
    .line 311
    iget-object v1, v13, Lqj/n;->c:LEi/k;

    .line 312
    .line 313
    iput-object v1, v6, Lsj/j;->Q:LEi/k;

    .line 314
    .line 315
    iget-object v9, v15, Lqj/l;->a:Ltj/c;

    .line 316
    .line 317
    new-instance v2, Lnj/r;

    .line 318
    .line 319
    const/4 v3, 0x1

    .line 320
    invoke-direct {v2, v6, v3}, Lnj/r;-><init>(Ljava/lang/Object;I)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 324
    .line 325
    .line 326
    new-instance v4, Ltj/c$f;

    .line 327
    .line 328
    invoke-direct {v4, v9, v2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 329
    .line 330
    .line 331
    iput-object v4, v6, Lsj/j;->T:Ltj/j;

    .line 332
    .line 333
    new-instance v2, LDi/o;

    .line 334
    .line 335
    invoke-direct {v2, v6, v3}, LDi/o;-><init>(Ljava/lang/Object;I)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 339
    .line 340
    .line 341
    new-instance v3, Ltj/c$h;

    .line 342
    .line 343
    invoke-direct {v3, v9, v2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 344
    .line 345
    .line 346
    iput-object v3, v6, Lsj/j;->U:Ltj/i;

    .line 347
    .line 348
    new-instance v2, Lsj/d;

    .line 349
    .line 350
    const/4 v3, 0x0

    .line 351
    invoke-direct {v2, v6, v3}, Lsj/d;-><init>(Ljava/lang/Object;I)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    new-instance v3, Ltj/c$f;

    .line 358
    .line 359
    invoke-direct {v3, v9, v2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 360
    .line 361
    .line 362
    iput-object v3, v6, Lsj/j;->V:Ltj/j;

    .line 363
    .line 364
    new-instance v2, LNi/y;

    .line 365
    .line 366
    const/4 v3, 0x1

    .line 367
    invoke-direct {v2, v6, v3}, LNi/y;-><init>(Ljava/lang/Object;I)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 371
    .line 372
    .line 373
    new-instance v3, Ltj/c$h;

    .line 374
    .line 375
    invoke-direct {v3, v9, v2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 376
    .line 377
    .line 378
    iput-object v3, v6, Lsj/j;->W:Ltj/i;

    .line 379
    .line 380
    new-instance v2, Lsj/e;

    .line 381
    .line 382
    const/4 v3, 0x0

    .line 383
    invoke-direct {v2, v6, v3}, Lsj/e;-><init>(Ljava/lang/Object;I)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 387
    .line 388
    .line 389
    new-instance v3, Ltj/c$f;

    .line 390
    .line 391
    invoke-direct {v3, v9, v2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 392
    .line 393
    .line 394
    iput-object v3, v6, Lsj/j;->X:Ltj/j;

    .line 395
    .line 396
    move-object v2, v0

    .line 397
    new-instance v0, Lqj/H$a;

    .line 398
    .line 399
    instance-of v3, v1, Lsj/j;

    .line 400
    .line 401
    if-eqz v3, :cond_5

    .line 402
    .line 403
    check-cast v1, Lsj/j;

    .line 404
    .line 405
    goto :goto_7

    .line 406
    :cond_5
    move-object v1, v2

    .line 407
    :goto_7
    if-eqz v1, :cond_6

    .line 408
    .line 409
    iget-object v1, v1, Lsj/j;->Y:Lqj/H$a;

    .line 410
    .line 411
    move-object v5, v1

    .line 412
    goto :goto_8

    .line 413
    :cond_6
    move-object v5, v2

    .line 414
    :goto_8
    iget-object v3, v12, Lqj/n;->d:Laj/g;

    .line 415
    .line 416
    iget-object v2, v12, Lqj/n;->b:Laj/c;

    .line 417
    .line 418
    move-object v1, v7

    .line 419
    move-object v4, v8

    .line 420
    invoke-direct/range {v0 .. v5}, Lqj/H$a;-><init>(LYi/b;Laj/c;Laj/g;LEi/b0;Lqj/H$a;)V

    .line 421
    .line 422
    .line 423
    iput-object v0, v6, Lsj/j;->Y:Lqj/H$a;

    .line 424
    .line 425
    sget-object v0, Laj/b;->c:Laj/b$a;

    .line 426
    .line 427
    iget v1, v1, LYi/b;->d:I

    .line 428
    .line 429
    invoke-virtual {v0, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    if-nez v0, :cond_7

    .line 438
    .line 439
    sget-object v0, LFi/g$a;->a:LFi/g$a$a;

    .line 440
    .line 441
    goto :goto_9

    .line 442
    :cond_7
    new-instance v0, Lsj/y;

    .line 443
    .line 444
    new-instance v1, Lsj/f;

    .line 445
    .line 446
    const/4 v3, 0x0

    .line 447
    invoke-direct {v1, v6, v3}, Lsj/f;-><init>(Ljava/lang/Object;I)V

    .line 448
    .line 449
    .line 450
    invoke-direct {v0, v9, v1}, Lsj/y;-><init>(Ltj/c;Loi/a;)V

    .line 451
    .line 452
    .line 453
    :goto_9
    iput-object v0, v6, Lsj/j;->Z:LFi/g;

    .line 454
    .line 455
    return-void

    .line 456
    nop

    .line 457
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .line 1
    sget-object v0, Laj/b;->g:Laj/b$a;

    .line 2
    .line 3
    iget-object p0, p0, Lsj/j;->e:LYi/b;

    .line 4
    .line 5
    iget p0, p0, LYi/b;->d:I

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final F()LEi/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->T:Ltj/j;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LEi/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public final G0()Z
    .locals 1

    .line 1
    sget-object v0, Laj/b;->h:Laj/b$a;

    .line 2
    .line 3
    iget-object p0, p0, Lsj/j;->e:LYi/b;

    .line 4
    .line 5
    iget p0, p0, LYi/b;->d:I

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final T()LEi/l0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LEi/l0<",
            "Luj/H;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lsj/j;->X:Ltj/j;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LEi/l0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final U()Lsj/j$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lsj/j;->x:Lqj/n;

    .line 2
    .line 3
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 4
    .line 5
    iget-object v0, v0, Lqj/l;->q:Lvj/n;

    .line 6
    .line 7
    invoke-interface {v0}, Lvj/n;->b()Lvj/g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, Lsj/j;->L:LEi/Z;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LEi/Z;->a(Lvj/g;)Lnj/l;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lsj/j$a;

    .line 18
    .line 19
    return-object p0
.end method

.method public final X()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final Y()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/X;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lsj/j;->x:Lqj/n;

    .line 2
    .line 3
    iget-object v1, v0, Lqj/n;->d:Laj/g;

    .line 4
    .line 5
    iget-object v2, p0, Lsj/j;->e:LYi/b;

    .line 6
    .line 7
    const-string v3, "<this>"

    .line 8
    .line 9
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v3, v2, LYi/b;->y:Ljava/util/List;

    .line 13
    .line 14
    move-object v4, v3

    .line 15
    check-cast v4, Ljava/util/Collection;

    .line 16
    .line 17
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/4 v5, 0x0

    .line 22
    if-nez v4, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v3, v5

    .line 26
    :goto_0
    const/16 v4, 0xa

    .line 27
    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    iget-object v2, v2, LYi/b;->H:Ljava/util/List;

    .line 31
    .line 32
    const-string v3, "getContextReceiverTypeIdList(...)"

    .line 33
    .line 34
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    check-cast v2, Ljava/lang/Iterable;

    .line 38
    .line 39
    new-instance v3, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-static {v2, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_1

    .line 57
    .line 58
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    check-cast v6, Ljava/lang/Integer;

    .line 63
    .line 64
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    invoke-virtual {v1, v6}, Laj/g;->a(I)LYi/p;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    check-cast v3, Ljava/lang/Iterable;

    .line 80
    .line 81
    new-instance v1, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-static {v3, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_2

    .line 99
    .line 100
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    check-cast v3, LYi/p;

    .line 105
    .line 106
    iget-object v4, v0, Lqj/n;->h:Lqj/N;

    .line 107
    .line 108
    invoke-virtual {v4, v3}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    new-instance v4, LHi/W;

    .line 113
    .line 114
    invoke-virtual {p0}, LHi/d;->H0()LEi/X;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    new-instance v7, Loj/a;

    .line 119
    .line 120
    invoke-direct {v7, p0, v3, v5}, Loj/a;-><init>(LEi/e;Luj/z;Ldj/f;)V

    .line 121
    .line 122
    .line 123
    sget-object v3, LFi/g$a;->a:LFi/g$a$a;

    .line 124
    .line 125
    invoke-direct {v4, v6, v7, v3}, LHi/W;-><init>(LEi/k;LAj/C;LFi/g;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_2
    return-object v1
.end method

.method public final Z()Z
    .locals 1

    .line 1
    sget-object v0, Laj/b;->f:Laj/b$b;

    .line 2
    .line 3
    iget-object p0, p0, Lsj/j;->e:LYi/b;

    .line 4
    .line 5
    iget p0, p0, LYi/b;->d:I

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object v0, LYi/b$c;->COMPANION_OBJECT:LYi/b$c;

    .line 12
    .line 13
    if-ne p0, v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final c0()Z
    .locals 1

    .line 1
    sget-object v0, Laj/b;->l:Laj/b$a;

    .line 2
    .line 3
    iget-object p0, p0, Lsj/j;->e:LYi/b;

    .line 4
    .line 5
    iget p0, p0, LYi/b;->d:I

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final d()LEi/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->Q:LEi/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LEi/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lsj/j;->U:Ltj/i;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Collection;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getAnnotations()LFi/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->Z:LFi/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKind()LEi/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->l:LEi/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVisibility()LEi/r;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->k:LEi/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()LEi/b0;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->g:LEi/b0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h0()Z
    .locals 1

    .line 1
    sget-object v0, Laj/b;->j:Laj/b$a;

    .line 2
    .line 3
    iget-object p0, p0, Lsj/j;->e:LYi/b;

    .line 4
    .line 5
    iget p0, p0, LYi/b;->d:I

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final i()Luj/Y;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->H:Lsj/j$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isExternal()Z
    .locals 1

    .line 1
    sget-object v0, Laj/b;->i:Laj/b$a;

    .line 2
    .line 3
    iget-object p0, p0, Lsj/j;->e:LYi/b;

    .line 4
    .line 5
    iget p0, p0, LYi/b;->d:I

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final isInline()Z
    .locals 3

    .line 1
    sget-object v0, Laj/b;->k:Laj/b$a;

    .line 2
    .line 3
    iget-object v1, p0, Lsj/j;->e:LYi/b;

    .line 4
    .line 5
    iget v1, v1, LYi/b;->d:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_4

    .line 16
    .line 17
    iget-object p0, p0, Lsj/j;->f:Laj/a;

    .line 18
    .line 19
    iget v0, p0, Laj/a;->b:I

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-ge v0, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    if-le v0, v1, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v0, 0x4

    .line 29
    iget v2, p0, Laj/a;->c:I

    .line 30
    .line 31
    if-ge v2, v0, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    if-le v2, v0, :cond_3

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    iget p0, p0, Laj/a;->d:I

    .line 38
    .line 39
    if-gt p0, v1, :cond_4

    .line 40
    .line 41
    :goto_0
    return v1

    .line 42
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 43
    return p0
.end method

.method public final j0()Lnj/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->y:Lnj/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k0()LEi/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->V:Ltj/j;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LEi/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public final n()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lsj/j;->x:Lqj/n;

    .line 2
    .line 3
    iget-object p0, p0, Lqj/n;->h:Lqj/N;

    .line 4
    .line 5
    invoke-virtual {p0}, Lqj/N;->b()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final n0(Ldj/f;)Luj/H;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lsj/j;->U()Lsj/j$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, LMi/c;->FROM_DESERIALIZATION:LMi/c;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lsj/j$a;->b(Ldj/f;LMi/c;)Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 p1, 0x0

    .line 18
    const/4 v0, 0x0

    .line 19
    move-object v1, p1

    .line 20
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    move-object v3, v2

    .line 31
    check-cast v3, LEi/U;

    .line 32
    .line 33
    invoke-interface {v3}, LEi/a;->O()LEi/X;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    :goto_1
    move-object v1, p1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    const/4 v0, 0x1

    .line 44
    move-object v1, v2

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    if-nez v0, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_2
    check-cast v1, LEi/U;

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    invoke-interface {v1}, LEi/m0;->getType()Luj/z;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :cond_4
    check-cast p1, Luj/H;

    .line 58
    .line 59
    return-object p1
.end method

.method public final p()LEi/B;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j;->j:LEi/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q()Z
    .locals 3

    .line 1
    sget-object v0, Laj/b;->k:Laj/b$a;

    .line 2
    .line 3
    iget-object v1, p0, Lsj/j;->e:LYi/b;

    .line 4
    .line 5
    iget v1, v1, LYi/b;->d:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    const/4 v1, 0x2

    .line 19
    iget-object p0, p0, Lsj/j;->f:Laj/a;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {p0, v2, v0, v1}, Laj/a;->a(III)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    return v2

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final t(Lvj/g;)Lnj/l;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lsj/j;->L:LEi/Z;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LEi/Z;->a(Lvj/g;)Lnj/l;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "deserialized "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lsj/j;->h0()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const-string v1, "expect "

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-string v1, ""

    .line 18
    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, "class "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, LHi/d;->getName()Ldj/f;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public final z()Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LEi/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lsj/j;->W:Ltj/i;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Collection;

    .line 8
    .line 9
    return-object p0
.end method
