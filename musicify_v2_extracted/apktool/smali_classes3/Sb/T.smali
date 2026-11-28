.class public final LSb/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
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
.field public final synthetic a:LSb/V$a;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LV0/e0;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LSb/V$a;Ljava/lang/String;LV0/e0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/T;->a:LSb/V$a;

    .line 5
    .line 6
    iput-object p2, p0, LSb/T;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LSb/T;->c:LV0/e0;

    .line 9
    .line 10
    iput-object p4, p0, LSb/T;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 32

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
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "$this$Card"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v3, 0x11

    .line 25
    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-ne v1, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v2}, Lz0/n;->j()Z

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
    invoke-interface {v2}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    sget-object v1, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 45
    .line 46
    new-instance v1, Lcom/apple/android/music/utils/b0;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-static {v3, v1}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    sget-object v4, LO0/c$a;->n:LO0/e$a;

    .line 56
    .line 57
    sget-object v5, LS/e;->c:LS/e$l;

    .line 58
    .line 59
    const/16 v6, 0x30

    .line 60
    .line 61
    invoke-static {v5, v4, v2, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-interface {v2}, Lz0/n;->m()J

    .line 66
    .line 67
    .line 68
    move-result-wide v5

    .line 69
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    invoke-interface {v2}, Lz0/n;->q()Lz0/J0;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-static {v1, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 82
    .line 83
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 87
    .line 88
    invoke-interface {v2}, Lz0/n;->k()Lz0/c;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    if-eqz v8, :cond_3

    .line 93
    .line 94
    invoke-interface {v2}, Lz0/n;->G()V

    .line 95
    .line 96
    .line 97
    invoke-interface {v2}, Lz0/n;->g()Z

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    if-eqz v8, :cond_2

    .line 102
    .line 103
    invoke-interface {v2, v7}, Lz0/n;->H(Loi/a;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_2
    invoke-interface {v2}, Lz0/n;->r()V

    .line 108
    .line 109
    .line 110
    :goto_1
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 111
    .line 112
    invoke-static {v4, v7, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 116
    .line 117
    invoke-static {v6, v4, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 125
    .line 126
    invoke-static {v2, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 127
    .line 128
    .line 129
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 130
    .line 131
    invoke-static {v2, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 132
    .line 133
    .line 134
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 135
    .line 136
    invoke-static {v1, v4, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    iget-object v1, v0, LSb/T;->a:LSb/V$a;

    .line 140
    .line 141
    iget v5, v1, LSb/V$a;->e:F

    .line 142
    .line 143
    const/4 v4, 0x0

    .line 144
    const/16 v8, 0xd

    .line 145
    .line 146
    const/4 v6, 0x0

    .line 147
    const/4 v7, 0x0

    .line 148
    invoke-static/range {v3 .. v8}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    move-object/from16 v27, v3

    .line 153
    .line 154
    iget-object v3, v0, LSb/T;->b:Ljava/lang/String;

    .line 155
    .line 156
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iget-object v5, v1, LSb/V$a;->b:Lg8/a;

    .line 160
    .line 161
    invoke-virtual {v5, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    iget-object v15, v0, LSb/T;->c:LV0/e0;

    .line 166
    .line 167
    const/16 v21, 0x0

    .line 168
    .line 169
    const v22, 0xffdfff

    .line 170
    .line 171
    .line 172
    const-wide/16 v7, 0x0

    .line 173
    .line 174
    const-wide/16 v9, 0x0

    .line 175
    .line 176
    const/4 v11, 0x0

    .line 177
    const/4 v12, 0x0

    .line 178
    const-wide/16 v13, 0x0

    .line 179
    .line 180
    const/16 v16, 0x0

    .line 181
    .line 182
    const-wide/16 v17, 0x0

    .line 183
    .line 184
    const/16 v19, 0x0

    .line 185
    .line 186
    const/16 v20, 0x0

    .line 187
    .line 188
    invoke-static/range {v6 .. v22}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 189
    .line 190
    .line 191
    move-result-object v22

    .line 192
    move-object/from16 v28, v15

    .line 193
    .line 194
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 195
    .line 196
    invoke-interface {v2, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    check-cast v6, Lbc/a;

    .line 201
    .line 202
    iget-wide v6, v6, Lbc/a;->h:J

    .line 203
    .line 204
    new-instance v14, LK1/h;

    .line 205
    .line 206
    const/4 v8, 0x3

    .line 207
    invoke-direct {v14, v8}, LK1/h;-><init>(I)V

    .line 208
    .line 209
    .line 210
    const/16 v25, 0x6000

    .line 211
    .line 212
    const v26, 0x1bbf8

    .line 213
    .line 214
    .line 215
    move-object/from16 v23, v2

    .line 216
    .line 217
    move-object v2, v3

    .line 218
    move-object v3, v4

    .line 219
    move-object v9, v5

    .line 220
    move-wide v4, v6

    .line 221
    const-wide/16 v6, 0x0

    .line 222
    .line 223
    move v10, v8

    .line 224
    const/4 v8, 0x0

    .line 225
    move-object v11, v9

    .line 226
    const/4 v9, 0x0

    .line 227
    move v12, v10

    .line 228
    const/4 v10, 0x0

    .line 229
    move-object v13, v11

    .line 230
    move v15, v12

    .line 231
    const-wide/16 v11, 0x0

    .line 232
    .line 233
    move-object/from16 v16, v13

    .line 234
    .line 235
    const/4 v13, 0x0

    .line 236
    move/from16 v18, v15

    .line 237
    .line 238
    move-object/from16 v17, v16

    .line 239
    .line 240
    const-wide/16 v15, 0x0

    .line 241
    .line 242
    move-object/from16 v19, v17

    .line 243
    .line 244
    const/16 v17, 0x0

    .line 245
    .line 246
    move/from16 v20, v18

    .line 247
    .line 248
    const/16 v18, 0x0

    .line 249
    .line 250
    move-object/from16 v21, v19

    .line 251
    .line 252
    const/16 v19, 0x1

    .line 253
    .line 254
    move/from16 v24, v20

    .line 255
    .line 256
    const/16 v20, 0x0

    .line 257
    .line 258
    move-object/from16 v29, v21

    .line 259
    .line 260
    const/16 v21, 0x0

    .line 261
    .line 262
    move/from16 v30, v24

    .line 263
    .line 264
    const/16 v24, 0x0

    .line 265
    .line 266
    move-object/from16 v31, v29

    .line 267
    .line 268
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 269
    .line 270
    .line 271
    move-object/from16 v2, v23

    .line 272
    .line 273
    const/4 v5, 0x0

    .line 274
    const/4 v8, 0x7

    .line 275
    const/4 v4, 0x0

    .line 276
    const/4 v6, 0x0

    .line 277
    iget v7, v1, LSb/V$a;->f:F

    .line 278
    .line 279
    move-object/from16 v3, v27

    .line 280
    .line 281
    invoke-static/range {v3 .. v8}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    iget-object v0, v0, LSb/T;->d:Ljava/lang/String;

    .line 286
    .line 287
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    iget-object v1, v1, LSb/V$a;->c:Lg8/a;

    .line 291
    .line 292
    invoke-virtual {v1, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    const/16 v22, 0x0

    .line 297
    .line 298
    const v23, 0xffdfff

    .line 299
    .line 300
    .line 301
    const-wide/16 v8, 0x0

    .line 302
    .line 303
    const-wide/16 v10, 0x0

    .line 304
    .line 305
    const/4 v12, 0x0

    .line 306
    const/4 v13, 0x0

    .line 307
    const-wide/16 v14, 0x0

    .line 308
    .line 309
    const/16 v17, 0x0

    .line 310
    .line 311
    const-wide/16 v18, 0x0

    .line 312
    .line 313
    const/16 v20, 0x0

    .line 314
    .line 315
    const/16 v21, 0x0

    .line 316
    .line 317
    move-object/from16 v16, v28

    .line 318
    .line 319
    invoke-static/range {v7 .. v23}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 320
    .line 321
    .line 322
    move-result-object v22

    .line 323
    move-object/from16 v13, v31

    .line 324
    .line 325
    invoke-interface {v2, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    check-cast v1, Lbc/a;

    .line 330
    .line 331
    iget-wide v4, v1, Lbc/a;->z:J

    .line 332
    .line 333
    const v1, 0x3f4ccccd    # 0.8f

    .line 334
    .line 335
    .line 336
    invoke-static {v4, v5, v1}, LV0/y;->b(JF)J

    .line 337
    .line 338
    .line 339
    move-result-wide v4

    .line 340
    new-instance v14, LK1/h;

    .line 341
    .line 342
    const/4 v12, 0x3

    .line 343
    invoke-direct {v14, v12}, LK1/h;-><init>(I)V

    .line 344
    .line 345
    .line 346
    const/16 v25, 0x0

    .line 347
    .line 348
    const v26, 0x1fbf8

    .line 349
    .line 350
    .line 351
    const-wide/16 v6, 0x0

    .line 352
    .line 353
    const/4 v8, 0x0

    .line 354
    const/4 v9, 0x0

    .line 355
    const/4 v10, 0x0

    .line 356
    const-wide/16 v11, 0x0

    .line 357
    .line 358
    const/4 v13, 0x0

    .line 359
    const-wide/16 v15, 0x0

    .line 360
    .line 361
    const/16 v17, 0x0

    .line 362
    .line 363
    const/16 v18, 0x0

    .line 364
    .line 365
    const/16 v19, 0x0

    .line 366
    .line 367
    const/16 v20, 0x0

    .line 368
    .line 369
    const/16 v21, 0x0

    .line 370
    .line 371
    const/16 v24, 0x0

    .line 372
    .line 373
    move-object/from16 v23, v2

    .line 374
    .line 375
    move-object v2, v0

    .line 376
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 377
    .line 378
    .line 379
    invoke-interface/range {v23 .. v23}, Lz0/n;->u()V

    .line 380
    .line 381
    .line 382
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 383
    .line 384
    return-object v0

    .line 385
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 386
    .line 387
    .line 388
    const/4 v0, 0x0

    .line 389
    throw v0
.end method
