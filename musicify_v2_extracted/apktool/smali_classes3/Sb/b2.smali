.class public final LSb/b2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LSa/M;LO0/i;Lz0/n;I)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    const-string v2, "artwork"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, -0x184dea54

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p2

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    :goto_0
    or-int/2addr v3, v1

    .line 29
    or-int/lit8 v3, v3, 0x30

    .line 30
    .line 31
    and-int/lit8 v3, v3, 0x13

    .line 32
    .line 33
    const/16 v4, 0x12

    .line 34
    .line 35
    if-ne v3, v4, :cond_2

    .line 36
    .line 37
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 45
    .line 46
    .line 47
    move-object/from16 v16, v2

    .line 48
    .line 49
    move-object/from16 v2, p1

    .line 50
    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :cond_2
    :goto_1
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 54
    .line 55
    const v4, 0x7f0705a1

    .line 56
    .line 57
    .line 58
    invoke-static {v2, v4}, LE1/M;->f(Lz0/n;I)F

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    const/high16 v5, 0x3f800000    # 1.0f

    .line 63
    .line 64
    iget-boolean v6, v0, LSa/M;->c:Z

    .line 65
    .line 66
    if-eqz v6, :cond_3

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    iget v7, v0, LSa/M;->b:F

    .line 70
    .line 71
    const/4 v8, 0x0

    .line 72
    cmpl-float v8, v7, v8

    .line 73
    .line 74
    if-lez v8, :cond_4

    .line 75
    .line 76
    move v5, v7

    .line 77
    :cond_4
    :goto_2
    sget-object v7, Lp1/o0;->h:Lz0/E1;

    .line 78
    .line 79
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    check-cast v7, LO1/c;

    .line 84
    .line 85
    mul-float v8, v4, v5

    .line 86
    .line 87
    invoke-interface {v7, v8}, LO1/c;->A1(F)F

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    invoke-interface {v7, v4}, LO1/c;->A1(F)F

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    int-to-long v8, v8

    .line 100
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    int-to-long v10, v7

    .line 105
    const/16 v7, 0x20

    .line 106
    .line 107
    shl-long v7, v8, v7

    .line 108
    .line 109
    const-wide v12, 0xffffffffL

    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    and-long v9, v10, v12

    .line 115
    .line 116
    or-long/2addr v7, v9

    .line 117
    sget-object v9, LRb/n;->d:Lz0/E1;

    .line 118
    .line 119
    invoke-virtual {v2, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    check-cast v9, Lbc/a;

    .line 124
    .line 125
    iget-wide v9, v9, Lbc/a;->x:J

    .line 126
    .line 127
    invoke-static {v9, v10}, LF3/m;->L(J)I

    .line 128
    .line 129
    .line 130
    move-result v9

    .line 131
    const v10, -0x38b30a08

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v10}, Lz0/q;->P(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2, v9}, Lz0/q;->e(I)Z

    .line 138
    .line 139
    .line 140
    move-result v10

    .line 141
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    if-nez v10, :cond_5

    .line 146
    .line 147
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 148
    .line 149
    if-ne v11, v10, :cond_6

    .line 150
    .line 151
    :cond_5
    new-instance v11, Landroid/graphics/drawable/ColorDrawable;

    .line 152
    .line 153
    invoke-direct {v11, v9}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :cond_6
    move-object v9, v11

    .line 160
    check-cast v9, Landroid/graphics/drawable/ColorDrawable;

    .line 161
    .line 162
    const/4 v10, 0x0

    .line 163
    invoke-virtual {v2, v10}, Lz0/q;->Y(Z)V

    .line 164
    .line 165
    .line 166
    invoke-static {v3, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    invoke-static {v4, v5, v10}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    const v11, -0x38b2eefc

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, v11}, Lz0/q;->P(I)V

    .line 178
    .line 179
    .line 180
    if-eqz v6, :cond_7

    .line 181
    .line 182
    sget-object v6, La0/h;->a:La0/g;

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_7
    sget-object v6, LRb/n;->f:Lz0/E1;

    .line 186
    .line 187
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    check-cast v6, Lbc/f;

    .line 192
    .line 193
    iget-object v6, v6, Lbc/f;->e:La0/g;

    .line 194
    .line 195
    :goto_3
    invoke-virtual {v2, v10}, Lz0/q;->Y(Z)V

    .line 196
    .line 197
    .line 198
    invoke-static {v4, v6}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    sget-object v6, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 203
    .line 204
    invoke-virtual {v6}, Lj7/a;->a()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    sget-object v10, Lm1/k$a;->a:Lm1/k$a$a;

    .line 209
    .line 210
    new-instance v14, LU0/f;

    .line 211
    .line 212
    invoke-direct {v14, v7, v8}, LU0/f;-><init>(J)V

    .line 213
    .line 214
    .line 215
    const/4 v15, 0x0

    .line 216
    const/high16 v17, 0x30000

    .line 217
    .line 218
    move-object v7, v3

    .line 219
    move-object v3, v4

    .line 220
    move v4, v5

    .line 221
    iget-object v5, v0, LSa/M;->a:Ljava/lang/String;

    .line 222
    .line 223
    move-object v8, v7

    .line 224
    const/4 v7, 0x0

    .line 225
    move-object v11, v8

    .line 226
    move-object v8, v10

    .line 227
    const/4 v10, 0x0

    .line 228
    move-object v12, v11

    .line 229
    const/4 v11, 0x0

    .line 230
    move-object v13, v12

    .line 231
    const/4 v12, 0x0

    .line 232
    move-object/from16 v16, v13

    .line 233
    .line 234
    const/4 v13, 0x0

    .line 235
    const/16 v18, 0x0

    .line 236
    .line 237
    const/16 v19, 0x1790

    .line 238
    .line 239
    move-object/from16 v20, v16

    .line 240
    .line 241
    move-object/from16 v16, v2

    .line 242
    .line 243
    move-object/from16 v2, v20

    .line 244
    .line 245
    invoke-static/range {v3 .. v19}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 246
    .line 247
    .line 248
    :goto_4
    invoke-virtual/range {v16 .. v16}, Lz0/q;->a0()Lz0/S0;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    if-eqz v3, :cond_8

    .line 253
    .line 254
    new-instance v4, LSb/a2;

    .line 255
    .line 256
    const/4 v5, 0x0

    .line 257
    invoke-direct {v4, v1, v5, v0, v2}, LSb/a2;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 261
    .line 262
    :cond_8
    return-void
.end method
