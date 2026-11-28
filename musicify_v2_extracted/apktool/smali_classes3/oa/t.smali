.class public final Loa/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Link;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:I

.field public final synthetic e:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;LO0/i;Ljava/util/List;ILoi/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "LO0/i;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Link;",
            ">;I",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loa/t;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 5
    .line 6
    iput-object p2, p0, Loa/t;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Loa/t;->c:Ljava/util/List;

    .line 9
    .line 10
    iput p4, p0, Loa/t;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Loa/t;->e:Loi/q;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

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
    move-object/from16 v6, p2

    .line 8
    .line 9
    check-cast v6, Lz0/n;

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
    const-string v3, "$this$item"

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
    invoke-interface {v6}, Lz0/n;->j()Z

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
    invoke-interface {v6}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_9

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Loa/t;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const v1, 0x785b9e2d

    .line 49
    .line 50
    .line 51
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    const/16 v8, 0x6000

    .line 57
    .line 58
    const/16 v9, 0x2c

    .line 59
    .line 60
    iget-object v2, v0, Loa/t;->b:LO0/i;

    .line 61
    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v5, 0x0

    .line 64
    move-object v7, v6

    .line 65
    const/4 v6, 0x0

    .line 66
    invoke-static/range {v2 .. v9}, LSb/Z3;->a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    move-object v7, v6

    .line 71
    :goto_1
    invoke-interface {v7}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 75
    .line 76
    sget-object v2, LRb/n;->c:Lz0/E1;

    .line 77
    .line 78
    invoke-interface {v7, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Lbc/l;

    .line 83
    .line 84
    iget v2, v2, Lbc/l;->b:F

    .line 85
    .line 86
    const/4 v3, 0x0

    .line 87
    const/16 v6, 0xe

    .line 88
    .line 89
    const/4 v4, 0x0

    .line 90
    const/4 v5, 0x0

    .line 91
    invoke-static/range {v1 .. v6}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    sget-object v3, LS/e;->c:LS/e$l;

    .line 96
    .line 97
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 98
    .line 99
    const/4 v8, 0x0

    .line 100
    invoke-static {v3, v4, v7, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-interface {v7}, Lz0/n;->m()J

    .line 105
    .line 106
    .line 107
    move-result-wide v4

    .line 108
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-static {v2, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 121
    .line 122
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 126
    .line 127
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    const/4 v10, 0x0

    .line 132
    if-eqz v9, :cond_b

    .line 133
    .line 134
    invoke-interface {v7}, Lz0/n;->G()V

    .line 135
    .line 136
    .line 137
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 138
    .line 139
    .line 140
    move-result v9

    .line 141
    if-eqz v9, :cond_3

    .line 142
    .line 143
    invoke-interface {v7, v6}, Lz0/n;->H(Loi/a;)V

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_3
    invoke-interface {v7}, Lz0/n;->r()V

    .line 148
    .line 149
    .line 150
    :goto_2
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 151
    .line 152
    invoke-static {v3, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 153
    .line 154
    .line 155
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 156
    .line 157
    invoke-static {v5, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 158
    .line 159
    .line 160
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 165
    .line 166
    invoke-static {v7, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 167
    .line 168
    .line 169
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 170
    .line 171
    invoke-static {v7, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 172
    .line 173
    .line 174
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 175
    .line 176
    invoke-static {v2, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 177
    .line 178
    .line 179
    const v2, -0x734ecdb9

    .line 180
    .line 181
    .line 182
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 183
    .line 184
    .line 185
    iget-object v14, v0, Loa/t;->c:Ljava/util/List;

    .line 186
    .line 187
    move-object v2, v14

    .line 188
    check-cast v2, Ljava/lang/Iterable;

    .line 189
    .line 190
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 191
    .line 192
    .line 193
    move-result-object v9

    .line 194
    move v13, v8

    .line 195
    :goto_3
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    if-eqz v2, :cond_a

    .line 200
    .line 201
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    add-int/lit8 v18, v13, 0x1

    .line 206
    .line 207
    if-ltz v13, :cond_9

    .line 208
    .line 209
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Link;

    .line 210
    .line 211
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Link;->getLabel()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Link;->getUrl()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    if-eqz v2, :cond_4

    .line 224
    .line 225
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    goto :goto_4

    .line 230
    :cond_4
    move-object v2, v10

    .line 231
    :goto_4
    if-eqz v2, :cond_5

    .line 232
    .line 233
    const-string v4, "fcId"

    .line 234
    .line 235
    invoke-virtual {v2, v4}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    goto :goto_5

    .line 240
    :cond_5
    move-object v2, v10

    .line 241
    :goto_5
    if-lez v13, :cond_6

    .line 242
    .line 243
    const/4 v4, 0x1

    .line 244
    goto :goto_6

    .line 245
    :cond_6
    move v4, v8

    .line 246
    :goto_6
    const v5, 0x1aa8f4f1

    .line 247
    .line 248
    .line 249
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    .line 250
    .line 251
    .line 252
    iget v15, v0, Loa/t;->d:I

    .line 253
    .line 254
    invoke-interface {v7, v15}, Lz0/n;->e(I)Z

    .line 255
    .line 256
    .line 257
    move-result v5

    .line 258
    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v6

    .line 262
    or-int/2addr v5, v6

    .line 263
    invoke-interface {v7, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v6

    .line 267
    or-int/2addr v5, v6

    .line 268
    iget-object v12, v0, Loa/t;->e:Loi/q;

    .line 269
    .line 270
    invoke-interface {v7, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v6

    .line 274
    or-int/2addr v5, v6

    .line 275
    invoke-interface {v7, v13}, Lz0/n;->e(I)Z

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    or-int/2addr v5, v6

    .line 280
    invoke-interface {v7, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v6

    .line 284
    or-int/2addr v5, v6

    .line 285
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    if-nez v5, :cond_8

    .line 290
    .line 291
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 292
    .line 293
    if-ne v6, v5, :cond_7

    .line 294
    .line 295
    goto :goto_7

    .line 296
    :cond_7
    move-object/from16 v16, v3

    .line 297
    .line 298
    goto :goto_8

    .line 299
    :cond_8
    :goto_7
    new-instance v11, Loa/s;

    .line 300
    .line 301
    move-object/from16 v17, v2

    .line 302
    .line 303
    move-object/from16 v16, v3

    .line 304
    .line 305
    invoke-direct/range {v11 .. v17}, Loa/s;-><init>(Loi/q;ILjava/util/List;ILjava/lang/String;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-interface {v7, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    move-object v6, v11

    .line 312
    :goto_8
    move-object v5, v6

    .line 313
    check-cast v5, Loi/a;

    .line 314
    .line 315
    invoke-interface {v7}, Lz0/n;->J()V

    .line 316
    .line 317
    .line 318
    const/4 v2, 0x0

    .line 319
    move-object v6, v7

    .line 320
    const/4 v7, 0x0

    .line 321
    move-object/from16 v3, v16

    .line 322
    .line 323
    invoke-static/range {v2 .. v7}, LVb/G;->a(LO0/i$a;Ljava/lang/String;ZLoi/a;Lz0/n;I)V

    .line 324
    .line 325
    .line 326
    move-object v7, v6

    .line 327
    move/from16 v13, v18

    .line 328
    .line 329
    goto/16 :goto_3

    .line 330
    .line 331
    :cond_9
    invoke-static {}, Lbi/o;->z()V

    .line 332
    .line 333
    .line 334
    throw v10

    .line 335
    :cond_a
    invoke-interface {v7}, Lz0/n;->J()V

    .line 336
    .line 337
    .line 338
    invoke-interface {v7}, Lz0/n;->u()V

    .line 339
    .line 340
    .line 341
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 342
    .line 343
    invoke-interface {v7, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    check-cast v0, Lbc/l;

    .line 348
    .line 349
    iget v0, v0, Lbc/l;->h:F

    .line 350
    .line 351
    invoke-static {v1, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-static {v0, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 356
    .line 357
    .line 358
    :goto_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 359
    .line 360
    return-object v0

    .line 361
    :cond_b
    invoke-static {}, LNj/K;->g()V

    .line 362
    .line 363
    .line 364
    throw v10
.end method
