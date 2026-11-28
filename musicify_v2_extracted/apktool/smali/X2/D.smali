.class public final LX2/D;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;II)V
    .locals 8

    .line 1
    const v0, 0x1d5027f3

    .line 2
    .line 3
    .line 4
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p5

    .line 12
    if-eqz p5, :cond_0

    .line 13
    .line 14
    const/4 p5, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p5, 0x2

    .line 17
    :goto_0
    or-int/2addr p5, p6

    .line 18
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p5, v0

    .line 30
    invoke-virtual {v6, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr p5, v0

    .line 42
    and-int/lit8 v0, p7, 0x8

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    or-int/lit16 p5, p5, 0xc00

    .line 47
    .line 48
    goto :goto_4

    .line 49
    :cond_3
    invoke-virtual {v6, p3}, Lz0/q;->e(I)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    const/16 v1, 0x800

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    const/16 v1, 0x400

    .line 59
    .line 60
    :goto_3
    or-int/2addr p5, v1

    .line 61
    :goto_4
    and-int/lit8 v1, p7, 0x10

    .line 62
    .line 63
    if-eqz v1, :cond_5

    .line 64
    .line 65
    or-int/lit16 p5, p5, 0x6000

    .line 66
    .line 67
    goto :goto_7

    .line 68
    :cond_5
    const v2, 0x8000

    .line 69
    .line 70
    .line 71
    and-int/2addr v2, p6

    .line 72
    if-nez v2, :cond_6

    .line 73
    .line 74
    invoke-virtual {v6, p4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    goto :goto_5

    .line 79
    :cond_6
    invoke-virtual {v6, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    :goto_5
    if-eqz v2, :cond_7

    .line 84
    .line 85
    const/16 v2, 0x4000

    .line 86
    .line 87
    goto :goto_6

    .line 88
    :cond_7
    const/16 v2, 0x2000

    .line 89
    .line 90
    :goto_6
    or-int/2addr p5, v2

    .line 91
    :goto_7
    and-int/lit16 v2, p5, 0x2493

    .line 92
    .line 93
    const/16 v3, 0x2492

    .line 94
    .line 95
    if-ne v2, v3, :cond_9

    .line 96
    .line 97
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_8

    .line 102
    .line 103
    goto :goto_8

    .line 104
    :cond_8
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 105
    .line 106
    .line 107
    move-object p5, p4

    .line 108
    move p4, p3

    .line 109
    move-object p3, p2

    .line 110
    move-object p2, p1

    .line 111
    move-object p1, p0

    .line 112
    goto :goto_9

    .line 113
    :cond_9
    :goto_8
    if-eqz v0, :cond_a

    .line 114
    .line 115
    const/4 p3, 0x1

    .line 116
    :cond_a
    move v4, p3

    .line 117
    if-eqz v1, :cond_b

    .line 118
    .line 119
    const/4 p4, 0x0

    .line 120
    :cond_b
    move-object v5, p4

    .line 121
    and-int/lit8 p3, p5, 0xe

    .line 122
    .line 123
    const/high16 p4, 0x30000

    .line 124
    .line 125
    or-int/2addr p3, p4

    .line 126
    and-int/lit8 p4, p5, 0x70

    .line 127
    .line 128
    or-int/2addr p3, p4

    .line 129
    and-int/lit16 p4, p5, 0x380

    .line 130
    .line 131
    or-int/2addr p3, p4

    .line 132
    and-int/lit16 p4, p5, 0x1c00

    .line 133
    .line 134
    or-int/2addr p3, p4

    .line 135
    const p4, 0xe000

    .line 136
    .line 137
    .line 138
    and-int/2addr p4, p5

    .line 139
    or-int v7, p3, p4

    .line 140
    .line 141
    move-object v1, p0

    .line 142
    move-object v2, p1

    .line 143
    move-object v3, p2

    .line 144
    invoke-static/range {v1 .. v7}, LX2/D;->b(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;I)V

    .line 145
    .line 146
    .line 147
    move-object p1, v1

    .line 148
    move-object p2, v2

    .line 149
    move-object p3, v3

    .line 150
    move p4, v4

    .line 151
    move-object p5, v5

    .line 152
    :goto_9
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_c

    .line 157
    .line 158
    new-instance p0, LX2/w;

    .line 159
    .line 160
    invoke-direct/range {p0 .. p7}, LX2/w;-><init>(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;II)V

    .line 161
    .line 162
    .line 163
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 164
    .line 165
    :cond_c
    return-void
.end method

.method public static final b(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x7baf0605

    .line 2
    .line 3
    .line 4
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p5

    .line 8
    and-int/lit8 v0, p6, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    and-int/lit8 v0, p6, 0x8

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    :goto_0
    if-eqz v0, :cond_1

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v0, 0x2

    .line 30
    :goto_1
    or-int/2addr v0, p6

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v0, p6

    .line 33
    :goto_2
    and-int/lit8 v1, p6, 0x30

    .line 34
    .line 35
    const/16 v2, 0x20

    .line 36
    .line 37
    if-nez v1, :cond_4

    .line 38
    .line 39
    invoke-virtual {p5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    move v1, v2

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    const/16 v1, 0x10

    .line 48
    .line 49
    :goto_3
    or-int/2addr v0, v1

    .line 50
    :cond_4
    and-int/lit16 v1, p6, 0x180

    .line 51
    .line 52
    if-nez v1, :cond_6

    .line 53
    .line 54
    invoke-virtual {p5, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_5

    .line 59
    .line 60
    const/16 v1, 0x100

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_5
    const/16 v1, 0x80

    .line 64
    .line 65
    :goto_4
    or-int/2addr v0, v1

    .line 66
    :cond_6
    and-int/lit16 v1, p6, 0xc00

    .line 67
    .line 68
    if-nez v1, :cond_8

    .line 69
    .line 70
    invoke-virtual {p5, p3}, Lz0/q;->e(I)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_7

    .line 75
    .line 76
    const/16 v1, 0x800

    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_7
    const/16 v1, 0x400

    .line 80
    .line 81
    :goto_5
    or-int/2addr v0, v1

    .line 82
    :cond_8
    and-int/lit16 v1, p6, 0x6000

    .line 83
    .line 84
    if-nez v1, :cond_b

    .line 85
    .line 86
    const v1, 0x8000

    .line 87
    .line 88
    .line 89
    and-int/2addr v1, p6

    .line 90
    if-nez v1, :cond_9

    .line 91
    .line 92
    invoke-virtual {p5, p4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    goto :goto_6

    .line 97
    :cond_9
    invoke-virtual {p5, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    :goto_6
    if-eqz v1, :cond_a

    .line 102
    .line 103
    const/16 v1, 0x4000

    .line 104
    .line 105
    goto :goto_7

    .line 106
    :cond_a
    const/16 v1, 0x2000

    .line 107
    .line 108
    :goto_7
    or-int/2addr v0, v1

    .line 109
    :cond_b
    const/high16 v1, 0x30000

    .line 110
    .line 111
    and-int/2addr v1, p6

    .line 112
    const/4 v3, 0x0

    .line 113
    if-nez v1, :cond_d

    .line 114
    .line 115
    invoke-virtual {p5, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_c

    .line 120
    .line 121
    const/high16 v1, 0x20000

    .line 122
    .line 123
    goto :goto_8

    .line 124
    :cond_c
    const/high16 v1, 0x10000

    .line 125
    .line 126
    :goto_8
    or-int/2addr v0, v1

    .line 127
    :cond_d
    const v1, 0x12493

    .line 128
    .line 129
    .line 130
    and-int/2addr v1, v0

    .line 131
    const v4, 0x12492

    .line 132
    .line 133
    .line 134
    if-ne v1, v4, :cond_f

    .line 135
    .line 136
    invoke-virtual {p5}, Lz0/q;->j()Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-nez v1, :cond_e

    .line 141
    .line 142
    goto :goto_9

    .line 143
    :cond_e
    invoke-virtual {p5}, Lz0/q;->I()V

    .line 144
    .line 145
    .line 146
    goto/16 :goto_d

    .line 147
    .line 148
    :cond_f
    :goto_9
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 149
    .line 150
    const/4 v4, 0x1

    .line 151
    const/4 v5, 0x0

    .line 152
    if-eqz p1, :cond_13

    .line 153
    .line 154
    const v6, 0x34b23c22

    .line 155
    .line 156
    .line 157
    invoke-virtual {p5, v6}, Lz0/q;->z(I)V

    .line 158
    .line 159
    .line 160
    const v6, 0x4c5de2

    .line 161
    .line 162
    .line 163
    invoke-virtual {p5, v6}, Lz0/q;->z(I)V

    .line 164
    .line 165
    .line 166
    and-int/lit8 v0, v0, 0x70

    .line 167
    .line 168
    if-ne v0, v2, :cond_10

    .line 169
    .line 170
    move v0, v4

    .line 171
    goto :goto_a

    .line 172
    :cond_10
    move v0, v5

    .line 173
    :goto_a
    invoke-virtual {p5}, Lz0/q;->A()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    if-nez v0, :cond_11

    .line 178
    .line 179
    if-ne v2, v1, :cond_12

    .line 180
    .line 181
    :cond_11
    new-instance v2, LU5/c;

    .line 182
    .line 183
    const/4 v0, 0x1

    .line 184
    invoke-direct {v2, p1, v0}, LU5/c;-><init>(Ljava/lang/String;I)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    :cond_12
    check-cast v2, Loi/l;

    .line 191
    .line 192
    invoke-virtual {p5, v5}, Lz0/q;->Y(Z)V

    .line 193
    .line 194
    .line 195
    new-instance v0, Li3/a;

    .line 196
    .line 197
    invoke-direct {v0}, Li3/a;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-interface {v2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    new-instance v2, Li3/b;

    .line 204
    .line 205
    invoke-direct {v2, v0}, Li3/b;-><init>(Li3/a;)V

    .line 206
    .line 207
    .line 208
    invoke-interface {p2, v2}, LX2/s;->d(LX2/s;)LX2/s;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {p5, v5}, Lz0/q;->Y(Z)V

    .line 213
    .line 214
    .line 215
    goto :goto_b

    .line 216
    :cond_13
    const v0, 0x34b3acdd

    .line 217
    .line 218
    .line 219
    invoke-virtual {p5, v0}, Lz0/q;->z(I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p5, v5}, Lz0/q;->Y(Z)V

    .line 223
    .line 224
    .line 225
    move-object v0, p2

    .line 226
    :goto_b
    const v2, 0x6e3c21fe

    .line 227
    .line 228
    .line 229
    invoke-virtual {p5, v2}, Lz0/q;->z(I)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {p5}, Lz0/q;->A()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    if-ne v2, v1, :cond_14

    .line 237
    .line 238
    sget-object v2, LX2/C;->a:LX2/C;

    .line 239
    .line 240
    invoke-virtual {p5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    :cond_14
    check-cast v2, Lvi/g;

    .line 244
    .line 245
    invoke-virtual {p5, v5}, Lz0/q;->Y(Z)V

    .line 246
    .line 247
    .line 248
    check-cast v2, Loi/a;

    .line 249
    .line 250
    const v1, -0x428332f6

    .line 251
    .line 252
    .line 253
    invoke-virtual {p5, v1}, Lz0/q;->z(I)V

    .line 254
    .line 255
    .line 256
    const v1, 0x7076b8d0

    .line 257
    .line 258
    .line 259
    invoke-virtual {p5, v1}, Lz0/q;->z(I)V

    .line 260
    .line 261
    .line 262
    iget-object v1, p5, Lz0/q;->a:Lp/b;

    .line 263
    .line 264
    instance-of v1, v1, LX2/b;

    .line 265
    .line 266
    if-eqz v1, :cond_17

    .line 267
    .line 268
    invoke-virtual {p5}, Lz0/q;->l()V

    .line 269
    .line 270
    .line 271
    iget-boolean v1, p5, Lz0/q;->S:Z

    .line 272
    .line 273
    if-eqz v1, :cond_15

    .line 274
    .line 275
    new-instance v1, LX2/t;

    .line 276
    .line 277
    invoke-direct {v1, v2}, LX2/t;-><init>(Loi/a;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p5, v1}, Lz0/q;->H(Loi/a;)V

    .line 281
    .line 282
    .line 283
    goto :goto_c

    .line 284
    :cond_15
    invoke-virtual {p5}, Lz0/q;->r()V

    .line 285
    .line 286
    .line 287
    :goto_c
    new-instance v1, LX2/x;

    .line 288
    .line 289
    const/4 v2, 0x0

    .line 290
    const/4 v6, 0x0

    .line 291
    invoke-direct {v1, v2, v6}, LX2/x;-><init>(IB)V

    .line 292
    .line 293
    .line 294
    invoke-static {p0, v1, p5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 295
    .line 296
    .line 297
    new-instance v1, LX2/y;

    .line 298
    .line 299
    const/4 v2, 0x0

    .line 300
    invoke-direct {v1, v2}, LX2/y;-><init>(I)V

    .line 301
    .line 302
    .line 303
    invoke-static {v0, v1, p5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 304
    .line 305
    .line 306
    new-instance v0, Lg3/m;

    .line 307
    .line 308
    invoke-direct {v0, p3}, Lg3/m;-><init>(I)V

    .line 309
    .line 310
    .line 311
    new-instance v1, LSb/d3;

    .line 312
    .line 313
    const/4 v2, 0x1

    .line 314
    invoke-direct {v1, v2}, LSb/d3;-><init>(I)V

    .line 315
    .line 316
    .line 317
    invoke-static {v0, v1, p5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 318
    .line 319
    .line 320
    new-instance v0, LX2/z;

    .line 321
    .line 322
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 323
    .line 324
    .line 325
    invoke-static {p4, v0, p5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 326
    .line 327
    .line 328
    new-instance v0, LX2/A;

    .line 329
    .line 330
    const/4 v1, 0x0

    .line 331
    invoke-direct {v0, v1}, LX2/A;-><init>(I)V

    .line 332
    .line 333
    .line 334
    invoke-static {v3, v0, p5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p5, v4}, Lz0/q;->Y(Z)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {p5, v5}, Lz0/q;->Y(Z)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p5, v5}, Lz0/q;->Y(Z)V

    .line 344
    .line 345
    .line 346
    :goto_d
    invoke-virtual {p5}, Lz0/q;->a0()Lz0/S0;

    .line 347
    .line 348
    .line 349
    move-result-object p5

    .line 350
    if-eqz p5, :cond_16

    .line 351
    .line 352
    new-instance v0, LX2/B;

    .line 353
    .line 354
    move-object v1, p0

    .line 355
    move-object v2, p1

    .line 356
    move-object v3, p2

    .line 357
    move v4, p3

    .line 358
    move-object v5, p4

    .line 359
    move v6, p6

    .line 360
    invoke-direct/range {v0 .. v6}, LX2/B;-><init>(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;I)V

    .line 361
    .line 362
    .line 363
    iput-object v0, p5, Lz0/S0;->d:Loi/p;

    .line 364
    .line 365
    :cond_16
    return-void

    .line 366
    :cond_17
    invoke-static {}, LNj/K;->g()V

    .line 367
    .line 368
    .line 369
    throw v3
.end method

.method public static final c(LX2/n;)Z
    .locals 3

    .line 1
    iget-object p0, p0, LX2/n;->a:LX2/s;

    .line 2
    .line 3
    sget-object v0, LX2/D$a;->a:LX2/D$a;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v1, v0}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Li3/b;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Li3/b;->a:Li3/a;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p0, v1

    .line 18
    :goto_0
    const/4 v0, 0x0

    .line 19
    if-eqz p0, :cond_2

    .line 20
    .line 21
    sget-object v2, Li3/c;->a:LD1/b;

    .line 22
    .line 23
    iget-object p0, p0, Li3/a;->a:Ljava/util/LinkedHashMap;

    .line 24
    .line 25
    invoke-virtual {p0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    move-object p0, v1

    .line 32
    :cond_1
    check-cast p0, Ljava/util/List;

    .line 33
    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    move-object v1, p0

    .line 41
    check-cast v1, Ljava/lang/String;

    .line 42
    .line 43
    :cond_2
    if-eqz v1, :cond_4

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-nez p0, :cond_3

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    return v0

    .line 53
    :cond_4
    :goto_1
    const/4 p0, 0x1

    .line 54
    return p0
.end method
