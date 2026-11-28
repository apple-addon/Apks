.class public final Lpc/O;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lmc/a;FZLz0/n;II)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "entity"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v0, 0x42fa647

    .line 9
    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v10

    .line 17
    and-int/lit8 v0, p4, 0x6

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    and-int/lit8 v0, p4, 0x8

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    :goto_0
    if-eqz v0, :cond_1

    .line 36
    .line 37
    const/4 v0, 0x4

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v0, v2

    .line 40
    :goto_1
    or-int v0, p4, v0

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move/from16 v0, p4

    .line 44
    .line 45
    :goto_2
    and-int/lit8 v3, p5, 0x2

    .line 46
    .line 47
    if-eqz v3, :cond_4

    .line 48
    .line 49
    or-int/lit8 v0, v0, 0x30

    .line 50
    .line 51
    :cond_3
    move/from16 v4, p1

    .line 52
    .line 53
    goto :goto_4

    .line 54
    :cond_4
    and-int/lit8 v4, p4, 0x30

    .line 55
    .line 56
    if-nez v4, :cond_3

    .line 57
    .line 58
    move/from16 v4, p1

    .line 59
    .line 60
    invoke-virtual {v10, v4}, Lz0/q;->d(F)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_5

    .line 65
    .line 66
    const/16 v5, 0x20

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_5
    const/16 v5, 0x10

    .line 70
    .line 71
    :goto_3
    or-int/2addr v0, v5

    .line 72
    :goto_4
    or-int/lit16 v0, v0, 0x180

    .line 73
    .line 74
    and-int/lit16 v0, v0, 0x93

    .line 75
    .line 76
    const/16 v5, 0x92

    .line 77
    .line 78
    if-ne v0, v5, :cond_7

    .line 79
    .line 80
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_6

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_6
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 88
    .line 89
    .line 90
    move/from16 v3, p2

    .line 91
    .line 92
    move v2, v4

    .line 93
    move-object v5, v10

    .line 94
    goto/16 :goto_e

    .line 95
    .line 96
    :cond_7
    :goto_5
    if-eqz v3, :cond_8

    .line 97
    .line 98
    sget v0, Loc/b;->x:F

    .line 99
    .line 100
    move v11, v0

    .line 101
    goto :goto_6

    .line 102
    :cond_8
    move v11, v4

    .line 103
    :goto_6
    sget-object v0, LX2/j;->b:Lz0/E1;

    .line 104
    .line 105
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    move-object v9, v3

    .line 110
    check-cast v9, Landroid/content/Context;

    .line 111
    .line 112
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Landroid/content/Context;

    .line 117
    .line 118
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iget v3, v0, Landroid/content/res/Configuration;->fontScale:F

    .line 127
    .line 128
    sget-object v0, LX2/j;->a:Lz0/E1;

    .line 129
    .line 130
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, LO1/h;

    .line 135
    .line 136
    iget-wide v4, v0, LO1/h;->a:J

    .line 137
    .line 138
    invoke-static {v4, v5}, LO1/h;->c(J)F

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    sget v4, Loc/b;->i:F

    .line 143
    .line 144
    invoke-static {v0, v4}, LO1/f;->a(FF)I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    const/4 v12, 0x1

    .line 149
    if-gtz v0, :cond_9

    .line 150
    .line 151
    move v0, v12

    .line 152
    goto :goto_7

    .line 153
    :cond_9
    const/4 v0, 0x0

    .line 154
    :goto_7
    float-to-double v4, v3

    .line 155
    const-wide/high16 v6, 0x3ff8000000000000L    # 1.5

    .line 156
    .line 157
    cmpl-double v6, v4, v6

    .line 158
    .line 159
    if-ltz v6, :cond_a

    .line 160
    .line 161
    if-eqz v0, :cond_a

    .line 162
    .line 163
    sget v0, Loc/b;->z:F

    .line 164
    .line 165
    :goto_8
    move v4, v0

    .line 166
    goto :goto_9

    .line 167
    :cond_a
    const-wide v6, 0x3ff2666666666666L    # 1.15

    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    cmpl-double v4, v4, v6

    .line 173
    .line 174
    if-lez v4, :cond_b

    .line 175
    .line 176
    if-eqz v0, :cond_b

    .line 177
    .line 178
    sget v0, Loc/b;->x:F

    .line 179
    .line 180
    goto :goto_8

    .line 181
    :cond_b
    if-lez v4, :cond_c

    .line 182
    .line 183
    sget v0, Loc/b;->y:F

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_c
    move v4, v11

    .line 187
    :goto_9
    sget-object v0, Lmc/O;->a:Lmc/O;

    .line 188
    .line 189
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    sget-object v5, Lmc/O;->k:LQj/l0;

    .line 193
    .line 194
    invoke-static {v5, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    sget-object v5, Lmc/O;->m:LQj/l0;

    .line 199
    .line 200
    invoke-static {v5, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 201
    .line 202
    .line 203
    move-result-object v7

    .line 204
    instance-of v5, v1, Lmc/x;

    .line 205
    .line 206
    const/4 v6, 0x0

    .line 207
    if-eqz v5, :cond_d

    .line 208
    .line 209
    move-object v5, v1

    .line 210
    check-cast v5, Lmc/x;

    .line 211
    .line 212
    goto :goto_a

    .line 213
    :cond_d
    move-object v5, v6

    .line 214
    :goto_a
    if-eqz v5, :cond_e

    .line 215
    .line 216
    invoke-interface {v5}, Lmc/x;->getSubtitle()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    goto :goto_b

    .line 221
    :cond_e
    move-object v5, v6

    .line 222
    :goto_b
    instance-of v13, v1, Lmc/w;

    .line 223
    .line 224
    if-eqz v13, :cond_f

    .line 225
    .line 226
    move-object v13, v1

    .line 227
    check-cast v13, Lmc/w;

    .line 228
    .line 229
    goto :goto_c

    .line 230
    :cond_f
    move-object v13, v6

    .line 231
    :goto_c
    if-eqz v13, :cond_10

    .line 232
    .line 233
    invoke-interface {v13}, Lmc/w;->getCaption()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v6

    .line 237
    :cond_10
    instance-of v13, v1, Lmc/E;

    .line 238
    .line 239
    if-eqz v13, :cond_11

    .line 240
    .line 241
    invoke-static {v9}, Lmc/O;->g(Landroid/content/Context;)Landroid/content/Intent;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    goto :goto_d

    .line 246
    :cond_11
    invoke-interface {v1}, Lmc/a;->a()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 247
    .line 248
    .line 249
    move-result-object v13

    .line 250
    invoke-static {v0, v13, v2}, Lmc/O;->f(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Landroid/content/Intent;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    :goto_d
    sget-object v2, LX2/s$a;->a:LX2/s$a;

    .line 255
    .line 256
    invoke-static {v2}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-static {v2}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 261
    .line 262
    .line 263
    move-result-object v13

    .line 264
    sget v14, Loc/b;->m:F

    .line 265
    .line 266
    const/4 v15, 0x0

    .line 267
    const/16 v17, 0x0

    .line 268
    .line 269
    const/16 v18, 0xa

    .line 270
    .line 271
    move/from16 v16, v14

    .line 272
    .line 273
    invoke-static/range {v13 .. v18}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 274
    .line 275
    .line 276
    move-result-object v13

    .line 277
    move-object v1, v0

    .line 278
    new-instance v0, Lpc/O$a;

    .line 279
    .line 280
    move-object v2, v6

    .line 281
    move-object v6, v5

    .line 282
    move-object v5, v2

    .line 283
    move-object/from16 v2, p0

    .line 284
    .line 285
    invoke-direct/range {v0 .. v9}, Lpc/O$a;-><init>(Landroid/content/Intent;Lmc/a;FFLjava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/t0;Landroid/content/Context;)V

    .line 286
    .line 287
    .line 288
    const v1, 0xc805b63

    .line 289
    .line 290
    .line 291
    invoke-static {v1, v12, v0, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 292
    .line 293
    .line 294
    move-result-object v4

    .line 295
    const/4 v2, 0x0

    .line 296
    const/4 v3, 0x0

    .line 297
    const/16 v6, 0xc00

    .line 298
    .line 299
    const/4 v7, 0x6

    .line 300
    move-object v5, v10

    .line 301
    move-object v1, v13

    .line 302
    invoke-static/range {v1 .. v7}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 303
    .line 304
    .line 305
    move v2, v11

    .line 306
    move v3, v12

    .line 307
    :goto_e
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 308
    .line 309
    .line 310
    move-result-object v6

    .line 311
    if-eqz v6, :cond_12

    .line 312
    .line 313
    new-instance v0, Lpc/J;

    .line 314
    .line 315
    move-object/from16 v1, p0

    .line 316
    .line 317
    move/from16 v4, p4

    .line 318
    .line 319
    move/from16 v5, p5

    .line 320
    .line 321
    invoke-direct/range {v0 .. v5}, Lpc/J;-><init>(Lmc/a;FZII)V

    .line 322
    .line 323
    .line 324
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 325
    .line 326
    :cond_12
    return-void
.end method
