.class public final Lk7/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lk7/g;Lmh/w;LN8/d;Loi/a;LO0/i;Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    const-string v0, "anchor"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "onDismissed"

    .line 13
    .line 14
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, 0x27262ba7

    .line 18
    .line 19
    .line 20
    move-object/from16 v2, p5

    .line 21
    .line 22
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    invoke-virtual {v6, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v9, 0x4

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    move v0, v9

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x2

    .line 36
    :goto_0
    or-int v0, p6, v0

    .line 37
    .line 38
    move-object/from16 v2, p1

    .line 39
    .line 40
    invoke-virtual {v6, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_1

    .line 45
    .line 46
    const/16 v5, 0x20

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/16 v5, 0x10

    .line 50
    .line 51
    :goto_1
    or-int/2addr v0, v5

    .line 52
    invoke-virtual {v6, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_2

    .line 57
    .line 58
    const/16 v5, 0x800

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v5, 0x400

    .line 62
    .line 63
    :goto_2
    or-int/2addr v0, v5

    .line 64
    invoke-virtual {v6, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    const/16 v10, 0x4000

    .line 69
    .line 70
    if-eqz v5, :cond_3

    .line 71
    .line 72
    move v5, v10

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    const/16 v5, 0x2000

    .line 75
    .line 76
    :goto_3
    or-int/2addr v0, v5

    .line 77
    const/high16 v5, 0x30000

    .line 78
    .line 79
    or-int v11, v0, v5

    .line 80
    .line 81
    const v0, 0x12493

    .line 82
    .line 83
    .line 84
    and-int/2addr v0, v11

    .line 85
    const v5, 0x12492

    .line 86
    .line 87
    .line 88
    if-ne v0, v5, :cond_5

    .line 89
    .line 90
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_4

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_4
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 98
    .line 99
    .line 100
    move-object/from16 v5, p4

    .line 101
    .line 102
    move-object v14, v1

    .line 103
    move-object v15, v4

    .line 104
    goto/16 :goto_7

    .line 105
    .line 106
    :cond_5
    :goto_4
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 107
    .line 108
    iget-object v0, v1, Lk7/g;->b:Lz0/C0;

    .line 109
    .line 110
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    move-object v13, v0

    .line 115
    check-cast v13, LU0/d;

    .line 116
    .line 117
    if-nez v13, :cond_6

    .line 118
    .line 119
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    if-eqz v7, :cond_e

    .line 124
    .line 125
    new-instance v0, LBa/d;

    .line 126
    .line 127
    const/4 v6, 0x1

    .line 128
    move/from16 v5, p6

    .line 129
    .line 130
    invoke-direct/range {v0 .. v6}, LBa/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 131
    .line 132
    .line 133
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 134
    .line 135
    return-void

    .line 136
    :cond_6
    move-object v14, v1

    .line 137
    move-object v15, v4

    .line 138
    sget-object v1, Lk7/f;->a:Ljava/lang/String;

    .line 139
    .line 140
    const v0, -0x48dba6b8

    .line 141
    .line 142
    .line 143
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 151
    .line 152
    if-ne v0, v2, :cond_7

    .line 153
    .line 154
    new-instance v0, LSa/F;

    .line 155
    .line 156
    const/4 v4, 0x4

    .line 157
    invoke-direct {v0, v4}, LSa/F;-><init>(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :cond_7
    check-cast v0, Loi/a;

    .line 164
    .line 165
    const/4 v4, 0x0

    .line 166
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 167
    .line 168
    .line 169
    const v5, -0x48db9fe7

    .line 170
    .line 171
    .line 172
    invoke-virtual {v6, v5}, Lz0/q;->P(I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v6, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v5

    .line 179
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    if-nez v5, :cond_8

    .line 184
    .line 185
    if-ne v7, v2, :cond_9

    .line 186
    .line 187
    :cond_8
    new-instance v7, LK/K0;

    .line 188
    .line 189
    const/4 v5, 0x6

    .line 190
    invoke-direct {v7, v3, v5}, LK/K0;-><init>(Ljava/lang/Object;I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v6, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :cond_9
    check-cast v7, Loi/a;

    .line 197
    .line 198
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 199
    .line 200
    .line 201
    shr-int/lit8 v5, v11, 0x9

    .line 202
    .line 203
    and-int/lit8 v5, v5, 0xe

    .line 204
    .line 205
    or-int/lit16 v5, v5, 0xdb0

    .line 206
    .line 207
    move-object v8, v2

    .line 208
    const/4 v2, 0x0

    .line 209
    move/from16 v16, v4

    .line 210
    .line 211
    move-object v4, v7

    .line 212
    move v7, v5

    .line 213
    const/4 v5, 0x0

    .line 214
    move-object/from16 v17, v8

    .line 215
    .line 216
    const/16 v8, 0x20

    .line 217
    .line 218
    move-object/from16 v18, v3

    .line 219
    .line 220
    move-object v3, v0

    .line 221
    move-object/from16 v0, v18

    .line 222
    .line 223
    move-object/from16 v18, v17

    .line 224
    .line 225
    invoke-static/range {v0 .. v8}, LG/b;->b(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;Lz0/n;II)V

    .line 226
    .line 227
    .line 228
    const v0, -0x48db8869

    .line 229
    .line 230
    .line 231
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 232
    .line 233
    .line 234
    and-int/lit8 v0, v11, 0xe

    .line 235
    .line 236
    const/4 v4, 0x1

    .line 237
    if-ne v0, v9, :cond_a

    .line 238
    .line 239
    move v0, v4

    .line 240
    goto :goto_5

    .line 241
    :cond_a
    const/4 v0, 0x0

    .line 242
    :goto_5
    const v1, 0xe000

    .line 243
    .line 244
    .line 245
    and-int/2addr v1, v11

    .line 246
    if-ne v1, v10, :cond_b

    .line 247
    .line 248
    goto :goto_6

    .line 249
    :cond_b
    const/4 v4, 0x0

    .line 250
    :goto_6
    or-int/2addr v0, v4

    .line 251
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    if-nez v0, :cond_c

    .line 256
    .line 257
    move-object/from16 v8, v18

    .line 258
    .line 259
    if-ne v1, v8, :cond_d

    .line 260
    .line 261
    :cond_c
    new-instance v1, Lb9/i;

    .line 262
    .line 263
    const/4 v0, 0x4

    .line 264
    invoke-direct {v1, v14, v0, v15}, Lb9/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v6, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    :cond_d
    move-object v2, v1

    .line 271
    check-cast v2, Loi/a;

    .line 272
    .line 273
    const/4 v0, 0x0

    .line 274
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 275
    .line 276
    .line 277
    const v0, 0x7f140b2e

    .line 278
    .line 279
    .line 280
    invoke-static {v6, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    shl-int/lit8 v0, v11, 0x3

    .line 285
    .line 286
    and-int/lit16 v0, v0, 0x380

    .line 287
    .line 288
    or-int/lit16 v7, v0, 0x6000

    .line 289
    .line 290
    const/4 v8, 0x0

    .line 291
    move-object/from16 v3, p1

    .line 292
    .line 293
    move-object v5, v12

    .line 294
    move-object v1, v13

    .line 295
    invoke-static/range {v1 .. v8}, Lk7/i;->a(LU0/d;Loi/a;Lmh/w;Ljava/lang/String;LO0/i;Lz0/n;II)V

    .line 296
    .line 297
    .line 298
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 299
    .line 300
    .line 301
    move-result-object v7

    .line 302
    if-eqz v7, :cond_e

    .line 303
    .line 304
    new-instance v0, Lk7/a;

    .line 305
    .line 306
    move-object/from16 v2, p1

    .line 307
    .line 308
    move-object/from16 v3, p2

    .line 309
    .line 310
    move/from16 v6, p6

    .line 311
    .line 312
    move-object v1, v14

    .line 313
    move-object v4, v15

    .line 314
    invoke-direct/range {v0 .. v6}, Lk7/a;-><init>(Lk7/g;Lmh/w;LN8/d;Loi/a;LO0/i;I)V

    .line 315
    .line 316
    .line 317
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 318
    .line 319
    :cond_e
    return-void
.end method
