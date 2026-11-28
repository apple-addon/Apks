.class public final Lwa/N0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;Lz0/n;)V
    .locals 16

    .line 1
    move/from16 v1, p0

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
    move-object/from16 v6, p5

    .line 10
    .line 11
    const-string v0, "onShareButtonClicked"

    .line 12
    .line 13
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v0, -0x68917c14

    .line 17
    .line 18
    .line 19
    move-object/from16 v3, p6

    .line 20
    .line 21
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v11

    .line 25
    and-int/lit8 v0, v2, 0x30

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const/16 v0, 0x20

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/16 v0, 0x10

    .line 39
    .line 40
    :goto_0
    or-int/2addr v0, v2

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v0, v2

    .line 43
    :goto_1
    and-int/lit16 v3, v2, 0x180

    .line 44
    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    invoke-virtual {v11, v1}, Lz0/q;->e(I)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    const/16 v3, 0x100

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v3, 0x80

    .line 57
    .line 58
    :goto_2
    or-int/2addr v0, v3

    .line 59
    :cond_3
    and-int/lit16 v3, v2, 0xc00

    .line 60
    .line 61
    if-nez v3, :cond_5

    .line 62
    .line 63
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_4

    .line 68
    .line 69
    const/16 v3, 0x800

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const/16 v3, 0x400

    .line 73
    .line 74
    :goto_3
    or-int/2addr v0, v3

    .line 75
    :cond_5
    and-int/lit16 v3, v2, 0x6000

    .line 76
    .line 77
    if-nez v3, :cond_7

    .line 78
    .line 79
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_6

    .line 84
    .line 85
    const/16 v3, 0x4000

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v3, 0x2000

    .line 89
    .line 90
    :goto_4
    or-int/2addr v0, v3

    .line 91
    :cond_7
    and-int/lit16 v0, v0, 0x2491

    .line 92
    .line 93
    const/16 v3, 0x2490

    .line 94
    .line 95
    if-ne v0, v3, :cond_9

    .line 96
    .line 97
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_8

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_8
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 105
    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_9
    :goto_5
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 109
    .line 110
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 111
    .line 112
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    check-cast v3, Lbc/l;

    .line 117
    .line 118
    iget v3, v3, Lbc/l;->b:F

    .line 119
    .line 120
    const/4 v7, 0x2

    .line 121
    const/4 v8, 0x0

    .line 122
    invoke-static {v0, v3, v8, v7}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 127
    .line 128
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    check-cast v3, Lbc/a;

    .line 133
    .line 134
    iget-wide v7, v3, Lbc/a;->y:J

    .line 135
    .line 136
    const/16 v13, 0xe

    .line 137
    .line 138
    const-wide/16 v9, 0x0

    .line 139
    .line 140
    const/4 v12, 0x0

    .line 141
    invoke-static/range {v7 .. v13}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 146
    .line 147
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Lbc/f;

    .line 152
    .line 153
    iget-object v8, v3, Lbc/f;->i:La0/g;

    .line 154
    .line 155
    new-instance v3, Lwa/M0;

    .line 156
    .line 157
    invoke-direct {v3, v1, v5, v6, v4}, Lwa/M0;-><init>(ILjava/util/List;Loi/a;Ljava/util/ArrayList;)V

    .line 158
    .line 159
    .line 160
    const v7, -0x787c8246

    .line 161
    .line 162
    .line 163
    const/4 v10, 0x1

    .line 164
    invoke-static {v7, v10, v3, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 165
    .line 166
    .line 167
    move-result-object v12

    .line 168
    const/4 v10, 0x0

    .line 169
    move-object v13, v11

    .line 170
    const/4 v11, 0x0

    .line 171
    const/high16 v14, 0x30000

    .line 172
    .line 173
    const/16 v15, 0x18

    .line 174
    .line 175
    move-object v7, v0

    .line 176
    invoke-static/range {v7 .. v15}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 177
    .line 178
    .line 179
    move-object v11, v13

    .line 180
    :goto_6
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    if-eqz v7, :cond_a

    .line 185
    .line 186
    new-instance v0, LX2/B;

    .line 187
    .line 188
    move-object/from16 v3, p2

    .line 189
    .line 190
    invoke-direct/range {v0 .. v6}, LX2/B;-><init>(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;)V

    .line 191
    .line 192
    .line 193
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 194
    .line 195
    :cond_a
    return-void
.end method

.method public static final b(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;Lz0/n;)V
    .locals 16

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    move-object/from16 v8, p5

    .line 4
    .line 5
    const-string v0, "onShareButtonClicked"

    .line 6
    .line 7
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x2ea12fc

    .line 11
    .line 12
    .line 13
    move-object/from16 v2, p6

    .line 14
    .line 15
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x2

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, v2

    .line 29
    :goto_0
    or-int v0, p1, v0

    .line 30
    .line 31
    move/from16 v9, p0

    .line 32
    .line 33
    invoke-virtual {v5, v9}, Lz0/q;->e(I)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    const/16 v3, 0x20

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v3, 0x10

    .line 43
    .line 44
    :goto_1
    or-int/2addr v0, v3

    .line 45
    move-object/from16 v10, p3

    .line 46
    .line 47
    invoke-virtual {v5, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    const/16 v3, 0x100

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v3, 0x80

    .line 57
    .line 58
    :goto_2
    or-int/2addr v0, v3

    .line 59
    move-object/from16 v11, p4

    .line 60
    .line 61
    invoke-virtual {v5, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_3

    .line 66
    .line 67
    const/16 v3, 0x800

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    const/16 v3, 0x400

    .line 71
    .line 72
    :goto_3
    or-int/2addr v0, v3

    .line 73
    invoke-virtual {v5, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_4

    .line 78
    .line 79
    const/16 v3, 0x4000

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_4
    const/16 v3, 0x2000

    .line 83
    .line 84
    :goto_4
    or-int v12, v0, v3

    .line 85
    .line 86
    and-int/lit16 v0, v12, 0x2493

    .line 87
    .line 88
    const/16 v3, 0x2492

    .line 89
    .line 90
    if-ne v0, v3, :cond_6

    .line 91
    .line 92
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-nez v0, :cond_5

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_5
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_7

    .line 103
    .line 104
    :cond_6
    :goto_5
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 105
    .line 106
    sget-object v3, LS/e;->c:LS/e$l;

    .line 107
    .line 108
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 109
    .line 110
    const/4 v13, 0x0

    .line 111
    invoke-static {v3, v4, v5, v13}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    iget-wide v6, v5, Lz0/q;->T:J

    .line 116
    .line 117
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    invoke-static {v0, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 130
    .line 131
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 135
    .line 136
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 137
    .line 138
    .line 139
    iget-boolean v15, v5, Lz0/q;->S:Z

    .line 140
    .line 141
    if-eqz v15, :cond_7

    .line 142
    .line 143
    invoke-virtual {v5, v14}, Lz0/q;->H(Loi/a;)V

    .line 144
    .line 145
    .line 146
    goto :goto_6

    .line 147
    :cond_7
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 148
    .line 149
    .line 150
    :goto_6
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 151
    .line 152
    invoke-static {v3, v14, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 153
    .line 154
    .line 155
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 156
    .line 157
    invoke-static {v6, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 158
    .line 159
    .line 160
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 165
    .line 166
    invoke-static {v5, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 167
    .line 168
    .line 169
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 170
    .line 171
    invoke-static {v5, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 172
    .line 173
    .line 174
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 175
    .line 176
    invoke-static {v7, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 177
    .line 178
    .line 179
    const v3, -0x28372657

    .line 180
    .line 181
    .line 182
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 183
    .line 184
    .line 185
    if-eqz v1, :cond_8

    .line 186
    .line 187
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 188
    .line 189
    invoke-virtual {v5, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    check-cast v3, Lbc/l;

    .line 194
    .line 195
    iget v3, v3, Lbc/l;->b:F

    .line 196
    .line 197
    const/4 v4, 0x0

    .line 198
    invoke-static {v0, v3, v4, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    shl-int/lit8 v2, v12, 0x3

    .line 203
    .line 204
    and-int/lit8 v2, v2, 0x70

    .line 205
    .line 206
    or-int/lit16 v6, v2, 0x6000

    .line 207
    .line 208
    const/4 v3, 0x0

    .line 209
    const/4 v4, 0x0

    .line 210
    const/4 v2, 0x0

    .line 211
    const/16 v7, 0x2c

    .line 212
    .line 213
    invoke-static/range {v0 .. v7}, LSb/Z3;->a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V

    .line 214
    .line 215
    .line 216
    :cond_8
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 217
    .line 218
    .line 219
    and-int/lit8 v0, v12, 0xe

    .line 220
    .line 221
    shr-int/lit8 v1, v12, 0x3

    .line 222
    .line 223
    and-int/lit8 v1, v1, 0x70

    .line 224
    .line 225
    or-int/2addr v0, v1

    .line 226
    shl-int/lit8 v1, v12, 0x3

    .line 227
    .line 228
    and-int/lit16 v1, v1, 0x380

    .line 229
    .line 230
    or-int/2addr v0, v1

    .line 231
    and-int/lit16 v1, v12, 0x1c00

    .line 232
    .line 233
    or-int/2addr v0, v1

    .line 234
    const v1, 0xe000

    .line 235
    .line 236
    .line 237
    and-int/2addr v1, v12

    .line 238
    or-int/2addr v1, v0

    .line 239
    move-object/from16 v2, p2

    .line 240
    .line 241
    move-object v6, v5

    .line 242
    move-object v5, v8

    .line 243
    move v0, v9

    .line 244
    move-object v3, v10

    .line 245
    move-object v4, v11

    .line 246
    invoke-static/range {v0 .. v6}, Lwa/N0;->a(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;Lz0/n;)V

    .line 247
    .line 248
    .line 249
    move-object v5, v6

    .line 250
    const/4 v0, 0x1

    .line 251
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 252
    .line 253
    .line 254
    :goto_7
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    if-eqz v7, :cond_9

    .line 259
    .line 260
    new-instance v0, Lwa/L0;

    .line 261
    .line 262
    move/from16 v1, p0

    .line 263
    .line 264
    move/from16 v2, p1

    .line 265
    .line 266
    move-object/from16 v3, p2

    .line 267
    .line 268
    move-object/from16 v4, p3

    .line 269
    .line 270
    move-object/from16 v5, p4

    .line 271
    .line 272
    move-object/from16 v6, p5

    .line 273
    .line 274
    invoke-direct/range {v0 .. v6}, Lwa/L0;-><init>(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;)V

    .line 275
    .line 276
    .line 277
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 278
    .line 279
    :cond_9
    return-void
.end method
