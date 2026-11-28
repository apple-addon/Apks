.class public final LSb/F3;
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
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LO0/i;

.field public final synthetic d:LO0/i;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILjava/util/List;LO0/i;LO0/i;Ljava/lang/String;Loi/q;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "LO0/i;",
            "LO0/i;",
            "Ljava/lang/String;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/F3;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LSb/F3;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LSb/F3;->c:LO0/i;

    .line 9
    .line 10
    iput-object p4, p0, LSb/F3;->d:LO0/i;

    .line 11
    .line 12
    iput-object p5, p0, LSb/F3;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LSb/F3;->f:Loi/q;

    .line 15
    .line 16
    iput-object p7, p0, LSb/F3;->g:Loi/p;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, LU/d;

    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    check-cast v3, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    move-object/from16 v14, p3

    .line 17
    .line 18
    check-cast v14, Lz0/n;

    .line 19
    .line 20
    move-object/from16 v4, p4

    .line 21
    .line 22
    check-cast v4, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    const-string v5, "$this$items"

    .line 29
    .line 30
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    and-int/lit8 v2, v4, 0x30

    .line 34
    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    invoke-interface {v14, v3}, Lz0/n;->e(I)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    const/16 v2, 0x20

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/16 v2, 0x10

    .line 47
    .line 48
    :goto_0
    or-int/2addr v4, v2

    .line 49
    :cond_1
    and-int/lit16 v2, v4, 0x91

    .line 50
    .line 51
    const/16 v4, 0x90

    .line 52
    .line 53
    if-ne v2, v4, :cond_3

    .line 54
    .line 55
    invoke-interface {v14}, Lz0/n;->j()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_2

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    invoke-interface {v14}, Lz0/n;->I()V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_a

    .line 66
    .line 67
    :cond_3
    :goto_1
    const v2, 0x22b4c419

    .line 68
    .line 69
    .line 70
    invoke-interface {v14, v2}, Lz0/n;->P(I)V

    .line 71
    .line 72
    .line 73
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 74
    .line 75
    if-lez v3, :cond_4

    .line 76
    .line 77
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 78
    .line 79
    invoke-interface {v14, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Lbc/l;

    .line 84
    .line 85
    iget v4, v4, Lbc/l;->h:F

    .line 86
    .line 87
    invoke-static {v2, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-static {v2, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    invoke-interface {v14}, Lz0/n;->J()V

    .line 95
    .line 96
    .line 97
    iget v2, v0, LSb/F3;->a:I

    .line 98
    .line 99
    mul-int/2addr v3, v2

    .line 100
    add-int v4, v3, v2

    .line 101
    .line 102
    sub-int/2addr v4, v1

    .line 103
    iget-object v5, v0, LSb/F3;->b:Ljava/util/List;

    .line 104
    .line 105
    invoke-static {v5}, Lbi/o;->s(Ljava/util/List;)I

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    sget-object v5, LS/e;->a:LS/e$k;

    .line 114
    .line 115
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 116
    .line 117
    invoke-interface {v14, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Lbc/l;

    .line 122
    .line 123
    iget v5, v5, Lbc/l;->c:F

    .line 124
    .line 125
    invoke-static {v5}, LS/e;->g(F)LS/e$j;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    sget-object v6, LO0/c$a;->j:LO0/e$b;

    .line 130
    .line 131
    const/4 v7, 0x0

    .line 132
    invoke-static {v5, v6, v14, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-interface {v14}, Lz0/n;->m()J

    .line 137
    .line 138
    .line 139
    move-result-wide v8

    .line 140
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 141
    .line 142
    .line 143
    move-result v6

    .line 144
    invoke-interface {v14}, Lz0/n;->q()Lz0/J0;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    iget-object v9, v0, LSb/F3;->c:LO0/i;

    .line 149
    .line 150
    invoke-static {v9, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 155
    .line 156
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 160
    .line 161
    invoke-interface {v14}, Lz0/n;->k()Lz0/c;

    .line 162
    .line 163
    .line 164
    move-result-object v11

    .line 165
    if-eqz v11, :cond_d

    .line 166
    .line 167
    invoke-interface {v14}, Lz0/n;->G()V

    .line 168
    .line 169
    .line 170
    invoke-interface {v14}, Lz0/n;->g()Z

    .line 171
    .line 172
    .line 173
    move-result v11

    .line 174
    if-eqz v11, :cond_5

    .line 175
    .line 176
    invoke-interface {v14, v10}, Lz0/n;->H(Loi/a;)V

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_5
    invoke-interface {v14}, Lz0/n;->r()V

    .line 181
    .line 182
    .line 183
    :goto_2
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 184
    .line 185
    invoke-static {v5, v10, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 186
    .line 187
    .line 188
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 189
    .line 190
    invoke-static {v8, v5, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 198
    .line 199
    invoke-static {v14, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 200
    .line 201
    .line 202
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 203
    .line 204
    invoke-static {v14, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 205
    .line 206
    .line 207
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 208
    .line 209
    invoke-static {v9, v5, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 210
    .line 211
    .line 212
    const v5, -0x70d50984

    .line 213
    .line 214
    .line 215
    invoke-interface {v14, v5}, Lz0/n;->P(I)V

    .line 216
    .line 217
    .line 218
    const v16, 0x7f7fffff    # Float.MAX_VALUE

    .line 219
    .line 220
    .line 221
    const-string v17, "invalid weight; must be greater than zero"

    .line 222
    .line 223
    const-wide/16 v18, 0x0

    .line 224
    .line 225
    const/high16 v5, 0x3f800000    # 1.0f

    .line 226
    .line 227
    if-gt v3, v4, :cond_8

    .line 228
    .line 229
    move v6, v3

    .line 230
    :goto_3
    sget-object v8, LRb/n;->h:Lz0/E1;

    .line 231
    .line 232
    invoke-interface {v14, v8}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v8

    .line 236
    check-cast v8, LZb/g;

    .line 237
    .line 238
    iget-object v9, v0, LSb/F3;->d:LO0/i;

    .line 239
    .line 240
    float-to-double v10, v5

    .line 241
    cmpl-double v10, v10, v18

    .line 242
    .line 243
    if-lez v10, :cond_6

    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_6
    invoke-static/range {v17 .. v17}, LT/a;->a(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    :goto_4
    new-instance v10, LS/x0;

    .line 250
    .line 251
    cmpl-float v11, v5, v16

    .line 252
    .line 253
    if-lez v11, :cond_7

    .line 254
    .line 255
    move/from16 v11, v16

    .line 256
    .line 257
    goto :goto_5

    .line 258
    :cond_7
    move v11, v5

    .line 259
    :goto_5
    invoke-direct {v10, v11, v1}, LS/x0;-><init>(FZ)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v9, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 263
    .line 264
    .line 265
    move-result-object v9

    .line 266
    move v10, v4

    .line 267
    move-object v4, v8

    .line 268
    sget-object v8, LW8/d;->Stacked:LW8/d;

    .line 269
    .line 270
    iget-object v11, v0, LSb/F3;->f:Loi/q;

    .line 271
    .line 272
    iget-object v12, v0, LSb/F3;->g:Loi/p;

    .line 273
    .line 274
    const/4 v13, 0x0

    .line 275
    const v15, 0x6006c00

    .line 276
    .line 277
    .line 278
    move/from16 v20, v7

    .line 279
    .line 280
    iget-object v7, v0, LSb/F3;->b:Ljava/util/List;

    .line 281
    .line 282
    move/from16 v21, v5

    .line 283
    .line 284
    move-object v5, v9

    .line 285
    const/4 v9, 0x0

    .line 286
    move/from16 v22, v10

    .line 287
    .line 288
    iget-object v10, v0, LSb/F3;->e:Ljava/lang/String;

    .line 289
    .line 290
    move/from16 v23, v1

    .line 291
    .line 292
    move/from16 v1, v22

    .line 293
    .line 294
    invoke-interface/range {v4 .. v15}, LZb/g;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 295
    .line 296
    .line 297
    if-eq v6, v1, :cond_9

    .line 298
    .line 299
    add-int/lit8 v6, v6, 0x1

    .line 300
    .line 301
    move v4, v1

    .line 302
    move/from16 v7, v20

    .line 303
    .line 304
    move/from16 v1, v23

    .line 305
    .line 306
    const/high16 v5, 0x3f800000    # 1.0f

    .line 307
    .line 308
    goto :goto_3

    .line 309
    :cond_8
    move/from16 v23, v1

    .line 310
    .line 311
    move v1, v4

    .line 312
    move/from16 v20, v7

    .line 313
    .line 314
    :cond_9
    invoke-interface {v14}, Lz0/n;->J()V

    .line 315
    .line 316
    .line 317
    sub-int v4, v1, v3

    .line 318
    .line 319
    add-int/lit8 v4, v4, 0x1

    .line 320
    .line 321
    sub-int/2addr v2, v4

    .line 322
    const v0, -0x70d4b082

    .line 323
    .line 324
    .line 325
    invoke-interface {v14, v0}, Lz0/n;->P(I)V

    .line 326
    .line 327
    .line 328
    move/from16 v7, v20

    .line 329
    .line 330
    :goto_6
    if-ge v7, v2, :cond_c

    .line 331
    .line 332
    const/high16 v0, 0x3f800000    # 1.0f

    .line 333
    .line 334
    float-to-double v3, v0

    .line 335
    cmpl-double v1, v3, v18

    .line 336
    .line 337
    if-lez v1, :cond_a

    .line 338
    .line 339
    goto :goto_7

    .line 340
    :cond_a
    invoke-static/range {v17 .. v17}, LT/a;->a(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    :goto_7
    new-instance v1, LS/x0;

    .line 344
    .line 345
    cmpl-float v3, v0, v16

    .line 346
    .line 347
    if-lez v3, :cond_b

    .line 348
    .line 349
    move/from16 v5, v16

    .line 350
    .line 351
    :goto_8
    move/from16 v3, v23

    .line 352
    .line 353
    goto :goto_9

    .line 354
    :cond_b
    move v5, v0

    .line 355
    goto :goto_8

    .line 356
    :goto_9
    invoke-direct {v1, v5, v3}, LS/x0;-><init>(FZ)V

    .line 357
    .line 358
    .line 359
    invoke-static {v1, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 360
    .line 361
    .line 362
    add-int/2addr v7, v3

    .line 363
    move/from16 v23, v3

    .line 364
    .line 365
    goto :goto_6

    .line 366
    :cond_c
    invoke-interface {v14}, Lz0/n;->J()V

    .line 367
    .line 368
    .line 369
    invoke-interface {v14}, Lz0/n;->u()V

    .line 370
    .line 371
    .line 372
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 373
    .line 374
    return-object v0

    .line 375
    :cond_d
    invoke-static {}, LNj/K;->g()V

    .line 376
    .line 377
    .line 378
    const/4 v0, 0x0

    .line 379
    throw v0
.end method
