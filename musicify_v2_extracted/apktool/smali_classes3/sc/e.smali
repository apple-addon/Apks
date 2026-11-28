.class public final Lsc/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lsc/k;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(FLjava/util/List;)V
    .locals 1

    .line 1
    sget v0, Loc/b;->a:F

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lsc/e;->a:F

    .line 7
    .line 8
    iput-object p2, p0, Lsc/e;->b:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x6

    .line 5
    move-object/from16 v3, p1

    .line 6
    .line 7
    check-cast v3, LS/v;

    .line 8
    .line 9
    move-object/from16 v4, p2

    .line 10
    .line 11
    check-cast v4, Lz0/n;

    .line 12
    .line 13
    move-object/from16 v5, p3

    .line 14
    .line 15
    check-cast v5, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    const-string v6, "$this$BoxWithConstraints"

    .line 22
    .line 23
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    and-int/lit8 v6, v5, 0x6

    .line 27
    .line 28
    if-nez v6, :cond_1

    .line 29
    .line 30
    invoke-interface {v4, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_0

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v6, 0x2

    .line 39
    :goto_0
    or-int/2addr v5, v6

    .line 40
    :cond_1
    and-int/lit8 v5, v5, 0x13

    .line 41
    .line 42
    const/16 v6, 0x12

    .line 43
    .line 44
    if-ne v5, v6, :cond_3

    .line 45
    .line 46
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-nez v5, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-interface {v4}, Lz0/n;->I()V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_7

    .line 57
    .line 58
    :cond_3
    :goto_1
    invoke-interface {v3}, LS/v;->d()F

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    iget v5, v0, Lsc/e;->a:F

    .line 63
    .line 64
    div-float/2addr v3, v5

    .line 65
    float-to-int v3, v3

    .line 66
    const/4 v6, 0x3

    .line 67
    invoke-static {v3, v1, v6}, Lui/j;->h(III)I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    iget-object v0, v0, Lsc/e;->b:Ljava/util/List;

    .line 72
    .line 73
    check-cast v0, Ljava/lang/Iterable;

    .line 74
    .line 75
    invoke-static {v0, v3}, Lbi/v;->S(Ljava/lang/Iterable;I)Ljava/util/ArrayList;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 80
    .line 81
    const/high16 v7, 0x3f800000    # 1.0f

    .line 82
    .line 83
    invoke-static {v6, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    sget v9, Loc/b;->a:F

    .line 88
    .line 89
    sget-object v9, LS/e;->c:LS/e$l;

    .line 90
    .line 91
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 92
    .line 93
    const/4 v11, 0x0

    .line 94
    invoke-static {v9, v10, v4, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 95
    .line 96
    .line 97
    move-result-object v9

    .line 98
    invoke-interface {v4}, Lz0/n;->m()J

    .line 99
    .line 100
    .line 101
    move-result-wide v12

    .line 102
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 107
    .line 108
    .line 109
    move-result-object v12

    .line 110
    invoke-static {v8, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 115
    .line 116
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 120
    .line 121
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 122
    .line 123
    .line 124
    move-result-object v14

    .line 125
    const/4 v15, 0x0

    .line 126
    if-eqz v14, :cond_a

    .line 127
    .line 128
    invoke-interface {v4}, Lz0/n;->G()V

    .line 129
    .line 130
    .line 131
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 132
    .line 133
    .line 134
    move-result v14

    .line 135
    if-eqz v14, :cond_4

    .line 136
    .line 137
    invoke-interface {v4, v13}, Lz0/n;->H(Loi/a;)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_4
    invoke-interface {v4}, Lz0/n;->r()V

    .line 142
    .line 143
    .line 144
    :goto_2
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 145
    .line 146
    invoke-static {v9, v13, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 147
    .line 148
    .line 149
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 150
    .line 151
    invoke-static {v12, v9, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v9

    .line 158
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 159
    .line 160
    invoke-static {v4, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 161
    .line 162
    .line 163
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 164
    .line 165
    invoke-static {v4, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 166
    .line 167
    .line 168
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 169
    .line 170
    invoke-static {v8, v9, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 171
    .line 172
    .line 173
    const v8, -0x44dff8c7

    .line 174
    .line 175
    .line 176
    invoke-interface {v4, v8}, Lz0/n;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 184
    .line 185
    .line 186
    move-result v8

    .line 187
    if-eqz v8, :cond_9

    .line 188
    .line 189
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    check-cast v8, Ljava/util/List;

    .line 194
    .line 195
    invoke-static {v6, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v9

    .line 199
    sget-object v10, LS/e;->e:LS/e$c;

    .line 200
    .line 201
    sget-object v12, LO0/c$a;->j:LO0/e$b;

    .line 202
    .line 203
    invoke-static {v10, v12, v4, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 204
    .line 205
    .line 206
    move-result-object v10

    .line 207
    invoke-interface {v4}, Lz0/n;->m()J

    .line 208
    .line 209
    .line 210
    move-result-wide v12

    .line 211
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 216
    .line 217
    .line 218
    move-result-object v13

    .line 219
    invoke-static {v9, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 224
    .line 225
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 229
    .line 230
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 231
    .line 232
    .line 233
    move-result-object v16

    .line 234
    if-eqz v16, :cond_8

    .line 235
    .line 236
    invoke-interface {v4}, Lz0/n;->G()V

    .line 237
    .line 238
    .line 239
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 240
    .line 241
    .line 242
    move-result v16

    .line 243
    if-eqz v16, :cond_5

    .line 244
    .line 245
    invoke-interface {v4, v14}, Lz0/n;->H(Loi/a;)V

    .line 246
    .line 247
    .line 248
    goto :goto_4

    .line 249
    :cond_5
    invoke-interface {v4}, Lz0/n;->r()V

    .line 250
    .line 251
    .line 252
    :goto_4
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 253
    .line 254
    invoke-static {v10, v14, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 255
    .line 256
    .line 257
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 258
    .line 259
    invoke-static {v13, v10, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 263
    .line 264
    .line 265
    move-result-object v10

    .line 266
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 267
    .line 268
    invoke-static {v4, v10, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 269
    .line 270
    .line 271
    sget-object v10, Lo1/g$a;->h:Lo1/g$a$a;

    .line 272
    .line 273
    invoke-static {v4, v10}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 274
    .line 275
    .line 276
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 277
    .line 278
    invoke-static {v9, v10, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 279
    .line 280
    .line 281
    const v9, 0x42440361

    .line 282
    .line 283
    .line 284
    invoke-interface {v4, v9}, Lz0/n;->P(I)V

    .line 285
    .line 286
    .line 287
    move-object v9, v8

    .line 288
    check-cast v9, Ljava/lang/Iterable;

    .line 289
    .line 290
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 291
    .line 292
    .line 293
    move-result-object v9

    .line 294
    :goto_5
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 295
    .line 296
    .line 297
    move-result v10

    .line 298
    if-eqz v10, :cond_6

    .line 299
    .line 300
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v10

    .line 304
    check-cast v10, Lsc/k;

    .line 305
    .line 306
    const/16 v12, 0x1b0

    .line 307
    .line 308
    invoke-static {v10, v4, v12}, Lsc/y;->c(Lsc/k;Lz0/n;I)V

    .line 309
    .line 310
    .line 311
    goto :goto_5

    .line 312
    :cond_6
    invoke-interface {v4}, Lz0/n;->J()V

    .line 313
    .line 314
    .line 315
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 316
    .line 317
    .line 318
    move-result v8

    .line 319
    sub-int v8, v3, v8

    .line 320
    .line 321
    const v9, 0x42443a0e

    .line 322
    .line 323
    .line 324
    invoke-interface {v4, v9}, Lz0/n;->P(I)V

    .line 325
    .line 326
    .line 327
    move v9, v11

    .line 328
    :goto_6
    if-ge v9, v8, :cond_7

    .line 329
    .line 330
    invoke-static {v6, v5}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 331
    .line 332
    .line 333
    move-result-object v10

    .line 334
    invoke-static {v10, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 335
    .line 336
    .line 337
    add-int/2addr v9, v1

    .line 338
    goto :goto_6

    .line 339
    :cond_7
    invoke-interface {v4}, Lz0/n;->J()V

    .line 340
    .line 341
    .line 342
    invoke-interface {v4}, Lz0/n;->u()V

    .line 343
    .line 344
    .line 345
    goto/16 :goto_3

    .line 346
    .line 347
    :cond_8
    invoke-static {}, LNj/K;->g()V

    .line 348
    .line 349
    .line 350
    throw v15

    .line 351
    :cond_9
    invoke-interface {v4}, Lz0/n;->J()V

    .line 352
    .line 353
    .line 354
    invoke-interface {v4}, Lz0/n;->u()V

    .line 355
    .line 356
    .line 357
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 358
    .line 359
    return-object v0

    .line 360
    :cond_a
    invoke-static {}, LNj/K;->g()V

    .line 361
    .line 362
    .line 363
    throw v15
.end method
