.class public final LSb/m3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;IJLoi/a;Lz0/n;I)V
    .locals 26

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v6, p5

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const-string v1, "text"

    .line 7
    .line 8
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v1, -0x7d364986

    .line 12
    .line 13
    .line 14
    move-object/from16 v3, p6

    .line 15
    .line 16
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const/16 v3, 0x20

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/16 v3, 0x10

    .line 30
    .line 31
    :goto_0
    or-int v3, p7, v3

    .line 32
    .line 33
    or-int/lit16 v3, v3, 0xc00

    .line 34
    .line 35
    move-wide/from16 v8, p3

    .line 36
    .line 37
    invoke-virtual {v1, v8, v9}, Lz0/q;->f(J)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_1

    .line 42
    .line 43
    const/16 v4, 0x4000

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/16 v4, 0x2000

    .line 47
    .line 48
    :goto_1
    or-int/2addr v3, v4

    .line 49
    invoke-virtual {v1, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_2

    .line 54
    .line 55
    const/high16 v4, 0x20000

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/high16 v4, 0x10000

    .line 59
    .line 60
    :goto_2
    or-int/2addr v3, v4

    .line 61
    const v4, 0x12493

    .line 62
    .line 63
    .line 64
    and-int/2addr v4, v3

    .line 65
    const v7, 0x12492

    .line 66
    .line 67
    .line 68
    if-ne v4, v7, :cond_4

    .line 69
    .line 70
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_3

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 78
    .line 79
    .line 80
    move/from16 v3, p2

    .line 81
    .line 82
    move-object/from16 v16, v1

    .line 83
    .line 84
    goto/16 :goto_7

    .line 85
    .line 86
    :cond_4
    :goto_3
    sget v4, LSb/n3;->a:F

    .line 87
    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v10, 0x1

    .line 90
    move-object/from16 v11, p0

    .line 91
    .line 92
    invoke-static {v11, v7, v4, v10}, LS/f1;->b(LO0/i;FFI)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v16

    .line 96
    const/4 v7, 0x2

    .line 97
    int-to-float v12, v7

    .line 98
    div-float/2addr v4, v12

    .line 99
    invoke-static {v4}, La0/h;->a(F)La0/g;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    sget-object v12, Lw0/C;->a:LS/T0;

    .line 104
    .line 105
    sget-object v12, LRb/n;->d:Lz0/E1;

    .line 106
    .line 107
    invoke-virtual {v1, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v12

    .line 111
    check-cast v12, Lbc/a;

    .line 112
    .line 113
    iget-wide v12, v12, Lbc/a;->z:J

    .line 114
    .line 115
    move v14, v10

    .line 116
    move-wide v10, v12

    .line 117
    sget-wide v12, LV0/y;->i:J

    .line 118
    .line 119
    sget-object v15, Lw0/q0;->a:Lz0/E1;

    .line 120
    .line 121
    invoke-virtual {v1, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v15

    .line 125
    check-cast v15, Lw0/o0;

    .line 126
    .line 127
    iget-object v7, v15, Lw0/o0;->Y:Lw0/B;

    .line 128
    .line 129
    if-nez v7, :cond_5

    .line 130
    .line 131
    new-instance v17, Lw0/B;

    .line 132
    .line 133
    sget-wide v18, LV0/y;->h:J

    .line 134
    .line 135
    sget-object v7, Ly0/C;->c:Ly0/m;

    .line 136
    .line 137
    invoke-static {v15, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 138
    .line 139
    .line 140
    move-result-wide v20

    .line 141
    sget-object v7, Ly0/C;->a:Ly0/m;

    .line 142
    .line 143
    invoke-static {v15, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 144
    .line 145
    .line 146
    move-result-wide v5

    .line 147
    sget v7, Ly0/C;->b:F

    .line 148
    .line 149
    invoke-static {v5, v6, v7}, LV0/y;->b(JF)J

    .line 150
    .line 151
    .line 152
    move-result-wide v24

    .line 153
    move-wide/from16 v22, v18

    .line 154
    .line 155
    invoke-direct/range {v17 .. v25}, Lw0/B;-><init>(JJJJ)V

    .line 156
    .line 157
    .line 158
    move-object/from16 v7, v17

    .line 159
    .line 160
    iput-object v7, v15, Lw0/o0;->Y:Lw0/B;

    .line 161
    .line 162
    :cond_5
    move v5, v14

    .line 163
    move-wide v14, v12

    .line 164
    const/4 v6, 0x2

    .line 165
    invoke-virtual/range {v7 .. v15}, Lw0/B;->a(JJJJ)Lw0/B;

    .line 166
    .line 167
    .line 168
    move-result-object v11

    .line 169
    sget v7, LSb/n3;->b:F

    .line 170
    .line 171
    invoke-static {v7, v6}, LS/O0;->a(FI)LS/T0;

    .line 172
    .line 173
    .line 174
    move-result-object v13

    .line 175
    const v6, -0x55b950e2

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1, v6}, Lz0/q;->P(I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 186
    .line 187
    if-ne v6, v7, :cond_6

    .line 188
    .line 189
    invoke-static {v1}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    :cond_6
    move-object v14, v6

    .line 194
    check-cast v14, LQ/k;

    .line 195
    .line 196
    invoke-virtual {v1, v0}, Lz0/q;->Y(Z)V

    .line 197
    .line 198
    .line 199
    const v6, -0x55b94978

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1, v6}, Lz0/q;->P(I)V

    .line 203
    .line 204
    .line 205
    const/high16 v6, 0x70000

    .line 206
    .line 207
    and-int/2addr v3, v6

    .line 208
    const/high16 v6, 0x20000

    .line 209
    .line 210
    if-ne v3, v6, :cond_7

    .line 211
    .line 212
    move v10, v5

    .line 213
    goto :goto_4

    .line 214
    :cond_7
    move v10, v0

    .line 215
    :goto_4
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    if-nez v10, :cond_9

    .line 220
    .line 221
    if-ne v3, v7, :cond_8

    .line 222
    .line 223
    goto :goto_5

    .line 224
    :cond_8
    move-object/from16 v6, p5

    .line 225
    .line 226
    goto :goto_6

    .line 227
    :cond_9
    :goto_5
    new-instance v3, LSb/j3;

    .line 228
    .line 229
    move-object/from16 v6, p5

    .line 230
    .line 231
    invoke-direct {v3, v0, v6}, LSb/j3;-><init>(ILoi/a;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    :goto_6
    move-object v7, v3

    .line 238
    check-cast v7, Loi/a;

    .line 239
    .line 240
    invoke-virtual {v1, v0}, Lz0/q;->Y(Z)V

    .line 241
    .line 242
    .line 243
    new-instance v0, LSb/l3;

    .line 244
    .line 245
    move/from16 v3, p2

    .line 246
    .line 247
    invoke-direct {v0, v3, v2}, LSb/l3;-><init>(ILjava/lang/String;)V

    .line 248
    .line 249
    .line 250
    const v8, 0x76dfcec

    .line 251
    .line 252
    .line 253
    invoke-static {v8, v5, v0, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 254
    .line 255
    .line 256
    move-result-object v15

    .line 257
    const/high16 v17, 0x36c00000

    .line 258
    .line 259
    const/4 v9, 0x0

    .line 260
    const/4 v12, 0x0

    .line 261
    move-object v10, v4

    .line 262
    move-object/from16 v8, v16

    .line 263
    .line 264
    move-object/from16 v16, v1

    .line 265
    .line 266
    invoke-static/range {v7 .. v17}, Lw0/L;->b(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LK/M;LS/T0;LQ/k;LH0/h;Lz0/n;I)V

    .line 267
    .line 268
    .line 269
    :goto_7
    invoke-virtual/range {v16 .. v16}, Lz0/q;->a0()Lz0/S0;

    .line 270
    .line 271
    .line 272
    move-result-object v8

    .line 273
    if-eqz v8, :cond_a

    .line 274
    .line 275
    new-instance v0, LSb/k3;

    .line 276
    .line 277
    move-object/from16 v1, p0

    .line 278
    .line 279
    move-wide/from16 v4, p3

    .line 280
    .line 281
    move/from16 v7, p7

    .line 282
    .line 283
    invoke-direct/range {v0 .. v7}, LSb/k3;-><init>(LO0/i;Ljava/lang/String;IJLoi/a;I)V

    .line 284
    .line 285
    .line 286
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 287
    .line 288
    :cond_a
    return-void
.end method
