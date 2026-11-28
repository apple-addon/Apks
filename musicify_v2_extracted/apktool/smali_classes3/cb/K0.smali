.class public final Lcb/K0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Loi/l;

.field public final synthetic f:Loi/q;

.field public final synthetic g:Loi/p;

.field public final synthetic h:Lcb/P;

.field public final synthetic j:Loi/a;

.field public final synthetic k:Loi/l;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/p;Lcb/P;Loi/a;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/K0;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/K0;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/K0;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/K0;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/K0;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lcb/K0;->f:Loi/q;

    .line 15
    .line 16
    iput-object p7, p0, Lcb/K0;->g:Loi/p;

    .line 17
    .line 18
    iput-object p8, p0, Lcb/K0;->h:Lcb/P;

    .line 19
    .line 20
    iput-object p9, p0, Lcb/K0;->j:Loi/a;

    .line 21
    .line 22
    iput-object p10, p0, Lcb/K0;->k:Loi/l;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    move-object/from16 v3, p3

    .line 16
    .line 17
    check-cast v3, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v4, p4

    .line 20
    .line 21
    check-cast v4, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    and-int/lit8 v5, v4, 0x6

    .line 28
    .line 29
    if-nez v5, :cond_1

    .line 30
    .line 31
    invoke-interface {v3, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    const/4 v1, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v1, 0x2

    .line 40
    :goto_0
    or-int/2addr v1, v4

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v1, v4

    .line 43
    :goto_1
    and-int/lit8 v4, v4, 0x30

    .line 44
    .line 45
    if-nez v4, :cond_3

    .line 46
    .line 47
    invoke-interface {v3, v2}, Lz0/n;->e(I)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    const/16 v4, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v4, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v1, v4

    .line 59
    :cond_3
    and-int/lit16 v4, v1, 0x93

    .line 60
    .line 61
    const/16 v5, 0x92

    .line 62
    .line 63
    const/4 v6, 0x1

    .line 64
    const/4 v7, 0x0

    .line 65
    if-eq v4, v5, :cond_4

    .line 66
    .line 67
    move v4, v6

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    move v4, v7

    .line 70
    :goto_3
    and-int/2addr v1, v6

    .line 71
    invoke-interface {v3, v1, v4}, Lz0/n;->s(IZ)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_e

    .line 76
    .line 77
    iget-object v1, v0, Lcb/K0;->a:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Lab/f;

    .line 84
    .line 85
    const v2, 0x1f53af1f

    .line 86
    .line 87
    .line 88
    invoke-interface {v3, v2}, Lz0/n;->P(I)V

    .line 89
    .line 90
    .line 91
    instance-of v2, v1, Lab/f$c;

    .line 92
    .line 93
    if-eqz v2, :cond_5

    .line 94
    .line 95
    const v2, -0x59d40341

    .line 96
    .line 97
    .line 98
    invoke-interface {v3, v2}, Lz0/n;->P(I)V

    .line 99
    .line 100
    .line 101
    check-cast v1, Lab/f$c;

    .line 102
    .line 103
    iget-object v1, v1, Lab/f$c;->a:Lab/c;

    .line 104
    .line 105
    iget-object v2, v0, Lcb/K0;->b:Loi/a;

    .line 106
    .line 107
    iget-object v0, v0, Lcb/K0;->c:Loi/a;

    .line 108
    .line 109
    invoke-static {v1, v2, v0, v3, v7}, Lcb/L0;->d(Lab/c;Loi/a;Loi/a;Lz0/n;I)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v3}, Lz0/n;->J()V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_6

    .line 116
    .line 117
    :cond_5
    instance-of v2, v1, Lab/f$d;

    .line 118
    .line 119
    if-eqz v2, :cond_6

    .line 120
    .line 121
    const v2, -0x59d3de51

    .line 122
    .line 123
    .line 124
    invoke-interface {v3, v2}, Lz0/n;->P(I)V

    .line 125
    .line 126
    .line 127
    check-cast v1, Lab/f$d;

    .line 128
    .line 129
    iget v1, v1, Lab/f$d;->a:I

    .line 130
    .line 131
    iget-object v0, v0, Lcb/K0;->d:Loi/a;

    .line 132
    .line 133
    invoke-static {v0, v1, v3, v7}, Lcb/L0;->b(Loi/a;ILz0/n;I)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v3}, Lz0/n;->J()V

    .line 137
    .line 138
    .line 139
    goto/16 :goto_6

    .line 140
    .line 141
    :cond_6
    instance-of v2, v1, Lab/f$a;

    .line 142
    .line 143
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 144
    .line 145
    iget-object v5, v0, Lcb/K0;->e:Loi/l;

    .line 146
    .line 147
    if-eqz v2, :cond_a

    .line 148
    .line 149
    const v2, 0x1f5bff95

    .line 150
    .line 151
    .line 152
    invoke-interface {v3, v2}, Lz0/n;->P(I)V

    .line 153
    .line 154
    .line 155
    move-object v2, v1

    .line 156
    check-cast v2, Lab/f$a;

    .line 157
    .line 158
    move-object v6, v4

    .line 159
    iget-object v4, v2, Lab/f$a;->a:Ljava/lang/String;

    .line 160
    .line 161
    sget-object v7, LW8/c;->b:LW8/c;

    .line 162
    .line 163
    const v8, -0x59d39ba4

    .line 164
    .line 165
    .line 166
    invoke-interface {v3, v8}, Lz0/n;->P(I)V

    .line 167
    .line 168
    .line 169
    iget-boolean v8, v2, Lab/f$a;->d:Z

    .line 170
    .line 171
    if-eqz v8, :cond_9

    .line 172
    .line 173
    const v8, -0x59d393d6

    .line 174
    .line 175
    .line 176
    invoke-interface {v3, v8}, Lz0/n;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-interface {v3, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    invoke-interface {v3, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v9

    .line 187
    or-int/2addr v8, v9

    .line 188
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v9

    .line 192
    if-nez v8, :cond_7

    .line 193
    .line 194
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 195
    .line 196
    if-ne v9, v8, :cond_8

    .line 197
    .line 198
    :cond_7
    new-instance v9, Lcb/D0;

    .line 199
    .line 200
    check-cast v1, Lab/f$a;

    .line 201
    .line 202
    invoke-direct {v9, v5, v1}, Lcb/D0;-><init>(Loi/l;Lab/f$a;)V

    .line 203
    .line 204
    .line 205
    invoke-interface {v3, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_8
    check-cast v9, Loi/a;

    .line 209
    .line 210
    invoke-interface {v3}, Lz0/n;->J()V

    .line 211
    .line 212
    .line 213
    :goto_4
    move-object v14, v9

    .line 214
    goto :goto_5

    .line 215
    :cond_9
    const/4 v9, 0x0

    .line 216
    goto :goto_4

    .line 217
    :goto_5
    invoke-interface {v3}, Lz0/n;->J()V

    .line 218
    .line 219
    .line 220
    const/16 v20, 0x0

    .line 221
    .line 222
    const v21, 0x8fcd

    .line 223
    .line 224
    .line 225
    move-object/from16 v18, v3

    .line 226
    .line 227
    const/4 v3, 0x0

    .line 228
    const/4 v5, 0x0

    .line 229
    iget-object v1, v2, Lab/f$a;->b:Ljava/util/List;

    .line 230
    .line 231
    const/4 v8, 0x0

    .line 232
    const/4 v9, 0x0

    .line 233
    const/4 v10, 0x0

    .line 234
    const/4 v11, 0x0

    .line 235
    const/4 v12, 0x0

    .line 236
    const/4 v13, 0x0

    .line 237
    iget-object v15, v0, Lcb/K0;->f:Loi/q;

    .line 238
    .line 239
    iget-object v0, v0, Lcb/K0;->g:Loi/p;

    .line 240
    .line 241
    const/16 v17, 0x0

    .line 242
    .line 243
    const/high16 v19, 0x30000

    .line 244
    .line 245
    move-object/from16 v16, v0

    .line 246
    .line 247
    move-object v2, v6

    .line 248
    move-object v6, v1

    .line 249
    invoke-static/range {v3 .. v21}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 250
    .line 251
    .line 252
    move-object/from16 v3, v18

    .line 253
    .line 254
    sget v0, Lcb/A;->o:F

    .line 255
    .line 256
    invoke-static {v2, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-static {v0, v3}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v3}, Lz0/n;->J()V

    .line 264
    .line 265
    .line 266
    goto :goto_6

    .line 267
    :cond_a
    move-object v2, v4

    .line 268
    instance-of v4, v1, Lab/f$e;

    .line 269
    .line 270
    if-eqz v4, :cond_b

    .line 271
    .line 272
    const v4, 0x1f688492

    .line 273
    .line 274
    .line 275
    invoke-interface {v3, v4}, Lz0/n;->P(I)V

    .line 276
    .line 277
    .line 278
    sget-object v4, LRb/n;->h:Lz0/E1;

    .line 279
    .line 280
    iget-object v7, v0, Lcb/K0;->h:Lcb/P;

    .line 281
    .line 282
    invoke-virtual {v4, v7}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 283
    .line 284
    .line 285
    move-result-object v4

    .line 286
    new-instance v7, Lcb/G0;

    .line 287
    .line 288
    iget-object v8, v0, Lcb/K0;->g:Loi/p;

    .line 289
    .line 290
    check-cast v1, Lab/f$e;

    .line 291
    .line 292
    iget-object v0, v0, Lcb/K0;->k:Loi/l;

    .line 293
    .line 294
    invoke-direct {v7, v1, v5, v0, v8}, Lcb/G0;-><init>(Lab/f$e;Loi/l;Loi/l;Loi/p;)V

    .line 295
    .line 296
    .line 297
    const v0, 0x3cd378fb

    .line 298
    .line 299
    .line 300
    invoke-static {v0, v6, v7, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    const/16 v1, 0x38

    .line 305
    .line 306
    invoke-static {v4, v0, v3, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 307
    .line 308
    .line 309
    sget v0, Lcb/A;->o:F

    .line 310
    .line 311
    invoke-static {v2, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-static {v0, v3}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 316
    .line 317
    .line 318
    invoke-interface {v3}, Lz0/n;->J()V

    .line 319
    .line 320
    .line 321
    goto :goto_6

    .line 322
    :cond_b
    instance-of v2, v1, Lab/f$b;

    .line 323
    .line 324
    if-eqz v2, :cond_c

    .line 325
    .line 326
    const v1, -0x59d2c025

    .line 327
    .line 328
    .line 329
    invoke-interface {v3, v1}, Lz0/n;->P(I)V

    .line 330
    .line 331
    .line 332
    iget-object v0, v0, Lcb/K0;->j:Loi/a;

    .line 333
    .line 334
    invoke-static {v0, v3, v7}, Lcb/L0;->a(Loi/a;Lz0/n;I)V

    .line 335
    .line 336
    .line 337
    invoke-interface {v3}, Lz0/n;->J()V

    .line 338
    .line 339
    .line 340
    goto :goto_6

    .line 341
    :cond_c
    instance-of v0, v1, Lab/f$f;

    .line 342
    .line 343
    if-eqz v0, :cond_d

    .line 344
    .line 345
    const v0, -0x59d2a805

    .line 346
    .line 347
    .line 348
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    .line 349
    .line 350
    .line 351
    invoke-static {v3, v7}, Lcb/L0;->c(Lz0/n;I)V

    .line 352
    .line 353
    .line 354
    invoke-interface {v3}, Lz0/n;->J()V

    .line 355
    .line 356
    .line 357
    :goto_6
    invoke-interface {v3}, Lz0/n;->J()V

    .line 358
    .line 359
    .line 360
    goto :goto_7

    .line 361
    :cond_d
    const v0, -0x59d4029c

    .line 362
    .line 363
    .line 364
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    .line 365
    .line 366
    .line 367
    invoke-interface {v3}, Lz0/n;->J()V

    .line 368
    .line 369
    .line 370
    new-instance v0, Lai/n;

    .line 371
    .line 372
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 373
    .line 374
    .line 375
    throw v0

    .line 376
    :cond_e
    invoke-interface {v3}, Lz0/n;->I()V

    .line 377
    .line 378
    .line 379
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 380
    .line 381
    return-object v0
.end method
