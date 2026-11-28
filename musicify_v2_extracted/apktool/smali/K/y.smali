.class public final LK/y;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/r;
.implements Lo1/k0;
.implements Lo1/G0;


# instance fields
.field public L:J

.field public M:LV0/v;

.field public Q:F

.field public T:LV0/f0;

.field public U:J

.field public V:LO1/n;

.field public W:LV0/U;

.field public X:LV0/f0;

.field public Y:LV0/U;


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 0

    .line 1
    iget-object p0, p0, LK/y;->T:LV0/f0;

    .line 2
    .line 3
    invoke-static {p1, p0}, Lw1/H;->o(Lw1/L;LV0/f0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final i(Lo1/H;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LK/y;->T:LV0/f0;

    .line 4
    .line 5
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    .line 6
    .line 7
    if-ne v1, v2, :cond_2

    .line 8
    .line 9
    iget-wide v1, v0, LK/y;->L:J

    .line 10
    .line 11
    sget-wide v3, LV0/y;->i:J

    .line 12
    .line 13
    invoke-static {v1, v2, v3, v4}, LV0/y;->c(JJ)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    iget-wide v2, v0, LK/y;->L:J

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    const/16 v10, 0x7e

    .line 23
    .line 24
    const-wide/16 v4, 0x0

    .line 25
    .line 26
    const-wide/16 v6, 0x0

    .line 27
    .line 28
    const/4 v9, 0x0

    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    invoke-static/range {v1 .. v10}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, LK/y;->M:LV0/v;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    iget v6, v0, LK/y;->Q:F

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    const/16 v10, 0x76

    .line 42
    .line 43
    const-wide/16 v2, 0x0

    .line 44
    .line 45
    const-wide/16 v4, 0x0

    .line 46
    .line 47
    const/4 v8, 0x0

    .line 48
    const/4 v9, 0x0

    .line 49
    move-object/from16 v0, p1

    .line 50
    .line 51
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 52
    .line 53
    .line 54
    move-object v1, v0

    .line 55
    goto/16 :goto_2

    .line 56
    .line 57
    :cond_1
    move-object/from16 v1, p1

    .line 58
    .line 59
    goto/16 :goto_2

    .line 60
    .line 61
    :cond_2
    move-object/from16 v1, p1

    .line 62
    .line 63
    iget-object v2, v1, Lo1/H;->a:LX0/a;

    .line 64
    .line 65
    invoke-interface {v2}, LX0/e;->c()J

    .line 66
    .line 67
    .line 68
    move-result-wide v3

    .line 69
    iget-wide v5, v0, LK/y;->U:J

    .line 70
    .line 71
    invoke-static {v3, v4, v5, v6}, LU0/f;->a(JJ)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_3

    .line 76
    .line 77
    invoke-virtual {v1}, Lo1/H;->getLayoutDirection()LO1/n;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    iget-object v4, v0, LK/y;->V:LO1/n;

    .line 82
    .line 83
    if-ne v3, v4, :cond_3

    .line 84
    .line 85
    iget-object v3, v0, LK/y;->X:LV0/f0;

    .line 86
    .line 87
    iget-object v4, v0, LK/y;->T:LV0/f0;

    .line 88
    .line 89
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_3

    .line 94
    .line 95
    iget-object v3, v0, LK/y;->W:LV0/U;

    .line 96
    .line 97
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_3
    new-instance v3, LK/x;

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    invoke-direct {v3, v0, v4, v1}, LK/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0, v3}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 108
    .line 109
    .line 110
    iget-object v3, v0, LK/y;->Y:LV0/U;

    .line 111
    .line 112
    const/4 v4, 0x0

    .line 113
    iput-object v4, v0, LK/y;->Y:LV0/U;

    .line 114
    .line 115
    :goto_0
    iput-object v3, v0, LK/y;->W:LV0/U;

    .line 116
    .line 117
    invoke-interface {v2}, LX0/e;->c()J

    .line 118
    .line 119
    .line 120
    move-result-wide v4

    .line 121
    iput-wide v4, v0, LK/y;->U:J

    .line 122
    .line 123
    invoke-virtual {v1}, Lo1/H;->getLayoutDirection()LO1/n;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    iput-object v2, v0, LK/y;->V:LO1/n;

    .line 128
    .line 129
    iget-object v2, v0, LK/y;->T:LV0/f0;

    .line 130
    .line 131
    iput-object v2, v0, LK/y;->X:LV0/f0;

    .line 132
    .line 133
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget-wide v4, v0, LK/y;->L:J

    .line 137
    .line 138
    sget-wide v6, LV0/y;->i:J

    .line 139
    .line 140
    invoke-static {v4, v5, v6, v7}, LV0/y;->c(JJ)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-nez v2, :cond_4

    .line 145
    .line 146
    iget-wide v4, v0, LK/y;->L:J

    .line 147
    .line 148
    invoke-static {v1, v3, v4, v5}, LV0/V;->b(LX0/e;LV0/U;J)V

    .line 149
    .line 150
    .line 151
    :cond_4
    iget-object v2, v0, LK/y;->M:LV0/v;

    .line 152
    .line 153
    if-eqz v2, :cond_9

    .line 154
    .line 155
    iget v6, v0, LK/y;->Q:F

    .line 156
    .line 157
    sget-object v4, LX0/i;->a:LX0/i;

    .line 158
    .line 159
    instance-of v0, v3, LV0/U$b;

    .line 160
    .line 161
    const-wide v7, 0xffffffffL

    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    const/16 v9, 0x20

    .line 167
    .line 168
    const/4 v5, 0x0

    .line 169
    const/4 v11, 0x3

    .line 170
    if-eqz v0, :cond_5

    .line 171
    .line 172
    check-cast v3, LV0/U$b;

    .line 173
    .line 174
    iget-object v0, v3, LV0/U$b;->a:LU0/d;

    .line 175
    .line 176
    iget v3, v0, LU0/d;->a:F

    .line 177
    .line 178
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    int-to-long v12, v3

    .line 183
    iget v3, v0, LU0/d;->b:F

    .line 184
    .line 185
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    int-to-long v14, v3

    .line 190
    shl-long v9, v12, v9

    .line 191
    .line 192
    and-long/2addr v7, v14

    .line 193
    or-long/2addr v7, v9

    .line 194
    invoke-static {v0}, LV0/V;->c(LU0/d;)J

    .line 195
    .line 196
    .line 197
    move-result-wide v9

    .line 198
    move-object v0, v1

    .line 199
    move-object v1, v2

    .line 200
    move-wide v2, v7

    .line 201
    move-object v7, v4

    .line 202
    move-object v8, v5

    .line 203
    move-wide v4, v9

    .line 204
    move v9, v11

    .line 205
    invoke-virtual/range {v0 .. v9}, Lo1/H;->P0(LV0/v;JJFLX0/f;LV0/z;I)V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_2

    .line 209
    .line 210
    :cond_5
    move-object v1, v2

    .line 211
    instance-of v0, v3, LV0/U$c;

    .line 212
    .line 213
    if-eqz v0, :cond_7

    .line 214
    .line 215
    move-object v10, v3

    .line 216
    check-cast v10, LV0/U$c;

    .line 217
    .line 218
    move-object v2, v1

    .line 219
    iget-object v1, v10, LV0/U$c;->b:LV0/k;

    .line 220
    .line 221
    if-eqz v1, :cond_6

    .line 222
    .line 223
    move-object/from16 v0, p1

    .line 224
    .line 225
    move v3, v6

    .line 226
    move v6, v11

    .line 227
    :goto_1
    invoke-virtual/range {v0 .. v6}, Lo1/H;->b2(LV0/X;LV0/v;FLX0/f;LV0/z;I)V

    .line 228
    .line 229
    .line 230
    goto/16 :goto_2

    .line 231
    .line 232
    :cond_6
    move-object v1, v2

    .line 233
    move v3, v6

    .line 234
    move v6, v11

    .line 235
    iget-object v0, v10, LV0/U$c;->a:LU0/e;

    .line 236
    .line 237
    iget-wide v10, v0, LU0/e;->h:J

    .line 238
    .line 239
    shr-long/2addr v10, v9

    .line 240
    long-to-int v2, v10

    .line 241
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    iget v10, v0, LU0/e;->a:F

    .line 246
    .line 247
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 248
    .line 249
    .line 250
    move-result v10

    .line 251
    int-to-long v10, v10

    .line 252
    iget v12, v0, LU0/e;->b:F

    .line 253
    .line 254
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 255
    .line 256
    .line 257
    move-result v12

    .line 258
    int-to-long v12, v12

    .line 259
    shl-long/2addr v10, v9

    .line 260
    and-long/2addr v12, v7

    .line 261
    or-long/2addr v10, v12

    .line 262
    invoke-virtual {v0}, LU0/e;->b()F

    .line 263
    .line 264
    .line 265
    move-result v12

    .line 266
    invoke-virtual {v0}, LU0/e;->a()F

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 271
    .line 272
    .line 273
    move-result v12

    .line 274
    int-to-long v12, v12

    .line 275
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    int-to-long v14, v0

    .line 280
    shl-long/2addr v12, v9

    .line 281
    and-long/2addr v14, v7

    .line 282
    or-long/2addr v12, v14

    .line 283
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    int-to-long v14, v0

    .line 288
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    int-to-long v5, v0

    .line 293
    shl-long/2addr v14, v9

    .line 294
    and-long/2addr v5, v7

    .line 295
    or-long v6, v14, v5

    .line 296
    .line 297
    move-object/from16 v0, p1

    .line 298
    .line 299
    move v8, v3

    .line 300
    move-object v9, v4

    .line 301
    move-wide v2, v10

    .line 302
    move-wide v4, v12

    .line 303
    const/4 v10, 0x0

    .line 304
    const/4 v11, 0x3

    .line 305
    invoke-virtual/range {v0 .. v11}, Lo1/H;->D(LV0/v;JJJFLX0/f;LV0/z;I)V

    .line 306
    .line 307
    .line 308
    goto :goto_2

    .line 309
    :cond_7
    instance-of v0, v3, LV0/U$a;

    .line 310
    .line 311
    if-eqz v0, :cond_8

    .line 312
    .line 313
    check-cast v3, LV0/U$a;

    .line 314
    .line 315
    iget-object v0, v3, LV0/U$a;->a:LV0/k;

    .line 316
    .line 317
    move-object v2, v1

    .line 318
    move v3, v6

    .line 319
    move v6, v11

    .line 320
    move-object v1, v0

    .line 321
    move-object/from16 v0, p1

    .line 322
    .line 323
    goto :goto_1

    .line 324
    :cond_8
    new-instance v0, Lai/n;

    .line 325
    .line 326
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 327
    .line 328
    .line 329
    throw v0

    .line 330
    :cond_9
    :goto_2
    invoke-virtual/range {p1 .. p1}, Lo1/H;->Z1()V

    .line 331
    .line 332
    .line 333
    return-void
.end method

.method public final u0()V
    .locals 2

    .line 1
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    iput-wide v0, p0, LK/y;->U:J

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LK/y;->V:LO1/n;

    .line 10
    .line 11
    iput-object v0, p0, LK/y;->W:LV0/U;

    .line 12
    .line 13
    iput-object v0, p0, LK/y;->X:LV0/f0;

    .line 14
    .line 15
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final w()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
