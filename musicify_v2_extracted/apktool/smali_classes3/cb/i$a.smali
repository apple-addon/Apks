.class public final Lcb/i$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/i;->a(Ljava/lang/String;Loi/a;Loi/l;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQ/k;

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQ/k;Lz0/t0;Loi/a;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ/k;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/i$a;->a:LQ/k;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/i$a;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/i$a;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/i$a;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v8, p2

    .line 8
    .line 9
    check-cast v8, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$AppleAlertDialog"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v8}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Lcb/i$a;->b:Lz0/t0;

    .line 43
    .line 44
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Ljava/lang/String;

    .line 49
    .line 50
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 51
    .line 52
    invoke-interface {v8, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lbc/g;

    .line 57
    .line 58
    iget-object v3, v3, Lbc/g;->l:Lg8/a;

    .line 59
    .line 60
    invoke-virtual {v3, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 65
    .line 66
    invoke-interface {v8, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Lbc/a;

    .line 71
    .line 72
    iget-wide v10, v4, Lbc/a;->z:J

    .line 73
    .line 74
    const/16 v24, 0x0

    .line 75
    .line 76
    const v25, 0xfffffe

    .line 77
    .line 78
    .line 79
    const-wide/16 v12, 0x0

    .line 80
    .line 81
    const/4 v14, 0x0

    .line 82
    const/4 v15, 0x0

    .line 83
    const-wide/16 v16, 0x0

    .line 84
    .line 85
    const/16 v18, 0x0

    .line 86
    .line 87
    const/16 v19, 0x0

    .line 88
    .line 89
    const-wide/16 v20, 0x0

    .line 90
    .line 91
    const/16 v22, 0x0

    .line 92
    .line 93
    const/16 v23, 0x0

    .line 94
    .line 95
    invoke-static/range {v9 .. v25}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    new-instance v15, LV0/i0;

    .line 100
    .line 101
    invoke-interface {v8, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    check-cast v3, Lbc/a;

    .line 106
    .line 107
    iget-wide v3, v3, Lbc/a;->J:J

    .line 108
    .line 109
    invoke-direct {v15, v3, v4}, LV0/i0;-><init>(J)V

    .line 110
    .line 111
    .line 112
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 113
    .line 114
    const/high16 v4, 0x3f800000    # 1.0f

    .line 115
    .line 116
    move v5, v4

    .line 117
    invoke-static {v3, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    const v7, 0x7a22777e

    .line 122
    .line 123
    .line 124
    invoke-interface {v8, v7}, Lz0/n;->P(I)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 132
    .line 133
    if-ne v7, v9, :cond_2

    .line 134
    .line 135
    new-instance v7, LS/o1;

    .line 136
    .line 137
    const/4 v10, 0x4

    .line 138
    invoke-direct {v7, v1, v10}, LS/o1;-><init>(Ljava/lang/Object;I)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v8, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_2
    check-cast v7, Loi/l;

    .line 145
    .line 146
    invoke-interface {v8}, Lz0/n;->J()V

    .line 147
    .line 148
    .line 149
    new-instance v10, Lcb/h;

    .line 150
    .line 151
    iget-object v14, v0, Lcb/i$a;->a:LQ/k;

    .line 152
    .line 153
    invoke-direct {v10, v14, v1}, Lcb/h;-><init>(LQ/k;Lz0/t0;)V

    .line 154
    .line 155
    .line 156
    const v11, -0x6ef463ea

    .line 157
    .line 158
    .line 159
    const/4 v12, 0x1

    .line 160
    invoke-static {v11, v12, v10, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 161
    .line 162
    .line 163
    move-result-object v16

    .line 164
    const v19, 0x30c00

    .line 165
    .line 166
    .line 167
    const/16 v20, 0x1ed8

    .line 168
    .line 169
    move v10, v5

    .line 170
    const/4 v5, 0x0

    .line 171
    move-object v11, v3

    .line 172
    move-object v3, v7

    .line 173
    const/4 v7, 0x0

    .line 174
    move-object/from16 v17, v8

    .line 175
    .line 176
    const/4 v8, 0x0

    .line 177
    move-object v12, v9

    .line 178
    const/4 v9, 0x1

    .line 179
    move v13, v10

    .line 180
    const/4 v10, 0x0

    .line 181
    move-object/from16 v18, v11

    .line 182
    .line 183
    const/4 v11, 0x0

    .line 184
    move-object/from16 v21, v12

    .line 185
    .line 186
    const/4 v12, 0x0

    .line 187
    move/from16 v22, v13

    .line 188
    .line 189
    const/4 v13, 0x0

    .line 190
    move-object/from16 v23, v18

    .line 191
    .line 192
    const v18, 0x60001b0

    .line 193
    .line 194
    .line 195
    move-object/from16 v24, v1

    .line 196
    .line 197
    move-object/from16 v26, v21

    .line 198
    .line 199
    move/from16 v0, v22

    .line 200
    .line 201
    move-object/from16 v1, v23

    .line 202
    .line 203
    invoke-static/range {v2 .. v20}, Lb0/J;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;Lz0/n;III)V

    .line 204
    .line 205
    .line 206
    move-object/from16 v8, v17

    .line 207
    .line 208
    invoke-static {v1, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    sget v4, Lcb/j;->a:F

    .line 213
    .line 214
    const/4 v3, 0x0

    .line 215
    const/16 v7, 0xd

    .line 216
    .line 217
    const/4 v5, 0x0

    .line 218
    const/4 v6, 0x0

    .line 219
    invoke-static/range {v2 .. v7}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-static {v2, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 224
    .line 225
    .line 226
    invoke-static {v1, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    sget-object v2, LS/e;->b:LS/e$d;

    .line 231
    .line 232
    sget-object v3, LO0/c$a;->j:LO0/e$b;

    .line 233
    .line 234
    const/4 v4, 0x6

    .line 235
    invoke-static {v2, v3, v8, v4}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-interface {v8}, Lz0/n;->m()J

    .line 240
    .line 241
    .line 242
    move-result-wide v3

    .line 243
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    invoke-static {v0, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 256
    .line 257
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    .line 259
    .line 260
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 261
    .line 262
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    if-eqz v6, :cond_6

    .line 267
    .line 268
    invoke-interface {v8}, Lz0/n;->G()V

    .line 269
    .line 270
    .line 271
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 272
    .line 273
    .line 274
    move-result v6

    .line 275
    if-eqz v6, :cond_3

    .line 276
    .line 277
    invoke-interface {v8, v5}, Lz0/n;->H(Loi/a;)V

    .line 278
    .line 279
    .line 280
    goto :goto_1

    .line 281
    :cond_3
    invoke-interface {v8}, Lz0/n;->r()V

    .line 282
    .line 283
    .line 284
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 285
    .line 286
    invoke-static {v2, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 287
    .line 288
    .line 289
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 290
    .line 291
    invoke-static {v4, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 292
    .line 293
    .line 294
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 299
    .line 300
    invoke-static {v8, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 301
    .line 302
    .line 303
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 304
    .line 305
    invoke-static {v8, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 306
    .line 307
    .line 308
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 309
    .line 310
    invoke-static {v0, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 311
    .line 312
    .line 313
    const v0, 0x7f140295

    .line 314
    .line 315
    .line 316
    invoke-static {v8, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    const/4 v9, 0x0

    .line 321
    const/16 v10, 0x1c

    .line 322
    .line 323
    move-object/from16 v0, p0

    .line 324
    .line 325
    iget-object v3, v0, Lcb/i$a;->c:Loi/a;

    .line 326
    .line 327
    const/4 v4, 0x0

    .line 328
    const-wide/16 v5, 0x0

    .line 329
    .line 330
    const/4 v7, 0x0

    .line 331
    invoke-static/range {v2 .. v10}, Lac/b;->a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V

    .line 332
    .line 333
    .line 334
    sget v2, Lcb/j;->b:F

    .line 335
    .line 336
    const/4 v3, 0x2

    .line 337
    const/4 v4, 0x0

    .line 338
    invoke-static {v1, v2, v4, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    invoke-static {v1, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 343
    .line 344
    .line 345
    const v1, 0x7f14046c

    .line 346
    .line 347
    .line 348
    invoke-static {v8, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    const v1, -0x349af54f    # -1.5010481E7f

    .line 353
    .line 354
    .line 355
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 356
    .line 357
    .line 358
    iget-object v0, v0, Lcb/i$a;->d:Loi/l;

    .line 359
    .line 360
    invoke-interface {v8, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    if-nez v1, :cond_4

    .line 369
    .line 370
    move-object/from16 v12, v26

    .line 371
    .line 372
    if-ne v3, v12, :cond_5

    .line 373
    .line 374
    :cond_4
    new-instance v3, LG5/k;

    .line 375
    .line 376
    const/4 v1, 0x3

    .line 377
    move-object/from16 v4, v24

    .line 378
    .line 379
    invoke-direct {v3, v0, v1, v4}, LG5/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 380
    .line 381
    .line 382
    invoke-interface {v8, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    :cond_5
    check-cast v3, Loi/a;

    .line 386
    .line 387
    invoke-interface {v8}, Lz0/n;->J()V

    .line 388
    .line 389
    .line 390
    const/4 v9, 0x0

    .line 391
    const/16 v10, 0x1c

    .line 392
    .line 393
    const/4 v4, 0x0

    .line 394
    const-wide/16 v5, 0x0

    .line 395
    .line 396
    const/4 v7, 0x0

    .line 397
    invoke-static/range {v2 .. v10}, Lac/b;->a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V

    .line 398
    .line 399
    .line 400
    invoke-interface {v8}, Lz0/n;->u()V

    .line 401
    .line 402
    .line 403
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 404
    .line 405
    return-object v0

    .line 406
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 407
    .line 408
    .line 409
    const/4 v0, 0x0

    .line 410
    throw v0
.end method
