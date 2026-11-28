.class public final Lcb/n0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IFJLjava/lang/String;Loi/a;Lz0/n;I)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IFJ",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-wide/from16 v3, p2

    .line 6
    .line 7
    move/from16 v7, p7

    .line 8
    .line 9
    const v0, -0x6fc21d99

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p6

    .line 13
    .line 14
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v13

    .line 18
    and-int/lit8 v0, v7, 0x6

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v13, v1}, Lz0/q;->e(I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v7

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v7

    .line 34
    :goto_1
    and-int/lit8 v5, v7, 0x30

    .line 35
    .line 36
    if-nez v5, :cond_3

    .line 37
    .line 38
    invoke-virtual {v13, v2}, Lz0/q;->d(F)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_2

    .line 43
    .line 44
    const/16 v5, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v5, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr v0, v5

    .line 50
    :cond_3
    and-int/lit16 v5, v7, 0x180

    .line 51
    .line 52
    if-nez v5, :cond_5

    .line 53
    .line 54
    invoke-virtual {v13, v3, v4}, Lz0/q;->f(J)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_4

    .line 59
    .line 60
    const/16 v5, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v5, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v5

    .line 66
    :cond_5
    and-int/lit16 v5, v7, 0xc00

    .line 67
    .line 68
    move-object/from16 v9, p4

    .line 69
    .line 70
    if-nez v5, :cond_7

    .line 71
    .line 72
    invoke-virtual {v13, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_6

    .line 77
    .line 78
    const/16 v5, 0x800

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_6
    const/16 v5, 0x400

    .line 82
    .line 83
    :goto_4
    or-int/2addr v0, v5

    .line 84
    :cond_7
    and-int/lit16 v5, v7, 0x6000

    .line 85
    .line 86
    move-object/from16 v6, p5

    .line 87
    .line 88
    if-nez v5, :cond_9

    .line 89
    .line 90
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-eqz v5, :cond_8

    .line 95
    .line 96
    const/16 v5, 0x4000

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/16 v5, 0x2000

    .line 100
    .line 101
    :goto_5
    or-int/2addr v0, v5

    .line 102
    :cond_9
    and-int/lit16 v5, v0, 0x2493

    .line 103
    .line 104
    const/16 v8, 0x2492

    .line 105
    .line 106
    if-ne v5, v8, :cond_b

    .line 107
    .line 108
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-nez v5, :cond_a

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_a
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_8

    .line 119
    .line 120
    :cond_b
    :goto_6
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 121
    .line 122
    sget v8, Lcb/l;->h:F

    .line 123
    .line 124
    invoke-static {v5, v8}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    sget-object v10, La0/h;->a:La0/g;

    .line 129
    .line 130
    invoke-static {v8, v10}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    sget-object v10, LV0/a0;->a:LV0/a0$a;

    .line 135
    .line 136
    invoke-static {v8, v3, v4, v10}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 137
    .line 138
    .line 139
    move-result-object v14

    .line 140
    const/16 v16, 0x0

    .line 141
    .line 142
    const/16 v17, 0x0

    .line 143
    .line 144
    const/4 v15, 0x0

    .line 145
    const/16 v19, 0xf

    .line 146
    .line 147
    move-object/from16 v18, v6

    .line 148
    .line 149
    invoke-static/range {v14 .. v19}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    sget-object v8, LO0/c$a;->e:LO0/e;

    .line 154
    .line 155
    const/4 v10, 0x0

    .line 156
    invoke-static {v8, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 157
    .line 158
    .line 159
    move-result-object v8

    .line 160
    iget-wide v10, v13, Lz0/q;->T:J

    .line 161
    .line 162
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 163
    .line 164
    .line 165
    move-result v10

    .line 166
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 167
    .line 168
    .line 169
    move-result-object v11

    .line 170
    invoke-static {v6, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 175
    .line 176
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 180
    .line 181
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 182
    .line 183
    .line 184
    iget-boolean v14, v13, Lz0/q;->S:Z

    .line 185
    .line 186
    if-eqz v14, :cond_c

    .line 187
    .line 188
    invoke-virtual {v13, v12}, Lz0/q;->H(Loi/a;)V

    .line 189
    .line 190
    .line 191
    goto :goto_7

    .line 192
    :cond_c
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 193
    .line 194
    .line 195
    :goto_7
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 196
    .line 197
    invoke-static {v8, v12, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 198
    .line 199
    .line 200
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 201
    .line 202
    invoke-static {v11, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 210
    .line 211
    invoke-static {v13, v8, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 212
    .line 213
    .line 214
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 215
    .line 216
    invoke-static {v13, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 217
    .line 218
    .line 219
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 220
    .line 221
    invoke-static {v6, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 222
    .line 223
    .line 224
    and-int/lit8 v6, v0, 0xe

    .line 225
    .line 226
    invoke-static {v1, v13, v6}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    sget-wide v11, LV0/y;->e:J

    .line 231
    .line 232
    invoke-static {v5, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 233
    .line 234
    .line 235
    move-result-object v10

    .line 236
    shr-int/lit8 v0, v0, 0x6

    .line 237
    .line 238
    and-int/lit8 v0, v0, 0x70

    .line 239
    .line 240
    const/16 v5, 0xc08

    .line 241
    .line 242
    or-int v14, v5, v0

    .line 243
    .line 244
    const/4 v15, 0x0

    .line 245
    invoke-static/range {v8 .. v15}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 246
    .line 247
    .line 248
    const/4 v0, 0x1

    .line 249
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 250
    .line 251
    .line 252
    :goto_8
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 253
    .line 254
    .line 255
    move-result-object v8

    .line 256
    if-eqz v8, :cond_d

    .line 257
    .line 258
    new-instance v0, Lcb/l0;

    .line 259
    .line 260
    move-object/from16 v5, p4

    .line 261
    .line 262
    move-object/from16 v6, p5

    .line 263
    .line 264
    invoke-direct/range {v0 .. v7}, Lcb/l0;-><init>(IFJLjava/lang/String;Loi/a;I)V

    .line 265
    .line 266
    .line 267
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 268
    .line 269
    :cond_d
    return-void
.end method

.method public static final b(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v9, p3

    .line 6
    .line 7
    const v2, -0x1dfdaa25

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p2

    .line 11
    .line 12
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v2, v3

    .line 26
    :goto_0
    or-int/2addr v2, v9

    .line 27
    invoke-virtual {v6, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    const/16 v4, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v4, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v2, v4

    .line 39
    and-int/lit8 v4, v2, 0x13

    .line 40
    .line 41
    const/16 v5, 0x12

    .line 42
    .line 43
    if-ne v4, v5, :cond_3

    .line 44
    .line 45
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_7

    .line 56
    .line 57
    :cond_3
    :goto_2
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 58
    .line 59
    sget v5, Lcb/l;->e:F

    .line 60
    .line 61
    invoke-static {v4, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    sget-object v7, La0/h;->a:La0/g;

    .line 66
    .line 67
    invoke-static {v5, v7}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    const v8, 0x7f060370

    .line 72
    .line 73
    .line 74
    invoke-static {v6, v8}, Lu1/a;->a(Lz0/n;I)J

    .line 75
    .line 76
    .line 77
    move-result-wide v10

    .line 78
    new-instance v8, LV0/y;

    .line 79
    .line 80
    invoke-direct {v8, v10, v11}, LV0/y;-><init>(J)V

    .line 81
    .line 82
    .line 83
    const v10, 0x7f060371

    .line 84
    .line 85
    .line 86
    invoke-static {v6, v10}, Lu1/a;->a(Lz0/n;I)J

    .line 87
    .line 88
    .line 89
    move-result-wide v10

    .line 90
    new-instance v12, LV0/y;

    .line 91
    .line 92
    invoke-direct {v12, v10, v11}, LV0/y;-><init>(J)V

    .line 93
    .line 94
    .line 95
    filled-new-array {v8, v12}, [LV0/y;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-static {v8}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    const/4 v10, 0x0

    .line 104
    const/16 v11, 0xe

    .line 105
    .line 106
    invoke-static {v8, v10, v10, v11}, LV0/v$a;->g(Ljava/util/List;FFI)LV0/S;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    const/4 v10, 0x0

    .line 111
    const/4 v12, 0x6

    .line 112
    invoke-static {v5, v8, v10, v12}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    sget-object v8, LO0/c$a;->e:LO0/e;

    .line 117
    .line 118
    const/4 v10, 0x0

    .line 119
    invoke-static {v8, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    iget-wide v13, v6, Lz0/q;->T:J

    .line 124
    .line 125
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 126
    .line 127
    .line 128
    move-result v13

    .line 129
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 130
    .line 131
    .line 132
    move-result-object v14

    .line 133
    invoke-static {v5, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 138
    .line 139
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 143
    .line 144
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 145
    .line 146
    .line 147
    move/from16 p2, v11

    .line 148
    .line 149
    iget-boolean v11, v6, Lz0/q;->S:Z

    .line 150
    .line 151
    if-eqz v11, :cond_4

    .line 152
    .line 153
    invoke-virtual {v6, v15}, Lz0/q;->H(Loi/a;)V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_4
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 158
    .line 159
    .line 160
    :goto_3
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 161
    .line 162
    invoke-static {v8, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 163
    .line 164
    .line 165
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 166
    .line 167
    invoke-static {v14, v8, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 175
    .line 176
    invoke-static {v6, v8, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 177
    .line 178
    .line 179
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 180
    .line 181
    invoke-static {v6, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 182
    .line 183
    .line 184
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 185
    .line 186
    invoke-static {v5, v8, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 187
    .line 188
    .line 189
    const/4 v11, 0x1

    .line 190
    if-eqz v1, :cond_5

    .line 191
    .line 192
    const v3, 0x2600b3cd

    .line 193
    .line 194
    .line 195
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 196
    .line 197
    .line 198
    sget-object v3, Lm1/k$a;->a:Lm1/k$a$a;

    .line 199
    .line 200
    const/high16 v5, 0x3f800000    # 1.0f

    .line 201
    .line 202
    invoke-static {v4, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    invoke-static {v4, v7}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    shr-int/lit8 v2, v2, 0x3

    .line 211
    .line 212
    and-int/lit8 v2, v2, 0xe

    .line 213
    .line 214
    const v5, 0x180030

    .line 215
    .line 216
    .line 217
    or-int v7, v2, v5

    .line 218
    .line 219
    const/4 v2, 0x0

    .line 220
    const/4 v5, 0x0

    .line 221
    const/16 v8, 0xfb8

    .line 222
    .line 223
    move-object/from16 v35, v4

    .line 224
    .line 225
    move-object v4, v3

    .line 226
    move-object/from16 v3, v35

    .line 227
    .line 228
    invoke-static/range {v1 .. v8}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 232
    .line 233
    .line 234
    move v3, v11

    .line 235
    goto/16 :goto_6

    .line 236
    .line 237
    :cond_5
    const v2, 0x26051676

    .line 238
    .line 239
    .line 240
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 241
    .line 242
    .line 243
    invoke-static {v0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    const-string v4, " "

    .line 252
    .line 253
    filled-new-array {v4}, [Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    invoke-static {v2, v4, v12}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    check-cast v2, Ljava/lang/Iterable;

    .line 262
    .line 263
    new-instance v4, Ljava/util/ArrayList;

    .line 264
    .line 265
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 266
    .line 267
    .line 268
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    :cond_6
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    if-eqz v5, :cond_7

    .line 277
    .line 278
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v5

    .line 282
    move-object v7, v5

    .line 283
    check-cast v7, Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 286
    .line 287
    .line 288
    move-result v7

    .line 289
    if-lez v7, :cond_6

    .line 290
    .line 291
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_7
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-lt v2, v3, :cond_8

    .line 300
    .line 301
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    check-cast v2, Ljava/lang/CharSequence;

    .line 306
    .line 307
    invoke-static {v2}, LGj/B;->n0(Ljava/lang/CharSequence;)C

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    invoke-static {v2}, Ljava/lang/Character;->toUpperCase(C)C

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    check-cast v3, Ljava/lang/CharSequence;

    .line 320
    .line 321
    invoke-static {v3}, LGj/B;->n0(Ljava/lang/CharSequence;)C

    .line 322
    .line 323
    .line 324
    move-result v3

    .line 325
    invoke-static {v3}, Ljava/lang/Character;->toUpperCase(C)C

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    new-instance v4, Ljava/lang/StringBuilder;

    .line 330
    .line 331
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    goto :goto_5

    .line 345
    :cond_8
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    if-ne v2, v11, :cond_9

    .line 350
    .line 351
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    check-cast v2, Ljava/lang/CharSequence;

    .line 356
    .line 357
    invoke-static {v2}, LGj/B;->n0(Ljava/lang/CharSequence;)C

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    invoke-static {v2}, Ljava/lang/Character;->toUpperCase(C)C

    .line 362
    .line 363
    .line 364
    move-result v2

    .line 365
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    goto :goto_5

    .line 370
    :cond_9
    const-string v2, ""

    .line 371
    .line 372
    :goto_5
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 373
    .line 374
    invoke-virtual {v6, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    check-cast v3, Lbc/g;

    .line 379
    .line 380
    iget-object v3, v3, Lbc/g;->i:Lg8/a;

    .line 381
    .line 382
    invoke-virtual {v3, v6}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 383
    .line 384
    .line 385
    move-result-object v30

    .line 386
    sget-wide v12, LV0/y;->e:J

    .line 387
    .line 388
    const/16 v29, 0x0

    .line 389
    .line 390
    const/16 v32, 0x180

    .line 391
    .line 392
    move v3, v11

    .line 393
    const/4 v11, 0x0

    .line 394
    const-wide/16 v14, 0x0

    .line 395
    .line 396
    const/16 v16, 0x0

    .line 397
    .line 398
    const/16 v17, 0x0

    .line 399
    .line 400
    const/16 v18, 0x0

    .line 401
    .line 402
    const-wide/16 v19, 0x0

    .line 403
    .line 404
    const/16 v21, 0x0

    .line 405
    .line 406
    const/16 v22, 0x0

    .line 407
    .line 408
    const-wide/16 v23, 0x0

    .line 409
    .line 410
    const/16 v25, 0x0

    .line 411
    .line 412
    const/16 v26, 0x0

    .line 413
    .line 414
    const/16 v27, 0x0

    .line 415
    .line 416
    const/16 v28, 0x0

    .line 417
    .line 418
    const/16 v33, 0x0

    .line 419
    .line 420
    const v34, 0x1fffa

    .line 421
    .line 422
    .line 423
    move/from16 v31, v10

    .line 424
    .line 425
    move-object v10, v2

    .line 426
    move/from16 v2, v31

    .line 427
    .line 428
    move-object/from16 v31, v6

    .line 429
    .line 430
    invoke-static/range {v10 .. v34}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v6, v2}, Lz0/q;->Y(Z)V

    .line 434
    .line 435
    .line 436
    :goto_6
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 437
    .line 438
    .line 439
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    if-eqz v2, :cond_a

    .line 444
    .line 445
    new-instance v3, Lcb/m0;

    .line 446
    .line 447
    const/4 v4, 0x0

    .line 448
    invoke-direct {v3, v9, v4, v0, v1}, Lcb/m0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 452
    .line 453
    :cond_a
    return-void
.end method

.method public static final c(Ldb/d;Loi/a;Loi/a;Lz0/n;I)V
    .locals 37
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    const v1, 0x677c3eb9

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p3

    .line 11
    .line 12
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v7

    .line 16
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x2

    .line 25
    :goto_0
    or-int v1, p4, v1

    .line 26
    .line 27
    invoke-virtual {v7, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const/16 v2, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v2, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v1, v2

    .line 39
    invoke-virtual {v7, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    const/16 v2, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v2, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v1, v2

    .line 51
    and-int/lit16 v2, v1, 0x93

    .line 52
    .line 53
    const/16 v3, 0x92

    .line 54
    .line 55
    if-ne v2, v3, :cond_4

    .line 56
    .line 57
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    move-object v14, v6

    .line 68
    move-object v6, v9

    .line 69
    goto/16 :goto_8

    .line 70
    .line 71
    :cond_4
    :goto_3
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 72
    .line 73
    const/high16 v3, 0x3f800000    # 1.0f

    .line 74
    .line 75
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    sget v5, Lcb/l;->b:F

    .line 80
    .line 81
    sget v8, Lcb/l;->d:F

    .line 82
    .line 83
    invoke-static {v4, v5, v8}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 88
    .line 89
    sget-object v8, LS/e;->a:LS/e$k;

    .line 90
    .line 91
    const/16 v11, 0x30

    .line 92
    .line 93
    invoke-static {v8, v5, v7, v11}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    iget-wide v11, v7, Lz0/q;->T:J

    .line 98
    .line 99
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    invoke-static {v4, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 112
    .line 113
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 117
    .line 118
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 119
    .line 120
    .line 121
    iget-boolean v13, v7, Lz0/q;->S:Z

    .line 122
    .line 123
    if-eqz v13, :cond_5

    .line 124
    .line 125
    invoke-virtual {v7, v12}, Lz0/q;->H(Loi/a;)V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_5
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 130
    .line 131
    .line 132
    :goto_4
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 133
    .line 134
    invoke-static {v5, v13, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 138
    .line 139
    invoke-static {v11, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 140
    .line 141
    .line 142
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 147
    .line 148
    invoke-static {v7, v8, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 149
    .line 150
    .line 151
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 152
    .line 153
    invoke-static {v7, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 154
    .line 155
    .line 156
    sget-object v14, Lo1/g$a;->d:Lo1/g$a$d;

    .line 157
    .line 158
    invoke-static {v4, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    iget-object v4, v0, Ldb/d;->b:Ljava/lang/String;

    .line 162
    .line 163
    iget-object v15, v0, Ldb/d;->d:Ljava/lang/String;

    .line 164
    .line 165
    const/4 v3, 0x0

    .line 166
    invoke-static {v4, v15, v7, v3}, Lcb/n0;->b(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 167
    .line 168
    .line 169
    sget v4, Lcb/l;->f:F

    .line 170
    .line 171
    invoke-static {v2, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-static {v4, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 176
    .line 177
    .line 178
    const/high16 v4, 0x3f800000    # 1.0f

    .line 179
    .line 180
    float-to-double v9, v4

    .line 181
    const-wide/16 v15, 0x0

    .line 182
    .line 183
    cmpl-double v9, v9, v15

    .line 184
    .line 185
    if-lez v9, :cond_6

    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_6
    const-string v9, "invalid weight; must be greater than zero"

    .line 189
    .line 190
    invoke-static {v9}, LT/a;->a(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    :goto_5
    new-instance v9, LS/x0;

    .line 194
    .line 195
    const/4 v10, 0x1

    .line 196
    invoke-direct {v9, v4, v10}, LS/x0;-><init>(FZ)V

    .line 197
    .line 198
    .line 199
    sget-object v4, LS/e;->c:LS/e$l;

    .line 200
    .line 201
    sget-object v15, LO0/c$a;->m:LO0/e$a;

    .line 202
    .line 203
    invoke-static {v4, v15, v7, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    move-object/from16 p3, v11

    .line 208
    .line 209
    iget-wide v10, v7, Lz0/q;->T:J

    .line 210
    .line 211
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 212
    .line 213
    .line 214
    move-result v10

    .line 215
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 216
    .line 217
    .line 218
    move-result-object v11

    .line 219
    invoke-static {v9, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 224
    .line 225
    .line 226
    iget-boolean v15, v7, Lz0/q;->S:Z

    .line 227
    .line 228
    if-eqz v15, :cond_7

    .line 229
    .line 230
    invoke-virtual {v7, v12}, Lz0/q;->H(Loi/a;)V

    .line 231
    .line 232
    .line 233
    goto :goto_6

    .line 234
    :cond_7
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 235
    .line 236
    .line 237
    :goto_6
    invoke-static {v4, v13, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 238
    .line 239
    .line 240
    invoke-static {v11, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 241
    .line 242
    .line 243
    move-object/from16 v4, p3

    .line 244
    .line 245
    invoke-static {v10, v7, v4, v7, v8}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 246
    .line 247
    .line 248
    invoke-static {v9, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 249
    .line 250
    .line 251
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 252
    .line 253
    invoke-virtual {v7, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    check-cast v5, Lbc/g;

    .line 258
    .line 259
    iget-object v5, v5, Lbc/g;->n:Lg8/a;

    .line 260
    .line 261
    invoke-virtual {v5, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 262
    .line 263
    .line 264
    move-result-object v31

    .line 265
    sget-object v9, LRb/n;->d:Lz0/E1;

    .line 266
    .line 267
    invoke-virtual {v7, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v5

    .line 271
    check-cast v5, Lbc/a;

    .line 272
    .line 273
    iget-wide v13, v5, Lbc/a;->z:J

    .line 274
    .line 275
    iget-object v11, v0, Ldb/d;->b:Ljava/lang/String;

    .line 276
    .line 277
    const/16 v30, 0x0

    .line 278
    .line 279
    const/16 v33, 0x0

    .line 280
    .line 281
    const/4 v12, 0x0

    .line 282
    const-wide/16 v15, 0x0

    .line 283
    .line 284
    const/16 v17, 0x0

    .line 285
    .line 286
    const/16 v18, 0x0

    .line 287
    .line 288
    const/16 v19, 0x0

    .line 289
    .line 290
    const-wide/16 v20, 0x0

    .line 291
    .line 292
    const/16 v22, 0x0

    .line 293
    .line 294
    const/16 v23, 0x0

    .line 295
    .line 296
    const-wide/16 v24, 0x0

    .line 297
    .line 298
    const/16 v26, 0x2

    .line 299
    .line 300
    const/16 v27, 0x0

    .line 301
    .line 302
    const/16 v28, 0x1

    .line 303
    .line 304
    const/16 v29, 0x0

    .line 305
    .line 306
    const/16 v34, 0x6180

    .line 307
    .line 308
    const v35, 0x1affa

    .line 309
    .line 310
    .line 311
    move-object/from16 v32, v7

    .line 312
    .line 313
    invoke-static/range {v11 .. v35}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 314
    .line 315
    .line 316
    const v5, 0x3c127eb8

    .line 317
    .line 318
    .line 319
    invoke-virtual {v7, v5}, Lz0/q;->P(I)V

    .line 320
    .line 321
    .line 322
    iget-object v5, v0, Ldb/d;->c:Ljava/lang/String;

    .line 323
    .line 324
    if-eqz v5, :cond_9

    .line 325
    .line 326
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 327
    .line 328
    .line 329
    move-result v8

    .line 330
    if-nez v8, :cond_8

    .line 331
    .line 332
    goto :goto_7

    .line 333
    :cond_8
    const-string v8, "@"

    .line 334
    .line 335
    invoke-virtual {v8, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v11

    .line 339
    invoke-virtual {v7, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v4

    .line 343
    check-cast v4, Lbc/g;

    .line 344
    .line 345
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 346
    .line 347
    invoke-virtual {v4, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 348
    .line 349
    .line 350
    move-result-object v31

    .line 351
    invoke-virtual {v7, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    check-cast v4, Lbc/a;

    .line 356
    .line 357
    iget-wide v13, v4, Lbc/a;->A:J

    .line 358
    .line 359
    const/16 v30, 0x0

    .line 360
    .line 361
    const/16 v33, 0x0

    .line 362
    .line 363
    const/4 v12, 0x0

    .line 364
    const-wide/16 v15, 0x0

    .line 365
    .line 366
    const/16 v17, 0x0

    .line 367
    .line 368
    const/16 v18, 0x0

    .line 369
    .line 370
    const/16 v19, 0x0

    .line 371
    .line 372
    const-wide/16 v20, 0x0

    .line 373
    .line 374
    const/16 v22, 0x0

    .line 375
    .line 376
    const/16 v23, 0x0

    .line 377
    .line 378
    const-wide/16 v24, 0x0

    .line 379
    .line 380
    const/16 v26, 0x2

    .line 381
    .line 382
    const/16 v27, 0x0

    .line 383
    .line 384
    const/16 v28, 0x1

    .line 385
    .line 386
    const/16 v29, 0x0

    .line 387
    .line 388
    const/16 v34, 0x6180

    .line 389
    .line 390
    const v35, 0x1affa

    .line 391
    .line 392
    .line 393
    move-object/from16 v32, v7

    .line 394
    .line 395
    invoke-static/range {v11 .. v35}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 396
    .line 397
    .line 398
    :cond_9
    :goto_7
    invoke-virtual {v7, v3}, Lz0/q;->Y(Z)V

    .line 399
    .line 400
    .line 401
    const/4 v3, 0x1

    .line 402
    invoke-virtual {v7, v3}, Lz0/q;->Y(Z)V

    .line 403
    .line 404
    .line 405
    sget v10, Lcb/l;->g:F

    .line 406
    .line 407
    invoke-static {v2, v10}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 408
    .line 409
    .line 410
    move-result-object v3

    .line 411
    invoke-static {v3, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 412
    .line 413
    .line 414
    move-object v3, v2

    .line 415
    sget v2, Lcb/l;->i:F

    .line 416
    .line 417
    invoke-virtual {v7, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v4

    .line 421
    check-cast v4, Lbc/a;

    .line 422
    .line 423
    iget-wide v4, v4, Lbc/a;->i:J

    .line 424
    .line 425
    const v8, 0x7f140a90

    .line 426
    .line 427
    .line 428
    invoke-static {v7, v8}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v8

    .line 432
    shl-int/lit8 v11, v1, 0x9

    .line 433
    .line 434
    const v12, 0xe000

    .line 435
    .line 436
    .line 437
    and-int/2addr v11, v12

    .line 438
    or-int/lit8 v11, v11, 0x36

    .line 439
    .line 440
    move v13, v1

    .line 441
    const v1, 0x7f0804c9

    .line 442
    .line 443
    .line 444
    move/from16 v36, v11

    .line 445
    .line 446
    move-object v11, v3

    .line 447
    move-wide v3, v4

    .line 448
    move-object v5, v8

    .line 449
    move/from16 v8, v36

    .line 450
    .line 451
    invoke-static/range {v1 .. v8}, Lcb/n0;->a(IFJLjava/lang/String;Loi/a;Lz0/n;I)V

    .line 452
    .line 453
    .line 454
    move-object v14, v6

    .line 455
    invoke-static {v11, v10}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    invoke-static {v1, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 460
    .line 461
    .line 462
    sget v2, Lcb/l;->j:F

    .line 463
    .line 464
    invoke-virtual {v7, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    check-cast v1, Lbc/a;

    .line 469
    .line 470
    iget-wide v3, v1, Lbc/a;->h:J

    .line 471
    .line 472
    const v1, 0x7f140a93

    .line 473
    .line 474
    .line 475
    invoke-static {v7, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v5

    .line 479
    shl-int/lit8 v1, v13, 0x6

    .line 480
    .line 481
    and-int/2addr v1, v12

    .line 482
    or-int/lit8 v8, v1, 0x36

    .line 483
    .line 484
    const v1, 0x7f080637

    .line 485
    .line 486
    .line 487
    move-object/from16 v6, p2

    .line 488
    .line 489
    invoke-static/range {v1 .. v8}, Lcb/n0;->a(IFJLjava/lang/String;Loi/a;Lz0/n;I)V

    .line 490
    .line 491
    .line 492
    const/4 v3, 0x1

    .line 493
    invoke-virtual {v7, v3}, Lz0/q;->Y(Z)V

    .line 494
    .line 495
    .line 496
    :goto_8
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    if-eqz v1, :cond_a

    .line 501
    .line 502
    new-instance v2, Lcb/k0;

    .line 503
    .line 504
    move/from16 v10, p4

    .line 505
    .line 506
    invoke-direct {v2, v0, v14, v6, v10}, Lcb/k0;-><init>(Ldb/d;Loi/a;Loi/a;I)V

    .line 507
    .line 508
    .line 509
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 510
    .line 511
    :cond_a
    return-void
.end method

.method public static final d(ZLoi/a;Loi/a;Lz0/n;I)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x439630d9

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p0}, Lz0/q;->c(Z)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    const/4 p3, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p3, v0

    .line 18
    :goto_0
    or-int/2addr p3, p4

    .line 19
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    const/16 v1, 0x20

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/16 v1, 0x10

    .line 29
    .line 30
    :goto_1
    or-int/2addr p3, v1

    .line 31
    and-int/lit16 v1, p4, 0x180

    .line 32
    .line 33
    if-nez v1, :cond_3

    .line 34
    .line 35
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    const/16 v1, 0x100

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/16 v1, 0x80

    .line 45
    .line 46
    :goto_2
    or-int/2addr p3, v1

    .line 47
    :cond_3
    and-int/lit16 v1, p3, 0x93

    .line 48
    .line 49
    const/16 v2, 0x92

    .line 50
    .line 51
    if-ne v1, v2, :cond_5

    .line 52
    .line 53
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_4

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 61
    .line 62
    .line 63
    move-object v2, p2

    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :cond_5
    :goto_3
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 67
    .line 68
    const/high16 v9, 0x3f800000    # 1.0f

    .line 69
    .line 70
    invoke-static {v1, v9}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    sget-object v2, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 75
    .line 76
    invoke-static {v6}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    iget-object v2, v2, LS/w1;->f:LS/b;

    .line 81
    .line 82
    invoke-static {v1, v2}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    sget v2, Lcb/l;->a:F

    .line 87
    .line 88
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    sget v2, Lcb/l;->b:F

    .line 93
    .line 94
    const/4 v3, 0x0

    .line 95
    invoke-static {v1, v2, v3, v0}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 100
    .line 101
    sget-object v2, LS/e;->a:LS/e$k;

    .line 102
    .line 103
    const/16 v3, 0x30

    .line 104
    .line 105
    invoke-static {v2, v1, v6, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    iget-wide v2, v6, Lz0/q;->T:J

    .line 110
    .line 111
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-static {v0, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 124
    .line 125
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 129
    .line 130
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 131
    .line 132
    .line 133
    iget-boolean v5, v6, Lz0/q;->S:Z

    .line 134
    .line 135
    if-eqz v5, :cond_6

    .line 136
    .line 137
    invoke-virtual {v6, v4}, Lz0/q;->H(Loi/a;)V

    .line 138
    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_6
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 142
    .line 143
    .line 144
    :goto_4
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 145
    .line 146
    invoke-static {v1, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 147
    .line 148
    .line 149
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 150
    .line 151
    invoke-static {v3, v1, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 159
    .line 160
    invoke-static {v6, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 161
    .line 162
    .line 163
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 164
    .line 165
    invoke-static {v6, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 166
    .line 167
    .line 168
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 169
    .line 170
    invoke-static {v0, v1, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 171
    .line 172
    .line 173
    sget-object v1, Lcb/e;->a:LH0/h;

    .line 174
    .line 175
    and-int/lit8 v0, p3, 0x70

    .line 176
    .line 177
    or-int/lit8 v7, v0, 0x6

    .line 178
    .line 179
    const/4 v3, 0x0

    .line 180
    const-wide/16 v4, 0x0

    .line 181
    .line 182
    const/16 v8, 0xc

    .line 183
    .line 184
    move-object v2, p1

    .line 185
    invoke-static/range {v1 .. v8}, LSb/i;->a(LH0/h;Loi/a;ZJLz0/n;II)V

    .line 186
    .line 187
    .line 188
    const v0, 0x580a7658

    .line 189
    .line 190
    .line 191
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 192
    .line 193
    .line 194
    const/4 v0, 0x1

    .line 195
    const/4 v10, 0x0

    .line 196
    if-eqz p0, :cond_8

    .line 197
    .line 198
    float-to-double v1, v9

    .line 199
    const-wide/16 v3, 0x0

    .line 200
    .line 201
    cmpl-double v1, v1, v3

    .line 202
    .line 203
    if-lez v1, :cond_7

    .line 204
    .line 205
    goto :goto_5

    .line 206
    :cond_7
    const-string v1, "invalid weight; must be greater than zero"

    .line 207
    .line 208
    invoke-static {v1}, LT/a;->a(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    :goto_5
    new-instance v1, LS/x0;

    .line 212
    .line 213
    invoke-direct {v1, v9, v0}, LS/x0;-><init>(FZ)V

    .line 214
    .line 215
    .line 216
    invoke-static {v1, v6, v10}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 217
    .line 218
    .line 219
    const v1, 0x7f140a91

    .line 220
    .line 221
    .line 222
    invoke-static {v6, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 227
    .line 228
    invoke-virtual {v6, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    check-cast v2, Lbc/a;

    .line 233
    .line 234
    iget-wide v2, v2, Lbc/a;->J:J

    .line 235
    .line 236
    shr-int/lit8 p3, p3, 0x3

    .line 237
    .line 238
    and-int/lit8 v9, p3, 0x70

    .line 239
    .line 240
    const/4 v4, 0x0

    .line 241
    const/4 v7, 0x0

    .line 242
    move-object v8, v6

    .line 243
    move-wide v5, v2

    .line 244
    const/4 v3, 0x0

    .line 245
    move-object v2, p2

    .line 246
    invoke-static/range {v1 .. v9}, LSb/l;->a(Ljava/lang/String;Loi/a;LO0/i$a;ZJLz1/X;Lz0/n;I)V

    .line 247
    .line 248
    .line 249
    move-object v6, v8

    .line 250
    goto :goto_6

    .line 251
    :cond_8
    move-object v2, p2

    .line 252
    :goto_6
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 256
    .line 257
    .line 258
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    if-eqz p2, :cond_9

    .line 263
    .line 264
    new-instance p3, Lcb/j0;

    .line 265
    .line 266
    invoke-direct {p3, p0, p1, v2, p4}, Lcb/j0;-><init>(ZLoi/a;Loi/a;I)V

    .line 267
    .line 268
    .line 269
    iput-object p3, p2, Lz0/S0;->d:Loi/p;

    .line 270
    .line 271
    :cond_9
    return-void
.end method

.method public static final e(Lcom/apple/android/music/social/viewmodel/b;Loi/a;Loi/l;Loi/l;Loi/a;Lz0/n;I)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/b;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    const-string v6, "uiState"

    .line 12
    .line 13
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v6, "onBack"

    .line 17
    .line 18
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v6, "onApprove"

    .line 22
    .line 23
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v6, "onDecline"

    .line 27
    .line 28
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v6, "onApproveAll"

    .line 32
    .line 33
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const v6, 0x3a4ce38f

    .line 37
    .line 38
    .line 39
    move-object/from16 v7, p5

    .line 40
    .line 41
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 42
    .line 43
    .line 44
    move-result-object v15

    .line 45
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_0

    .line 50
    .line 51
    const/4 v6, 0x4

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 v6, 0x2

    .line 54
    :goto_0
    or-int v6, p6, v6

    .line 55
    .line 56
    invoke-virtual {v15, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-eqz v8, :cond_1

    .line 61
    .line 62
    const/16 v8, 0x20

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    const/16 v8, 0x10

    .line 66
    .line 67
    :goto_1
    or-int/2addr v6, v8

    .line 68
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-eqz v8, :cond_2

    .line 73
    .line 74
    const/16 v8, 0x100

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    const/16 v8, 0x80

    .line 78
    .line 79
    :goto_2
    or-int/2addr v6, v8

    .line 80
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v8

    .line 84
    if-eqz v8, :cond_3

    .line 85
    .line 86
    const/16 v8, 0x800

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_3
    const/16 v8, 0x400

    .line 90
    .line 91
    :goto_3
    or-int/2addr v6, v8

    .line 92
    invoke-virtual {v15, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_4

    .line 97
    .line 98
    const/16 v8, 0x4000

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_4
    const/16 v8, 0x2000

    .line 102
    .line 103
    :goto_4
    or-int/2addr v6, v8

    .line 104
    and-int/lit16 v8, v6, 0x2493

    .line 105
    .line 106
    const/16 v11, 0x2492

    .line 107
    .line 108
    if-ne v8, v11, :cond_6

    .line 109
    .line 110
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    if-nez v8, :cond_5

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_5
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_d

    .line 121
    .line 122
    :cond_6
    :goto_5
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 123
    .line 124
    const/high16 v11, 0x3f800000    # 1.0f

    .line 125
    .line 126
    invoke-static {v8, v11}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v12

    .line 130
    const v13, 0x7f060031

    .line 131
    .line 132
    .line 133
    invoke-static {v15, v13}, Lu1/a;->a(Lz0/n;I)J

    .line 134
    .line 135
    .line 136
    move-result-wide v13

    .line 137
    const/16 v16, 0x6

    .line 138
    .line 139
    sget-object v0, LV0/a0;->a:LV0/a0$a;

    .line 140
    .line 141
    invoke-static {v12, v13, v14, v0}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    sget-object v12, LS/e;->c:LS/e$l;

    .line 146
    .line 147
    sget-object v13, LO0/c$a;->m:LO0/e$a;

    .line 148
    .line 149
    const/4 v14, 0x0

    .line 150
    invoke-static {v12, v13, v15, v14}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 151
    .line 152
    .line 153
    move-result-object v12

    .line 154
    iget-wide v9, v15, Lz0/q;->T:J

    .line 155
    .line 156
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 157
    .line 158
    .line 159
    move-result v9

    .line 160
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    invoke-static {v0, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 169
    .line 170
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 174
    .line 175
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 176
    .line 177
    .line 178
    iget-boolean v7, v15, Lz0/q;->S:Z

    .line 179
    .line 180
    if-eqz v7, :cond_7

    .line 181
    .line 182
    invoke-virtual {v15, v13}, Lz0/q;->H(Loi/a;)V

    .line 183
    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_7
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 187
    .line 188
    .line 189
    :goto_6
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 190
    .line 191
    invoke-static {v12, v7, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 192
    .line 193
    .line 194
    sget-object v12, Lo1/g$a;->e:Lo1/g$a$e;

    .line 195
    .line 196
    invoke-static {v10, v12, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 204
    .line 205
    invoke-static {v15, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 206
    .line 207
    .line 208
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 209
    .line 210
    invoke-static {v15, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 211
    .line 212
    .line 213
    sget-object v14, Lo1/g$a;->d:Lo1/g$a$d;

    .line 214
    .line 215
    invoke-static {v0, v14, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 216
    .line 217
    .line 218
    instance-of v0, v1, Lcom/apple/android/music/social/viewmodel/b$d;

    .line 219
    .line 220
    and-int/lit8 v20, v6, 0x70

    .line 221
    .line 222
    shr-int/lit8 v11, v6, 0x6

    .line 223
    .line 224
    and-int/lit16 v11, v11, 0x380

    .line 225
    .line 226
    or-int v11, v20, v11

    .line 227
    .line 228
    invoke-static {v0, v2, v5, v15, v11}, Lcb/n0;->d(ZLoi/a;Loi/a;Lz0/n;I)V

    .line 229
    .line 230
    .line 231
    instance-of v11, v1, Lcom/apple/android/music/social/viewmodel/b$c;

    .line 232
    .line 233
    move/from16 v20, v11

    .line 234
    .line 235
    if-eqz v20, :cond_9

    .line 236
    .line 237
    const v0, -0x5a906bd6

    .line 238
    .line 239
    .line 240
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 241
    .line 242
    .line 243
    const/high16 v0, 0x3f800000    # 1.0f

    .line 244
    .line 245
    invoke-static {v8, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    sget-object v6, LO0/c$a;->e:LO0/e;

    .line 250
    .line 251
    const/4 v8, 0x0

    .line 252
    invoke-static {v6, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 253
    .line 254
    .line 255
    move-result-object v6

    .line 256
    move-object/from16 v19, v9

    .line 257
    .line 258
    iget-wide v8, v15, Lz0/q;->T:J

    .line 259
    .line 260
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 261
    .line 262
    .line 263
    move-result v8

    .line 264
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 265
    .line 266
    .line 267
    move-result-object v9

    .line 268
    invoke-static {v0, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 273
    .line 274
    .line 275
    iget-boolean v11, v15, Lz0/q;->S:Z

    .line 276
    .line 277
    if-eqz v11, :cond_8

    .line 278
    .line 279
    invoke-virtual {v15, v13}, Lz0/q;->H(Loi/a;)V

    .line 280
    .line 281
    .line 282
    goto :goto_7

    .line 283
    :cond_8
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 284
    .line 285
    .line 286
    :goto_7
    invoke-static {v6, v7, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 287
    .line 288
    .line 289
    invoke-static {v9, v12, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 290
    .line 291
    .line 292
    move-object/from16 v6, v19

    .line 293
    .line 294
    invoke-static {v8, v15, v10, v15, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 295
    .line 296
    .line 297
    invoke-static {v0, v14, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 298
    .line 299
    .line 300
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 301
    .line 302
    invoke-virtual {v15, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    check-cast v0, Lbc/a;

    .line 307
    .line 308
    iget-wide v8, v0, Lbc/a;->J:J

    .line 309
    .line 310
    const/4 v13, 0x0

    .line 311
    const/4 v14, 0x0

    .line 312
    const/4 v7, 0x0

    .line 313
    const/4 v10, 0x0

    .line 314
    const-wide/16 v11, 0x0

    .line 315
    .line 316
    const/16 v19, 0x0

    .line 317
    .line 318
    const/16 v16, 0x0

    .line 319
    .line 320
    const/16 v17, 0x3d

    .line 321
    .line 322
    move/from16 v0, v19

    .line 323
    .line 324
    const/4 v6, 0x1

    .line 325
    invoke-static/range {v7 .. v17}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 332
    .line 333
    .line 334
    goto/16 :goto_c

    .line 335
    .line 336
    :cond_9
    const/4 v7, 0x0

    .line 337
    const/4 v9, 0x1

    .line 338
    if-eqz v0, :cond_f

    .line 339
    .line 340
    const v0, -0x5a8c2d62

    .line 341
    .line 342
    .line 343
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 344
    .line 345
    .line 346
    const/high16 v0, 0x3f800000    # 1.0f

    .line 347
    .line 348
    invoke-static {v8, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    sget v8, Lcb/l;->a:F

    .line 353
    .line 354
    const/4 v8, 0x0

    .line 355
    invoke-static {v8, v9}, LS/O0;->a(FI)LS/T0;

    .line 356
    .line 357
    .line 358
    move-result-object v8

    .line 359
    const v10, -0x6e467d38

    .line 360
    .line 361
    .line 362
    invoke-virtual {v15, v10}, Lz0/q;->P(I)V

    .line 363
    .line 364
    .line 365
    and-int/lit8 v10, v6, 0xe

    .line 366
    .line 367
    const/4 v11, 0x4

    .line 368
    if-ne v10, v11, :cond_a

    .line 369
    .line 370
    move v14, v9

    .line 371
    goto :goto_8

    .line 372
    :cond_a
    move v14, v7

    .line 373
    :goto_8
    and-int/lit16 v10, v6, 0x380

    .line 374
    .line 375
    const/16 v11, 0x100

    .line 376
    .line 377
    if-ne v10, v11, :cond_b

    .line 378
    .line 379
    move v10, v9

    .line 380
    goto :goto_9

    .line 381
    :cond_b
    move v10, v7

    .line 382
    :goto_9
    or-int/2addr v10, v14

    .line 383
    and-int/lit16 v6, v6, 0x1c00

    .line 384
    .line 385
    const/16 v13, 0x800

    .line 386
    .line 387
    if-ne v6, v13, :cond_c

    .line 388
    .line 389
    move v14, v9

    .line 390
    goto :goto_a

    .line 391
    :cond_c
    move v14, v7

    .line 392
    :goto_a
    or-int v6, v10, v14

    .line 393
    .line 394
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v10

    .line 398
    if-nez v6, :cond_d

    .line 399
    .line 400
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 401
    .line 402
    if-ne v10, v6, :cond_e

    .line 403
    .line 404
    :cond_d
    new-instance v10, Lcb/h0;

    .line 405
    .line 406
    invoke-direct {v10, v1, v3, v4}, Lcb/h0;-><init>(Lcom/apple/android/music/social/viewmodel/b;Loi/l;Loi/l;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v15, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    :cond_e
    check-cast v10, Loi/l;

    .line 413
    .line 414
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    .line 415
    .line 416
    .line 417
    const/4 v13, 0x0

    .line 418
    const/4 v14, 0x0

    .line 419
    move/from16 v20, v9

    .line 420
    .line 421
    move-object v9, v8

    .line 422
    const/4 v8, 0x0

    .line 423
    move-object/from16 v16, v15

    .line 424
    .line 425
    move-object v15, v10

    .line 426
    const/4 v10, 0x0

    .line 427
    const/4 v11, 0x0

    .line 428
    const/4 v12, 0x0

    .line 429
    const/16 v17, 0x186

    .line 430
    .line 431
    const/16 v18, 0x1fa

    .line 432
    .line 433
    move v6, v7

    .line 434
    move-object v7, v0

    .line 435
    move v0, v6

    .line 436
    move/from16 v6, v20

    .line 437
    .line 438
    invoke-static/range {v7 .. v18}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 439
    .line 440
    .line 441
    move-object/from16 v15, v16

    .line 442
    .line 443
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 444
    .line 445
    .line 446
    goto :goto_c

    .line 447
    :cond_f
    move v0, v7

    .line 448
    move v6, v9

    .line 449
    instance-of v7, v1, Lcom/apple/android/music/social/viewmodel/b$a;

    .line 450
    .line 451
    if-nez v7, :cond_11

    .line 452
    .line 453
    instance-of v7, v1, Lcom/apple/android/music/social/viewmodel/b$b;

    .line 454
    .line 455
    if-eqz v7, :cond_10

    .line 456
    .line 457
    goto :goto_b

    .line 458
    :cond_10
    const v1, -0x6e46bd86

    .line 459
    .line 460
    .line 461
    invoke-static {v1, v15, v0}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    throw v0

    .line 466
    :cond_11
    :goto_b
    const v7, -0x5a8228bd

    .line 467
    .line 468
    .line 469
    invoke-virtual {v15, v7}, Lz0/q;->P(I)V

    .line 470
    .line 471
    .line 472
    const/high16 v7, 0x3f800000    # 1.0f

    .line 473
    .line 474
    invoke-static {v8, v7}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 475
    .line 476
    .line 477
    move-result-object v7

    .line 478
    move/from16 v8, v16

    .line 479
    .line 480
    invoke-static {v7, v15, v8}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 484
    .line 485
    .line 486
    :goto_c
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    .line 487
    .line 488
    .line 489
    :goto_d
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 490
    .line 491
    .line 492
    move-result-object v7

    .line 493
    if-eqz v7, :cond_12

    .line 494
    .line 495
    new-instance v0, Lcb/i0;

    .line 496
    .line 497
    move/from16 v6, p6

    .line 498
    .line 499
    invoke-direct/range {v0 .. v6}, Lcb/i0;-><init>(Lcom/apple/android/music/social/viewmodel/b;Loi/a;Loi/l;Loi/l;Loi/a;I)V

    .line 500
    .line 501
    .line 502
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 503
    .line 504
    :cond_12
    return-void
.end method
