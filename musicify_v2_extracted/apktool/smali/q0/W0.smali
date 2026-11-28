.class public final Lq0/W0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:F

.field public static final g:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x1e

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lq0/W0;->a:F

    .line 5
    .line 6
    const/16 v0, 0x10

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lq0/W0;->b:F

    .line 10
    .line 11
    const/16 v0, 0x8

    .line 12
    .line 13
    int-to-float v0, v0

    .line 14
    sput v0, Lq0/W0;->c:F

    .line 15
    .line 16
    const/4 v1, 0x6

    .line 17
    int-to-float v1, v1

    .line 18
    sput v1, Lq0/W0;->d:F

    .line 19
    .line 20
    sput v0, Lq0/W0;->e:F

    .line 21
    .line 22
    const/16 v0, 0x30

    .line 23
    .line 24
    int-to-float v0, v0

    .line 25
    sput v0, Lq0/W0;->f:F

    .line 26
    .line 27
    const/16 v0, 0x44

    .line 28
    .line 29
    int-to-float v0, v0

    .line 30
    sput v0, Lq0/W0;->g:F

    .line 31
    .line 32
    return-void
.end method

.method public static final a(LH0/h;LH0/h;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const v3, 0x4da5add4    # 3.4745408E8f

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    const/4 v4, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v4, 0x2

    .line 25
    :goto_0
    or-int/2addr v4, v2

    .line 26
    invoke-virtual {v3, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_1

    .line 31
    .line 32
    const/16 v5, 0x20

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/16 v5, 0x10

    .line 36
    .line 37
    :goto_1
    or-int/2addr v4, v5

    .line 38
    and-int/lit8 v5, v4, 0x13

    .line 39
    .line 40
    const/4 v6, 0x1

    .line 41
    const/16 v7, 0x12

    .line 42
    .line 43
    const/4 v8, 0x0

    .line 44
    if-eq v5, v7, :cond_2

    .line 45
    .line 46
    move v5, v6

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move v5, v8

    .line 49
    :goto_2
    and-int/lit8 v7, v4, 0x1

    .line 50
    .line 51
    invoke-virtual {v3, v7, v5}, Lz0/q;->s(IZ)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_d

    .line 56
    .line 57
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 58
    .line 59
    sget v12, Lq0/W0;->c:F

    .line 60
    .line 61
    const/4 v13, 0x0

    .line 62
    sget v10, Lq0/W0;->b:F

    .line 63
    .line 64
    const/4 v11, 0x0

    .line 65
    const/16 v14, 0xa

    .line 66
    .line 67
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 76
    .line 77
    if-ne v7, v10, :cond_3

    .line 78
    .line 79
    new-instance v7, Lq0/T0;

    .line 80
    .line 81
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    check-cast v7, Lm1/a0;

    .line 88
    .line 89
    invoke-interface {v3}, Lz0/n;->K()I

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    invoke-static {v5, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 102
    .line 103
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 107
    .line 108
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 109
    .line 110
    .line 111
    iget-boolean v13, v3, Lz0/q;->S:Z

    .line 112
    .line 113
    if-eqz v13, :cond_4

    .line 114
    .line 115
    invoke-virtual {v3, v12}, Lz0/q;->H(Loi/a;)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_4
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 120
    .line 121
    .line 122
    :goto_3
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 123
    .line 124
    invoke-static {v7, v13, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 128
    .line 129
    invoke-static {v11, v7, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 133
    .line 134
    iget-boolean v14, v3, Lz0/q;->S:Z

    .line 135
    .line 136
    if-nez v14, :cond_5

    .line 137
    .line 138
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v14

    .line 142
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v15

    .line 146
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v14

    .line 150
    if-nez v14, :cond_6

    .line 151
    .line 152
    :cond_5
    invoke-static {v10, v3, v10, v11}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 153
    .line 154
    .line 155
    :cond_6
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 156
    .line 157
    invoke-static {v5, v10, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 158
    .line 159
    .line 160
    const-string v5, "text"

    .line 161
    .line 162
    invoke-static {v9, v5}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    const/4 v14, 0x0

    .line 167
    sget v15, Lq0/W0;->d:F

    .line 168
    .line 169
    invoke-static {v5, v14, v15, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    sget-object v14, LO0/c$a;->a:LO0/e;

    .line 174
    .line 175
    invoke-static {v14, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 176
    .line 177
    .line 178
    move-result-object v15

    .line 179
    invoke-interface {v3}, Lz0/n;->K()I

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    invoke-static {v5, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 192
    .line 193
    .line 194
    move/from16 v16, v4

    .line 195
    .line 196
    iget-boolean v4, v3, Lz0/q;->S:Z

    .line 197
    .line 198
    if-eqz v4, :cond_7

    .line 199
    .line 200
    invoke-virtual {v3, v12}, Lz0/q;->H(Loi/a;)V

    .line 201
    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_7
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 205
    .line 206
    .line 207
    :goto_4
    invoke-static {v15, v13, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v6, v7, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 211
    .line 212
    .line 213
    iget-boolean v4, v3, Lz0/q;->S:Z

    .line 214
    .line 215
    if-nez v4, :cond_8

    .line 216
    .line 217
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 222
    .line 223
    .line 224
    move-result-object v6

    .line 225
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    if-nez v4, :cond_9

    .line 230
    .line 231
    :cond_8
    invoke-static {v8, v3, v8, v11}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 232
    .line 233
    .line 234
    :cond_9
    invoke-static {v5, v10, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 235
    .line 236
    .line 237
    and-int/lit8 v4, v16, 0xe

    .line 238
    .line 239
    const/4 v5, 0x1

    .line 240
    invoke-static {v4, v0, v3, v5}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 241
    .line 242
    .line 243
    const-string v4, "action"

    .line 244
    .line 245
    invoke-static {v9, v4}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    const/4 v5, 0x0

    .line 250
    invoke-static {v14, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-interface {v3}, Lz0/n;->K()I

    .line 255
    .line 256
    .line 257
    move-result v6

    .line 258
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    invoke-static {v4, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 267
    .line 268
    .line 269
    iget-boolean v9, v3, Lz0/q;->S:Z

    .line 270
    .line 271
    if-eqz v9, :cond_a

    .line 272
    .line 273
    invoke-virtual {v3, v12}, Lz0/q;->H(Loi/a;)V

    .line 274
    .line 275
    .line 276
    goto :goto_5

    .line 277
    :cond_a
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 278
    .line 279
    .line 280
    :goto_5
    invoke-static {v5, v13, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 281
    .line 282
    .line 283
    invoke-static {v8, v7, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 284
    .line 285
    .line 286
    iget-boolean v5, v3, Lz0/q;->S:Z

    .line 287
    .line 288
    if-nez v5, :cond_b

    .line 289
    .line 290
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    if-nez v5, :cond_c

    .line 303
    .line 304
    :cond_b
    invoke-static {v6, v3, v6, v11}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 305
    .line 306
    .line 307
    :cond_c
    invoke-static {v4, v10, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 308
    .line 309
    .line 310
    shr-int/lit8 v4, v16, 0x3

    .line 311
    .line 312
    and-int/lit8 v4, v4, 0xe

    .line 313
    .line 314
    const/4 v5, 0x1

    .line 315
    invoke-static {v4, v1, v3, v5, v5}, LG4/c;->e(ILH0/h;Lz0/q;ZZ)V

    .line 316
    .line 317
    .line 318
    goto :goto_6

    .line 319
    :cond_d
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 320
    .line 321
    .line 322
    :goto_6
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    if-eqz v3, :cond_e

    .line 327
    .line 328
    new-instance v4, Lcom/apple/android/music/browse/k;

    .line 329
    .line 330
    const/4 v5, 0x1

    .line 331
    invoke-direct {v4, v0, v1, v2, v5}, Lcom/apple/android/music/browse/k;-><init>(Ljava/lang/Object;Lai/f;II)V

    .line 332
    .line 333
    .line 334
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 335
    .line 336
    :cond_e
    return-void
.end method

.method public static final b(LO0/i;LH0/h;La0/a;JJFLH0/h;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v9, p8

    .line 4
    .line 5
    move/from16 v10, p10

    .line 6
    .line 7
    const v0, -0x27813828

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p9

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    and-int/lit8 v1, v10, 0x6

    .line 17
    .line 18
    move-object/from16 v11, p0

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x2

    .line 31
    :goto_0
    or-int/2addr v1, v10

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v1, v10

    .line 34
    :goto_1
    and-int/lit8 v3, v10, 0x30

    .line 35
    .line 36
    if-nez v3, :cond_3

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    const/16 v3, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v3, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr v1, v3

    .line 50
    :cond_3
    and-int/lit16 v3, v10, 0x180

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    if-nez v3, :cond_5

    .line 54
    .line 55
    invoke-virtual {v0, v4}, Lz0/q;->c(Z)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    const/16 v3, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v3, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v1, v3

    .line 67
    :cond_5
    and-int/lit16 v3, v10, 0xc00

    .line 68
    .line 69
    move-object/from16 v12, p2

    .line 70
    .line 71
    if-nez v3, :cond_7

    .line 72
    .line 73
    invoke-virtual {v0, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_6

    .line 78
    .line 79
    const/16 v3, 0x800

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_6
    const/16 v3, 0x400

    .line 83
    .line 84
    :goto_4
    or-int/2addr v1, v3

    .line 85
    :cond_7
    and-int/lit16 v3, v10, 0x6000

    .line 86
    .line 87
    move-wide/from16 v13, p3

    .line 88
    .line 89
    if-nez v3, :cond_9

    .line 90
    .line 91
    invoke-virtual {v0, v13, v14}, Lz0/q;->f(J)Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_8

    .line 96
    .line 97
    const/16 v3, 0x4000

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/16 v3, 0x2000

    .line 101
    .line 102
    :goto_5
    or-int/2addr v1, v3

    .line 103
    :cond_9
    const/high16 v3, 0x30000

    .line 104
    .line 105
    and-int/2addr v3, v10

    .line 106
    move-wide/from16 v6, p5

    .line 107
    .line 108
    if-nez v3, :cond_b

    .line 109
    .line 110
    invoke-virtual {v0, v6, v7}, Lz0/q;->f(J)Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_a

    .line 115
    .line 116
    const/high16 v3, 0x20000

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/high16 v3, 0x10000

    .line 120
    .line 121
    :goto_6
    or-int/2addr v1, v3

    .line 122
    :cond_b
    const/high16 v3, 0x180000

    .line 123
    .line 124
    and-int v5, v10, v3

    .line 125
    .line 126
    move/from16 v8, p7

    .line 127
    .line 128
    if-nez v5, :cond_d

    .line 129
    .line 130
    invoke-virtual {v0, v8}, Lz0/q;->d(F)Z

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    if-eqz v5, :cond_c

    .line 135
    .line 136
    const/high16 v5, 0x100000

    .line 137
    .line 138
    goto :goto_7

    .line 139
    :cond_c
    const/high16 v5, 0x80000

    .line 140
    .line 141
    :goto_7
    or-int/2addr v1, v5

    .line 142
    :cond_d
    const/high16 v5, 0xc00000

    .line 143
    .line 144
    and-int/2addr v5, v10

    .line 145
    if-nez v5, :cond_f

    .line 146
    .line 147
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    if-eqz v5, :cond_e

    .line 152
    .line 153
    const/high16 v5, 0x800000

    .line 154
    .line 155
    goto :goto_8

    .line 156
    :cond_e
    const/high16 v5, 0x400000

    .line 157
    .line 158
    :goto_8
    or-int/2addr v1, v5

    .line 159
    :cond_f
    const v5, 0x492493

    .line 160
    .line 161
    .line 162
    and-int/2addr v5, v1

    .line 163
    const v15, 0x492492

    .line 164
    .line 165
    .line 166
    move/from16 p9, v3

    .line 167
    .line 168
    const/4 v3, 0x1

    .line 169
    if-eq v5, v15, :cond_10

    .line 170
    .line 171
    move v4, v3

    .line 172
    :cond_10
    and-int/lit8 v5, v1, 0x1

    .line 173
    .line 174
    invoke-virtual {v0, v5, v4}, Lz0/q;->s(IZ)Z

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    if-eqz v4, :cond_13

    .line 179
    .line 180
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 181
    .line 182
    .line 183
    and-int/lit8 v4, v10, 0x1

    .line 184
    .line 185
    if-eqz v4, :cond_12

    .line 186
    .line 187
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 188
    .line 189
    .line 190
    move-result v4

    .line 191
    if-eqz v4, :cond_11

    .line 192
    .line 193
    goto :goto_9

    .line 194
    :cond_11
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 195
    .line 196
    .line 197
    :cond_12
    :goto_9
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 198
    .line 199
    .line 200
    new-instance v4, Lb3/i;

    .line 201
    .line 202
    const/4 v5, 0x1

    .line 203
    invoke-direct {v4, v2, v5, v9}, Lb3/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    const v5, -0x552ddae4

    .line 207
    .line 208
    .line 209
    invoke-static {v5, v3, v4, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 210
    .line 211
    .line 212
    move-result-object v18

    .line 213
    and-int/lit8 v3, v1, 0xe

    .line 214
    .line 215
    or-int v3, v3, p9

    .line 216
    .line 217
    shr-int/lit8 v4, v1, 0x6

    .line 218
    .line 219
    and-int/lit8 v5, v4, 0x70

    .line 220
    .line 221
    or-int/2addr v3, v5

    .line 222
    and-int/lit16 v5, v4, 0x380

    .line 223
    .line 224
    or-int/2addr v3, v5

    .line 225
    and-int/lit16 v4, v4, 0x1c00

    .line 226
    .line 227
    or-int/2addr v3, v4

    .line 228
    shr-int/lit8 v1, v1, 0x3

    .line 229
    .line 230
    const/high16 v4, 0x70000

    .line 231
    .line 232
    and-int/2addr v1, v4

    .line 233
    or-int v20, v3, v1

    .line 234
    .line 235
    const/16 v21, 0x10

    .line 236
    .line 237
    move-object/from16 v19, v0

    .line 238
    .line 239
    move-wide v15, v6

    .line 240
    move/from16 v17, v8

    .line 241
    .line 242
    invoke-static/range {v11 .. v21}, Lq0/c1;->a(LO0/i;LV0/f0;JJFLH0/h;Lz0/n;II)V

    .line 243
    .line 244
    .line 245
    goto :goto_a

    .line 246
    :cond_13
    move-object/from16 v19, v0

    .line 247
    .line 248
    invoke-virtual/range {v19 .. v19}, Lz0/q;->I()V

    .line 249
    .line 250
    .line 251
    :goto_a
    invoke-virtual/range {v19 .. v19}, Lz0/q;->a0()Lz0/S0;

    .line 252
    .line 253
    .line 254
    move-result-object v11

    .line 255
    if-eqz v11, :cond_14

    .line 256
    .line 257
    new-instance v0, Lq0/R0;

    .line 258
    .line 259
    move-object/from16 v1, p0

    .line 260
    .line 261
    move-object/from16 v3, p2

    .line 262
    .line 263
    move-wide/from16 v4, p3

    .line 264
    .line 265
    move-wide/from16 v6, p5

    .line 266
    .line 267
    move/from16 v8, p7

    .line 268
    .line 269
    invoke-direct/range {v0 .. v10}, Lq0/R0;-><init>(LO0/i;LH0/h;La0/a;JJFLH0/h;I)V

    .line 270
    .line 271
    .line 272
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 273
    .line 274
    :cond_14
    return-void
.end method

.method public static final c(Lq0/E0;LO0/i;La0/a;JJJFLz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v11, p11

    .line 4
    .line 5
    const v0, 0xf6ad9ce

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p10

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    and-int/lit8 v2, v11, 0x6

    .line 15
    .line 16
    if-nez v2, :cond_2

    .line 17
    .line 18
    and-int/lit8 v2, v11, 0x8

    .line 19
    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    :goto_0
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_1
    or-int/2addr v2, v11

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v2, v11

    .line 39
    :goto_2
    or-int/lit16 v3, v2, 0x1b0

    .line 40
    .line 41
    and-int/lit16 v4, v11, 0xc00

    .line 42
    .line 43
    if-nez v4, :cond_3

    .line 44
    .line 45
    or-int/lit16 v3, v2, 0x5b0

    .line 46
    .line 47
    :cond_3
    and-int/lit16 v2, v11, 0x6000

    .line 48
    .line 49
    if-nez v2, :cond_4

    .line 50
    .line 51
    or-int/lit16 v3, v3, 0x2000

    .line 52
    .line 53
    :cond_4
    const/high16 v2, 0x30000

    .line 54
    .line 55
    and-int/2addr v2, v11

    .line 56
    if-nez v2, :cond_5

    .line 57
    .line 58
    const/high16 v2, 0x10000

    .line 59
    .line 60
    or-int/2addr v3, v2

    .line 61
    :cond_5
    const/high16 v2, 0x180000

    .line 62
    .line 63
    and-int/2addr v2, v11

    .line 64
    if-nez v2, :cond_6

    .line 65
    .line 66
    const/high16 v2, 0x80000

    .line 67
    .line 68
    or-int/2addr v3, v2

    .line 69
    :cond_6
    const/high16 v2, 0xc00000

    .line 70
    .line 71
    or-int/2addr v3, v2

    .line 72
    const v4, 0x492493

    .line 73
    .line 74
    .line 75
    and-int/2addr v4, v3

    .line 76
    const v5, 0x492492

    .line 77
    .line 78
    .line 79
    const/4 v6, 0x1

    .line 80
    if-eq v4, v5, :cond_7

    .line 81
    .line 82
    move v4, v6

    .line 83
    goto :goto_3

    .line 84
    :cond_7
    const/4 v4, 0x0

    .line 85
    :goto_3
    and-int/lit8 v5, v3, 0x1

    .line 86
    .line 87
    invoke-virtual {v0, v5, v4}, Lz0/q;->s(IZ)Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-eqz v4, :cond_c

    .line 92
    .line 93
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 94
    .line 95
    .line 96
    and-int/lit8 v4, v11, 0x1

    .line 97
    .line 98
    const v5, -0x3ffc01

    .line 99
    .line 100
    .line 101
    if-eqz v4, :cond_9

    .line 102
    .line 103
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_8

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_8
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 111
    .line 112
    .line 113
    and-int/2addr v3, v5

    .line 114
    move-object/from16 v4, p1

    .line 115
    .line 116
    move-object/from16 v14, p2

    .line 117
    .line 118
    move-wide/from16 v15, p3

    .line 119
    .line 120
    move-wide/from16 v17, p5

    .line 121
    .line 122
    move/from16 v19, p9

    .line 123
    .line 124
    move/from16 p10, v2

    .line 125
    .line 126
    move v5, v3

    .line 127
    move-wide/from16 v2, p7

    .line 128
    .line 129
    :goto_4
    const/4 v7, 0x0

    .line 130
    goto/16 :goto_7

    .line 131
    .line 132
    :cond_9
    :goto_5
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 133
    .line 134
    sget-object v8, Lq0/D0;->a:Lz0/E1;

    .line 135
    .line 136
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    check-cast v8, Lq0/C0;

    .line 141
    .line 142
    iget-object v8, v8, Lq0/C0;->a:La0/g;

    .line 143
    .line 144
    sget-object v9, Lq0/p;->a:Lz0/E1;

    .line 145
    .line 146
    invoke-virtual {v0, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    check-cast v10, Lq0/o;

    .line 151
    .line 152
    invoke-virtual {v10}, Lq0/o;->a()J

    .line 153
    .line 154
    .line 155
    move-result-wide v12

    .line 156
    const v10, 0x3f4ccccd    # 0.8f

    .line 157
    .line 158
    .line 159
    invoke-static {v12, v13, v10}, LV0/y;->b(JF)J

    .line 160
    .line 161
    .line 162
    move-result-wide v12

    .line 163
    invoke-virtual {v0, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    check-cast v10, Lq0/o;

    .line 168
    .line 169
    invoke-virtual {v10}, Lq0/o;->c()J

    .line 170
    .line 171
    .line 172
    move-result-wide v14

    .line 173
    invoke-static {v12, v13, v14, v15}, LF3/m;->A(JJ)J

    .line 174
    .line 175
    .line 176
    move-result-wide v12

    .line 177
    invoke-virtual {v0, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v10

    .line 181
    check-cast v10, Lq0/o;

    .line 182
    .line 183
    invoke-virtual {v10}, Lq0/o;->c()J

    .line 184
    .line 185
    .line 186
    move-result-wide v14

    .line 187
    invoke-virtual {v0, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    check-cast v9, Lq0/o;

    .line 192
    .line 193
    invoke-virtual {v9}, Lq0/o;->d()Z

    .line 194
    .line 195
    .line 196
    move-result v10

    .line 197
    if-eqz v10, :cond_a

    .line 198
    .line 199
    move/from16 p10, v2

    .line 200
    .line 201
    move v10, v3

    .line 202
    invoke-virtual {v9}, Lq0/o;->b()J

    .line 203
    .line 204
    .line 205
    move-result-wide v2

    .line 206
    move-object/from16 v17, v8

    .line 207
    .line 208
    invoke-virtual {v9}, Lq0/o;->c()J

    .line 209
    .line 210
    .line 211
    move-result-wide v7

    .line 212
    const v9, 0x3f19999a    # 0.6f

    .line 213
    .line 214
    .line 215
    invoke-static {v7, v8, v9}, LV0/y;->b(JF)J

    .line 216
    .line 217
    .line 218
    move-result-wide v7

    .line 219
    invoke-static {v7, v8, v2, v3}, LF3/m;->A(JJ)J

    .line 220
    .line 221
    .line 222
    move-result-wide v2

    .line 223
    goto :goto_6

    .line 224
    :cond_a
    move/from16 p10, v2

    .line 225
    .line 226
    move v10, v3

    .line 227
    move-object/from16 v17, v8

    .line 228
    .line 229
    iget-object v2, v9, Lq0/o;->b:Lz0/C0;

    .line 230
    .line 231
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    check-cast v2, LV0/y;

    .line 236
    .line 237
    iget-wide v2, v2, LV0/y;->a:J

    .line 238
    .line 239
    :goto_6
    and-int/2addr v5, v10

    .line 240
    const/4 v7, 0x6

    .line 241
    int-to-float v7, v7

    .line 242
    move-wide/from16 v23, v14

    .line 243
    .line 244
    move-object/from16 v14, v17

    .line 245
    .line 246
    move-wide/from16 v17, v23

    .line 247
    .line 248
    move/from16 v19, v7

    .line 249
    .line 250
    move-wide v15, v12

    .line 251
    goto :goto_4

    .line 252
    :goto_7
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 253
    .line 254
    .line 255
    invoke-interface {v1}, Lq0/E0;->a()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    if-eqz v8, :cond_b

    .line 260
    .line 261
    const v9, 0x23600c64

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0, v9}, Lz0/q;->P(I)V

    .line 265
    .line 266
    .line 267
    new-instance v9, Lq0/P0;

    .line 268
    .line 269
    invoke-direct {v9, v2, v3, v1, v8}, Lq0/P0;-><init>(JLq0/E0;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    const v8, 0x6de142b0

    .line 273
    .line 274
    .line 275
    invoke-static {v8, v6, v9, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 280
    .line 281
    .line 282
    :goto_8
    move-object v13, v8

    .line 283
    goto :goto_9

    .line 284
    :cond_b
    const v8, 0x23649c38

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, v8}, Lz0/q;->P(I)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 291
    .line 292
    .line 293
    const/4 v8, 0x0

    .line 294
    goto :goto_8

    .line 295
    :goto_9
    const/16 v7, 0xc

    .line 296
    .line 297
    int-to-float v7, v7

    .line 298
    invoke-static {v4, v7}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v12

    .line 302
    new-instance v7, LAa/o;

    .line 303
    .line 304
    const/4 v8, 0x5

    .line 305
    invoke-direct {v7, v1, v8}, LAa/o;-><init>(Ljava/lang/Object;I)V

    .line 306
    .line 307
    .line 308
    const v8, -0xf9b7319

    .line 309
    .line 310
    .line 311
    invoke-static {v8, v6, v7, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 312
    .line 313
    .line 314
    move-result-object v20

    .line 315
    and-int/lit16 v6, v5, 0x380

    .line 316
    .line 317
    or-int v6, v6, p10

    .line 318
    .line 319
    shr-int/lit8 v5, v5, 0x3

    .line 320
    .line 321
    const/high16 v7, 0x380000

    .line 322
    .line 323
    and-int/2addr v5, v7

    .line 324
    or-int v22, v6, v5

    .line 325
    .line 326
    move-object/from16 v21, v0

    .line 327
    .line 328
    invoke-static/range {v12 .. v22}, Lq0/W0;->b(LO0/i;LH0/h;La0/a;JJFLH0/h;Lz0/n;I)V

    .line 329
    .line 330
    .line 331
    move-wide v8, v2

    .line 332
    move-object v2, v4

    .line 333
    move-object v3, v14

    .line 334
    move-wide v4, v15

    .line 335
    move-wide/from16 v6, v17

    .line 336
    .line 337
    move/from16 v10, v19

    .line 338
    .line 339
    goto :goto_a

    .line 340
    :cond_c
    move-object/from16 v21, v0

    .line 341
    .line 342
    invoke-virtual/range {v21 .. v21}, Lz0/q;->I()V

    .line 343
    .line 344
    .line 345
    move-object/from16 v2, p1

    .line 346
    .line 347
    move-object/from16 v3, p2

    .line 348
    .line 349
    move-wide/from16 v4, p3

    .line 350
    .line 351
    move-wide/from16 v6, p5

    .line 352
    .line 353
    move-wide/from16 v8, p7

    .line 354
    .line 355
    move/from16 v10, p9

    .line 356
    .line 357
    :goto_a
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 358
    .line 359
    .line 360
    move-result-object v12

    .line 361
    if-eqz v12, :cond_d

    .line 362
    .line 363
    new-instance v0, Lq0/Q0;

    .line 364
    .line 365
    invoke-direct/range {v0 .. v11}, Lq0/Q0;-><init>(Lq0/E0;LO0/i;La0/a;JJJFI)V

    .line 366
    .line 367
    .line 368
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 369
    .line 370
    :cond_d
    return-void
.end method

.method public static final d(LH0/h;Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x147e2eba

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v1

    .line 18
    :goto_0
    or-int/2addr v0, p2

    .line 19
    and-int/lit8 v2, v0, 0x3

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    if-eq v2, v1, :cond_1

    .line 24
    .line 25
    move v1, v3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v1, v4

    .line 28
    :goto_1
    and-int/lit8 v2, v0, 0x1

    .line 29
    .line 30
    invoke-virtual {p1, v2, v1}, Lz0/q;->s(IZ)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_9

    .line 35
    .line 36
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 41
    .line 42
    if-ne v1, v2, :cond_2

    .line 43
    .line 44
    sget-object v1, Lq0/V0;->a:Lq0/V0;

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    check-cast v1, Lm1/a0;

    .line 50
    .line 51
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 52
    .line 53
    invoke-interface {p1}, Lz0/n;->K()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-virtual {p1}, Lz0/q;->T()Lz0/J0;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-static {v2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 66
    .line 67
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 71
    .line 72
    invoke-virtual {p1}, Lz0/q;->G()V

    .line 73
    .line 74
    .line 75
    iget-boolean v9, p1, Lz0/q;->S:Z

    .line 76
    .line 77
    if-eqz v9, :cond_3

    .line 78
    .line 79
    invoke-virtual {p1, v8}, Lz0/q;->H(Loi/a;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    invoke-virtual {p1}, Lz0/q;->r()V

    .line 84
    .line 85
    .line 86
    :goto_2
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 87
    .line 88
    invoke-static {v1, v9, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 89
    .line 90
    .line 91
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 92
    .line 93
    invoke-static {v6, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 94
    .line 95
    .line 96
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 97
    .line 98
    iget-boolean v10, p1, Lz0/q;->S:Z

    .line 99
    .line 100
    if-nez v10, :cond_4

    .line 101
    .line 102
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v10

    .line 106
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v10

    .line 114
    if-nez v10, :cond_5

    .line 115
    .line 116
    :cond_4
    invoke-static {v5, p1, v5, v6}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 120
    .line 121
    invoke-static {v7, v5, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 122
    .line 123
    .line 124
    sget v7, Lq0/W0;->b:F

    .line 125
    .line 126
    sget v10, Lq0/W0;->d:F

    .line 127
    .line 128
    invoke-static {v2, v7, v10}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 133
    .line 134
    invoke-static {v7, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-interface {p1}, Lz0/n;->K()I

    .line 139
    .line 140
    .line 141
    move-result v7

    .line 142
    invoke-virtual {p1}, Lz0/q;->T()Lz0/J0;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    invoke-static {v2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {p1}, Lz0/q;->G()V

    .line 151
    .line 152
    .line 153
    iget-boolean v11, p1, Lz0/q;->S:Z

    .line 154
    .line 155
    if-eqz v11, :cond_6

    .line 156
    .line 157
    invoke-virtual {p1, v8}, Lz0/q;->H(Loi/a;)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_6
    invoke-virtual {p1}, Lz0/q;->r()V

    .line 162
    .line 163
    .line 164
    :goto_3
    invoke-static {v4, v9, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v10, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    iget-boolean v1, p1, Lz0/q;->S:Z

    .line 171
    .line 172
    if-nez v1, :cond_7

    .line 173
    .line 174
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    if-nez v1, :cond_8

    .line 187
    .line 188
    :cond_7
    invoke-static {v7, p1, v7, v6}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 189
    .line 190
    .line 191
    :cond_8
    invoke-static {v2, v5, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 192
    .line 193
    .line 194
    and-int/lit8 v0, v0, 0xe

    .line 195
    .line 196
    invoke-static {v0, p0, p1, v3, v3}, LG4/c;->e(ILH0/h;Lz0/q;ZZ)V

    .line 197
    .line 198
    .line 199
    goto :goto_4

    .line 200
    :cond_9
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 201
    .line 202
    .line 203
    :goto_4
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    if-eqz p1, :cond_a

    .line 208
    .line 209
    new-instance v0, LW/x0;

    .line 210
    .line 211
    const/4 v1, 0x1

    .line 212
    invoke-direct {v0, p0, p2, v1}, LW/x0;-><init>(LH0/h;II)V

    .line 213
    .line 214
    .line 215
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 216
    .line 217
    :cond_a
    return-void
.end method
