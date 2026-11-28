.class public final Luc/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/z;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lmc/H;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;Landroid/content/Context;Lmc/H;ZZLz0/t0;Lz0/t0;Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    sget v0, Loc/b;->a:F

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Luc/t;->a:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    iput-object p2, p0, Luc/t;->b:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p3, p0, Luc/t;->c:Lmc/H;

    .line 11
    .line 12
    iput-boolean p4, p0, Luc/t;->d:Z

    .line 13
    .line 14
    iput-boolean p5, p0, Luc/t;->e:Z

    .line 15
    .line 16
    iput-object p6, p0, Luc/t;->f:Lz0/t0;

    .line 17
    .line 18
    iput-object p7, p0, Luc/t;->g:Lz0/t0;

    .line 19
    .line 20
    iput-object p8, p0, Luc/t;->h:Ljava/util/ArrayList;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lg3/z;

    .line 6
    .line 7
    move-object/from16 v11, p2

    .line 8
    .line 9
    check-cast v11, Lz0/n;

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
    const-string v2, "$this$Row"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v14, v0, Luc/t;->f:Lz0/t0;

    .line 24
    .line 25
    invoke-interface {v14}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 36
    .line 37
    const-string v4, "getString(...)"

    .line 38
    .line 39
    iget-object v5, v0, Luc/t;->g:Lz0/t0;

    .line 40
    .line 41
    iget-object v6, v0, Luc/t;->b:Landroid/content/Context;

    .line 42
    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    const v2, 0x72229d97

    .line 46
    .line 47
    .line 48
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 49
    .line 50
    .line 51
    sget v2, Loc/b;->a:F

    .line 52
    .line 53
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Lmc/O$d;

    .line 58
    .line 59
    iget-object v2, v2, Lmc/O$d;->a:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    check-cast v7, Lmc/O$d;

    .line 66
    .line 67
    iget-object v7, v7, Lmc/O$d;->b:Ljava/lang/String;

    .line 68
    .line 69
    const v8, 0x7f1401f9

    .line 70
    .line 71
    .line 72
    invoke-virtual {v6, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    const v9, 0x7f14022c

    .line 77
    .line 78
    .line 79
    invoke-virtual {v6, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v9

    .line 83
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    sget-object v4, Lmc/O;->a:Lmc/O;

    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    invoke-static {v6}, Lmc/O;->g(Landroid/content/Context;)Landroid/content/Intent;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-static {v4}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    check-cast v10, Lmc/O$d;

    .line 104
    .line 105
    iget-boolean v10, v10, Lmc/O$d;->i:Z

    .line 106
    .line 107
    const v12, 0x2cf92dec

    .line 108
    .line 109
    .line 110
    invoke-interface {v11, v12}, Lz0/n;->P(I)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v12

    .line 117
    if-ne v12, v3, :cond_0

    .line 118
    .line 119
    new-instance v12, LRb/m;

    .line 120
    .line 121
    const/4 v3, 0x4

    .line 122
    invoke-direct {v12, v3}, LRb/m;-><init>(I)V

    .line 123
    .line 124
    .line 125
    invoke-interface {v11, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    :cond_0
    check-cast v12, Loi/a;

    .line 129
    .line 130
    invoke-interface {v11}, Lz0/n;->J()V

    .line 131
    .line 132
    .line 133
    invoke-static {v12, v11}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    move-object v12, v6

    .line 138
    move-object v6, v8

    .line 139
    move-object v8, v4

    .line 140
    move-object v4, v2

    .line 141
    iget-object v2, v0, Luc/t;->a:Landroid/graphics/Bitmap;

    .line 142
    .line 143
    move-object v13, v5

    .line 144
    move-object v5, v7

    .line 145
    move-object v7, v9

    .line 146
    move v9, v10

    .line 147
    move-object v10, v3

    .line 148
    const v3, 0x7f08078a

    .line 149
    .line 150
    .line 151
    move-object/from16 v16, v12

    .line 152
    .line 153
    const/16 v12, 0x1b0

    .line 154
    .line 155
    move-object/from16 v17, v13

    .line 156
    .line 157
    const/4 v13, 0x0

    .line 158
    move-object/from16 v15, v16

    .line 159
    .line 160
    move-object/from16 v18, v17

    .line 161
    .line 162
    invoke-static/range {v2 .. v13}, Luc/G;->a(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;Lz0/n;II)V

    .line 163
    .line 164
    .line 165
    invoke-interface {v11}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_1
    move-object/from16 v18, v5

    .line 171
    .line 172
    move-object v15, v6

    .line 173
    iget-object v2, v0, Luc/t;->c:Lmc/H;

    .line 174
    .line 175
    if-eqz v2, :cond_4

    .line 176
    .line 177
    const v5, 0x72304116

    .line 178
    .line 179
    .line 180
    invoke-interface {v11, v5}, Lz0/n;->P(I)V

    .line 181
    .line 182
    .line 183
    sget v5, Loc/b;->a:F

    .line 184
    .line 185
    invoke-static {v2}, Lpc/I;->d(Lmc/a;)I

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    invoke-static {v2}, Luc/G;->i(Lmc/H;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    iget-object v7, v2, Lmc/H;->b:Ljava/lang/String;

    .line 194
    .line 195
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    const v8, 0x7f14022b

    .line 200
    .line 201
    .line 202
    invoke-virtual {v15, v8, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    sget-object v4, Lmc/O;->a:Lmc/O;

    .line 210
    .line 211
    iget-object v8, v2, Lmc/H;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 212
    .line 213
    const/4 v9, 0x2

    .line 214
    invoke-static {v4, v8, v9}, Lmc/O;->f(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Landroid/content/Intent;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    invoke-static {v4}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 219
    .line 220
    .line 221
    move-result-object v8

    .line 222
    const v4, 0x2cf9949f

    .line 223
    .line 224
    .line 225
    invoke-interface {v11, v4}, Lz0/n;->P(I)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v11, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v9

    .line 236
    if-nez v4, :cond_2

    .line 237
    .line 238
    if-ne v9, v3, :cond_3

    .line 239
    .line 240
    :cond_2
    new-instance v9, LI/q0;

    .line 241
    .line 242
    const/16 v3, 0xd

    .line 243
    .line 244
    invoke-direct {v9, v2, v3}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 245
    .line 246
    .line 247
    invoke-interface {v11, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    :cond_3
    check-cast v9, Loi/a;

    .line 251
    .line 252
    invoke-interface {v11}, Lz0/n;->J()V

    .line 253
    .line 254
    .line 255
    invoke-static {v9, v11}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    move-object v4, v6

    .line 260
    const/4 v6, 0x0

    .line 261
    const/4 v9, 0x0

    .line 262
    iget-object v3, v0, Luc/t;->a:Landroid/graphics/Bitmap;

    .line 263
    .line 264
    iget-object v2, v2, Lmc/H;->f:Ljava/lang/String;

    .line 265
    .line 266
    const v12, 0x6000030

    .line 267
    .line 268
    .line 269
    const/16 v13, 0x20

    .line 270
    .line 271
    move/from16 v19, v5

    .line 272
    .line 273
    move-object v5, v2

    .line 274
    move-object v2, v3

    .line 275
    move/from16 v3, v19

    .line 276
    .line 277
    invoke-static/range {v2 .. v13}, Luc/G;->a(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;Lz0/n;II)V

    .line 278
    .line 279
    .line 280
    invoke-interface {v11}, Lz0/n;->J()V

    .line 281
    .line 282
    .line 283
    goto :goto_0

    .line 284
    :cond_4
    const v2, 0x723c21c0

    .line 285
    .line 286
    .line 287
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 288
    .line 289
    .line 290
    invoke-interface {v11}, Lz0/n;->J()V

    .line 291
    .line 292
    .line 293
    :goto_0
    iget-boolean v2, v0, Luc/t;->d:Z

    .line 294
    .line 295
    if-nez v2, :cond_5

    .line 296
    .line 297
    sget-object v2, LX2/s$a;->a:LX2/s$a;

    .line 298
    .line 299
    invoke-interface {v1, v2}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-static {v1}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    invoke-static {v1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    new-instance v2, LX2/a;

    .line 312
    .line 313
    const v3, 0x7f08087b

    .line 314
    .line 315
    .line 316
    invoke-direct {v2, v3}, LX2/a;-><init>(I)V

    .line 317
    .line 318
    .line 319
    iget-boolean v3, v0, Luc/t;->e:Z

    .line 320
    .line 321
    invoke-static {v3, v11}, Lpc/l;->b(ZLz0/n;)LX2/f;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    const/4 v9, 0x2

    .line 326
    invoke-static {v1, v2, v3, v9}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    new-instance v1, Luc/s;

    .line 331
    .line 332
    iget-object v0, v0, Luc/t;->h:Ljava/util/ArrayList;

    .line 333
    .line 334
    move-object/from16 v13, v18

    .line 335
    .line 336
    invoke-direct {v1, v15, v0, v14, v13}, Luc/s;-><init>(Landroid/content/Context;Ljava/util/ArrayList;Lz0/t0;Lz0/t0;)V

    .line 337
    .line 338
    .line 339
    const v0, 0x79654ffe

    .line 340
    .line 341
    .line 342
    const/4 v3, 0x1

    .line 343
    invoke-static {v0, v3, v1, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 344
    .line 345
    .line 346
    move-result-object v5

    .line 347
    const/16 v7, 0xc00

    .line 348
    .line 349
    const/4 v8, 0x4

    .line 350
    const/4 v3, 0x2

    .line 351
    const/4 v4, 0x0

    .line 352
    move-object v6, v11

    .line 353
    invoke-static/range {v2 .. v8}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 354
    .line 355
    .line 356
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 357
    .line 358
    return-object v0
.end method
