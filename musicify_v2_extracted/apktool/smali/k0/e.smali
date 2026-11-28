.class public final Lk0/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk0/e$a;,
        Lk0/e$b;
    }
.end annotation


# instance fields
.field public final a:Lk0/h;

.field public b:Lk0/a;

.field public final c:Lz0/C0;

.field public final d:Lz0/C0;

.field public final e:LPe/d;

.field public final f:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lk0/e$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1, v1}, LNj/u0;->d(II)J

    .line 8
    .line 9
    .line 10
    move-result-wide v4

    .line 11
    new-instance v1, Lk0/h;

    .line 12
    .line 13
    const/4 v11, 0x0

    .line 14
    invoke-direct {v1, v11}, Lk0/h;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v1, v0, Lk0/e;->a:Lk0/h;

    .line 21
    .line 22
    new-instance v1, Lk0/a;

    .line 23
    .line 24
    new-instance v12, Lk0/b;

    .line 25
    .line 26
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-static {v2, v4, v5}, LNj/u0;->h(IJ)J

    .line 31
    .line 32
    .line 33
    move-result-wide v14

    .line 34
    const/16 v18, 0x0

    .line 35
    .line 36
    const/16 v19, 0x0

    .line 37
    .line 38
    const/16 v16, 0x0

    .line 39
    .line 40
    const/16 v17, 0x0

    .line 41
    .line 42
    const/16 v20, 0x3c

    .line 43
    .line 44
    move-object/from16 v13, p1

    .line 45
    .line 46
    invoke-direct/range {v12 .. v20}, Lk0/b;-><init>(Ljava/lang/CharSequence;JLz1/W;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;I)V

    .line 47
    .line 48
    .line 49
    const/16 v2, 0xe

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-direct {v1, v12, v3, v3, v2}, Lk0/a;-><init>(Lk0/b;Ll0/n;Ll0/D0;I)V

    .line 53
    .line 54
    .line 55
    iput-object v1, v0, Lk0/e;->b:Lk0/a;

    .line 56
    .line 57
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iput-object v1, v0, Lk0/e;->c:Lz0/C0;

    .line 64
    .line 65
    new-instance v2, Lk0/b;

    .line 66
    .line 67
    const/4 v8, 0x0

    .line 68
    const/4 v9, 0x0

    .line 69
    const/4 v6, 0x0

    .line 70
    const/4 v7, 0x0

    .line 71
    const/16 v10, 0x3c

    .line 72
    .line 73
    move-object/from16 v3, p1

    .line 74
    .line 75
    invoke-direct/range {v2 .. v10}, Lk0/b;-><init>(Ljava/lang/CharSequence;JLz1/W;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;I)V

    .line 76
    .line 77
    .line 78
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput-object v1, v0, Lk0/e;->d:Lz0/C0;

    .line 83
    .line 84
    new-instance v1, LPe/d;

    .line 85
    .line 86
    invoke-direct {v1, v0}, LPe/d;-><init>(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iput-object v1, v0, Lk0/e;->e:LPe/d;

    .line 90
    .line 91
    new-instance v1, LB0/c;

    .line 92
    .line 93
    const/16 v2, 0x10

    .line 94
    .line 95
    new-array v2, v2, [Lk0/e$a;

    .line 96
    .line 97
    invoke-direct {v1, v11, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iput-object v1, v0, Lk0/e;->f:LB0/c;

    .line 101
    .line 102
    return-void
.end method

.method public static final a(Lk0/e;Lb0/b1;ZLn0/c;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    invoke-virtual {v0}, Lk0/e;->b()Lk0/b;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    iget-object v5, v0, Lk0/e;->b:Lk0/a;

    .line 14
    .line 15
    invoke-virtual {v5}, Lk0/a;->a()Ll0/n;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    iget-object v5, v5, Ll0/n;->a:LB0/c;

    .line 20
    .line 21
    iget v5, v5, LB0/c;->c:I

    .line 22
    .line 23
    if-nez v5, :cond_2

    .line 24
    .line 25
    iget-wide v5, v4, Lk0/b;->d:J

    .line 26
    .line 27
    iget-object v7, v0, Lk0/e;->b:Lk0/a;

    .line 28
    .line 29
    iget-wide v7, v7, Lk0/a;->d:J

    .line 30
    .line 31
    invoke-static {v5, v6, v7, v8}, Lz1/W;->c(JJ)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    iget-object v1, v0, Lk0/e;->b:Lk0/a;

    .line 38
    .line 39
    iget-object v1, v1, Lk0/a;->e:Lz1/W;

    .line 40
    .line 41
    iget-object v3, v4, Lk0/b;->e:Lz1/W;

    .line 42
    .line 43
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    iget-object v1, v0, Lk0/e;->b:Lk0/a;

    .line 50
    .line 51
    iget-object v1, v1, Lk0/a;->g:Lkotlin/Pair;

    .line 52
    .line 53
    iget-object v3, v4, Lk0/b;->f:Lkotlin/Pair;

    .line 54
    .line 55
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    iget-object v1, v0, Lk0/e;->b:Lk0/a;

    .line 62
    .line 63
    iget-object v1, v1, Lk0/a;->f:LB0/c;

    .line 64
    .line 65
    iget-object v3, v4, Lk0/b;->a:Ljava/util/List;

    .line 66
    .line 67
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_0

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    return-void

    .line 75
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lk0/e;->b()Lk0/b;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    new-instance v3, Lk0/b;

    .line 80
    .line 81
    iget-object v4, v0, Lk0/e;->b:Lk0/a;

    .line 82
    .line 83
    iget-object v4, v4, Lk0/a;->b:Ll0/E0;

    .line 84
    .line 85
    invoke-virtual {v4}, Ll0/E0;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    iget-object v5, v0, Lk0/e;->b:Lk0/a;

    .line 90
    .line 91
    iget-wide v6, v5, Lk0/a;->d:J

    .line 92
    .line 93
    move-wide v8, v6

    .line 94
    iget-object v7, v5, Lk0/a;->e:Lz1/W;

    .line 95
    .line 96
    move-wide v9, v8

    .line 97
    iget-object v8, v5, Lk0/a;->g:Lkotlin/Pair;

    .line 98
    .line 99
    iget-object v5, v5, Lk0/a;->f:LB0/c;

    .line 100
    .line 101
    invoke-static {v7, v5}, Lk0/f;->a(Lz1/W;LB0/c;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    move-wide/from16 v23, v9

    .line 106
    .line 107
    move-object v9, v5

    .line 108
    move-wide/from16 v5, v23

    .line 109
    .line 110
    const/4 v10, 0x0

    .line 111
    const/16 v11, 0x20

    .line 112
    .line 113
    invoke-direct/range {v3 .. v11}, Lk0/b;-><init>(Ljava/lang/CharSequence;JLz1/W;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1, v3, v2}, Lk0/e;->d(Lk0/b;Lk0/b;Z)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_2
    iget-object v5, v0, Lk0/e;->b:Lk0/a;

    .line 121
    .line 122
    invoke-virtual {v5}, Lk0/a;->a()Ll0/n;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    iget-object v5, v5, Ll0/n;->a:LB0/c;

    .line 127
    .line 128
    iget v5, v5, LB0/c;->c:I

    .line 129
    .line 130
    const/4 v6, 0x1

    .line 131
    const/4 v7, 0x0

    .line 132
    if-eqz v5, :cond_3

    .line 133
    .line 134
    move v5, v6

    .line 135
    goto :goto_1

    .line 136
    :cond_3
    move v5, v7

    .line 137
    :goto_1
    new-instance v8, Lk0/b;

    .line 138
    .line 139
    iget-object v9, v0, Lk0/e;->b:Lk0/a;

    .line 140
    .line 141
    iget-object v9, v9, Lk0/a;->b:Ll0/E0;

    .line 142
    .line 143
    invoke-virtual {v9}, Ll0/E0;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    iget-object v10, v0, Lk0/e;->b:Lk0/a;

    .line 148
    .line 149
    iget-wide v11, v10, Lk0/a;->d:J

    .line 150
    .line 151
    move-wide v13, v11

    .line 152
    iget-object v12, v10, Lk0/a;->e:Lz1/W;

    .line 153
    .line 154
    move-wide v14, v13

    .line 155
    iget-object v13, v10, Lk0/a;->g:Lkotlin/Pair;

    .line 156
    .line 157
    iget-object v10, v10, Lk0/a;->f:LB0/c;

    .line 158
    .line 159
    invoke-static {v12, v10}, Lk0/f;->a(Lz1/W;LB0/c;)Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object v10

    .line 163
    move-wide/from16 v23, v14

    .line 164
    .line 165
    move-object v14, v10

    .line 166
    move-wide/from16 v10, v23

    .line 167
    .line 168
    const/4 v15, 0x0

    .line 169
    const/16 v16, 0x20

    .line 170
    .line 171
    invoke-direct/range {v8 .. v16}, Lk0/b;-><init>(Ljava/lang/CharSequence;JLz1/W;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;I)V

    .line 172
    .line 173
    .line 174
    if-nez v1, :cond_5

    .line 175
    .line 176
    if-eqz v5, :cond_4

    .line 177
    .line 178
    if-eqz v2, :cond_4

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_4
    move v6, v7

    .line 182
    :goto_2
    invoke-virtual {v0, v4, v8, v6}, Lk0/e;->d(Lk0/b;Lk0/b;Z)V

    .line 183
    .line 184
    .line 185
    iget-object v1, v0, Lk0/e;->b:Lk0/a;

    .line 186
    .line 187
    invoke-virtual {v1}, Lk0/a;->a()Ll0/n;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {v0, v4, v8, v1, v3}, Lk0/e;->c(Lk0/b;Lk0/b;Ll0/n;Ln0/c;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_5
    iget-object v5, v0, Lk0/e;->b:Lk0/a;

    .line 196
    .line 197
    invoke-virtual {v5}, Lk0/a;->a()Ll0/n;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    new-instance v7, Lk0/a;

    .line 202
    .line 203
    const/16 v9, 0x8

    .line 204
    .line 205
    const/4 v10, 0x0

    .line 206
    invoke-direct {v7, v8, v5, v10, v9}, Lk0/a;-><init>(Lk0/b;Ll0/n;Ll0/D0;I)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v7}, Lk0/a;->a()Ll0/n;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    iget-object v5, v5, Ll0/n;->a:LB0/c;

    .line 217
    .line 218
    iget v5, v5, LB0/c;->c:I

    .line 219
    .line 220
    const/4 v9, 0x1

    .line 221
    if-ne v5, v9, :cond_7

    .line 222
    .line 223
    invoke-virtual {v7}, Lk0/a;->a()Ll0/n;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-virtual {v5}, Ll0/n;->c()J

    .line 228
    .line 229
    .line 230
    move-result-wide v11

    .line 231
    invoke-static {v11, v12}, Lz1/W;->e(J)I

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    if-ne v5, v9, :cond_7

    .line 236
    .line 237
    iget-wide v11, v7, Lk0/a;->d:J

    .line 238
    .line 239
    invoke-static {v11, v12}, Lz1/W;->d(J)Z

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    if-nez v5, :cond_6

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_6
    invoke-virtual {v7}, Lk0/a;->a()Ll0/n;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    invoke-virtual {v5}, Ll0/n;->c()J

    .line 251
    .line 252
    .line 253
    move-result-wide v11

    .line 254
    invoke-static {v11, v12}, Lz1/W;->g(J)I

    .line 255
    .line 256
    .line 257
    move-result v5

    .line 258
    iget-object v9, v1, Lb0/b1;->b:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v9, Lz0/A0;

    .line 261
    .line 262
    invoke-virtual {v9}, Lz0/q1;->p()I

    .line 263
    .line 264
    .line 265
    move-result v9

    .line 266
    if-eq v9, v5, :cond_8

    .line 267
    .line 268
    iget-object v9, v1, Lb0/b1;->a:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v9, Lb0/e1;

    .line 271
    .line 272
    invoke-virtual {v9}, Lb0/e1;->invoke()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1, v5}, Lb0/b1;->b(I)V

    .line 276
    .line 277
    .line 278
    goto :goto_4

    .line 279
    :cond_7
    :goto_3
    const/4 v5, -0x1

    .line 280
    invoke-virtual {v1, v5}, Lb0/b1;->b(I)V

    .line 281
    .line 282
    .line 283
    :cond_8
    :goto_4
    iget-object v1, v7, Lk0/a;->b:Ll0/E0;

    .line 284
    .line 285
    invoke-static {v1, v8}, LGj/w;->v(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    iget-wide v11, v7, Lk0/a;->d:J

    .line 290
    .line 291
    iget-wide v13, v8, Lk0/b;->d:J

    .line 292
    .line 293
    invoke-static {v11, v12, v13, v14}, Lz1/W;->c(JJ)Z

    .line 294
    .line 295
    .line 296
    move-result v9

    .line 297
    const-wide/16 v11, 0x0

    .line 298
    .line 299
    if-eqz v5, :cond_a

    .line 300
    .line 301
    if-nez v9, :cond_9

    .line 302
    .line 303
    goto :goto_5

    .line 304
    :cond_9
    iget-object v1, v8, Lk0/b;->e:Lz1/W;

    .line 305
    .line 306
    const/16 v5, 0xd

    .line 307
    .line 308
    invoke-static {v7, v11, v12, v1, v5}, Lk0/a;->g(Lk0/a;JLz1/W;I)Lk0/b;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    invoke-virtual {v0, v4, v1, v2}, Lk0/e;->d(Lk0/b;Lk0/b;Z)V

    .line 313
    .line 314
    .line 315
    goto :goto_7

    .line 316
    :cond_a
    :goto_5
    iget-object v2, v0, Lk0/e;->b:Lk0/a;

    .line 317
    .line 318
    const/16 v8, 0xf

    .line 319
    .line 320
    invoke-static {v2, v11, v12, v10, v8}, Lk0/a;->g(Lk0/a;JLz1/W;I)Lk0/b;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    if-nez v5, :cond_b

    .line 325
    .line 326
    new-instance v13, Lk0/a;

    .line 327
    .line 328
    new-instance v14, Lk0/b;

    .line 329
    .line 330
    invoke-virtual {v1}, Ll0/E0;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v15

    .line 334
    move/from16 p1, v9

    .line 335
    .line 336
    iget-wide v8, v7, Lk0/a;->d:J

    .line 337
    .line 338
    const/16 v19, 0x0

    .line 339
    .line 340
    const/16 v22, 0x3c

    .line 341
    .line 342
    const/16 v18, 0x0

    .line 343
    .line 344
    const/16 v20, 0x0

    .line 345
    .line 346
    const/16 v21, 0x0

    .line 347
    .line 348
    move-wide/from16 v16, v8

    .line 349
    .line 350
    invoke-direct/range {v14 .. v22}, Lk0/b;-><init>(Ljava/lang/CharSequence;JLz1/W;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;I)V

    .line 351
    .line 352
    .line 353
    const/16 v1, 0xe

    .line 354
    .line 355
    invoke-direct {v13, v14, v10, v10, v1}, Lk0/a;-><init>(Lk0/b;Ll0/n;Ll0/D0;I)V

    .line 356
    .line 357
    .line 358
    iput-object v13, v0, Lk0/e;->b:Lk0/a;

    .line 359
    .line 360
    goto :goto_6

    .line 361
    :cond_b
    move/from16 p1, v9

    .line 362
    .line 363
    if-nez p1, :cond_c

    .line 364
    .line 365
    iget-object v1, v0, Lk0/e;->b:Lk0/a;

    .line 366
    .line 367
    iget-wide v8, v7, Lk0/a;->d:J

    .line 368
    .line 369
    const/16 v13, 0x20

    .line 370
    .line 371
    shr-long v13, v8, v13

    .line 372
    .line 373
    long-to-int v13, v13

    .line 374
    const-wide v14, 0xffffffffL

    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    and-long/2addr v8, v14

    .line 380
    long-to-int v8, v8

    .line 381
    invoke-static {v13, v8}, LNj/u0;->d(II)J

    .line 382
    .line 383
    .line 384
    move-result-wide v8

    .line 385
    invoke-virtual {v1, v8, v9}, Lk0/a;->f(J)V

    .line 386
    .line 387
    .line 388
    :cond_c
    :goto_6
    if-eqz v5, :cond_d

    .line 389
    .line 390
    if-eqz p1, :cond_d

    .line 391
    .line 392
    iget-object v1, v7, Lk0/a;->e:Lz1/W;

    .line 393
    .line 394
    iget-object v5, v2, Lk0/b;->e:Lz1/W;

    .line 395
    .line 396
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    if-nez v1, :cond_e

    .line 401
    .line 402
    :cond_d
    iget-object v1, v0, Lk0/e;->b:Lk0/a;

    .line 403
    .line 404
    invoke-virtual {v1, v10}, Lk0/a;->e(Lz1/W;)V

    .line 405
    .line 406
    .line 407
    :cond_e
    iget-object v1, v0, Lk0/e;->b:Lk0/a;

    .line 408
    .line 409
    const/16 v5, 0xf

    .line 410
    .line 411
    invoke-static {v1, v11, v12, v10, v5}, Lk0/a;->g(Lk0/a;JLz1/W;I)Lk0/b;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    invoke-virtual {v0, v2, v1, v6}, Lk0/e;->d(Lk0/b;Lk0/b;Z)V

    .line 416
    .line 417
    .line 418
    :goto_7
    invoke-virtual {v0}, Lk0/e;->b()Lk0/b;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    invoke-virtual {v7}, Lk0/a;->a()Ll0/n;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    invoke-virtual {v0, v4, v1, v2, v3}, Lk0/e;->c(Lk0/b;Lk0/b;Ll0/n;Ln0/c;)V

    .line 427
    .line 428
    .line 429
    return-void
.end method


# virtual methods
.method public final b()Lk0/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lk0/e;->d:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lk0/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public final c(Lk0/b;Lk0/b;Ll0/n;Ln0/c;)V
    .locals 2

    .line 1
    sget-object v0, Lk0/e$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p4

    .line 7
    aget p4, v0, p4

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iget-object p0, p0, Lk0/e;->a:Lk0/h;

    .line 11
    .line 12
    if-eq p4, v0, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq p4, v1, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    if-ne p4, v0, :cond_0

    .line 19
    .line 20
    const/4 p4, 0x0

    .line 21
    invoke-static {p0, p1, p2, p3, p4}, LH1/n;->g(Lk0/h;Lk0/b;Lk0/b;Ll0/n;Z)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance p0, Lai/n;

    .line 26
    .line 27
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p0, p1, p2, p3, v0}, LH1/n;->g(Lk0/h;Lk0/b;Lk0/b;Ll0/n;Z)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    iget-object p1, p0, Lk0/h;->b:Lz0/C0;

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    invoke-virtual {p1, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lk0/h;->a:Ln0/e;

    .line 42
    .line 43
    iget-object p1, p0, Ln0/e;->b:LM0/q;

    .line 44
    .line 45
    invoke-virtual {p1}, LM0/q;->clear()V

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, Ln0/e;->c:LM0/q;

    .line 49
    .line 50
    invoke-virtual {p0}, LM0/q;->clear()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final d(Lk0/b;Lk0/b;Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lk0/e;->d:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    iget-object v1, p0, Lk0/e;->c:Lz0/C0;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lk0/e;->f:LB0/c;

    .line 14
    .line 15
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 16
    .line 17
    iget p0, p0, LB0/c;->c:I

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    move v2, v1

    .line 21
    :goto_0
    if-ge v2, p0, :cond_1

    .line 22
    .line 23
    aget-object v3, v0, v2

    .line 24
    .line 25
    check-cast v3, Lk0/e$a;

    .line 26
    .line 27
    if-eqz p3, :cond_0

    .line 28
    .line 29
    iget-object v4, p1, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 30
    .line 31
    invoke-static {v4, p2}, LGj/w;->v(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-nez v4, :cond_0

    .line 36
    .line 37
    iget-object v4, p1, Lk0/b;->e:Lz1/W;

    .line 38
    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    move v4, v1

    .line 44
    :goto_1
    invoke-interface {v3, p1, p2, v4}, Lk0/e$a;->a(Lk0/b;Lk0/b;Z)V

    .line 45
    .line 46
    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    const-string v0, "TextFieldState(selection="

    .line 2
    .line 3
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, LM0/g;->e()Loi/l;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    :goto_0
    invoke-static {v1}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    :try_start_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lk0/e;->b()Lk0/b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-wide v5, v0, Lk0/b;->d:J

    .line 29
    .line 30
    invoke-static {v5, v6}, Lz1/W;->i(J)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, ", text=\""

    .line 38
    .line 39
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lk0/e;->b()Lk0/b;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iget-object p0, p0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 47
    .line 48
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string p0, "\")"

    .line 52
    .line 53
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    invoke-static {v1, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :catchall_0
    move-exception p0

    .line 65
    invoke-static {v1, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 66
    .line 67
    .line 68
    throw p0
.end method
