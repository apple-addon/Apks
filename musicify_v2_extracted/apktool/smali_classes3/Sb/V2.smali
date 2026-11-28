.class public final LSb/V2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LSb/R2;ILm1/k;LO0/i;Loi/a;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move/from16 v6, p6

    .line 10
    .line 11
    const v0, -0x2b807511

    .line 12
    .line 13
    .line 14
    move-object/from16 v3, p5

    .line 15
    .line 16
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v14

    .line 20
    and-int/lit8 v0, v6, 0x6

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x2

    .line 33
    :goto_0
    or-int/2addr v0, v6

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v0, v6

    .line 36
    :goto_1
    and-int/lit8 v3, v6, 0x30

    .line 37
    .line 38
    if-nez v3, :cond_3

    .line 39
    .line 40
    invoke-virtual {v14, v2}, Lz0/q;->e(I)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    const/16 v3, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v3, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v0, v3

    .line 52
    :cond_3
    and-int/lit16 v3, v6, 0x180

    .line 53
    .line 54
    move-object/from16 v11, p2

    .line 55
    .line 56
    if-nez v3, :cond_5

    .line 57
    .line 58
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    const/16 v3, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v3, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v3

    .line 70
    :cond_5
    and-int/lit16 v3, v6, 0xc00

    .line 71
    .line 72
    if-nez v3, :cond_7

    .line 73
    .line 74
    invoke-virtual {v14, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_6

    .line 79
    .line 80
    const/16 v3, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v3, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v3

    .line 86
    :cond_7
    and-int/lit16 v3, v6, 0x6000

    .line 87
    .line 88
    const/16 v7, 0x4000

    .line 89
    .line 90
    if-nez v3, :cond_9

    .line 91
    .line 92
    invoke-virtual {v14, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_8

    .line 97
    .line 98
    move v3, v7

    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/16 v3, 0x2000

    .line 101
    .line 102
    :goto_5
    or-int/2addr v0, v3

    .line 103
    :cond_9
    and-int/lit16 v3, v0, 0x2493

    .line 104
    .line 105
    const/16 v8, 0x2492

    .line 106
    .line 107
    if-ne v3, v8, :cond_b

    .line 108
    .line 109
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-nez v3, :cond_a

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_a
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_8

    .line 120
    .line 121
    :cond_b
    :goto_6
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 122
    .line 123
    const v8, 0x668fecb

    .line 124
    .line 125
    .line 126
    invoke-virtual {v14, v8}, Lz0/q;->P(I)V

    .line 127
    .line 128
    .line 129
    const v8, 0xe000

    .line 130
    .line 131
    .line 132
    and-int v9, v0, v8

    .line 133
    .line 134
    const/4 v10, 0x0

    .line 135
    if-ne v9, v7, :cond_c

    .line 136
    .line 137
    const/4 v7, 0x1

    .line 138
    goto :goto_7

    .line 139
    :cond_c
    move v7, v10

    .line 140
    :goto_7
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v9

    .line 144
    if-nez v7, :cond_d

    .line 145
    .line 146
    if-ne v9, v3, :cond_e

    .line 147
    .line 148
    :cond_d
    new-instance v9, LSb/S2;

    .line 149
    .line 150
    const/4 v7, 0x0

    .line 151
    invoke-direct {v9, v7, v5}, LSb/S2;-><init>(ILoi/a;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v14, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_e
    check-cast v9, Loi/l;

    .line 158
    .line 159
    invoke-virtual {v14, v10}, Lz0/q;->Y(Z)V

    .line 160
    .line 161
    .line 162
    invoke-static {v4, v9}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    instance-of v7, v1, LSb/R2$b;

    .line 167
    .line 168
    const/16 v12, 0x38

    .line 169
    .line 170
    if-eqz v7, :cond_11

    .line 171
    .line 172
    const v7, -0x39468f64

    .line 173
    .line 174
    .line 175
    invoke-virtual {v14, v7}, Lz0/q;->P(I)V

    .line 176
    .line 177
    .line 178
    move-object v7, v1

    .line 179
    check-cast v7, LSb/R2$b;

    .line 180
    .line 181
    const v13, 0x6691728

    .line 182
    .line 183
    .line 184
    invoke-virtual {v14, v13}, Lz0/q;->P(I)V

    .line 185
    .line 186
    .line 187
    iget-object v7, v7, LSb/R2$b;->a:LV0/g;

    .line 188
    .line 189
    invoke-virtual {v14, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v13

    .line 193
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v15

    .line 197
    if-nez v13, :cond_f

    .line 198
    .line 199
    if-ne v15, v3, :cond_10

    .line 200
    .line 201
    :cond_f
    new-instance v15, LZ0/a;

    .line 202
    .line 203
    invoke-direct {v15, v7}, LZ0/a;-><init>(LV0/O;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v14, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_10
    move-object v7, v15

    .line 210
    check-cast v7, LZ0/a;

    .line 211
    .line 212
    invoke-virtual {v14, v10}, Lz0/q;->Y(Z)V

    .line 213
    .line 214
    .line 215
    shl-int/lit8 v0, v0, 0x6

    .line 216
    .line 217
    and-int/2addr v0, v8

    .line 218
    or-int v15, v12, v0

    .line 219
    .line 220
    const/4 v12, 0x0

    .line 221
    const/4 v13, 0x0

    .line 222
    const/4 v8, 0x0

    .line 223
    move v0, v10

    .line 224
    const/4 v10, 0x0

    .line 225
    const/16 v16, 0x68

    .line 226
    .line 227
    move v3, v0

    .line 228
    invoke-static/range {v7 .. v16}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 232
    .line 233
    .line 234
    goto :goto_8

    .line 235
    :cond_11
    move v3, v10

    .line 236
    sget-object v7, LSb/R2$c;->a:LSb/R2$c;

    .line 237
    .line 238
    invoke-virtual {v1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v7

    .line 242
    if-eqz v7, :cond_12

    .line 243
    .line 244
    const v7, -0x3942b5b0

    .line 245
    .line 246
    .line 247
    invoke-virtual {v14, v7}, Lz0/q;->P(I)V

    .line 248
    .line 249
    .line 250
    shr-int/lit8 v7, v0, 0x3

    .line 251
    .line 252
    and-int/lit8 v7, v7, 0xe

    .line 253
    .line 254
    invoke-static {v2, v14, v7}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    shl-int/lit8 v0, v0, 0x6

    .line 259
    .line 260
    and-int/2addr v0, v8

    .line 261
    or-int v15, v12, v0

    .line 262
    .line 263
    const/4 v12, 0x0

    .line 264
    const/4 v13, 0x0

    .line 265
    const/4 v8, 0x0

    .line 266
    const/4 v10, 0x0

    .line 267
    const/16 v16, 0x68

    .line 268
    .line 269
    move-object/from16 v11, p2

    .line 270
    .line 271
    invoke-static/range {v7 .. v16}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 275
    .line 276
    .line 277
    goto :goto_8

    .line 278
    :cond_12
    sget-object v0, LSb/R2$a;->a:LSb/R2$a;

    .line 279
    .line 280
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-eqz v0, :cond_14

    .line 285
    .line 286
    const v0, 0x66968c9

    .line 287
    .line 288
    .line 289
    invoke-virtual {v14, v0}, Lz0/q;->P(I)V

    .line 290
    .line 291
    .line 292
    invoke-static {v4, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 296
    .line 297
    .line 298
    :goto_8
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 299
    .line 300
    .line 301
    move-result-object v7

    .line 302
    if-eqz v7, :cond_13

    .line 303
    .line 304
    new-instance v0, LSb/T2;

    .line 305
    .line 306
    move-object/from16 v3, p2

    .line 307
    .line 308
    invoke-direct/range {v0 .. v6}, LSb/T2;-><init>(LSb/R2;ILm1/k;LO0/i;Loi/a;I)V

    .line 309
    .line 310
    .line 311
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 312
    .line 313
    :cond_13
    return-void

    .line 314
    :cond_14
    const v0, 0x669063d

    .line 315
    .line 316
    .line 317
    invoke-static {v0, v14, v3}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    throw v0
.end method

.method public static final b(Ljava/lang/String;FFFLjava/lang/String;Lz0/n;)LSb/R2;
    .locals 12

    .line 1
    move-object/from16 v4, p4

    .line 2
    .line 3
    move-object/from16 v10, p5

    .line 4
    .line 5
    const v0, 0x7f8c1a2b

    .line 6
    .line 7
    .line 8
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/common/coil/a;->PNG:Lcom/apple/android/music/common/coil/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 18
    .line 19
    invoke-interface {v10, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    move-object v6, v0

    .line 24
    check-cast v6, Landroid/content/Context;

    .line 25
    .line 26
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 27
    .line 28
    invoke-interface {v10, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, LO1/c;

    .line 33
    .line 34
    invoke-interface {v0, p1}, LO1/c;->x0(F)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-interface {v0, p2}, LO1/c;->x0(F)I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-eqz p0, :cond_7

    .line 43
    .line 44
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_0

    .line 49
    .line 50
    goto/16 :goto_3

    .line 51
    .line 52
    :cond_0
    if-lez p1, :cond_6

    .line 53
    .line 54
    if-gtz v7, :cond_1

    .line 55
    .line 56
    goto/16 :goto_2

    .line 57
    .line 58
    :cond_1
    const p2, 0x629c092b

    .line 59
    .line 60
    .line 61
    invoke-interface {v10, p2}, Lz0/n;->P(I)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v10, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    invoke-interface {v10, p1}, Lz0/n;->e(I)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    or-int/2addr p2, v0

    .line 73
    invoke-interface {v10, v7}, Lz0/n;->e(I)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    or-int/2addr p2, v0

    .line 78
    invoke-interface {v10, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    or-int/2addr p2, v0

    .line 83
    invoke-interface {v10, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    or-int/2addr p2, v0

    .line 88
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 93
    .line 94
    if-nez p2, :cond_2

    .line 95
    .line 96
    if-ne v0, v8, :cond_3

    .line 97
    .line 98
    :cond_2
    sget-object p2, LSb/R2$a;->a:LSb/R2$a;

    .line 99
    .line 100
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_3
    move-object p2, v0

    .line 108
    check-cast p2, Lz0/t0;

    .line 109
    .line 110
    invoke-interface {v10}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    move-object v0, p0

    .line 126
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v11

    .line 130
    const v1, 0x629c3cad

    .line 131
    .line 132
    .line 133
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v10, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    invoke-interface {v10, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    or-int/2addr v1, v2

    .line 145
    invoke-interface {v10, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    or-int/2addr v1, v2

    .line 150
    invoke-interface {v10, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    or-int/2addr v1, v2

    .line 155
    invoke-interface {v10, p1}, Lz0/n;->e(I)Z

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    or-int/2addr v1, v2

    .line 160
    invoke-interface {v10, v7}, Lz0/n;->e(I)Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    or-int/2addr v1, v2

    .line 165
    invoke-interface {v10, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    or-int/2addr v1, v2

    .line 170
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    if-nez v1, :cond_5

    .line 175
    .line 176
    if-ne v2, v8, :cond_4

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_4
    move-object v8, p2

    .line 180
    goto :goto_1

    .line 181
    :cond_5
    :goto_0
    new-instance v0, LSb/U2;

    .line 182
    .line 183
    const/4 v9, 0x0

    .line 184
    move-object v2, p0

    .line 185
    move-object v8, p2

    .line 186
    move v3, p3

    .line 187
    move-object v1, v6

    .line 188
    move v6, p1

    .line 189
    invoke-direct/range {v0 .. v9}, LSb/U2;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;IILz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    move-object v2, v0

    .line 196
    :goto_1
    check-cast v2, Loi/p;

    .line 197
    .line 198
    invoke-interface {v10}, Lz0/n;->J()V

    .line 199
    .line 200
    .line 201
    invoke-static {v11, v2, v10}, Lz0/V;->h([Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    check-cast p0, LSb/R2;

    .line 209
    .line 210
    invoke-interface {v10}, Lz0/n;->J()V

    .line 211
    .line 212
    .line 213
    return-object p0

    .line 214
    :cond_6
    :goto_2
    sget-object p0, LSb/R2$a;->a:LSb/R2$a;

    .line 215
    .line 216
    invoke-interface {v10}, Lz0/n;->J()V

    .line 217
    .line 218
    .line 219
    return-object p0

    .line 220
    :cond_7
    :goto_3
    sget-object p0, LSb/R2$c;->a:LSb/R2$c;

    .line 221
    .line 222
    invoke-interface {v10}, Lz0/n;->J()V

    .line 223
    .line 224
    .line 225
    return-object p0
.end method

.method public static final c(LSb/R2;Ljava/lang/String;Lz0/n;)Lz0/D1;
    .locals 7

    .line 1
    const-string v0, "artwork"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x359b65ac

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 10
    .line 11
    .line 12
    instance-of v0, p0, LSb/R2$a;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    move v1, v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :goto_1
    instance-of v0, p0, LSb/R2$b;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    check-cast p0, LSb/R2$b;

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    move-object p0, v2

    .line 31
    :goto_2
    if-eqz p0, :cond_2

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    iget-boolean p0, p0, LSb/R2$b;->b:Z

    .line 35
    .line 36
    if-ne p0, v0, :cond_2

    .line 37
    .line 38
    invoke-static {}, LI/m;->d()LI/j0;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :goto_3
    move-object v2, p0

    .line 43
    goto :goto_4

    .line 44
    :cond_2
    const/4 p0, 0x6

    .line 45
    const/16 v0, 0x64

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-static {v0, v3, v2, p0}, LI/m;->f(IILI/B;I)LI/R0;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    goto :goto_3

    .line 53
    :goto_4
    const/16 v5, 0xc00

    .line 54
    .line 55
    const/16 v6, 0x14

    .line 56
    .line 57
    move-object v3, p1

    .line 58
    move-object v4, p2

    .line 59
    invoke-static/range {v1 .. v6}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-interface {v4}, Lz0/n;->J()V

    .line 64
    .line 65
    .line 66
    return-object p0
.end method
