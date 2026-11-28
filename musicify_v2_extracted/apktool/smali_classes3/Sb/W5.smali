.class public final LSb/W5;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;JLH0/h;LH0/h;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, -0x2e9f6121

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
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p6

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p6

    .line 24
    :goto_1
    and-int/lit8 v1, p6, 0x30

    .line 25
    .line 26
    const/16 v2, 0x20

    .line 27
    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    invoke-virtual {p5, p1, p2}, Lz0/q;->f(J)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    move v1, v2

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v1, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr v0, v1

    .line 41
    :cond_3
    and-int/lit16 v1, p6, 0x180

    .line 42
    .line 43
    if-nez v1, :cond_5

    .line 44
    .line 45
    invoke-virtual {p5, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    const/16 v1, 0x100

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v1, 0x80

    .line 55
    .line 56
    :goto_3
    or-int/2addr v0, v1

    .line 57
    :cond_5
    and-int/lit16 v1, p6, 0xc00

    .line 58
    .line 59
    if-nez v1, :cond_7

    .line 60
    .line 61
    invoke-virtual {p5, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_6

    .line 66
    .line 67
    const/16 v1, 0x800

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_6
    const/16 v1, 0x400

    .line 71
    .line 72
    :goto_4
    or-int/2addr v0, v1

    .line 73
    :cond_7
    and-int/lit16 v1, v0, 0x493

    .line 74
    .line 75
    const/16 v3, 0x492

    .line 76
    .line 77
    if-ne v1, v3, :cond_9

    .line 78
    .line 79
    invoke-virtual {p5}, Lz0/q;->j()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_8

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_8
    invoke-virtual {p5}, Lz0/q;->I()V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_8

    .line 90
    .line 91
    :cond_9
    :goto_5
    const v1, 0x7ab2f4b4

    .line 92
    .line 93
    .line 94
    invoke-virtual {p5, v1}, Lz0/q;->P(I)V

    .line 95
    .line 96
    .line 97
    and-int/lit8 v1, v0, 0x70

    .line 98
    .line 99
    const/4 v3, 0x0

    .line 100
    const/4 v4, 0x1

    .line 101
    if-ne v1, v2, :cond_a

    .line 102
    .line 103
    move v1, v4

    .line 104
    goto :goto_6

    .line 105
    :cond_a
    move v1, v3

    .line 106
    :goto_6
    invoke-virtual {p5}, Lz0/q;->A()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-nez v1, :cond_b

    .line 111
    .line 112
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 113
    .line 114
    if-ne v2, v1, :cond_c

    .line 115
    .line 116
    :cond_b
    new-instance v2, LSb/V5;

    .line 117
    .line 118
    invoke-direct {v2, p1, p2}, LSb/V5;-><init>(J)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_c
    check-cast v2, Lm1/a0;

    .line 125
    .line 126
    invoke-virtual {p5, v3}, Lz0/q;->Y(Z)V

    .line 127
    .line 128
    .line 129
    iget-wide v5, p5, Lz0/q;->T:J

    .line 130
    .line 131
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-virtual {p5}, Lz0/q;->T()Lz0/J0;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-static {p0, p5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 144
    .line 145
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 149
    .line 150
    invoke-virtual {p5}, Lz0/q;->G()V

    .line 151
    .line 152
    .line 153
    iget-boolean v7, p5, Lz0/q;->S:Z

    .line 154
    .line 155
    if-eqz v7, :cond_d

    .line 156
    .line 157
    invoke-virtual {p5, v6}, Lz0/q;->H(Loi/a;)V

    .line 158
    .line 159
    .line 160
    goto :goto_7

    .line 161
    :cond_d
    invoke-virtual {p5}, Lz0/q;->r()V

    .line 162
    .line 163
    .line 164
    :goto_7
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 165
    .line 166
    invoke-static {v2, v6, p5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 167
    .line 168
    .line 169
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 170
    .line 171
    invoke-static {v3, v2, p5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 172
    .line 173
    .line 174
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 179
    .line 180
    invoke-static {p5, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 181
    .line 182
    .line 183
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 184
    .line 185
    invoke-static {p5, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 186
    .line 187
    .line 188
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 189
    .line 190
    invoke-static {v5, v1, p5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 191
    .line 192
    .line 193
    shr-int/lit8 v1, v0, 0x6

    .line 194
    .line 195
    and-int/lit8 v1, v1, 0xe

    .line 196
    .line 197
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-virtual {p3, p5, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    shr-int/lit8 v0, v0, 0x9

    .line 205
    .line 206
    and-int/lit8 v0, v0, 0xe

    .line 207
    .line 208
    invoke-static {v0, p4, p5, v4}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 209
    .line 210
    .line 211
    :goto_8
    invoke-virtual {p5}, Lz0/q;->a0()Lz0/S0;

    .line 212
    .line 213
    .line 214
    move-result-object p5

    .line 215
    if-eqz p5, :cond_e

    .line 216
    .line 217
    new-instance v0, LSb/S5;

    .line 218
    .line 219
    move-object v1, p0

    .line 220
    move-wide v2, p1

    .line 221
    move-object v4, p3

    .line 222
    move-object v5, p4

    .line 223
    move v6, p6

    .line 224
    invoke-direct/range {v0 .. v6}, LSb/S5;-><init>(LO0/i;JLH0/h;LH0/h;I)V

    .line 225
    .line 226
    .line 227
    iput-object v0, p5, Lz0/S0;->d:Loi/p;

    .line 228
    .line 229
    :cond_e
    return-void
.end method

.method public static final b(LO0/i;LO0/i;ZJLSb/X5;LSb/X5;ZLz0/n;II)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v9, p9

    .line 4
    .line 5
    const v0, -0xd18d1a

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p8

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    and-int/lit8 v0, v9, 0x6

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int/2addr v0, v9

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v0, v9

    .line 30
    :goto_1
    and-int/lit8 v2, p10, 0x2

    .line 31
    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    or-int/lit8 v0, v0, 0x30

    .line 35
    .line 36
    :cond_2
    move-object/from16 v3, p1

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 40
    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    move-object/from16 v3, p1

    .line 44
    .line 45
    invoke-virtual {v5, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_4

    .line 50
    .line 51
    const/16 v4, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v4, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v0, v4

    .line 57
    :goto_3
    and-int/lit16 v4, v9, 0x180

    .line 58
    .line 59
    move/from16 v15, p2

    .line 60
    .line 61
    if-nez v4, :cond_6

    .line 62
    .line 63
    invoke-virtual {v5, v15}, Lz0/q;->c(Z)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_5

    .line 68
    .line 69
    const/16 v4, 0x100

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    const/16 v4, 0x80

    .line 73
    .line 74
    :goto_4
    or-int/2addr v0, v4

    .line 75
    :cond_6
    and-int/lit16 v4, v9, 0xc00

    .line 76
    .line 77
    move-wide/from16 v13, p3

    .line 78
    .line 79
    if-nez v4, :cond_8

    .line 80
    .line 81
    invoke-virtual {v5, v13, v14}, Lz0/q;->f(J)Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_7

    .line 86
    .line 87
    const/16 v4, 0x800

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    const/16 v4, 0x400

    .line 91
    .line 92
    :goto_5
    or-int/2addr v0, v4

    .line 93
    :cond_8
    and-int/lit16 v4, v9, 0x6000

    .line 94
    .line 95
    move-object/from16 v6, p5

    .line 96
    .line 97
    if-nez v4, :cond_a

    .line 98
    .line 99
    invoke-virtual {v5, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    if-eqz v4, :cond_9

    .line 104
    .line 105
    const/16 v4, 0x4000

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_9
    const/16 v4, 0x2000

    .line 109
    .line 110
    :goto_6
    or-int/2addr v0, v4

    .line 111
    :cond_a
    and-int/lit8 v4, p10, 0x20

    .line 112
    .line 113
    const/high16 v7, 0x30000

    .line 114
    .line 115
    if-eqz v4, :cond_c

    .line 116
    .line 117
    or-int/2addr v0, v7

    .line 118
    :cond_b
    move-object/from16 v7, p6

    .line 119
    .line 120
    goto :goto_8

    .line 121
    :cond_c
    and-int/2addr v7, v9

    .line 122
    if-nez v7, :cond_b

    .line 123
    .line 124
    move-object/from16 v7, p6

    .line 125
    .line 126
    invoke-virtual {v5, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    if-eqz v8, :cond_d

    .line 131
    .line 132
    const/high16 v8, 0x20000

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_d
    const/high16 v8, 0x10000

    .line 136
    .line 137
    :goto_7
    or-int/2addr v0, v8

    .line 138
    :goto_8
    and-int/lit8 v8, p10, 0x40

    .line 139
    .line 140
    const/high16 v10, 0x180000

    .line 141
    .line 142
    if-eqz v8, :cond_f

    .line 143
    .line 144
    or-int/2addr v0, v10

    .line 145
    :cond_e
    move/from16 v10, p7

    .line 146
    .line 147
    goto :goto_a

    .line 148
    :cond_f
    and-int/2addr v10, v9

    .line 149
    if-nez v10, :cond_e

    .line 150
    .line 151
    move/from16 v10, p7

    .line 152
    .line 153
    invoke-virtual {v5, v10}, Lz0/q;->c(Z)Z

    .line 154
    .line 155
    .line 156
    move-result v11

    .line 157
    if-eqz v11, :cond_10

    .line 158
    .line 159
    const/high16 v11, 0x100000

    .line 160
    .line 161
    goto :goto_9

    .line 162
    :cond_10
    const/high16 v11, 0x80000

    .line 163
    .line 164
    :goto_9
    or-int/2addr v0, v11

    .line 165
    :goto_a
    const v11, 0x92493

    .line 166
    .line 167
    .line 168
    and-int/2addr v11, v0

    .line 169
    const v12, 0x92492

    .line 170
    .line 171
    .line 172
    if-ne v11, v12, :cond_12

    .line 173
    .line 174
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 175
    .line 176
    .line 177
    move-result v11

    .line 178
    if-nez v11, :cond_11

    .line 179
    .line 180
    goto :goto_b

    .line 181
    :cond_11
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 182
    .line 183
    .line 184
    move-object v2, v3

    .line 185
    move v8, v10

    .line 186
    goto/16 :goto_11

    .line 187
    .line 188
    :cond_12
    :goto_b
    if-eqz v2, :cond_13

    .line 189
    .line 190
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 191
    .line 192
    move-object v11, v2

    .line 193
    goto :goto_c

    .line 194
    :cond_13
    move-object v11, v3

    .line 195
    :goto_c
    if-eqz v4, :cond_14

    .line 196
    .line 197
    const/4 v2, 0x0

    .line 198
    move-object v7, v2

    .line 199
    :cond_14
    const/4 v2, 0x0

    .line 200
    if-eqz v8, :cond_15

    .line 201
    .line 202
    move v8, v2

    .line 203
    goto :goto_d

    .line 204
    :cond_15
    move v8, v10

    .line 205
    :goto_d
    new-instance v10, LSb/W5$a;

    .line 206
    .line 207
    move-object v12, v6

    .line 208
    invoke-direct/range {v10 .. v15}, LSb/W5$a;-><init>(LO0/i;LSb/X5;JZ)V

    .line 209
    .line 210
    .line 211
    const v3, -0x782521a4

    .line 212
    .line 213
    .line 214
    const/4 v4, 0x1

    .line 215
    invoke-static {v3, v4, v10, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    const v6, -0x1110ff06

    .line 220
    .line 221
    .line 222
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 223
    .line 224
    .line 225
    if-nez v7, :cond_17

    .line 226
    .line 227
    sget-object v0, LS/e;->e:LS/e$c;

    .line 228
    .line 229
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 230
    .line 231
    const/4 v10, 0x6

    .line 232
    invoke-static {v0, v6, v5, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    iget-wide v12, v5, Lz0/q;->T:J

    .line 237
    .line 238
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 239
    .line 240
    .line 241
    move-result v6

    .line 242
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 243
    .line 244
    .line 245
    move-result-object v12

    .line 246
    invoke-static {v1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 247
    .line 248
    .line 249
    move-result-object v13

    .line 250
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 251
    .line 252
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 256
    .line 257
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 258
    .line 259
    .line 260
    iget-boolean v15, v5, Lz0/q;->S:Z

    .line 261
    .line 262
    if-eqz v15, :cond_16

    .line 263
    .line 264
    invoke-virtual {v5, v14}, Lz0/q;->H(Loi/a;)V

    .line 265
    .line 266
    .line 267
    goto :goto_e

    .line 268
    :cond_16
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 269
    .line 270
    .line 271
    :goto_e
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 272
    .line 273
    invoke-static {v0, v14, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 274
    .line 275
    .line 276
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 277
    .line 278
    invoke-static {v12, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 279
    .line 280
    .line 281
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 286
    .line 287
    invoke-static {v5, v0, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 288
    .line 289
    .line 290
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 291
    .line 292
    invoke-static {v5, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 293
    .line 294
    .line 295
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 296
    .line 297
    invoke-static {v13, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 298
    .line 299
    .line 300
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-virtual {v3, v5, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 314
    .line 315
    .line 316
    move-result-object v12

    .line 317
    if-eqz v12, :cond_1b

    .line 318
    .line 319
    new-instance v0, LSb/N5;

    .line 320
    .line 321
    move/from16 v3, p2

    .line 322
    .line 323
    move-wide/from16 v4, p3

    .line 324
    .line 325
    move-object/from16 v6, p5

    .line 326
    .line 327
    move/from16 v10, p10

    .line 328
    .line 329
    move-object v2, v11

    .line 330
    invoke-direct/range {v0 .. v10}, LSb/N5;-><init>(LO0/i;LO0/i;ZJLSb/X5;LSb/X5;ZII)V

    .line 331
    .line 332
    .line 333
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 334
    .line 335
    return-void

    .line 336
    :cond_17
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 337
    .line 338
    .line 339
    new-instance v1, LSb/W5$b;

    .line 340
    .line 341
    invoke-direct {v1, v7}, LSb/W5$b;-><init>(LSb/X5;)V

    .line 342
    .line 343
    .line 344
    const v2, 0x6e1ce76a

    .line 345
    .line 346
    .line 347
    invoke-static {v2, v4, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    if-eqz v8, :cond_18

    .line 352
    .line 353
    move-object v6, v7

    .line 354
    goto :goto_f

    .line 355
    :cond_18
    move-object/from16 v6, p5

    .line 356
    .line 357
    :goto_f
    iget-object v2, v6, LSb/X5;->c:Lz1/X;

    .line 358
    .line 359
    iget-object v2, v2, Lz1/X;->b:Lz1/y;

    .line 360
    .line 361
    iget-wide v9, v2, Lz1/y;->c:J

    .line 362
    .line 363
    move-object v2, v3

    .line 364
    if-eqz v8, :cond_19

    .line 365
    .line 366
    move-object v3, v1

    .line 367
    :cond_19
    if-eqz v8, :cond_1a

    .line 368
    .line 369
    move-object v4, v2

    .line 370
    goto :goto_10

    .line 371
    :cond_1a
    move-object v4, v1

    .line 372
    :goto_10
    and-int/lit8 v6, v0, 0xe

    .line 373
    .line 374
    move-object/from16 v0, p0

    .line 375
    .line 376
    move-wide v1, v9

    .line 377
    invoke-static/range {v0 .. v6}, LSb/W5;->a(LO0/i;JLH0/h;LH0/h;Lz0/n;I)V

    .line 378
    .line 379
    .line 380
    move-object v2, v11

    .line 381
    :goto_11
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 382
    .line 383
    .line 384
    move-result-object v11

    .line 385
    if-eqz v11, :cond_1b

    .line 386
    .line 387
    new-instance v0, LSb/O5;

    .line 388
    .line 389
    move-object/from16 v1, p0

    .line 390
    .line 391
    move/from16 v3, p2

    .line 392
    .line 393
    move-wide/from16 v4, p3

    .line 394
    .line 395
    move-object/from16 v6, p5

    .line 396
    .line 397
    move/from16 v9, p9

    .line 398
    .line 399
    move/from16 v10, p10

    .line 400
    .line 401
    invoke-direct/range {v0 .. v10}, LSb/O5;-><init>(LO0/i;LO0/i;ZJLSb/X5;LSb/X5;ZII)V

    .line 402
    .line 403
    .line 404
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 405
    .line 406
    :cond_1b
    return-void
.end method

.method public static final c(LO0/i;LSb/X5;JJZLz0/n;I)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v8, p8

    .line 6
    .line 7
    const v0, 0x24b73d5f

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p7

    .line 11
    .line 12
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    and-int/lit8 v3, v8, 0x6

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int/2addr v3, v8

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v8

    .line 32
    :goto_1
    and-int/lit8 v4, v8, 0x30

    .line 33
    .line 34
    if-nez v4, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    const/16 v4, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v4, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v3, v4

    .line 48
    :cond_3
    and-int/lit16 v4, v8, 0x180

    .line 49
    .line 50
    move-wide/from16 v14, p2

    .line 51
    .line 52
    if-nez v4, :cond_5

    .line 53
    .line 54
    invoke-virtual {v0, v14, v15}, Lz0/q;->f(J)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 59
    .line 60
    const/16 v4, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v4, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v3, v4

    .line 66
    :cond_5
    and-int/lit16 v4, v8, 0xc00

    .line 67
    .line 68
    move-wide/from16 v5, p4

    .line 69
    .line 70
    if-nez v4, :cond_7

    .line 71
    .line 72
    invoke-virtual {v0, v5, v6}, Lz0/q;->f(J)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_6

    .line 77
    .line 78
    const/16 v4, 0x800

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_6
    const/16 v4, 0x400

    .line 82
    .line 83
    :goto_4
    or-int/2addr v3, v4

    .line 84
    :cond_7
    and-int/lit16 v4, v8, 0x6000

    .line 85
    .line 86
    move/from16 v7, p6

    .line 87
    .line 88
    if-nez v4, :cond_9

    .line 89
    .line 90
    invoke-virtual {v0, v7}, Lz0/q;->c(Z)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_8

    .line 95
    .line 96
    const/16 v4, 0x4000

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/16 v4, 0x2000

    .line 100
    .line 101
    :goto_5
    or-int/2addr v3, v4

    .line 102
    :cond_9
    and-int/lit16 v4, v3, 0x2493

    .line 103
    .line 104
    const/16 v9, 0x2492

    .line 105
    .line 106
    if-ne v4, v9, :cond_b

    .line 107
    .line 108
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-nez v4, :cond_a

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_a
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 116
    .line 117
    .line 118
    move-object/from16 v23, v0

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_b
    :goto_6
    iget-object v4, v2, LSb/X5;->c:Lz1/X;

    .line 122
    .line 123
    iget-object v4, v4, Lz1/X;->b:Lz1/y;

    .line 124
    .line 125
    iget-wide v9, v4, Lz1/y;->c:J

    .line 126
    .line 127
    const-string v4, "$this$firstLineCenter"

    .line 128
    .line 129
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    const v4, 0x5255c43e

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 136
    .line 137
    .line 138
    const v4, -0x58adacf9

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v9, v10}, Lz0/q;->f(J)Z

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    iget v11, v2, LSb/X5;->d:I

    .line 149
    .line 150
    invoke-virtual {v0, v11}, Lz0/q;->e(I)Z

    .line 151
    .line 152
    .line 153
    move-result v12

    .line 154
    or-int/2addr v4, v12

    .line 155
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v12

    .line 159
    if-nez v4, :cond_c

    .line 160
    .line 161
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 162
    .line 163
    if-ne v12, v4, :cond_d

    .line 164
    .line 165
    :cond_c
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 166
    .line 167
    new-instance v12, LSb/E5;

    .line 168
    .line 169
    invoke-direct {v12, v9, v10, v11}, LSb/E5;-><init>(JI)V

    .line 170
    .line 171
    .line 172
    invoke-static {v4, v12}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 173
    .line 174
    .line 175
    move-result-object v12

    .line 176
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_d
    check-cast v12, LO0/i;

    .line 180
    .line 181
    const/4 v4, 0x0

    .line 182
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v1, v12}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 190
    .line 191
    .line 192
    shl-int/lit8 v4, v3, 0x9

    .line 193
    .line 194
    const/high16 v10, 0x70000

    .line 195
    .line 196
    and-int/2addr v4, v10

    .line 197
    shl-int/lit8 v10, v3, 0xc

    .line 198
    .line 199
    const/high16 v11, 0x1c00000

    .line 200
    .line 201
    and-int/2addr v10, v11

    .line 202
    or-int/2addr v4, v10

    .line 203
    shl-int/lit8 v3, v3, 0xf

    .line 204
    .line 205
    const/high16 v10, 0x70000000

    .line 206
    .line 207
    and-int/2addr v3, v10

    .line 208
    or-int v24, v4, v3

    .line 209
    .line 210
    const/16 v20, 0x0

    .line 211
    .line 212
    const/16 v22, 0x0

    .line 213
    .line 214
    iget-object v10, v2, LSb/X5;->a:Ljava/lang/String;

    .line 215
    .line 216
    iget-object v11, v2, LSb/X5;->c:Lz1/X;

    .line 217
    .line 218
    iget v12, v2, LSb/X5;->d:I

    .line 219
    .line 220
    const/4 v13, 0x0

    .line 221
    const-wide/16 v16, 0x0

    .line 222
    .line 223
    const/16 v25, 0x550

    .line 224
    .line 225
    move-object/from16 v23, v0

    .line 226
    .line 227
    move-wide/from16 v18, v5

    .line 228
    .line 229
    move/from16 v21, v7

    .line 230
    .line 231
    invoke-static/range {v9 .. v25}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    .line 232
    .line 233
    .line 234
    :goto_7
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 235
    .line 236
    .line 237
    move-result-object v9

    .line 238
    if-eqz v9, :cond_e

    .line 239
    .line 240
    new-instance v0, LSb/Q5;

    .line 241
    .line 242
    move-wide/from16 v3, p2

    .line 243
    .line 244
    move-wide/from16 v5, p4

    .line 245
    .line 246
    move/from16 v7, p6

    .line 247
    .line 248
    invoke-direct/range {v0 .. v8}, LSb/Q5;-><init>(LO0/i;LSb/X5;JJZI)V

    .line 249
    .line 250
    .line 251
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 252
    .line 253
    :cond_e
    return-void
.end method

.method public static final d(LO0/i;LSb/X5;Lz0/n;II)V
    .locals 29

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    const-string v3, "text"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, -0x7e028979

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p2

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    and-int/lit8 v4, v2, 0x1

    .line 22
    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    or-int/lit8 v5, v1, 0x6

    .line 26
    .line 27
    move v6, v5

    .line 28
    move-object/from16 v5, p0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    move-object/from16 v5, p0

    .line 32
    .line 33
    invoke-virtual {v3, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_1

    .line 38
    .line 39
    const/4 v6, 0x4

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v6, 0x2

    .line 42
    :goto_0
    or-int/2addr v6, v1

    .line 43
    :goto_1
    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_2

    .line 48
    .line 49
    const/16 v7, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v7, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v6, v7

    .line 55
    and-int/lit8 v7, v6, 0x13

    .line 56
    .line 57
    const/16 v8, 0x12

    .line 58
    .line 59
    if-ne v7, v8, :cond_4

    .line 60
    .line 61
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-nez v7, :cond_3

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 69
    .line 70
    .line 71
    move-object/from16 v25, v3

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_4
    :goto_3
    if-eqz v4, :cond_5

    .line 75
    .line 76
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 77
    .line 78
    move-object v5, v4

    .line 79
    :cond_5
    shl-int/lit8 v4, v6, 0x3

    .line 80
    .line 81
    and-int/lit8 v26, v4, 0x70

    .line 82
    .line 83
    const/16 v23, 0x0

    .line 84
    .line 85
    iget-object v4, v0, LSb/X5;->c:Lz1/X;

    .line 86
    .line 87
    move-object/from16 v24, v4

    .line 88
    .line 89
    iget-object v4, v0, LSb/X5;->a:Ljava/lang/String;

    .line 90
    .line 91
    iget-wide v6, v0, LSb/X5;->b:J

    .line 92
    .line 93
    const/4 v10, 0x0

    .line 94
    const/4 v11, 0x0

    .line 95
    const/4 v12, 0x0

    .line 96
    const-wide/16 v13, 0x0

    .line 97
    .line 98
    const/4 v15, 0x0

    .line 99
    const/16 v16, 0x0

    .line 100
    .line 101
    const-wide/16 v17, 0x0

    .line 102
    .line 103
    const/16 v19, 0x2

    .line 104
    .line 105
    const/16 v20, 0x0

    .line 106
    .line 107
    iget v8, v0, LSb/X5;->d:I

    .line 108
    .line 109
    move/from16 v21, v8

    .line 110
    .line 111
    const-wide/16 v8, 0x0

    .line 112
    .line 113
    const/16 v22, 0x0

    .line 114
    .line 115
    const/16 v27, 0x180

    .line 116
    .line 117
    const v28, 0x1aff8

    .line 118
    .line 119
    .line 120
    move-object/from16 v25, v3

    .line 121
    .line 122
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 123
    .line 124
    .line 125
    :goto_4
    invoke-virtual/range {v25 .. v25}, Lz0/q;->a0()Lz0/S0;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    if-eqz v3, :cond_6

    .line 130
    .line 131
    new-instance v4, LSb/P5;

    .line 132
    .line 133
    invoke-direct {v4, v5, v0, v1, v2}, LSb/P5;-><init>(LO0/i;LSb/X5;II)V

    .line 134
    .line 135
    .line 136
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 137
    .line 138
    :cond_6
    return-void
.end method

.method public static final e(LO0/i;LO0/i;LSb/B5;LSb/X5;LSb/X5;LSb/X5;JZLz0/n;II)V
    .locals 16

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    const-string v0, "config"

    .line 4
    .line 5
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v0, 0x7815c6a9

    .line 9
    .line 10
    .line 11
    move-object/from16 v1, p9

    .line 12
    .line 13
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v12

    .line 17
    and-int/lit8 v0, p11, 0x1

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    or-int/lit8 v1, p10, 0x6

    .line 22
    .line 23
    move v2, v1

    .line 24
    move-object/from16 v1, p0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    move-object/from16 v1, p0

    .line 28
    .line 29
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int v2, p10, v2

    .line 39
    .line 40
    :goto_1
    and-int/lit8 v4, p11, 0x2

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    or-int/lit8 v2, v2, 0x30

    .line 45
    .line 46
    move-object/from16 v5, p1

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_2
    move-object/from16 v5, p1

    .line 50
    .line 51
    invoke-virtual {v12, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-eqz v6, :cond_3

    .line 56
    .line 57
    const/16 v6, 0x20

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    const/16 v6, 0x10

    .line 61
    .line 62
    :goto_2
    or-int/2addr v2, v6

    .line 63
    :goto_3
    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    if-eqz v6, :cond_4

    .line 68
    .line 69
    const/16 v6, 0x100

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_4
    const/16 v6, 0x80

    .line 73
    .line 74
    :goto_4
    or-int/2addr v2, v6

    .line 75
    move-object/from16 v8, p3

    .line 76
    .line 77
    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_5

    .line 82
    .line 83
    const/16 v6, 0x800

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_5
    const/16 v6, 0x400

    .line 87
    .line 88
    :goto_5
    or-int/2addr v2, v6

    .line 89
    move-object/from16 v9, p4

    .line 90
    .line 91
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-eqz v6, :cond_6

    .line 96
    .line 97
    const/16 v6, 0x4000

    .line 98
    .line 99
    goto :goto_6

    .line 100
    :cond_6
    const/16 v6, 0x2000

    .line 101
    .line 102
    :goto_6
    or-int/2addr v2, v6

    .line 103
    and-int/lit8 v6, p11, 0x20

    .line 104
    .line 105
    if-eqz v6, :cond_7

    .line 106
    .line 107
    const/high16 v7, 0x30000

    .line 108
    .line 109
    or-int/2addr v2, v7

    .line 110
    move-object/from16 v7, p5

    .line 111
    .line 112
    :goto_7
    move-wide/from16 v10, p6

    .line 113
    .line 114
    goto :goto_9

    .line 115
    :cond_7
    move-object/from16 v7, p5

    .line 116
    .line 117
    invoke-virtual {v12, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    if-eqz v10, :cond_8

    .line 122
    .line 123
    const/high16 v10, 0x20000

    .line 124
    .line 125
    goto :goto_8

    .line 126
    :cond_8
    const/high16 v10, 0x10000

    .line 127
    .line 128
    :goto_8
    or-int/2addr v2, v10

    .line 129
    goto :goto_7

    .line 130
    :goto_9
    invoke-virtual {v12, v10, v11}, Lz0/q;->f(J)Z

    .line 131
    .line 132
    .line 133
    move-result v13

    .line 134
    if-eqz v13, :cond_9

    .line 135
    .line 136
    const/high16 v13, 0x100000

    .line 137
    .line 138
    goto :goto_a

    .line 139
    :cond_9
    const/high16 v13, 0x80000

    .line 140
    .line 141
    :goto_a
    or-int/2addr v2, v13

    .line 142
    move/from16 v13, p8

    .line 143
    .line 144
    invoke-virtual {v12, v13}, Lz0/q;->c(Z)Z

    .line 145
    .line 146
    .line 147
    move-result v14

    .line 148
    if-eqz v14, :cond_a

    .line 149
    .line 150
    const/high16 v14, 0x800000

    .line 151
    .line 152
    goto :goto_b

    .line 153
    :cond_a
    const/high16 v14, 0x400000

    .line 154
    .line 155
    :goto_b
    or-int/2addr v2, v14

    .line 156
    const v14, 0x492493

    .line 157
    .line 158
    .line 159
    and-int/2addr v14, v2

    .line 160
    const v15, 0x492492

    .line 161
    .line 162
    .line 163
    if-ne v14, v15, :cond_c

    .line 164
    .line 165
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 166
    .line 167
    .line 168
    move-result v14

    .line 169
    if-nez v14, :cond_b

    .line 170
    .line 171
    goto :goto_d

    .line 172
    :cond_b
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 173
    .line 174
    .line 175
    :goto_c
    move-object v2, v5

    .line 176
    move-object v6, v7

    .line 177
    goto/16 :goto_10

    .line 178
    .line 179
    :cond_c
    :goto_d
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 180
    .line 181
    if-eqz v0, :cond_d

    .line 182
    .line 183
    move-object v1, v14

    .line 184
    :cond_d
    if-eqz v4, :cond_e

    .line 185
    .line 186
    move-object v5, v14

    .line 187
    :cond_e
    if-eqz v6, :cond_f

    .line 188
    .line 189
    const/4 v0, 0x0

    .line 190
    goto :goto_e

    .line 191
    :cond_f
    move-object v0, v7

    .line 192
    :goto_e
    instance-of v4, v3, LSb/B5$a;

    .line 193
    .line 194
    const/4 v15, 0x0

    .line 195
    const v7, 0xe000

    .line 196
    .line 197
    .line 198
    if-eqz v4, :cond_10

    .line 199
    .line 200
    const v4, 0x536cdb1a

    .line 201
    .line 202
    .line 203
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 204
    .line 205
    .line 206
    const/high16 v4, 0x3f800000    # 1.0f

    .line 207
    .line 208
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    and-int/lit8 v14, v2, 0x70

    .line 213
    .line 214
    const/high16 p0, 0x70000

    .line 215
    .line 216
    shr-int/lit8 v6, v2, 0xf

    .line 217
    .line 218
    and-int/lit16 v6, v6, 0x380

    .line 219
    .line 220
    or-int/2addr v6, v14

    .line 221
    shr-int/lit8 v14, v2, 0x9

    .line 222
    .line 223
    and-int/lit16 v14, v14, 0x1c00

    .line 224
    .line 225
    or-int/2addr v6, v14

    .line 226
    shl-int/lit8 v2, v2, 0x3

    .line 227
    .line 228
    and-int/2addr v7, v2

    .line 229
    or-int/2addr v6, v7

    .line 230
    and-int v2, v2, p0

    .line 231
    .line 232
    or-int/2addr v2, v6

    .line 233
    const/16 v14, 0x40

    .line 234
    .line 235
    const/4 v11, 0x0

    .line 236
    move-object v10, v9

    .line 237
    move v6, v13

    .line 238
    move v13, v2

    .line 239
    move-object v9, v8

    .line 240
    move-wide/from16 v7, p6

    .line 241
    .line 242
    invoke-static/range {v4 .. v14}, LSb/W5;->b(LO0/i;LO0/i;ZJLSb/X5;LSb/X5;ZLz0/n;II)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 246
    .line 247
    .line 248
    move-object v7, v0

    .line 249
    move-object v4, v1

    .line 250
    goto :goto_f

    .line 251
    :cond_10
    const/high16 p0, 0x70000

    .line 252
    .line 253
    instance-of v4, v3, LSb/B5$c;

    .line 254
    .line 255
    if-eqz v4, :cond_12

    .line 256
    .line 257
    const v4, 0x1a3417db

    .line 258
    .line 259
    .line 260
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 261
    .line 262
    .line 263
    move-object v6, v3

    .line 264
    check-cast v6, LSb/B5$c;

    .line 265
    .line 266
    and-int/lit8 v4, v2, 0x7e

    .line 267
    .line 268
    shr-int/lit8 v8, v2, 0x6

    .line 269
    .line 270
    and-int/lit16 v8, v8, 0x1c00

    .line 271
    .line 272
    or-int/2addr v4, v8

    .line 273
    shl-int/lit8 v8, v2, 0x3

    .line 274
    .line 275
    and-int/2addr v7, v8

    .line 276
    or-int/2addr v4, v7

    .line 277
    and-int v7, v8, p0

    .line 278
    .line 279
    or-int/2addr v4, v7

    .line 280
    const/high16 v7, 0x380000

    .line 281
    .line 282
    and-int/2addr v7, v2

    .line 283
    or-int/2addr v4, v7

    .line 284
    const/high16 v7, 0x1c00000

    .line 285
    .line 286
    and-int/2addr v2, v7

    .line 287
    or-int v14, v4, v2

    .line 288
    .line 289
    move-object/from16 v8, p3

    .line 290
    .line 291
    move-object/from16 v9, p4

    .line 292
    .line 293
    move-wide/from16 v10, p6

    .line 294
    .line 295
    move-object v7, v0

    .line 296
    move-object v4, v1

    .line 297
    move-object v13, v12

    .line 298
    move/from16 v12, p8

    .line 299
    .line 300
    invoke-static/range {v4 .. v14}, LSb/W5;->f(LO0/i;LO0/i;LSb/B5$c;LSb/X5;LSb/X5;LSb/X5;JZLz0/n;I)V

    .line 301
    .line 302
    .line 303
    move-object v12, v13

    .line 304
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 305
    .line 306
    .line 307
    :goto_f
    move-object v1, v4

    .line 308
    goto/16 :goto_c

    .line 309
    .line 310
    :goto_10
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 311
    .line 312
    .line 313
    move-result-object v12

    .line 314
    if-eqz v12, :cond_11

    .line 315
    .line 316
    new-instance v0, LSb/R5;

    .line 317
    .line 318
    move-object/from16 v4, p3

    .line 319
    .line 320
    move-object/from16 v5, p4

    .line 321
    .line 322
    move-wide/from16 v7, p6

    .line 323
    .line 324
    move/from16 v9, p8

    .line 325
    .line 326
    move/from16 v10, p10

    .line 327
    .line 328
    move/from16 v11, p11

    .line 329
    .line 330
    invoke-direct/range {v0 .. v11}, LSb/R5;-><init>(LO0/i;LO0/i;LSb/B5;LSb/X5;LSb/X5;LSb/X5;JZII)V

    .line 331
    .line 332
    .line 333
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 334
    .line 335
    :cond_11
    return-void

    .line 336
    :cond_12
    const v0, 0x536cd422

    .line 337
    .line 338
    .line 339
    invoke-static {v0, v12, v15}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    throw v0
.end method

.method public static final f(LO0/i;LO0/i;LSb/B5$c;LSb/X5;LSb/X5;LSb/X5;JZLz0/n;I)V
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
    move-object/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v0, p5

    .line 10
    .line 11
    move/from16 v2, p10

    .line 12
    .line 13
    const/16 v6, 0x30

    .line 14
    .line 15
    const v7, 0x4f1763c4

    .line 16
    .line 17
    .line 18
    move-object/from16 v8, p9

    .line 19
    .line 20
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v12

    .line 24
    and-int/lit8 v7, v2, 0x6

    .line 25
    .line 26
    if-nez v7, :cond_1

    .line 27
    .line 28
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    if-eqz v7, :cond_0

    .line 33
    .line 34
    const/4 v7, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v7, 0x2

    .line 37
    :goto_0
    or-int/2addr v7, v2

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v7, v2

    .line 40
    :goto_1
    and-int/lit8 v8, v2, 0x30

    .line 41
    .line 42
    if-nez v8, :cond_3

    .line 43
    .line 44
    move-object/from16 v8, p1

    .line 45
    .line 46
    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    if-eqz v9, :cond_2

    .line 51
    .line 52
    const/16 v9, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v9, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v7, v9

    .line 58
    goto :goto_3

    .line 59
    :cond_3
    move-object/from16 v8, p1

    .line 60
    .line 61
    :goto_3
    and-int/lit16 v9, v2, 0x180

    .line 62
    .line 63
    if-nez v9, :cond_5

    .line 64
    .line 65
    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    if-eqz v9, :cond_4

    .line 70
    .line 71
    const/16 v9, 0x100

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_4
    const/16 v9, 0x80

    .line 75
    .line 76
    :goto_4
    or-int/2addr v7, v9

    .line 77
    :cond_5
    and-int/lit16 v9, v2, 0xc00

    .line 78
    .line 79
    if-nez v9, :cond_7

    .line 80
    .line 81
    invoke-virtual {v12, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    if-eqz v9, :cond_6

    .line 86
    .line 87
    const/16 v9, 0x800

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_6
    const/16 v9, 0x400

    .line 91
    .line 92
    :goto_5
    or-int/2addr v7, v9

    .line 93
    :cond_7
    and-int/lit16 v9, v2, 0x6000

    .line 94
    .line 95
    if-nez v9, :cond_9

    .line 96
    .line 97
    invoke-virtual {v12, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    if-eqz v9, :cond_8

    .line 102
    .line 103
    const/16 v9, 0x4000

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_8
    const/16 v9, 0x2000

    .line 107
    .line 108
    :goto_6
    or-int/2addr v7, v9

    .line 109
    :cond_9
    const/high16 v9, 0x30000

    .line 110
    .line 111
    and-int/2addr v9, v2

    .line 112
    if-nez v9, :cond_b

    .line 113
    .line 114
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    if-eqz v9, :cond_a

    .line 119
    .line 120
    const/high16 v9, 0x20000

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_a
    const/high16 v9, 0x10000

    .line 124
    .line 125
    :goto_7
    or-int/2addr v7, v9

    .line 126
    :cond_b
    const/high16 v9, 0x180000

    .line 127
    .line 128
    and-int/2addr v9, v2

    .line 129
    if-nez v9, :cond_d

    .line 130
    .line 131
    move-wide/from16 v9, p6

    .line 132
    .line 133
    invoke-virtual {v12, v9, v10}, Lz0/q;->f(J)Z

    .line 134
    .line 135
    .line 136
    move-result v11

    .line 137
    if-eqz v11, :cond_c

    .line 138
    .line 139
    const/high16 v11, 0x100000

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_c
    const/high16 v11, 0x80000

    .line 143
    .line 144
    :goto_8
    or-int/2addr v7, v11

    .line 145
    goto :goto_9

    .line 146
    :cond_d
    move-wide/from16 v9, p6

    .line 147
    .line 148
    :goto_9
    const/high16 v11, 0xc00000

    .line 149
    .line 150
    and-int/2addr v11, v2

    .line 151
    if-nez v11, :cond_f

    .line 152
    .line 153
    move/from16 v11, p8

    .line 154
    .line 155
    invoke-virtual {v12, v11}, Lz0/q;->c(Z)Z

    .line 156
    .line 157
    .line 158
    move-result v13

    .line 159
    if-eqz v13, :cond_e

    .line 160
    .line 161
    const/high16 v13, 0x800000

    .line 162
    .line 163
    goto :goto_a

    .line 164
    :cond_e
    const/high16 v13, 0x400000

    .line 165
    .line 166
    :goto_a
    or-int/2addr v7, v13

    .line 167
    goto :goto_b

    .line 168
    :cond_f
    move/from16 v11, p8

    .line 169
    .line 170
    :goto_b
    const v13, 0x492493

    .line 171
    .line 172
    .line 173
    and-int/2addr v13, v7

    .line 174
    const v14, 0x492492

    .line 175
    .line 176
    .line 177
    if-ne v13, v14, :cond_11

    .line 178
    .line 179
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 180
    .line 181
    .line 182
    move-result v13

    .line 183
    if-nez v13, :cond_10

    .line 184
    .line 185
    goto :goto_c

    .line 186
    :cond_10
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 187
    .line 188
    .line 189
    move-object v6, v4

    .line 190
    goto/16 :goto_1b

    .line 191
    .line 192
    :cond_11
    :goto_c
    iget-boolean v13, v3, LSb/B5$c;->e:Z

    .line 193
    .line 194
    if-eqz v13, :cond_12

    .line 195
    .line 196
    if-eqz v4, :cond_12

    .line 197
    .line 198
    const/16 v16, 0x1

    .line 199
    .line 200
    goto :goto_d

    .line 201
    :cond_12
    const/16 v16, 0x0

    .line 202
    .line 203
    :goto_d
    const/high16 v13, 0x3f800000    # 1.0f

    .line 204
    .line 205
    invoke-static {v1, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 206
    .line 207
    .line 208
    move-result-object v15

    .line 209
    sget-object v13, LO0/c$a;->k:LO0/e$b;

    .line 210
    .line 211
    sget-object v14, LS/e;->a:LS/e$k;

    .line 212
    .line 213
    invoke-static {v14, v13, v12, v6}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    iget-wide v13, v12, Lz0/q;->T:J

    .line 218
    .line 219
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 220
    .line 221
    .line 222
    move-result v13

    .line 223
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 224
    .line 225
    .line 226
    move-result-object v14

    .line 227
    invoke-static {v15, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 228
    .line 229
    .line 230
    move-result-object v15

    .line 231
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 232
    .line 233
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 237
    .line 238
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 239
    .line 240
    .line 241
    iget-boolean v2, v12, Lz0/q;->S:Z

    .line 242
    .line 243
    if-eqz v2, :cond_13

    .line 244
    .line 245
    invoke-virtual {v12, v1}, Lz0/q;->H(Loi/a;)V

    .line 246
    .line 247
    .line 248
    goto :goto_e

    .line 249
    :cond_13
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 250
    .line 251
    .line 252
    :goto_e
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 253
    .line 254
    invoke-static {v6, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 255
    .line 256
    .line 257
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 258
    .line 259
    invoke-static {v14, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 263
    .line 264
    .line 265
    move-result-object v13

    .line 266
    sget-object v14, Lo1/g$a;->g:Lo1/g$a$b;

    .line 267
    .line 268
    invoke-static {v12, v13, v14}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 269
    .line 270
    .line 271
    sget-object v13, Lo1/g$a;->h:Lo1/g$a$a;

    .line 272
    .line 273
    invoke-static {v12, v13}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 274
    .line 275
    .line 276
    move/from16 v17, v7

    .line 277
    .line 278
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 279
    .line 280
    invoke-static {v15, v7, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 281
    .line 282
    .line 283
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 284
    .line 285
    if-eqz v16, :cond_14

    .line 286
    .line 287
    const v18, 0x3e99999a    # 0.3f

    .line 288
    .line 289
    .line 290
    goto :goto_f

    .line 291
    :cond_14
    const v18, 0x3ee66666    # 0.45f

    .line 292
    .line 293
    .line 294
    :goto_f
    iget v4, v3, LSb/B5$c;->f:F

    .line 295
    .line 296
    mul-float v3, v4, v18

    .line 297
    .line 298
    invoke-static {v15, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    move/from16 v18, v4

    .line 303
    .line 304
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 305
    .line 306
    const/4 v8, 0x0

    .line 307
    invoke-static {v4, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    iget-wide v8, v12, Lz0/q;->T:J

    .line 312
    .line 313
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 314
    .line 315
    .line 316
    move-result v8

    .line 317
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 318
    .line 319
    .line 320
    move-result-object v9

    .line 321
    invoke-static {v3, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 326
    .line 327
    .line 328
    iget-boolean v10, v12, Lz0/q;->S:Z

    .line 329
    .line 330
    if-eqz v10, :cond_15

    .line 331
    .line 332
    invoke-virtual {v12, v1}, Lz0/q;->H(Loi/a;)V

    .line 333
    .line 334
    .line 335
    goto :goto_10

    .line 336
    :cond_15
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 337
    .line 338
    .line 339
    :goto_10
    invoke-static {v4, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 340
    .line 341
    .line 342
    invoke-static {v9, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 343
    .line 344
    .line 345
    invoke-static {v8, v12, v14, v12, v13}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 346
    .line 347
    .line 348
    invoke-static {v3, v7, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 349
    .line 350
    .line 351
    shr-int/lit8 v1, v17, 0x3

    .line 352
    .line 353
    and-int/lit8 v1, v1, 0xe

    .line 354
    .line 355
    shr-int/lit8 v2, v17, 0x9

    .line 356
    .line 357
    and-int/lit8 v3, v2, 0x70

    .line 358
    .line 359
    or-int/2addr v1, v3

    .line 360
    and-int/lit16 v3, v2, 0x1c00

    .line 361
    .line 362
    or-int/2addr v1, v3

    .line 363
    const v3, 0xe000

    .line 364
    .line 365
    .line 366
    and-int/2addr v2, v3

    .line 367
    or-int v13, v1, v2

    .line 368
    .line 369
    iget-wide v7, v5, LSb/X5;->b:J

    .line 370
    .line 371
    move-wide/from16 v9, p6

    .line 372
    .line 373
    move-object v6, v5

    .line 374
    const/high16 v1, 0x3f800000    # 1.0f

    .line 375
    .line 376
    move-object/from16 v5, p1

    .line 377
    .line 378
    invoke-static/range {v5 .. v13}, LSb/W5;->c(LO0/i;LSb/X5;JJZLz0/n;I)V

    .line 379
    .line 380
    .line 381
    const/4 v2, 0x1

    .line 382
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 383
    .line 384
    .line 385
    sget v2, LSb/M5;->a:F

    .line 386
    .line 387
    invoke-static {v15, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 388
    .line 389
    .line 390
    move-result-object v3

    .line 391
    invoke-static {v3, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 392
    .line 393
    .line 394
    const v13, 0x7f7fffff    # Float.MAX_VALUE

    .line 395
    .line 396
    .line 397
    const-string v3, "invalid weight; must be greater than zero"

    .line 398
    .line 399
    const-wide/16 v4, 0x0

    .line 400
    .line 401
    if-eqz v16, :cond_1a

    .line 402
    .line 403
    const v6, -0x4390b0ca

    .line 404
    .line 405
    .line 406
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 407
    .line 408
    .line 409
    const v6, -0xa6ffc74

    .line 410
    .line 411
    .line 412
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 413
    .line 414
    .line 415
    if-nez v0, :cond_16

    .line 416
    .line 417
    const/4 v8, 0x0

    .line 418
    goto :goto_11

    .line 419
    :cond_16
    const/high16 v6, 0x3e800000    # 0.25f

    .line 420
    .line 421
    mul-float v6, v6, v18

    .line 422
    .line 423
    invoke-static {v15, v6}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 424
    .line 425
    .line 426
    move-result-object v6

    .line 427
    const/4 v8, 0x0

    .line 428
    invoke-static {v6, v0, v12, v8, v8}, LSb/W5;->d(LO0/i;LSb/X5;Lz0/n;II)V

    .line 429
    .line 430
    .line 431
    :goto_11
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 432
    .line 433
    .line 434
    invoke-static {v15, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 435
    .line 436
    .line 437
    move-result-object v2

    .line 438
    invoke-static {v2, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 439
    .line 440
    .line 441
    if-nez p3, :cond_17

    .line 442
    .line 443
    move-object/from16 v6, p3

    .line 444
    .line 445
    const/4 v8, 0x0

    .line 446
    goto :goto_15

    .line 447
    :cond_17
    float-to-double v6, v1

    .line 448
    cmpl-double v2, v6, v4

    .line 449
    .line 450
    if-lez v2, :cond_18

    .line 451
    .line 452
    goto :goto_12

    .line 453
    :cond_18
    invoke-static {v3}, LT/a;->a(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    :goto_12
    new-instance v2, LS/x0;

    .line 457
    .line 458
    cmpl-float v3, v1, v13

    .line 459
    .line 460
    if-lez v3, :cond_19

    .line 461
    .line 462
    :goto_13
    const/4 v1, 0x1

    .line 463
    goto :goto_14

    .line 464
    :cond_19
    move v13, v1

    .line 465
    goto :goto_13

    .line 466
    :goto_14
    invoke-direct {v2, v13, v1}, LS/x0;-><init>(FZ)V

    .line 467
    .line 468
    .line 469
    move-object/from16 v6, p3

    .line 470
    .line 471
    const/4 v8, 0x0

    .line 472
    invoke-static {v2, v6, v12, v8, v8}, LSb/W5;->d(LO0/i;LSb/X5;Lz0/n;II)V

    .line 473
    .line 474
    .line 475
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 476
    .line 477
    :goto_15
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 478
    .line 479
    .line 480
    const/4 v1, 0x1

    .line 481
    goto :goto_1a

    .line 482
    :cond_1a
    move-object/from16 v6, p3

    .line 483
    .line 484
    const v2, -0x4388d73d

    .line 485
    .line 486
    .line 487
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 488
    .line 489
    .line 490
    if-nez v0, :cond_1b

    .line 491
    .line 492
    const/4 v1, 0x1

    .line 493
    const/4 v8, 0x0

    .line 494
    goto :goto_19

    .line 495
    :cond_1b
    float-to-double v7, v1

    .line 496
    cmpl-double v2, v7, v4

    .line 497
    .line 498
    if-lez v2, :cond_1c

    .line 499
    .line 500
    goto :goto_16

    .line 501
    :cond_1c
    invoke-static {v3}, LT/a;->a(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    :goto_16
    new-instance v2, LS/x0;

    .line 505
    .line 506
    cmpl-float v3, v1, v13

    .line 507
    .line 508
    if-lez v3, :cond_1d

    .line 509
    .line 510
    :goto_17
    const/4 v1, 0x1

    .line 511
    goto :goto_18

    .line 512
    :cond_1d
    move v13, v1

    .line 513
    goto :goto_17

    .line 514
    :goto_18
    invoke-direct {v2, v13, v1}, LS/x0;-><init>(FZ)V

    .line 515
    .line 516
    .line 517
    const/4 v8, 0x0

    .line 518
    invoke-static {v2, v0, v12, v8, v8}, LSb/W5;->d(LO0/i;LSb/X5;Lz0/n;II)V

    .line 519
    .line 520
    .line 521
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 522
    .line 523
    :goto_19
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 524
    .line 525
    .line 526
    :goto_1a
    invoke-virtual {v12, v1}, Lz0/q;->Y(Z)V

    .line 527
    .line 528
    .line 529
    :goto_1b
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 530
    .line 531
    .line 532
    move-result-object v11

    .line 533
    if-eqz v11, :cond_1e

    .line 534
    .line 535
    new-instance v0, LSb/T5;

    .line 536
    .line 537
    move-object/from16 v1, p0

    .line 538
    .line 539
    move-object/from16 v2, p1

    .line 540
    .line 541
    move-object/from16 v3, p2

    .line 542
    .line 543
    move-object/from16 v5, p4

    .line 544
    .line 545
    move-wide/from16 v7, p6

    .line 546
    .line 547
    move/from16 v9, p8

    .line 548
    .line 549
    move/from16 v10, p10

    .line 550
    .line 551
    move-object v4, v6

    .line 552
    move-object/from16 v6, p5

    .line 553
    .line 554
    invoke-direct/range {v0 .. v10}, LSb/T5;-><init>(LO0/i;LO0/i;LSb/B5$c;LSb/X5;LSb/X5;LSb/X5;JZI)V

    .line 555
    .line 556
    .line 557
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 558
    .line 559
    :cond_1e
    return-void
.end method
