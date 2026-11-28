.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;
.super Lb9/b;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;",
        "Lb9/b;",
        "<init>",
        "()V",
        "",
        "askToBuy",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic f:I


# instance fields
.field public final e:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lb9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->e:Lz0/C0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final e1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lb9/b;->x1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final s1(Lz0/n;I)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    const v1, -0x678a74dc

    .line 6
    .line 7
    .line 8
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    const/4 v13, 0x0

    .line 12
    new-array v1, v13, [Ljava/lang/Object;

    .line 13
    .line 14
    const v2, 0x552fcbd6

    .line 15
    .line 16
    .line 17
    invoke-interface {v10, v2}, Lz0/n;->P(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 25
    .line 26
    if-ne v2, v3, :cond_0

    .line 27
    .line 28
    new-instance v2, LSa/B;

    .line 29
    .line 30
    const/4 v4, 0x1

    .line 31
    invoke-direct {v2, v4}, LSa/B;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v10, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    check-cast v2, Loi/a;

    .line 38
    .line 39
    invoke-interface {v10}, Lz0/n;->J()V

    .line 40
    .line 41
    .line 42
    const/16 v4, 0x30

    .line 43
    .line 44
    invoke-static {v1, v2, v10, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lz0/t0;

    .line 49
    .line 50
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    const v4, 0x552fe369

    .line 61
    .line 62
    .line 63
    invoke-interface {v10, v4}, Lz0/n;->P(I)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v10, v2}, Lz0/n;->c(Z)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    const/4 v14, 0x0

    .line 75
    const/4 v15, 0x1

    .line 76
    if-nez v2, :cond_1

    .line 77
    .line 78
    if-ne v4, v3, :cond_5

    .line 79
    .line 80
    :cond_1
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Ljava/lang/Boolean;

    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    new-instance v3, LD0/g;

    .line 91
    .line 92
    const/4 v4, 0x2

    .line 93
    invoke-direct {v3, v1, v4}, LD0/g;-><init>(Ljava/lang/Object;I)V

    .line 94
    .line 95
    .line 96
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 97
    .line 98
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 99
    .line 100
    filled-new-array {v4, v5}, [Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-static {v4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, Ljava/lang/Iterable;

    .line 109
    .line 110
    new-instance v5, Ljava/util/ArrayList;

    .line 111
    .line 112
    const/16 v6, 0xa

    .line 113
    .line 114
    invoke-static {v4, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-eqz v6, :cond_4

    .line 130
    .line 131
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    check-cast v6, Ljava/lang/Boolean;

    .line 136
    .line 137
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    new-instance v16, Lcom/apple/android/music/settings2/model/b$b$g;

    .line 142
    .line 143
    if-eqz v6, :cond_2

    .line 144
    .line 145
    const v7, 0x7f14017b

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_2
    const v7, 0x7f14017a

    .line 150
    .line 151
    .line 152
    :goto_1
    invoke-virtual {v0, v7}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    const-string v8, "getString(...)"

    .line 157
    .line 158
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    if-ne v6, v2, :cond_3

    .line 162
    .line 163
    move/from16 v18, v15

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_3
    move/from16 v18, v13

    .line 167
    .line 168
    :goto_2
    new-instance v8, Lb9/c;

    .line 169
    .line 170
    const/4 v9, 0x0

    .line 171
    invoke-direct {v8, v9, v3, v6}, Lb9/c;-><init>(ILoi/l;Z)V

    .line 172
    .line 173
    .line 174
    const/16 v19, 0x0

    .line 175
    .line 176
    const/16 v23, 0x1c

    .line 177
    .line 178
    const/16 v20, 0x0

    .line 179
    .line 180
    const/16 v21, 0x0

    .line 181
    .line 182
    move-object/from16 v17, v7

    .line 183
    .line 184
    move-object/from16 v22, v8

    .line 185
    .line 186
    invoke-direct/range {v16 .. v23}, Lcom/apple/android/music/settings2/model/b$b$g;-><init>(Ljava/lang/String;ZLjava/lang/String;ZZLoi/a;I)V

    .line 187
    .line 188
    .line 189
    move-object/from16 v6, v16

    .line 190
    .line 191
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_4
    new-instance v2, Lcom/apple/android/music/settings2/model/b$a;

    .line 196
    .line 197
    const/16 v3, 0x3b

    .line 198
    .line 199
    invoke-direct {v2, v14, v5, v14, v3}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 200
    .line 201
    .line 202
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    invoke-interface {v10, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_5
    check-cast v4, Ljava/util/List;

    .line 210
    .line 211
    invoke-interface {v10}, Lz0/n;->J()V

    .line 212
    .line 213
    .line 214
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 215
    .line 216
    const/high16 v3, 0x3f800000    # 1.0f

    .line 217
    .line 218
    invoke-static {v2, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 223
    .line 224
    invoke-static {v3, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-interface {v10}, Lz0/n;->m()J

    .line 229
    .line 230
    .line 231
    move-result-wide v5

    .line 232
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    invoke-interface {v10}, Lz0/n;->q()Lz0/J0;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    invoke-static {v2, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 245
    .line 246
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 247
    .line 248
    .line 249
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 250
    .line 251
    invoke-interface {v10}, Lz0/n;->k()Lz0/c;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    if-eqz v8, :cond_8

    .line 256
    .line 257
    invoke-interface {v10}, Lz0/n;->G()V

    .line 258
    .line 259
    .line 260
    invoke-interface {v10}, Lz0/n;->g()Z

    .line 261
    .line 262
    .line 263
    move-result v8

    .line 264
    if-eqz v8, :cond_6

    .line 265
    .line 266
    invoke-interface {v10, v7}, Lz0/n;->H(Loi/a;)V

    .line 267
    .line 268
    .line 269
    goto :goto_3

    .line 270
    :cond_6
    invoke-interface {v10}, Lz0/n;->r()V

    .line 271
    .line 272
    .line 273
    :goto_3
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 274
    .line 275
    invoke-static {v3, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 276
    .line 277
    .line 278
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 279
    .line 280
    invoke-static {v6, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 281
    .line 282
    .line 283
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 288
    .line 289
    invoke-static {v10, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 290
    .line 291
    .line 292
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 293
    .line 294
    invoke-static {v10, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 295
    .line 296
    .line 297
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 298
    .line 299
    invoke-static {v2, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 300
    .line 301
    .line 302
    iget-object v2, v0, Lb9/Z;->b:Lai/t;

    .line 303
    .line 304
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    check-cast v2, Lja/E0;

    .line 309
    .line 310
    const v3, 0x7f140b26

    .line 311
    .line 312
    .line 313
    invoke-static {v10, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v5

    .line 317
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$a;

    .line 318
    .line 319
    invoke-direct {v3, v0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;)V

    .line 320
    .line 321
    .line 322
    const v6, -0x704d33fd

    .line 323
    .line 324
    .line 325
    invoke-static {v6, v15, v3, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 326
    .line 327
    .line 328
    move-result-object v8

    .line 329
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$b;

    .line 330
    .line 331
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$b;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;Lz0/t0;)V

    .line 332
    .line 333
    .line 334
    const v1, -0x55bed7de

    .line 335
    .line 336
    .line 337
    invoke-static {v1, v15, v3, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 338
    .line 339
    .line 340
    move-result-object v9

    .line 341
    const/4 v6, 0x0

    .line 342
    const/4 v7, 0x0

    .line 343
    const/4 v3, 0x0

    .line 344
    move-object v1, v4

    .line 345
    const/4 v4, 0x0

    .line 346
    const/high16 v11, 0x6c00000

    .line 347
    .line 348
    const/16 v12, 0x6c

    .line 349
    .line 350
    invoke-static/range {v1 .. v12}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 351
    .line 352
    .line 353
    const v1, -0x49ba643c

    .line 354
    .line 355
    .line 356
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 357
    .line 358
    .line 359
    iget-object v0, v0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->e:Lz0/C0;

    .line 360
    .line 361
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    check-cast v0, Ljava/lang/Boolean;

    .line 366
    .line 367
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-eqz v0, :cond_7

    .line 372
    .line 373
    invoke-static {v14, v10, v13, v15}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 374
    .line 375
    .line 376
    :cond_7
    invoke-interface {v10}, Lz0/n;->J()V

    .line 377
    .line 378
    .line 379
    invoke-interface {v10}, Lz0/n;->u()V

    .line 380
    .line 381
    .line 382
    invoke-interface {v10}, Lz0/n;->J()V

    .line 383
    .line 384
    .line 385
    return-void

    .line 386
    :cond_8
    invoke-static {}, LNj/K;->g()V

    .line 387
    .line 388
    .line 389
    throw v14
.end method

.method public final u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->z1(Z)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final v1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->z1(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final z1(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->e:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
