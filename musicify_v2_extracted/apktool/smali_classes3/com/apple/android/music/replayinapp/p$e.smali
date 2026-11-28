.class public final Lcom/apple/android/music/replayinapp/p$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replayinapp/p;->a(Lcom/apple/android/music/replayinapp/r$c;Lwa/B0;Loi/l;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lwa/B0;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Lcom/apple/android/music/replayinapp/r$c;


# direct methods
.method public constructor <init>(Ljava/util/List;Lwa/B0;Loi/l;Lcom/apple/android/music/replayinapp/r$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/p$e;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/p$e;->b:Lwa/B0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/replayinapp/p$e;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/replayinapp/p$e;->d:Lcom/apple/android/music/replayinapp/r$c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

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
    const/4 v5, 0x0

    .line 62
    const/16 v6, 0x92

    .line 63
    .line 64
    const/4 v7, 0x1

    .line 65
    if-eq v4, v6, :cond_4

    .line 66
    .line 67
    move v4, v7

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    move v4, v5

    .line 70
    :goto_3
    and-int/2addr v1, v7

    .line 71
    invoke-interface {v3, v1, v4}, Lz0/n;->s(IZ)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_c

    .line 76
    .line 77
    iget-object v1, v0, Lcom/apple/android/music/replayinapp/p$e;->a:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Lwa/B0;

    .line 84
    .line 85
    const v4, 0x63a04d8d

    .line 86
    .line 87
    .line 88
    invoke-interface {v3, v4}, Lz0/n;->P(I)V

    .line 89
    .line 90
    .line 91
    iget-object v4, v0, Lcom/apple/android/music/replayinapp/p$e;->b:Lwa/B0;

    .line 92
    .line 93
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    invoke-interface {v1}, Lwa/B0;->getDisplayName()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 102
    .line 103
    const v8, 0x13bae9c4

    .line 104
    .line 105
    .line 106
    invoke-interface {v3, v8}, Lz0/n;->P(I)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v3, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 118
    .line 119
    if-nez v8, :cond_5

    .line 120
    .line 121
    if-ne v9, v10, :cond_6

    .line 122
    .line 123
    :cond_5
    new-instance v9, Lcom/apple/android/music/replayinapp/p$b;

    .line 124
    .line 125
    invoke-direct {v9, v1}, Lcom/apple/android/music/replayinapp/p$b;-><init>(Lwa/B0;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v3, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :cond_6
    check-cast v9, Loi/l;

    .line 132
    .line 133
    invoke-interface {v3}, Lz0/n;->J()V

    .line 134
    .line 135
    .line 136
    invoke-static {v7, v5, v9}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 137
    .line 138
    .line 139
    move-result-object v11

    .line 140
    const v5, 0x13baff2b

    .line 141
    .line 142
    .line 143
    invoke-interface {v3, v5}, Lz0/n;->P(I)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    if-ne v5, v10, :cond_7

    .line 151
    .line 152
    invoke-static {v3}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    :cond_7
    move-object v12, v5

    .line 157
    check-cast v12, LQ/k;

    .line 158
    .line 159
    invoke-interface {v3}, Lz0/n;->J()V

    .line 160
    .line 161
    .line 162
    const v5, 0x13bb0c86

    .line 163
    .line 164
    .line 165
    invoke-interface {v3, v5}, Lz0/n;->P(I)V

    .line 166
    .line 167
    .line 168
    iget-object v5, v0, Lcom/apple/android/music/replayinapp/p$e;->c:Loi/l;

    .line 169
    .line 170
    invoke-interface {v3, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    invoke-interface {v3, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v9

    .line 178
    or-int/2addr v8, v9

    .line 179
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    if-nez v8, :cond_8

    .line 184
    .line 185
    if-ne v9, v10, :cond_9

    .line 186
    .line 187
    :cond_8
    new-instance v9, Lcom/apple/android/music/replayinapp/p$c;

    .line 188
    .line 189
    invoke-direct {v9, v5, v1}, Lcom/apple/android/music/replayinapp/p$c;-><init>(Loi/l;Lwa/B0;)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v3, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_9
    move-object/from16 v16, v9

    .line 196
    .line 197
    check-cast v16, Loi/a;

    .line 198
    .line 199
    invoke-interface {v3}, Lz0/n;->J()V

    .line 200
    .line 201
    .line 202
    const/4 v14, 0x0

    .line 203
    const/16 v17, 0x1c

    .line 204
    .line 205
    const/4 v13, 0x0

    .line 206
    const/4 v15, 0x0

    .line 207
    invoke-static/range {v11 .. v17}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 212
    .line 213
    invoke-interface {v3, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    check-cast v5, Lbc/g;

    .line 218
    .line 219
    iget-object v5, v5, Lbc/g;->n:Lg8/a;

    .line 220
    .line 221
    invoke-virtual {v5, v3}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 222
    .line 223
    .line 224
    move-result-object v23

    .line 225
    if-eqz v4, :cond_a

    .line 226
    .line 227
    const v4, 0x63a99b95

    .line 228
    .line 229
    .line 230
    invoke-interface {v3, v4}, Lz0/n;->P(I)V

    .line 231
    .line 232
    .line 233
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 234
    .line 235
    invoke-interface {v3, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    check-cast v4, Lbc/a;

    .line 240
    .line 241
    iget-wide v4, v4, Lbc/a;->z:J

    .line 242
    .line 243
    invoke-interface {v3}, Lz0/n;->J()V

    .line 244
    .line 245
    .line 246
    goto :goto_4

    .line 247
    :cond_a
    const v4, 0x63aacecc

    .line 248
    .line 249
    .line 250
    invoke-interface {v3, v4}, Lz0/n;->P(I)V

    .line 251
    .line 252
    .line 253
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 254
    .line 255
    invoke-interface {v3, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    check-cast v4, Lbc/a;

    .line 260
    .line 261
    iget-wide v4, v4, Lbc/a;->A:J

    .line 262
    .line 263
    invoke-interface {v3}, Lz0/n;->J()V

    .line 264
    .line 265
    .line 266
    :goto_4
    const/16 v26, 0x6000

    .line 267
    .line 268
    const v27, 0x1bff8

    .line 269
    .line 270
    .line 271
    move-object v9, v7

    .line 272
    const-wide/16 v7, 0x0

    .line 273
    .line 274
    move-object v10, v9

    .line 275
    const/4 v9, 0x0

    .line 276
    move-object v11, v10

    .line 277
    const/4 v10, 0x0

    .line 278
    move-object v12, v11

    .line 279
    const/4 v11, 0x0

    .line 280
    move-object v14, v12

    .line 281
    const-wide/16 v12, 0x0

    .line 282
    .line 283
    move-object v15, v14

    .line 284
    const/4 v14, 0x0

    .line 285
    move-object/from16 v16, v15

    .line 286
    .line 287
    const/4 v15, 0x0

    .line 288
    move-object/from16 v18, v16

    .line 289
    .line 290
    const-wide/16 v16, 0x0

    .line 291
    .line 292
    move-object/from16 v19, v18

    .line 293
    .line 294
    const/16 v18, 0x0

    .line 295
    .line 296
    move-object/from16 v20, v19

    .line 297
    .line 298
    const/16 v19, 0x0

    .line 299
    .line 300
    move-object/from16 v21, v20

    .line 301
    .line 302
    const/16 v20, 0x1

    .line 303
    .line 304
    move-object/from16 v22, v21

    .line 305
    .line 306
    const/16 v21, 0x0

    .line 307
    .line 308
    move-object/from16 v24, v22

    .line 309
    .line 310
    const/16 v22, 0x0

    .line 311
    .line 312
    const/16 v25, 0x0

    .line 313
    .line 314
    move-wide/from16 v28, v4

    .line 315
    .line 316
    move-object v4, v1

    .line 317
    move-object/from16 v1, v24

    .line 318
    .line 319
    move-object/from16 v24, v3

    .line 320
    .line 321
    move-object v3, v6

    .line 322
    move-wide/from16 v5, v28

    .line 323
    .line 324
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 325
    .line 326
    .line 327
    move-object/from16 v3, v24

    .line 328
    .line 329
    const v4, 0x13bb41d6

    .line 330
    .line 331
    .line 332
    invoke-interface {v3, v4}, Lz0/n;->P(I)V

    .line 333
    .line 334
    .line 335
    iget-object v0, v0, Lcom/apple/android/music/replayinapp/p$e;->d:Lcom/apple/android/music/replayinapp/r$c;

    .line 336
    .line 337
    iget-object v0, v0, Lcom/apple/android/music/replayinapp/r$c;->a:Ljava/util/List;

    .line 338
    .line 339
    invoke-static {v0}, Lbi/o;->s(Ljava/util/List;)I

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    if-ge v2, v0, :cond_b

    .line 344
    .line 345
    sget v0, Lwa/u0;->a:F

    .line 346
    .line 347
    invoke-static {v1, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    invoke-static {v0, v3}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 352
    .line 353
    .line 354
    :cond_b
    invoke-interface {v3}, Lz0/n;->J()V

    .line 355
    .line 356
    .line 357
    invoke-interface {v3}, Lz0/n;->J()V

    .line 358
    .line 359
    .line 360
    goto :goto_5

    .line 361
    :cond_c
    invoke-interface {v3}, Lz0/n;->I()V

    .line 362
    .line 363
    .line 364
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 365
    .line 366
    return-object v0
.end method
