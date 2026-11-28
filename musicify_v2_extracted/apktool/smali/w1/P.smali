.class public final Lw1/P;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:[Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/util/Comparator<",
            "Lw1/y;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Lw1/P$a;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [Ljava/util/Comparator;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v0, :cond_1

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    sget-object v3, Lw1/m;->a:Lw1/m;

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    sget-object v3, Lw1/j;->a:Lw1/j;

    .line 13
    .line 14
    :goto_1
    sget-object v4, Lo1/E;->u0:Lo1/E$c;

    .line 15
    .line 16
    new-instance v4, Lw1/P$b;

    .line 17
    .line 18
    invoke-direct {v4, v3}, Lw1/P$b;-><init>(Ljava/util/Comparator;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lw1/P$c;

    .line 22
    .line 23
    invoke-direct {v3, v4}, Lw1/P$c;-><init>(Lw1/P$b;)V

    .line 24
    .line 25
    .line 26
    aput-object v3, v1, v2

    .line 27
    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sput-object v1, Lw1/P;->a:[Ljava/util/Comparator;

    .line 32
    .line 33
    sget-object v0, Lw1/P$a;->a:Lw1/P$a;

    .line 34
    .line 35
    sput-object v0, Lw1/P;->b:Lw1/P$a;

    .line 36
    .line 37
    return-void
.end method

.method public static final a(Lw1/y;Ljava/util/ArrayList;LY5/t;Lp1/x;LF/B;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    sget-object v1, Lw1/D;->m:Lw1/K;

    .line 4
    .line 5
    sget-object v2, Lw1/Q;->a:Lw1/Q;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lw1/q;->q(Lw1/K;Loi/a;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p3, p0}, Lp1/x;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    :cond_0
    invoke-virtual {p2, p0}, LY5/t;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    :cond_1
    const/4 v1, 0x7

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-static {v1, p0}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p0, p2, p3, p1}, Lw1/P;->b(Lw1/y;LY5/t;Lp1/x;Ljava/util/List;)Ljava/util/ArrayList;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget p0, p0, Lw1/y;->g:I

    .line 58
    .line 59
    invoke-virtual {p4, p0, p1}, LF/B;->i(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    invoke-static {v1, p0}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    move-object v0, p0

    .line 68
    check-cast v0, Ljava/util/Collection;

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    const/4 v1, 0x0

    .line 75
    :goto_0
    if-ge v1, v0, :cond_3

    .line 76
    .line 77
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Lw1/y;

    .line 82
    .line 83
    invoke-static {v2, p1, p2, p3, p4}, Lw1/P;->a(Lw1/y;Ljava/util/ArrayList;LY5/t;Lp1/x;LF/B;)V

    .line 84
    .line 85
    .line 86
    add-int/lit8 v1, v1, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    return-void
.end method

.method public static final b(Lw1/y;LY5/t;Lp1/x;Ljava/util/List;)Ljava/util/ArrayList;
    .locals 18

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sget-object v3, LF/l;->a:LF/B;

    .line 7
    .line 8
    new-instance v3, LF/B;

    .line 9
    .line 10
    invoke-direct {v3}, LF/B;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v4, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    move-object v5, v1

    .line 19
    check-cast v5, Ljava/util/Collection;

    .line 20
    .line 21
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v7, 0x0

    .line 26
    :goto_0
    if-ge v7, v5, :cond_0

    .line 27
    .line 28
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v8

    .line 32
    check-cast v8, Lw1/y;

    .line 33
    .line 34
    move-object/from16 v9, p1

    .line 35
    .line 36
    invoke-static {v8, v4, v9, v0, v3}, Lw1/P;->a(Lw1/y;Ljava/util/ArrayList;LY5/t;Lp1/x;LF/B;)V

    .line 37
    .line 38
    .line 39
    add-int/2addr v7, v2

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object/from16 v7, p0

    .line 42
    .line 43
    iget-object v1, v7, Lw1/y;->c:Lo1/E;

    .line 44
    .line 45
    iget-object v1, v1, Lo1/E;->c0:LO1/n;

    .line 46
    .line 47
    sget-object v5, LO1/n;->Rtl:LO1/n;

    .line 48
    .line 49
    if-ne v1, v5, :cond_1

    .line 50
    .line 51
    move v1, v2

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v1, 0x0

    .line 54
    :goto_1
    new-instance v5, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    div-int/lit8 v7, v7, 0x2

    .line 61
    .line 62
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-static {v4}, Lbi/o;->s(Ljava/util/List;)I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    if-ltz v7, :cond_7

    .line 70
    .line 71
    const/4 v8, 0x0

    .line 72
    :goto_2
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    check-cast v9, Lw1/y;

    .line 77
    .line 78
    if-eqz v8, :cond_5

    .line 79
    .line 80
    invoke-virtual {v9}, Lw1/y;->h()LU0/d;

    .line 81
    .line 82
    .line 83
    move-result-object v10

    .line 84
    invoke-virtual {v9}, Lw1/y;->h()LU0/d;

    .line 85
    .line 86
    .line 87
    move-result-object v11

    .line 88
    iget v10, v10, LU0/d;->b:F

    .line 89
    .line 90
    iget v11, v11, LU0/d;->d:F

    .line 91
    .line 92
    cmpl-float v12, v10, v11

    .line 93
    .line 94
    if-ltz v12, :cond_2

    .line 95
    .line 96
    move v12, v2

    .line 97
    goto :goto_3

    .line 98
    :cond_2
    const/4 v12, 0x0

    .line 99
    :goto_3
    invoke-static {v5}, Lbi/o;->s(Ljava/util/List;)I

    .line 100
    .line 101
    .line 102
    move-result v13

    .line 103
    if-ltz v13, :cond_5

    .line 104
    .line 105
    const/4 v14, 0x0

    .line 106
    :goto_4
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v15

    .line 110
    check-cast v15, Lkotlin/Pair;

    .line 111
    .line 112
    invoke-virtual {v15}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v15

    .line 116
    check-cast v15, LU0/d;

    .line 117
    .line 118
    move/from16 v16, v2

    .line 119
    .line 120
    iget v2, v15, LU0/d;->b:F

    .line 121
    .line 122
    iget v6, v15, LU0/d;->d:F

    .line 123
    .line 124
    cmpl-float v17, v2, v6

    .line 125
    .line 126
    if-ltz v17, :cond_3

    .line 127
    .line 128
    move/from16 v17, v16

    .line 129
    .line 130
    goto :goto_5

    .line 131
    :cond_3
    const/16 v17, 0x0

    .line 132
    .line 133
    :goto_5
    if-nez v12, :cond_4

    .line 134
    .line 135
    if-nez v17, :cond_4

    .line 136
    .line 137
    invoke-static {v10, v2}, Ljava/lang/Math;->max(FF)F

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    invoke-static {v11, v6}, Ljava/lang/Math;->min(FF)F

    .line 142
    .line 143
    .line 144
    move-result v17

    .line 145
    cmpg-float v2, v2, v17

    .line 146
    .line 147
    if-gez v2, :cond_4

    .line 148
    .line 149
    new-instance v2, LU0/d;

    .line 150
    .line 151
    iget v12, v15, LU0/d;->a:F

    .line 152
    .line 153
    const/4 v13, 0x0

    .line 154
    invoke-static {v12, v13}, Ljava/lang/Math;->max(FF)F

    .line 155
    .line 156
    .line 157
    move-result v12

    .line 158
    iget v13, v15, LU0/d;->b:F

    .line 159
    .line 160
    invoke-static {v13, v10}, Ljava/lang/Math;->max(FF)F

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    iget v13, v15, LU0/d;->c:F

    .line 165
    .line 166
    const/high16 v15, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 167
    .line 168
    invoke-static {v13, v15}, Ljava/lang/Math;->min(FF)F

    .line 169
    .line 170
    .line 171
    move-result v13

    .line 172
    invoke-static {v6, v11}, Ljava/lang/Math;->min(FF)F

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    invoke-direct {v2, v12, v10, v13, v6}, LU0/d;-><init>(FFFF)V

    .line 177
    .line 178
    .line 179
    new-instance v6, Lkotlin/Pair;

    .line 180
    .line 181
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    check-cast v10, Lkotlin/Pair;

    .line 186
    .line 187
    invoke-virtual {v10}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v10

    .line 191
    invoke-direct {v6, v2, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v5, v14, v6}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    check-cast v2, Lkotlin/Pair;

    .line 202
    .line 203
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    check-cast v2, Ljava/util/List;

    .line 208
    .line 209
    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    goto :goto_6

    .line 213
    :cond_4
    if-eq v14, v13, :cond_6

    .line 214
    .line 215
    add-int/lit8 v14, v14, 0x1

    .line 216
    .line 217
    move/from16 v2, v16

    .line 218
    .line 219
    goto :goto_4

    .line 220
    :cond_5
    move/from16 v16, v2

    .line 221
    .line 222
    :cond_6
    invoke-virtual {v9}, Lw1/y;->h()LU0/d;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    new-instance v6, Lkotlin/Pair;

    .line 227
    .line 228
    filled-new-array {v9}, [Lw1/y;

    .line 229
    .line 230
    .line 231
    move-result-object v9

    .line 232
    invoke-static {v9}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 233
    .line 234
    .line 235
    move-result-object v9

    .line 236
    invoke-direct {v6, v2, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    :goto_6
    if-eq v8, v7, :cond_8

    .line 243
    .line 244
    add-int/lit8 v8, v8, 0x1

    .line 245
    .line 246
    move/from16 v2, v16

    .line 247
    .line 248
    goto/16 :goto_2

    .line 249
    .line 250
    :cond_7
    move/from16 v16, v2

    .line 251
    .line 252
    :cond_8
    sget-object v2, Lw1/S;->a:Lw1/S;

    .line 253
    .line 254
    invoke-static {v5, v2}, Lbi/s;->P(Ljava/util/List;Ljava/util/Comparator;)V

    .line 255
    .line 256
    .line 257
    new-instance v2, Ljava/util/ArrayList;

    .line 258
    .line 259
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 260
    .line 261
    .line 262
    xor-int/lit8 v1, v1, 0x1

    .line 263
    .line 264
    sget-object v4, Lw1/P;->a:[Ljava/util/Comparator;

    .line 265
    .line 266
    aget-object v1, v4, v1

    .line 267
    .line 268
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    const/4 v6, 0x0

    .line 273
    :goto_7
    if-ge v6, v4, :cond_9

    .line 274
    .line 275
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v7

    .line 279
    check-cast v7, Lkotlin/Pair;

    .line 280
    .line 281
    invoke-virtual {v7}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v8

    .line 285
    check-cast v8, Ljava/util/List;

    .line 286
    .line 287
    invoke-static {v8, v1}, Lbi/s;->P(Ljava/util/List;Ljava/util/Comparator;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v7}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v7

    .line 294
    check-cast v7, Ljava/util/Collection;

    .line 295
    .line 296
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 297
    .line 298
    .line 299
    add-int/lit8 v6, v6, 0x1

    .line 300
    .line 301
    goto :goto_7

    .line 302
    :cond_9
    new-instance v1, Lw1/M;

    .line 303
    .line 304
    sget-object v4, Lw1/P;->b:Lw1/P$a;

    .line 305
    .line 306
    invoke-direct {v1, v4}, Lw1/M;-><init>(Lw1/P$a;)V

    .line 307
    .line 308
    .line 309
    invoke-static {v2, v1}, Lbi/s;->P(Ljava/util/List;Ljava/util/Comparator;)V

    .line 310
    .line 311
    .line 312
    const/4 v6, 0x0

    .line 313
    :goto_8
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-gt v6, v1, :cond_c

    .line 318
    .line 319
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    check-cast v1, Lw1/y;

    .line 324
    .line 325
    iget v1, v1, Lw1/y;->g:I

    .line 326
    .line 327
    invoke-virtual {v3, v1}, LF/k;->b(I)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    check-cast v1, Ljava/util/List;

    .line 332
    .line 333
    if-eqz v1, :cond_b

    .line 334
    .line 335
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    invoke-virtual {v0, v4}, Lp1/x;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v4

    .line 343
    check-cast v4, Ljava/lang/Boolean;

    .line 344
    .line 345
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 346
    .line 347
    .line 348
    move-result v4

    .line 349
    if-nez v4, :cond_a

    .line 350
    .line 351
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    goto :goto_9

    .line 355
    :cond_a
    add-int/lit8 v6, v6, 0x1

    .line 356
    .line 357
    :goto_9
    move-object v4, v1

    .line 358
    check-cast v4, Ljava/util/Collection;

    .line 359
    .line 360
    invoke-virtual {v2, v6, v4}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 361
    .line 362
    .line 363
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 364
    .line 365
    .line 366
    move-result v1

    .line 367
    add-int/2addr v6, v1

    .line 368
    goto :goto_8

    .line 369
    :cond_b
    add-int/lit8 v6, v6, 0x1

    .line 370
    .line 371
    goto :goto_8

    .line 372
    :cond_c
    return-object v2
.end method
