.class public final Lv7/E;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LO0/i;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, LS/z1;

    .line 9
    .line 10
    const/16 v2, 0x8

    .line 11
    .line 12
    invoke-direct {v1, v2}, LS/z1;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lv7/E;->a:LO0/i;

    .line 20
    .line 21
    return-void
.end method

.method public static final a(LO0/i;Lv7/F;ZLH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;Lz0/n;I)V
    .locals 13

    .line 1
    const v0, 0x6d9a9d2a

    .line 2
    .line 3
    .line 4
    move-object/from16 v2, p9

    .line 5
    .line 6
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v6

    .line 10
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x4

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x2

    .line 19
    :goto_0
    or-int v2, p10, v2

    .line 20
    .line 21
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    const/16 v3, 0x20

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/16 v3, 0x10

    .line 31
    .line 32
    :goto_1
    or-int/2addr v2, v3

    .line 33
    invoke-virtual {v6, p2}, Lz0/q;->c(Z)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    const/16 v3, 0x100

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/16 v3, 0x80

    .line 43
    .line 44
    :goto_2
    or-int/2addr v2, v3

    .line 45
    move-object/from16 v5, p6

    .line 46
    .line 47
    invoke-virtual {v6, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    const/high16 v3, 0x100000

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    const/high16 v3, 0x80000

    .line 57
    .line 58
    :goto_3
    or-int/2addr v2, v3

    .line 59
    move-object/from16 v8, p7

    .line 60
    .line 61
    invoke-virtual {v6, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_4

    .line 66
    .line 67
    const/high16 v3, 0x800000

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_4
    const/high16 v3, 0x400000

    .line 71
    .line 72
    :goto_4
    or-int/2addr v2, v3

    .line 73
    move-object/from16 v7, p8

    .line 74
    .line 75
    invoke-virtual {v6, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_5

    .line 80
    .line 81
    const/high16 v3, 0x4000000

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_5
    const/high16 v3, 0x2000000

    .line 85
    .line 86
    :goto_5
    or-int/2addr v2, v3

    .line 87
    const v3, 0x2492493

    .line 88
    .line 89
    .line 90
    and-int/2addr v3, v2

    .line 91
    const v4, 0x2492492

    .line 92
    .line 93
    .line 94
    if-ne v3, v4, :cond_7

    .line 95
    .line 96
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-nez v3, :cond_6

    .line 101
    .line 102
    goto :goto_6

    .line 103
    :cond_6
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 104
    .line 105
    .line 106
    goto/16 :goto_7

    .line 107
    .line 108
    :cond_7
    :goto_6
    const/high16 v3, 0x380000

    .line 109
    .line 110
    const/4 v11, 0x0

    .line 111
    iget-object v4, p1, Lv7/F;->a:Lv7/G;

    .line 112
    .line 113
    const/high16 v9, 0x70000

    .line 114
    .line 115
    if-eqz p2, :cond_8

    .line 116
    .line 117
    sget-object v12, Lv7/G;->Compact:Lv7/G;

    .line 118
    .line 119
    if-ne v4, v12, :cond_8

    .line 120
    .line 121
    const v4, 0x227a4161

    .line 122
    .line 123
    .line 124
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 125
    .line 126
    .line 127
    and-int/lit8 v4, v2, 0x7e

    .line 128
    .line 129
    shr-int/lit8 v2, v2, 0x3

    .line 130
    .line 131
    or-int/lit16 v4, v4, 0x6d80

    .line 132
    .line 133
    and-int/2addr v9, v2

    .line 134
    or-int/2addr v4, v9

    .line 135
    and-int/2addr v3, v2

    .line 136
    or-int/2addr v3, v4

    .line 137
    const/high16 v4, 0x1c00000

    .line 138
    .line 139
    and-int/2addr v2, v4

    .line 140
    or-int v9, v3, v2

    .line 141
    .line 142
    move-object v0, v8

    .line 143
    move-object v8, v6

    .line 144
    move-object v6, v0

    .line 145
    move-object v0, p0

    .line 146
    move-object v1, p1

    .line 147
    move-object/from16 v2, p3

    .line 148
    .line 149
    move-object/from16 v3, p4

    .line 150
    .line 151
    move-object/from16 v4, p5

    .line 152
    .line 153
    invoke-static/range {v0 .. v9}, Lv7/E;->i(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;Lz0/n;I)V

    .line 154
    .line 155
    .line 156
    move-object v6, v8

    .line 157
    invoke-virtual {v6, v11}, Lz0/q;->Y(Z)V

    .line 158
    .line 159
    .line 160
    goto :goto_7

    .line 161
    :cond_8
    sget-object v0, Lv7/G;->Compact:Lv7/G;

    .line 162
    .line 163
    if-ne v4, v0, :cond_9

    .line 164
    .line 165
    const v0, 0x227a7f26

    .line 166
    .line 167
    .line 168
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 169
    .line 170
    .line 171
    and-int/lit8 v0, v2, 0x7e

    .line 172
    .line 173
    or-int/lit16 v0, v0, 0x6d80

    .line 174
    .line 175
    shr-int/lit8 v1, v2, 0x6

    .line 176
    .line 177
    and-int v2, v1, v9

    .line 178
    .line 179
    or-int/2addr v0, v2

    .line 180
    and-int/2addr v1, v3

    .line 181
    or-int v8, v0, v1

    .line 182
    .line 183
    move-object v0, p0

    .line 184
    move-object v1, p1

    .line 185
    move-object/from16 v2, p3

    .line 186
    .line 187
    move-object/from16 v3, p4

    .line 188
    .line 189
    move-object/from16 v4, p5

    .line 190
    .line 191
    move-object/from16 v5, p7

    .line 192
    .line 193
    move-object v7, v6

    .line 194
    move-object/from16 v6, p8

    .line 195
    .line 196
    invoke-static/range {v0 .. v8}, Lv7/E;->g(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;Lz0/n;I)V

    .line 197
    .line 198
    .line 199
    move-object v6, v7

    .line 200
    invoke-virtual {v6, v11}, Lz0/q;->Y(Z)V

    .line 201
    .line 202
    .line 203
    goto :goto_7

    .line 204
    :cond_9
    sget-object v0, Lv7/G;->Wide:Lv7/G;

    .line 205
    .line 206
    if-ne v4, v0, :cond_a

    .line 207
    .line 208
    const v0, 0x227ab520

    .line 209
    .line 210
    .line 211
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 212
    .line 213
    .line 214
    and-int/lit8 v0, v2, 0x7e

    .line 215
    .line 216
    or-int/lit16 v0, v0, 0x6d80

    .line 217
    .line 218
    shr-int/lit8 v1, v2, 0x6

    .line 219
    .line 220
    and-int/2addr v1, v9

    .line 221
    or-int v7, v0, v1

    .line 222
    .line 223
    move-object v0, p0

    .line 224
    move-object v1, p1

    .line 225
    move-object/from16 v2, p3

    .line 226
    .line 227
    move-object/from16 v3, p4

    .line 228
    .line 229
    move-object/from16 v4, p5

    .line 230
    .line 231
    move-object/from16 v5, p7

    .line 232
    .line 233
    invoke-static/range {v0 .. v7}, Lv7/E;->j(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;Lz0/n;I)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v6, v11}, Lz0/q;->Y(Z)V

    .line 237
    .line 238
    .line 239
    goto :goto_7

    .line 240
    :cond_a
    const v0, 0x2ce03b81

    .line 241
    .line 242
    .line 243
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v6, v11}, Lz0/q;->Y(Z)V

    .line 247
    .line 248
    .line 249
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 250
    .line 251
    .line 252
    move-result-object v11

    .line 253
    if-eqz v11, :cond_b

    .line 254
    .line 255
    new-instance v0, Lv7/y;

    .line 256
    .line 257
    move-object v1, p0

    .line 258
    move-object v2, p1

    .line 259
    move v3, p2

    .line 260
    move-object/from16 v4, p3

    .line 261
    .line 262
    move-object/from16 v5, p4

    .line 263
    .line 264
    move-object/from16 v6, p5

    .line 265
    .line 266
    move-object/from16 v7, p6

    .line 267
    .line 268
    move-object/from16 v8, p7

    .line 269
    .line 270
    move-object/from16 v9, p8

    .line 271
    .line 272
    move/from16 v10, p10

    .line 273
    .line 274
    invoke-direct/range {v0 .. v10}, Lv7/y;-><init>(LO0/i;Lv7/F;ZLH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;I)V

    .line 275
    .line 276
    .line 277
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 278
    .line 279
    :cond_b
    return-void
.end method

.method public static final b(LO0/i;Lz1/c;Lv7/F;Lcom/apple/android/music/collection2/fragment/c;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    const v0, -0x55aa953d

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p4

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v15

    .line 12
    or-int/lit8 v0, p5, 0x6

    .line 13
    .line 14
    move-object/from16 v2, p1

    .line 15
    .line 16
    invoke-virtual {v15, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    const/16 v1, 0x20

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v1, 0x10

    .line 26
    .line 27
    :goto_0
    or-int/2addr v0, v1

    .line 28
    invoke-virtual {v15, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const/16 v1, 0x100

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v1, 0x80

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v1

    .line 40
    and-int/lit16 v1, v0, 0x2493

    .line 41
    .line 42
    const/16 v4, 0x2492

    .line 43
    .line 44
    if-ne v1, v4, :cond_3

    .line 45
    .line 46
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    move-object/from16 v1, p0

    .line 57
    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :cond_3
    :goto_2
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 61
    .line 62
    invoke-static {v15}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    iget-object v5, v4, LRb/b;->d:Lm7/d$a;

    .line 67
    .line 68
    iget v6, v5, Lm7/d$a;->b:I

    .line 69
    .line 70
    invoke-static {v6}, LF3/m;->c(I)J

    .line 71
    .line 72
    .line 73
    move-result-wide v6

    .line 74
    iget v5, v5, Lm7/d$a;->a:I

    .line 75
    .line 76
    invoke-static {v5}, LF3/m;->c(I)J

    .line 77
    .line 78
    .line 79
    move-result-wide v8

    .line 80
    sget-object v5, LS/e;->c:LS/e$l;

    .line 81
    .line 82
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 83
    .line 84
    const/4 v11, 0x0

    .line 85
    invoke-static {v5, v10, v15, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    iget-wide v12, v15, Lz0/q;->T:J

    .line 90
    .line 91
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 96
    .line 97
    .line 98
    move-result-object v12

    .line 99
    invoke-static {v1, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 100
    .line 101
    .line 102
    move-result-object v13

    .line 103
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 104
    .line 105
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 109
    .line 110
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 111
    .line 112
    .line 113
    iget-boolean v11, v15, Lz0/q;->S:Z

    .line 114
    .line 115
    if-eqz v11, :cond_4

    .line 116
    .line 117
    invoke-virtual {v15, v14}, Lz0/q;->H(Loi/a;)V

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_4
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 122
    .line 123
    .line 124
    :goto_3
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 125
    .line 126
    invoke-static {v5, v11, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 127
    .line 128
    .line 129
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 130
    .line 131
    invoke-static {v12, v5, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 139
    .line 140
    invoke-static {v15, v5, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 141
    .line 142
    .line 143
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 144
    .line 145
    invoke-static {v15, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 146
    .line 147
    .line 148
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 149
    .line 150
    invoke-static {v13, v5, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 151
    .line 152
    .line 153
    iget-object v5, v3, Lv7/F;->h:Lv7/H;

    .line 154
    .line 155
    iget v10, v5, Lv7/H;->e:F

    .line 156
    .line 157
    invoke-static {v1, v10}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 158
    .line 159
    .line 160
    move-result-object v10

    .line 161
    invoke-static {v10, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 162
    .line 163
    .line 164
    const v10, -0x28eb6a35

    .line 165
    .line 166
    .line 167
    invoke-virtual {v15, v10}, Lz0/q;->P(I)V

    .line 168
    .line 169
    .line 170
    sget-object v10, LRb/n;->e:Lz0/E1;

    .line 171
    .line 172
    invoke-virtual {v15, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v10

    .line 176
    check-cast v10, Lbc/g;

    .line 177
    .line 178
    iget-object v10, v10, Lbc/g;->t:Lg8/a;

    .line 179
    .line 180
    invoke-virtual {v10, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 181
    .line 182
    .line 183
    move-result-object v13

    .line 184
    and-int/lit8 v0, v0, 0x70

    .line 185
    .line 186
    const/high16 v10, 0xc30000

    .line 187
    .line 188
    or-int v16, v0, v10

    .line 189
    .line 190
    iget-wide v10, v4, LRb/b;->b:J

    .line 191
    .line 192
    const/4 v12, 0x2

    .line 193
    const/4 v4, 0x0

    .line 194
    const/16 v17, 0x1

    .line 195
    .line 196
    move-object v0, v5

    .line 197
    move-object v5, v2

    .line 198
    move-object v2, v0

    .line 199
    move-object/from16 v14, p3

    .line 200
    .line 201
    const/4 v0, 0x0

    .line 202
    invoke-static/range {v4 .. v17}, LSb/W0;->a(LO0/i;Lz1/c;JJJILz1/X;Loi/a;Lz0/n;II)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 206
    .line 207
    .line 208
    const v4, 0x7a8d39df

    .line 209
    .line 210
    .line 211
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 212
    .line 213
    .line 214
    iget-object v4, v3, Lv7/F;->a:Lv7/G;

    .line 215
    .line 216
    sget-object v5, Lv7/G;->Wide:Lv7/G;

    .line 217
    .line 218
    if-ne v4, v5, :cond_5

    .line 219
    .line 220
    iget v2, v2, Lv7/H;->f:F

    .line 221
    .line 222
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-static {v2, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 227
    .line 228
    .line 229
    :cond_5
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 230
    .line 231
    .line 232
    const/4 v0, 0x1

    .line 233
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 234
    .line 235
    .line 236
    :goto_4
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    if-eqz v7, :cond_6

    .line 241
    .line 242
    new-instance v0, Lcom/apple/android/music/library3/J;

    .line 243
    .line 244
    const/4 v6, 0x1

    .line 245
    move-object/from16 v2, p1

    .line 246
    .line 247
    move-object/from16 v4, p3

    .line 248
    .line 249
    move/from16 v5, p5

    .line 250
    .line 251
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library3/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/a;II)V

    .line 252
    .line 253
    .line 254
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 255
    .line 256
    :cond_6
    return-void
.end method

.method public static final c(Lv7/F;LO0/i;Lz0/n;II)V
    .locals 14

    .line 1
    move/from16 v0, p3

    .line 2
    .line 3
    move/from16 v1, p4

    .line 4
    .line 5
    const v2, 0x23ca728d

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    and-int/lit8 v2, v0, 0x6

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v7, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v0

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v0

    .line 30
    :goto_1
    and-int/lit8 v3, v1, 0x2

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    or-int/lit8 v2, v2, 0x30

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_2
    and-int/lit8 v4, v0, 0x30

    .line 38
    .line 39
    if-nez v4, :cond_4

    .line 40
    .line 41
    invoke-virtual {v7, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_3

    .line 46
    .line 47
    const/16 v4, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    const/16 v4, 0x10

    .line 51
    .line 52
    :goto_2
    or-int/2addr v2, v4

    .line 53
    :cond_4
    :goto_3
    and-int/lit8 v2, v2, 0x13

    .line 54
    .line 55
    const/16 v4, 0x12

    .line 56
    .line 57
    if-ne v2, v4, :cond_6

    .line 58
    .line 59
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_5

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_5
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 67
    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_6
    :goto_4
    if-eqz v3, :cond_7

    .line 71
    .line 72
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 73
    .line 74
    :cond_7
    move-object v8, p1

    .line 75
    iget-object p1, p0, Lv7/F;->m:Lv7/u;

    .line 76
    .line 77
    const/4 v11, 0x0

    .line 78
    const/4 v12, 0x0

    .line 79
    const/4 v9, 0x0

    .line 80
    iget v10, p1, Lv7/u;->b:F

    .line 81
    .line 82
    const/16 v13, 0xd

    .line 83
    .line 84
    invoke-static/range {v8 .. v13}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    move-object v10, v8

    .line 89
    const/high16 v3, 0x3f800000    # 1.0f

    .line 90
    .line 91
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-static {v7}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    iget-object v2, v2, LRb/b;->d:Lm7/d$a;

    .line 100
    .line 101
    iget v2, v2, Lm7/d$a;->j:I

    .line 102
    .line 103
    invoke-static {v2}, LF3/m;->c(I)J

    .line 104
    .line 105
    .line 106
    move-result-wide v5

    .line 107
    const/4 v9, 0x0

    .line 108
    iget v4, p1, Lv7/u;->a:F

    .line 109
    .line 110
    const/4 v8, 0x0

    .line 111
    invoke-static/range {v3 .. v9}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 112
    .line 113
    .line 114
    move-object p1, v10

    .line 115
    :goto_5
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    if-eqz v2, :cond_8

    .line 120
    .line 121
    new-instance v3, Lv7/x;

    .line 122
    .line 123
    invoke-direct {v3, p0, p1, v0, v1}, Lv7/x;-><init>(Lv7/F;LO0/i;II)V

    .line 124
    .line 125
    .line 126
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 127
    .line 128
    :cond_8
    return-void
.end method

.method public static final d(Lv7/F;LB7/c;LB7/f;LH0/h;Lz0/n;I)V
    .locals 9

    .line 1
    const-string v0, "callbacks"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "metadata"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x28bb0dc0

    .line 12
    .line 13
    .line 14
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p4

    .line 22
    if-eqz p4, :cond_0

    .line 23
    .line 24
    const/4 p4, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p4, 0x2

    .line 27
    :goto_0
    or-int/2addr p4, p5

    .line 28
    invoke-virtual {v6, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const/16 v0, 0x100

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v0, 0x80

    .line 38
    .line 39
    :goto_1
    or-int/2addr p4, v0

    .line 40
    and-int/lit16 p4, p4, 0x493

    .line 41
    .line 42
    const/16 v0, 0x492

    .line 43
    .line 44
    if-ne p4, v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result p4

    .line 50
    if-nez p4, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_3
    :goto_2
    iget-object p4, p0, Lv7/F;->i:Lv7/J;

    .line 58
    .line 59
    iget-object v2, p4, Lv7/J;->a:Lz1/X;

    .line 60
    .line 61
    iget-object v1, p2, LB7/f;->a:Ljava/lang/String;

    .line 62
    .line 63
    iget-boolean v4, p2, LB7/f;->d:Z

    .line 64
    .line 65
    iget-boolean v5, p2, LB7/f;->e:Z

    .line 66
    .line 67
    iget-boolean v3, p2, LB7/f;->c:Z

    .line 68
    .line 69
    const/4 v7, 0x0

    .line 70
    invoke-static/range {v1 .. v7}, Lv7/E;->f(Ljava/lang/String;Lz1/X;ZZZLz0/n;I)V

    .line 71
    .line 72
    .line 73
    sget-object p4, LO0/i$a;->a:LO0/i$a;

    .line 74
    .line 75
    iget-object v0, p0, Lv7/F;->h:Lv7/H;

    .line 76
    .line 77
    iget v1, v0, Lv7/H;->c:F

    .line 78
    .line 79
    invoke-static {p4, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-static {v1, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 84
    .line 85
    .line 86
    iget-object v1, p2, LB7/f;->b:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v5, p0, Lv7/F;->j:Lv7/I;

    .line 89
    .line 90
    move-object v7, v6

    .line 91
    iget-object v6, p1, LB7/c;->a:LAa/f;

    .line 92
    .line 93
    iget-boolean v2, p2, LB7/f;->e:Z

    .line 94
    .line 95
    const-wide/16 v3, 0x0

    .line 96
    .line 97
    const/4 v8, 0x0

    .line 98
    invoke-static/range {v1 .. v8}, Lv7/E;->e(Ljava/lang/String;ZJLv7/I;LAa/f;Lz0/n;I)V

    .line 99
    .line 100
    .line 101
    move-object v6, v7

    .line 102
    if-nez p3, :cond_4

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_4
    iget v0, v0, Lv7/H;->d:F

    .line 106
    .line 107
    invoke-static {p4, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 108
    .line 109
    .line 110
    move-result-object p4

    .line 111
    invoke-static {p4, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 112
    .line 113
    .line 114
    const/4 p4, 0x0

    .line 115
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object p4

    .line 119
    invoke-virtual {p3, v6, p4}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    :goto_3
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 123
    .line 124
    .line 125
    move-result-object p4

    .line 126
    if-eqz p4, :cond_5

    .line 127
    .line 128
    new-instance v0, Lk8/i2;

    .line 129
    .line 130
    const/4 v6, 0x1

    .line 131
    move-object v1, p0

    .line 132
    move-object v2, p1

    .line 133
    move-object v3, p2

    .line 134
    move-object v4, p3

    .line 135
    move v5, p5

    .line 136
    invoke-direct/range {v0 .. v6}, Lk8/i2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lai/f;II)V

    .line 137
    .line 138
    .line 139
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    .line 140
    .line 141
    :cond_5
    return-void
.end method

.method public static final e(Ljava/lang/String;ZJLv7/I;LAa/f;Lz0/n;I)V
    .locals 13

    .line 1
    const v0, -0xafd8cf5

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p6

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    invoke-virtual {v4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x4

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x2

    .line 19
    :goto_0
    or-int v0, p7, v0

    .line 20
    .line 21
    invoke-virtual {v4, p1}, Lz0/q;->c(Z)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const/16 v1, 0x20

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/16 v1, 0x10

    .line 31
    .line 32
    :goto_1
    or-int/2addr v0, v1

    .line 33
    or-int/lit16 v0, v0, 0x80

    .line 34
    .line 35
    move-object/from16 v10, p4

    .line 36
    .line 37
    invoke-virtual {v4, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    const/16 v1, 0x800

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v1, 0x400

    .line 47
    .line 48
    :goto_2
    or-int/2addr v0, v1

    .line 49
    move-object/from16 v11, p5

    .line 50
    .line 51
    invoke-virtual {v4, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    const/16 v1, 0x4000

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    const/16 v1, 0x2000

    .line 61
    .line 62
    :goto_3
    or-int/2addr v0, v1

    .line 63
    and-int/lit16 v0, v0, 0x2493

    .line 64
    .line 65
    const/16 v1, 0x2492

    .line 66
    .line 67
    if-ne v0, v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_4

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 77
    .line 78
    .line 79
    move-wide v8, p2

    .line 80
    goto :goto_7

    .line 81
    :cond_5
    :goto_4
    invoke-virtual {v4}, Lz0/q;->z0()V

    .line 82
    .line 83
    .line 84
    and-int/lit8 v0, p7, 0x1

    .line 85
    .line 86
    if-eqz v0, :cond_7

    .line 87
    .line 88
    invoke-virtual {v4}, Lz0/q;->g0()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_6
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 96
    .line 97
    .line 98
    move-wide v8, p2

    .line 99
    goto :goto_6

    .line 100
    :cond_7
    :goto_5
    invoke-static {v4}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iget-object v0, v0, LRb/b;->d:Lm7/d$a;

    .line 105
    .line 106
    iget v0, v0, Lm7/d$a;->a:I

    .line 107
    .line 108
    invoke-static {v0}, LF3/m;->c(I)J

    .line 109
    .line 110
    .line 111
    move-result-wide v0

    .line 112
    move-wide v8, v0

    .line 113
    :goto_6
    invoke-virtual {v4}, Lz0/q;->Z()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_8

    .line 121
    .line 122
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    if-eqz v0, :cond_9

    .line 127
    .line 128
    new-instance v5, Lv7/A;

    .line 129
    .line 130
    move-object v6, p0

    .line 131
    move v7, p1

    .line 132
    move/from16 v12, p7

    .line 133
    .line 134
    invoke-direct/range {v5 .. v12}, Lv7/A;-><init>(Ljava/lang/String;ZJLv7/I;LAa/f;I)V

    .line 135
    .line 136
    .line 137
    iput-object v5, v0, Lz0/S0;->d:Loi/p;

    .line 138
    .line 139
    return-void

    .line 140
    :cond_8
    new-instance v5, Lv7/D;

    .line 141
    .line 142
    move-object v6, p0

    .line 143
    move-object/from16 v7, p4

    .line 144
    .line 145
    move-wide v10, v8

    .line 146
    move v8, p1

    .line 147
    move-object/from16 v9, p5

    .line 148
    .line 149
    invoke-direct/range {v5 .. v11}, Lv7/D;-><init>(Ljava/lang/String;Lv7/I;ZLAa/f;J)V

    .line 150
    .line 151
    .line 152
    move-wide v8, v10

    .line 153
    const v0, 0x78a9a661

    .line 154
    .line 155
    .line 156
    const/4 v1, 0x1

    .line 157
    invoke-static {v0, v1, v5, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    const/4 v1, 0x0

    .line 162
    const/4 v2, 0x0

    .line 163
    const/16 v5, 0xc00

    .line 164
    .line 165
    const/4 v6, 0x7

    .line 166
    invoke-static/range {v1 .. v6}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 167
    .line 168
    .line 169
    :goto_7
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    if-eqz v0, :cond_9

    .line 174
    .line 175
    new-instance v5, Lv7/B;

    .line 176
    .line 177
    move-object v6, p0

    .line 178
    move v7, p1

    .line 179
    move-object/from16 v10, p4

    .line 180
    .line 181
    move-object/from16 v11, p5

    .line 182
    .line 183
    move/from16 v12, p7

    .line 184
    .line 185
    invoke-direct/range {v5 .. v12}, Lv7/B;-><init>(Ljava/lang/String;ZJLv7/I;LAa/f;I)V

    .line 186
    .line 187
    .line 188
    iput-object v5, v0, Lz0/S0;->d:Loi/p;

    .line 189
    .line 190
    :cond_9
    return-void
.end method

.method public static final f(Ljava/lang/String;Lz1/X;ZZZLz0/n;I)V
    .locals 23

    .line 1
    move/from16 v5, p4

    .line 2
    .line 3
    const v0, -0x22b00dfc

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p5

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    const/4 v2, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x2

    .line 23
    :goto_0
    or-int v2, p6, v2

    .line 24
    .line 25
    move-object/from16 v8, p1

    .line 26
    .line 27
    invoke-virtual {v0, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    const/16 v3, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v3, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v2, v3

    .line 39
    const/4 v9, 0x2

    .line 40
    invoke-virtual {v0, v9}, Lz0/q;->e(I)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    const/16 v3, 0x100

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v3, 0x80

    .line 50
    .line 51
    :goto_2
    or-int/2addr v2, v3

    .line 52
    move/from16 v3, p2

    .line 53
    .line 54
    invoke-virtual {v0, v3}, Lz0/q;->c(Z)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    const/16 v4, 0x800

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v4, 0x400

    .line 64
    .line 65
    :goto_3
    or-int/2addr v2, v4

    .line 66
    move/from16 v4, p3

    .line 67
    .line 68
    invoke-virtual {v0, v4}, Lz0/q;->c(Z)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_4

    .line 73
    .line 74
    const/16 v6, 0x4000

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/16 v6, 0x2000

    .line 78
    .line 79
    :goto_4
    or-int/2addr v2, v6

    .line 80
    invoke-virtual {v0, v5}, Lz0/q;->c(Z)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_5

    .line 85
    .line 86
    const/high16 v6, 0x20000

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_5
    const/high16 v6, 0x10000

    .line 90
    .line 91
    :goto_5
    or-int/2addr v2, v6

    .line 92
    const v6, 0x12493

    .line 93
    .line 94
    .line 95
    and-int/2addr v6, v2

    .line 96
    const v7, 0x12492

    .line 97
    .line 98
    .line 99
    if-ne v6, v7, :cond_7

    .line 100
    .line 101
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-nez v6, :cond_6

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_6
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 109
    .line 110
    .line 111
    move-object/from16 v20, v0

    .line 112
    .line 113
    goto :goto_7

    .line 114
    :cond_7
    :goto_6
    invoke-static {v0}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    iget-object v6, v6, LRb/b;->d:Lm7/d$a;

    .line 119
    .line 120
    iget v7, v6, Lm7/d$a;->a:I

    .line 121
    .line 122
    invoke-static {v7}, LF3/m;->c(I)J

    .line 123
    .line 124
    .line 125
    move-result-wide v11

    .line 126
    iget v6, v6, Lm7/d$a;->b:I

    .line 127
    .line 128
    invoke-static {v6}, LF3/m;->c(I)J

    .line 129
    .line 130
    .line 131
    move-result-wide v13

    .line 132
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 133
    .line 134
    const-string v7, "com.apple.android.music:id/collection_header_title"

    .line 135
    .line 136
    invoke-static {v6, v7, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    if-eqz v5, :cond_8

    .line 141
    .line 142
    sget-object v7, Lv7/E;->a:LO0/i;

    .line 143
    .line 144
    invoke-interface {v6, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    :cond_8
    shl-int/lit8 v7, v2, 0x3

    .line 149
    .line 150
    and-int/lit16 v7, v7, 0x1ff0

    .line 151
    .line 152
    shl-int/lit8 v2, v2, 0xf

    .line 153
    .line 154
    const/high16 v10, 0xe000000

    .line 155
    .line 156
    and-int/2addr v10, v2

    .line 157
    or-int/2addr v7, v10

    .line 158
    const/high16 v10, 0x70000000

    .line 159
    .line 160
    and-int/2addr v2, v10

    .line 161
    or-int v21, v7, v2

    .line 162
    .line 163
    const/4 v10, 0x0

    .line 164
    const/16 v19, 0x0

    .line 165
    .line 166
    const/16 v22, 0x410

    .line 167
    .line 168
    move-wide v15, v13

    .line 169
    move-object/from16 v20, v0

    .line 170
    .line 171
    move-object v7, v1

    .line 172
    move/from16 v17, v3

    .line 173
    .line 174
    move/from16 v18, v4

    .line 175
    .line 176
    invoke-static/range {v6 .. v22}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    .line 177
    .line 178
    .line 179
    :goto_7
    invoke-virtual/range {v20 .. v20}, Lz0/q;->a0()Lz0/S0;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    if-eqz v7, :cond_9

    .line 184
    .line 185
    new-instance v0, Lv7/v;

    .line 186
    .line 187
    move-object/from16 v1, p0

    .line 188
    .line 189
    move-object/from16 v2, p1

    .line 190
    .line 191
    move/from16 v3, p2

    .line 192
    .line 193
    move/from16 v4, p3

    .line 194
    .line 195
    move/from16 v6, p6

    .line 196
    .line 197
    invoke-direct/range {v0 .. v6}, Lv7/v;-><init>(Ljava/lang/String;Lz1/X;ZZZI)V

    .line 198
    .line 199
    .line 200
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 201
    .line 202
    :cond_9
    return-void
.end method

.method public static final g(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p4

    .line 6
    .line 7
    move-object/from16 v0, p5

    .line 8
    .line 9
    move/from16 v9, p8

    .line 10
    .line 11
    const v4, 0x4895951a

    .line 12
    .line 13
    .line 14
    move-object/from16 v5, p7

    .line 15
    .line 16
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    and-int/lit8 v4, v9, 0x6

    .line 21
    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v4, 0x2

    .line 33
    :goto_0
    or-int/2addr v4, v9

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v4, v9

    .line 36
    :goto_1
    and-int/lit8 v5, v9, 0x30

    .line 37
    .line 38
    if-nez v5, :cond_3

    .line 39
    .line 40
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    const/16 v5, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v4, v5

    .line 52
    :cond_3
    and-int/lit16 v5, v9, 0x180

    .line 53
    .line 54
    move-object/from16 v11, p2

    .line 55
    .line 56
    if-nez v5, :cond_5

    .line 57
    .line 58
    invoke-virtual {v7, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_4

    .line 63
    .line 64
    const/16 v5, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v5, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v4, v5

    .line 70
    :cond_5
    and-int/lit16 v5, v9, 0xc00

    .line 71
    .line 72
    move-object/from16 v12, p3

    .line 73
    .line 74
    if-nez v5, :cond_7

    .line 75
    .line 76
    invoke-virtual {v7, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-eqz v5, :cond_6

    .line 81
    .line 82
    const/16 v5, 0x800

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_6
    const/16 v5, 0x400

    .line 86
    .line 87
    :goto_4
    or-int/2addr v4, v5

    .line 88
    :cond_7
    and-int/lit16 v5, v9, 0x6000

    .line 89
    .line 90
    if-nez v5, :cond_9

    .line 91
    .line 92
    invoke-virtual {v7, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-eqz v5, :cond_8

    .line 97
    .line 98
    const/16 v5, 0x4000

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_8
    const/16 v5, 0x2000

    .line 102
    .line 103
    :goto_5
    or-int/2addr v4, v5

    .line 104
    :cond_9
    const/high16 v5, 0x30000

    .line 105
    .line 106
    and-int/2addr v5, v9

    .line 107
    if-nez v5, :cond_b

    .line 108
    .line 109
    invoke-virtual {v7, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-eqz v5, :cond_a

    .line 114
    .line 115
    const/high16 v5, 0x20000

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_a
    const/high16 v5, 0x10000

    .line 119
    .line 120
    :goto_6
    or-int/2addr v4, v5

    .line 121
    :cond_b
    const/high16 v5, 0x180000

    .line 122
    .line 123
    and-int/2addr v5, v9

    .line 124
    move-object/from16 v6, p6

    .line 125
    .line 126
    if-nez v5, :cond_d

    .line 127
    .line 128
    invoke-virtual {v7, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_c

    .line 133
    .line 134
    const/high16 v5, 0x100000

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_c
    const/high16 v5, 0x80000

    .line 138
    .line 139
    :goto_7
    or-int/2addr v4, v5

    .line 140
    :cond_d
    move v13, v4

    .line 141
    const v4, 0x92493

    .line 142
    .line 143
    .line 144
    and-int/2addr v4, v13

    .line 145
    const v5, 0x92492

    .line 146
    .line 147
    .line 148
    if-ne v4, v5, :cond_f

    .line 149
    .line 150
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-nez v4, :cond_e

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_e
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 158
    .line 159
    .line 160
    move-object v6, v0

    .line 161
    goto/16 :goto_d

    .line 162
    .line 163
    :cond_f
    :goto_8
    const/4 v14, 0x0

    .line 164
    const/4 v15, 0x3

    .line 165
    invoke-static {v1, v14, v15}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    sget-object v5, LS/e;->c:LS/e$l;

    .line 170
    .line 171
    sget-object v8, LO0/c$a;->m:LO0/e$a;

    .line 172
    .line 173
    const/4 v10, 0x6

    .line 174
    invoke-static {v5, v8, v7, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 175
    .line 176
    .line 177
    move-result-object v14

    .line 178
    move/from16 v16, v10

    .line 179
    .line 180
    iget-wide v10, v7, Lz0/q;->T:J

    .line 181
    .line 182
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 187
    .line 188
    .line 189
    move-result-object v11

    .line 190
    invoke-static {v4, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 195
    .line 196
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 200
    .line 201
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 202
    .line 203
    .line 204
    iget-boolean v1, v7, Lz0/q;->S:Z

    .line 205
    .line 206
    if-eqz v1, :cond_10

    .line 207
    .line 208
    invoke-virtual {v7, v15}, Lz0/q;->H(Loi/a;)V

    .line 209
    .line 210
    .line 211
    goto :goto_9

    .line 212
    :cond_10
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 213
    .line 214
    .line 215
    :goto_9
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 216
    .line 217
    invoke-static {v14, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 218
    .line 219
    .line 220
    sget-object v14, Lo1/g$a;->e:Lo1/g$a$e;

    .line 221
    .line 222
    invoke-static {v11, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 223
    .line 224
    .line 225
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 226
    .line 227
    .line 228
    move-result-object v10

    .line 229
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 230
    .line 231
    invoke-static {v7, v10, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 232
    .line 233
    .line 234
    sget-object v10, Lo1/g$a;->h:Lo1/g$a$a;

    .line 235
    .line 236
    invoke-static {v7, v10}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 237
    .line 238
    .line 239
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 240
    .line 241
    invoke-static {v4, v9, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 242
    .line 243
    .line 244
    const v4, 0x1216a1b6

    .line 245
    .line 246
    .line 247
    invoke-virtual {v7, v4}, Lz0/q;->P(I)V

    .line 248
    .line 249
    .line 250
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 251
    .line 252
    const/high16 v12, 0x3f800000    # 1.0f

    .line 253
    .line 254
    if-eqz v3, :cond_11

    .line 255
    .line 256
    invoke-static {v4, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    move-object/from16 v18, v4

    .line 261
    .line 262
    const/4 v4, 0x3

    .line 263
    const/4 v12, 0x0

    .line 264
    invoke-static {v3, v12, v4}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    move-object v4, v5

    .line 269
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 270
    .line 271
    shr-int/lit8 v12, v13, 0xc

    .line 272
    .line 273
    and-int/lit16 v12, v12, 0x380

    .line 274
    .line 275
    or-int/lit8 v12, v12, 0x36

    .line 276
    .line 277
    move-object/from16 v19, v3

    .line 278
    .line 279
    shr-int/lit8 v3, v13, 0x3

    .line 280
    .line 281
    and-int/lit16 v3, v3, 0x1c00

    .line 282
    .line 283
    or-int/2addr v3, v12

    .line 284
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    move-object/from16 v0, v18

    .line 289
    .line 290
    move/from16 v18, v13

    .line 291
    .line 292
    move-object v13, v0

    .line 293
    move-object v12, v4

    .line 294
    move-object v0, v8

    .line 295
    move-object/from16 v4, v19

    .line 296
    .line 297
    move-object v8, v3

    .line 298
    move-object/from16 v3, p4

    .line 299
    .line 300
    invoke-virtual/range {v3 .. v8}, LH0/h;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    goto :goto_a

    .line 304
    :cond_11
    move-object v12, v5

    .line 305
    move-object v0, v8

    .line 306
    move/from16 v18, v13

    .line 307
    .line 308
    move-object v13, v4

    .line 309
    :goto_a
    const/4 v8, 0x0

    .line 310
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 311
    .line 312
    .line 313
    const/high16 v3, 0x3f800000    # 1.0f

    .line 314
    .line 315
    invoke-static {v13, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    iget v3, v2, Lv7/F;->e:F

    .line 320
    .line 321
    const/4 v5, 0x0

    .line 322
    const/4 v6, 0x2

    .line 323
    invoke-static {v4, v3, v5, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    invoke-static {v12, v0, v7, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    iget-wide v4, v7, Lz0/q;->T:J

    .line 332
    .line 333
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 338
    .line 339
    .line 340
    move-result-object v5

    .line 341
    invoke-static {v3, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 346
    .line 347
    .line 348
    iget-boolean v6, v7, Lz0/q;->S:Z

    .line 349
    .line 350
    if-eqz v6, :cond_12

    .line 351
    .line 352
    invoke-virtual {v7, v15}, Lz0/q;->H(Loi/a;)V

    .line 353
    .line 354
    .line 355
    goto :goto_b

    .line 356
    :cond_12
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 357
    .line 358
    .line 359
    :goto_b
    invoke-static {v0, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 360
    .line 361
    .line 362
    invoke-static {v5, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 363
    .line 364
    .line 365
    invoke-static {v4, v7, v11, v7, v10}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 366
    .line 367
    .line 368
    invoke-static {v3, v9, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 369
    .line 370
    .line 371
    const/high16 v3, 0x3f800000    # 1.0f

    .line 372
    .line 373
    invoke-static {v13, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    const/4 v4, 0x3

    .line 378
    const/4 v12, 0x0

    .line 379
    invoke-static {v0, v12, v4}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    and-int/lit8 v1, v18, 0x70

    .line 384
    .line 385
    or-int/lit8 v1, v1, 0x6

    .line 386
    .line 387
    move/from16 v9, v18

    .line 388
    .line 389
    and-int/lit16 v3, v9, 0x380

    .line 390
    .line 391
    or-int/2addr v1, v3

    .line 392
    and-int/lit16 v3, v9, 0x1c00

    .line 393
    .line 394
    or-int/2addr v1, v3

    .line 395
    move-object/from16 v4, p2

    .line 396
    .line 397
    move-object/from16 v5, p3

    .line 398
    .line 399
    move-object v3, v2

    .line 400
    move-object v6, v7

    .line 401
    move-object v2, v0

    .line 402
    move v7, v1

    .line 403
    invoke-static/range {v2 .. v7}, Lv7/E;->h(LO0/i;Lv7/F;LH0/h;LH0/h;Lz0/n;I)V

    .line 404
    .line 405
    .line 406
    move-object v2, v3

    .line 407
    move-object v7, v6

    .line 408
    const v0, 0x2429e3e3

    .line 409
    .line 410
    .line 411
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 412
    .line 413
    .line 414
    if-nez p5, :cond_13

    .line 415
    .line 416
    move-object/from16 v6, p5

    .line 417
    .line 418
    goto :goto_c

    .line 419
    :cond_13
    shr-int/lit8 v0, v9, 0xf

    .line 420
    .line 421
    and-int/lit8 v0, v0, 0xe

    .line 422
    .line 423
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    move-object/from16 v6, p5

    .line 428
    .line 429
    invoke-virtual {v6, v7, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    :goto_c
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 433
    .line 434
    .line 435
    const/16 v17, 0x3

    .line 436
    .line 437
    shr-int/lit8 v0, v9, 0x3

    .line 438
    .line 439
    and-int/lit8 v0, v0, 0xe

    .line 440
    .line 441
    const/4 v1, 0x2

    .line 442
    const/4 v12, 0x0

    .line 443
    invoke-static {v2, v12, v7, v0, v1}, Lv7/E;->c(Lv7/F;LO0/i;Lz0/n;II)V

    .line 444
    .line 445
    .line 446
    const/4 v0, 0x1

    .line 447
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 451
    .line 452
    .line 453
    :goto_d
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 454
    .line 455
    .line 456
    move-result-object v9

    .line 457
    if-eqz v9, :cond_14

    .line 458
    .line 459
    new-instance v0, Lv7/C;

    .line 460
    .line 461
    move-object/from16 v1, p0

    .line 462
    .line 463
    move-object/from16 v3, p2

    .line 464
    .line 465
    move-object/from16 v4, p3

    .line 466
    .line 467
    move-object/from16 v5, p4

    .line 468
    .line 469
    move-object/from16 v7, p6

    .line 470
    .line 471
    move/from16 v8, p8

    .line 472
    .line 473
    invoke-direct/range {v0 .. v8}, Lv7/C;-><init>(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;I)V

    .line 474
    .line 475
    .line 476
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 477
    .line 478
    :cond_14
    return-void
.end method

.method public static final h(LO0/i;Lv7/F;LH0/h;LH0/h;Lz0/n;I)V
    .locals 22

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
    move/from16 v5, p5

    .line 10
    .line 11
    const v0, 0x4b2e83e1    # 1.1437025E7f

    .line 12
    .line 13
    .line 14
    move-object/from16 v6, p4

    .line 15
    .line 16
    invoke-interface {v6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    and-int/lit8 v6, v5, 0x6

    .line 21
    .line 22
    const/4 v7, 0x2

    .line 23
    if-nez v6, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-eqz v6, :cond_0

    .line 30
    .line 31
    const/4 v6, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v6, v7

    .line 34
    :goto_0
    or-int/2addr v6, v5

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v6, v5

    .line 37
    :goto_1
    and-int/lit8 v8, v5, 0x30

    .line 38
    .line 39
    if-nez v8, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    if-eqz v8, :cond_2

    .line 46
    .line 47
    const/16 v8, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v8, 0x10

    .line 51
    .line 52
    :goto_2
    or-int/2addr v6, v8

    .line 53
    :cond_3
    and-int/lit16 v8, v5, 0x180

    .line 54
    .line 55
    if-nez v8, :cond_5

    .line 56
    .line 57
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    if-eqz v8, :cond_4

    .line 62
    .line 63
    const/16 v8, 0x100

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/16 v8, 0x80

    .line 67
    .line 68
    :goto_3
    or-int/2addr v6, v8

    .line 69
    :cond_5
    and-int/lit16 v8, v5, 0xc00

    .line 70
    .line 71
    if-nez v8, :cond_7

    .line 72
    .line 73
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_6

    .line 78
    .line 79
    const/16 v8, 0x800

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_6
    const/16 v8, 0x400

    .line 83
    .line 84
    :goto_4
    or-int/2addr v6, v8

    .line 85
    :cond_7
    and-int/lit16 v8, v6, 0x493

    .line 86
    .line 87
    const/16 v9, 0x492

    .line 88
    .line 89
    if-ne v8, v9, :cond_9

    .line 90
    .line 91
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    if-nez v8, :cond_8

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_8
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_8

    .line 102
    .line 103
    :cond_9
    :goto_5
    const/high16 v8, 0x3f800000    # 1.0f

    .line 104
    .line 105
    invoke-static {v1, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    const/4 v10, 0x7

    .line 110
    const/4 v11, 0x0

    .line 111
    const/4 v12, 0x0

    .line 112
    invoke-static {v11, v11, v12, v10}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    invoke-static {v9, v10, v7}, LH/W;->a(LO0/i;LI/l0;I)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    iget-object v9, v2, Lv7/F;->c:LO0/e$a;

    .line 121
    .line 122
    sget-object v10, LS/e;->c:LS/e$l;

    .line 123
    .line 124
    const/4 v11, 0x0

    .line 125
    invoke-static {v10, v9, v0, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 126
    .line 127
    .line 128
    move-result-object v13

    .line 129
    iget-wide v14, v0, Lz0/q;->T:J

    .line 130
    .line 131
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 132
    .line 133
    .line 134
    move-result v14

    .line 135
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 136
    .line 137
    .line 138
    move-result-object v15

    .line 139
    invoke-static {v7, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 144
    .line 145
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 149
    .line 150
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 151
    .line 152
    .line 153
    iget-boolean v12, v0, Lz0/q;->S:Z

    .line 154
    .line 155
    if-eqz v12, :cond_a

    .line 156
    .line 157
    invoke-virtual {v0, v11}, Lz0/q;->H(Loi/a;)V

    .line 158
    .line 159
    .line 160
    goto :goto_6

    .line 161
    :cond_a
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 162
    .line 163
    .line 164
    :goto_6
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 165
    .line 166
    invoke-static {v13, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 167
    .line 168
    .line 169
    sget-object v13, Lo1/g$a;->e:Lo1/g$a$e;

    .line 170
    .line 171
    invoke-static {v15, v13, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 172
    .line 173
    .line 174
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v14

    .line 178
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 179
    .line 180
    invoke-static {v0, v14, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 181
    .line 182
    .line 183
    sget-object v14, Lo1/g$a;->h:Lo1/g$a$a;

    .line 184
    .line 185
    invoke-static {v0, v14}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 186
    .line 187
    .line 188
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 189
    .line 190
    invoke-static {v7, v8, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 191
    .line 192
    .line 193
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 194
    .line 195
    const/high16 v1, 0x3f800000    # 1.0f

    .line 196
    .line 197
    invoke-static {v7, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    const/4 v7, 0x3

    .line 202
    const/4 v5, 0x0

    .line 203
    invoke-static {v1, v5, v7}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 204
    .line 205
    .line 206
    move-result-object v16

    .line 207
    iget-object v1, v2, Lv7/F;->h:Lv7/H;

    .line 208
    .line 209
    const/16 v19, 0x0

    .line 210
    .line 211
    const/16 v20, 0x0

    .line 212
    .line 213
    const/16 v17, 0x0

    .line 214
    .line 215
    iget v1, v1, Lv7/H;->b:F

    .line 216
    .line 217
    const/16 v21, 0xd

    .line 218
    .line 219
    move/from16 v18, v1

    .line 220
    .line 221
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    const/4 v5, 0x0

    .line 226
    invoke-static {v10, v9, v0, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    iget-wide v9, v0, Lz0/q;->T:J

    .line 231
    .line 232
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 233
    .line 234
    .line 235
    move-result v7

    .line 236
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    invoke-static {v1, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 245
    .line 246
    .line 247
    iget-boolean v10, v0, Lz0/q;->S:Z

    .line 248
    .line 249
    if-eqz v10, :cond_b

    .line 250
    .line 251
    invoke-virtual {v0, v11}, Lz0/q;->H(Loi/a;)V

    .line 252
    .line 253
    .line 254
    goto :goto_7

    .line 255
    :cond_b
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 256
    .line 257
    .line 258
    :goto_7
    invoke-static {v5, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 259
    .line 260
    .line 261
    invoke-static {v9, v13, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 262
    .line 263
    .line 264
    invoke-static {v7, v0, v15, v0, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 265
    .line 266
    .line 267
    invoke-static {v1, v8, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 268
    .line 269
    .line 270
    sget-object v1, LS/B;->a:LS/B;

    .line 271
    .line 272
    shr-int/lit8 v5, v6, 0x3

    .line 273
    .line 274
    and-int/lit8 v5, v5, 0x70

    .line 275
    .line 276
    const/4 v7, 0x6

    .line 277
    or-int/2addr v5, v7

    .line 278
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v5

    .line 282
    invoke-virtual {v3, v1, v0, v5}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    const/4 v1, 0x1

    .line 286
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 287
    .line 288
    .line 289
    shr-int/lit8 v5, v6, 0x9

    .line 290
    .line 291
    and-int/lit8 v5, v5, 0xe

    .line 292
    .line 293
    invoke-static {v5, v4, v0, v1}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 294
    .line 295
    .line 296
    :goto_8
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 297
    .line 298
    .line 299
    move-result-object v6

    .line 300
    if-eqz v6, :cond_c

    .line 301
    .line 302
    new-instance v0, Lv7/w;

    .line 303
    .line 304
    move-object/from16 v1, p0

    .line 305
    .line 306
    move/from16 v5, p5

    .line 307
    .line 308
    invoke-direct/range {v0 .. v5}, Lv7/w;-><init>(LO0/i;Lv7/F;LH0/h;LH0/h;I)V

    .line 309
    .line 310
    .line 311
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 312
    .line 313
    :cond_c
    return-void
.end method

.method public static final i(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p4

    .line 6
    .line 7
    move-object/from16 v0, p5

    .line 8
    .line 9
    move-object/from16 v9, p6

    .line 10
    .line 11
    move/from16 v10, p9

    .line 12
    .line 13
    const v4, -0x673db8e9

    .line 14
    .line 15
    .line 16
    move-object/from16 v5, p8

    .line 17
    .line 18
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    and-int/lit8 v4, v10, 0x6

    .line 23
    .line 24
    if-nez v4, :cond_1

    .line 25
    .line 26
    invoke-virtual {v6, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    const/4 v4, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v4, 0x2

    .line 35
    :goto_0
    or-int/2addr v4, v10

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v4, v10

    .line 38
    :goto_1
    and-int/lit8 v5, v10, 0x30

    .line 39
    .line 40
    if-nez v5, :cond_3

    .line 41
    .line 42
    invoke-virtual {v6, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_2

    .line 47
    .line 48
    const/16 v5, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v5, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v4, v5

    .line 54
    :cond_3
    and-int/lit16 v5, v10, 0x180

    .line 55
    .line 56
    move-object/from16 v13, p2

    .line 57
    .line 58
    if-nez v5, :cond_5

    .line 59
    .line 60
    invoke-virtual {v6, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_4

    .line 65
    .line 66
    const/16 v5, 0x100

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v5, 0x80

    .line 70
    .line 71
    :goto_3
    or-int/2addr v4, v5

    .line 72
    :cond_5
    and-int/lit16 v5, v10, 0xc00

    .line 73
    .line 74
    move-object/from16 v14, p3

    .line 75
    .line 76
    if-nez v5, :cond_7

    .line 77
    .line 78
    invoke-virtual {v6, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v5, :cond_6

    .line 83
    .line 84
    const/16 v5, 0x800

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_6
    const/16 v5, 0x400

    .line 88
    .line 89
    :goto_4
    or-int/2addr v4, v5

    .line 90
    :cond_7
    and-int/lit16 v5, v10, 0x6000

    .line 91
    .line 92
    if-nez v5, :cond_9

    .line 93
    .line 94
    invoke-virtual {v6, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_8

    .line 99
    .line 100
    const/16 v5, 0x4000

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_8
    const/16 v5, 0x2000

    .line 104
    .line 105
    :goto_5
    or-int/2addr v4, v5

    .line 106
    :cond_9
    const/high16 v5, 0x30000

    .line 107
    .line 108
    and-int/2addr v5, v10

    .line 109
    if-nez v5, :cond_b

    .line 110
    .line 111
    invoke-virtual {v6, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_a

    .line 116
    .line 117
    const/high16 v5, 0x20000

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_a
    const/high16 v5, 0x10000

    .line 121
    .line 122
    :goto_6
    or-int/2addr v4, v5

    .line 123
    :cond_b
    const/high16 v5, 0x180000

    .line 124
    .line 125
    and-int/2addr v5, v10

    .line 126
    if-nez v5, :cond_d

    .line 127
    .line 128
    invoke-virtual {v6, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_c

    .line 133
    .line 134
    const/high16 v5, 0x100000

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_c
    const/high16 v5, 0x80000

    .line 138
    .line 139
    :goto_7
    or-int/2addr v4, v5

    .line 140
    :cond_d
    const/high16 v5, 0xc00000

    .line 141
    .line 142
    and-int/2addr v5, v10

    .line 143
    move-object/from16 v8, p7

    .line 144
    .line 145
    if-nez v5, :cond_f

    .line 146
    .line 147
    invoke-virtual {v6, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    if-eqz v5, :cond_e

    .line 152
    .line 153
    const/high16 v5, 0x800000

    .line 154
    .line 155
    goto :goto_8

    .line 156
    :cond_e
    const/high16 v5, 0x400000

    .line 157
    .line 158
    :goto_8
    or-int/2addr v4, v5

    .line 159
    :cond_f
    move v15, v4

    .line 160
    const v4, 0x492493

    .line 161
    .line 162
    .line 163
    and-int/2addr v4, v15

    .line 164
    const v5, 0x492492

    .line 165
    .line 166
    .line 167
    if-ne v4, v5, :cond_11

    .line 168
    .line 169
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    if-nez v4, :cond_10

    .line 174
    .line 175
    goto :goto_9

    .line 176
    :cond_10
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 177
    .line 178
    .line 179
    move-object v7, v9

    .line 180
    goto/16 :goto_13

    .line 181
    .line 182
    :cond_11
    :goto_9
    const/high16 v4, 0x3f800000    # 1.0f

    .line 183
    .line 184
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    sget-object v7, LS/e;->c:LS/e$l;

    .line 189
    .line 190
    const/16 v16, 0x3

    .line 191
    .line 192
    sget-object v11, LO0/c$a;->m:LO0/e$a;

    .line 193
    .line 194
    const/4 v12, 0x0

    .line 195
    invoke-static {v7, v11, v6, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    iget-wide v12, v6, Lz0/q;->T:J

    .line 200
    .line 201
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 202
    .line 203
    .line 204
    move-result v12

    .line 205
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 206
    .line 207
    .line 208
    move-result-object v13

    .line 209
    invoke-static {v5, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 214
    .line 215
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 219
    .line 220
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 221
    .line 222
    .line 223
    iget-boolean v3, v6, Lz0/q;->S:Z

    .line 224
    .line 225
    if-eqz v3, :cond_12

    .line 226
    .line 227
    invoke-virtual {v6, v1}, Lz0/q;->H(Loi/a;)V

    .line 228
    .line 229
    .line 230
    goto :goto_a

    .line 231
    :cond_12
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 232
    .line 233
    .line 234
    :goto_a
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 235
    .line 236
    invoke-static {v4, v3, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 237
    .line 238
    .line 239
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 240
    .line 241
    invoke-static {v13, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 242
    .line 243
    .line 244
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 245
    .line 246
    .line 247
    move-result-object v12

    .line 248
    sget-object v13, Lo1/g$a;->g:Lo1/g$a$b;

    .line 249
    .line 250
    invoke-static {v6, v12, v13}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 251
    .line 252
    .line 253
    sget-object v12, Lo1/g$a;->h:Lo1/g$a$a;

    .line 254
    .line 255
    invoke-static {v6, v12}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 256
    .line 257
    .line 258
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 259
    .line 260
    invoke-static {v5, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 261
    .line 262
    .line 263
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 264
    .line 265
    move-object/from16 v17, v7

    .line 266
    .line 267
    const/high16 v7, 0x3f800000    # 1.0f

    .line 268
    .line 269
    invoke-static {v5, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 270
    .line 271
    .line 272
    move-result-object v8

    .line 273
    const/high16 v7, 0x3f400000    # 0.75f

    .line 274
    .line 275
    move-object/from16 v18, v5

    .line 276
    .line 277
    const/4 v5, 0x0

    .line 278
    invoke-static {v8, v7, v5}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 279
    .line 280
    .line 281
    move-result-object v7

    .line 282
    sget-object v8, LO0/c$a;->a:LO0/e;

    .line 283
    .line 284
    invoke-static {v8, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 285
    .line 286
    .line 287
    move-result-object v8

    .line 288
    move/from16 v19, v15

    .line 289
    .line 290
    iget-wide v14, v6, Lz0/q;->T:J

    .line 291
    .line 292
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 297
    .line 298
    .line 299
    move-result-object v14

    .line 300
    invoke-static {v7, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 305
    .line 306
    .line 307
    iget-boolean v15, v6, Lz0/q;->S:Z

    .line 308
    .line 309
    if-eqz v15, :cond_13

    .line 310
    .line 311
    invoke-virtual {v6, v1}, Lz0/q;->H(Loi/a;)V

    .line 312
    .line 313
    .line 314
    goto :goto_b

    .line 315
    :cond_13
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 316
    .line 317
    .line 318
    :goto_b
    invoke-static {v8, v3, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 319
    .line 320
    .line 321
    invoke-static {v14, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 322
    .line 323
    .line 324
    invoke-static {v5, v6, v13, v6, v12}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 325
    .line 326
    .line 327
    invoke-static {v7, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 328
    .line 329
    .line 330
    sget-object v14, LS/q;->a:LS/q;

    .line 331
    .line 332
    const v5, -0x7f6f91c1

    .line 333
    .line 334
    .line 335
    invoke-virtual {v6, v5}, Lz0/q;->P(I)V

    .line 336
    .line 337
    .line 338
    if-eqz p4, :cond_14

    .line 339
    .line 340
    move-object v5, v4

    .line 341
    invoke-virtual {v14}, LS/q;->b()LO0/i;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    move-object v7, v5

    .line 346
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 347
    .line 348
    shr-int/lit8 v8, v19, 0xf

    .line 349
    .line 350
    and-int/lit16 v8, v8, 0x380

    .line 351
    .line 352
    or-int/lit8 v8, v8, 0x30

    .line 353
    .line 354
    shr-int/lit8 v15, v19, 0x3

    .line 355
    .line 356
    and-int/lit16 v15, v15, 0x1c00

    .line 357
    .line 358
    or-int/2addr v8, v15

    .line 359
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 360
    .line 361
    .line 362
    move-result-object v8

    .line 363
    move-object/from16 v21, v3

    .line 364
    .line 365
    move-object/from16 v22, v7

    .line 366
    .line 367
    move-object/from16 v20, v17

    .line 368
    .line 369
    move-object/from16 v9, v18

    .line 370
    .line 371
    const/high16 v15, 0x3f800000    # 1.0f

    .line 372
    .line 373
    move-object/from16 v3, p4

    .line 374
    .line 375
    move-object v7, v6

    .line 376
    move-object/from16 v6, p7

    .line 377
    .line 378
    invoke-virtual/range {v3 .. v8}, LH0/h;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-object v6, v7

    .line 382
    :goto_c
    const/4 v5, 0x0

    .line 383
    goto :goto_d

    .line 384
    :cond_14
    move-object/from16 v21, v3

    .line 385
    .line 386
    move-object/from16 v22, v4

    .line 387
    .line 388
    move-object/from16 v20, v17

    .line 389
    .line 390
    move-object/from16 v9, v18

    .line 391
    .line 392
    const/high16 v15, 0x3f800000    # 1.0f

    .line 393
    .line 394
    goto :goto_c

    .line 395
    :goto_d
    invoke-virtual {v6, v5}, Lz0/q;->Y(Z)V

    .line 396
    .line 397
    .line 398
    const v3, -0x7f6f7fee

    .line 399
    .line 400
    .line 401
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 402
    .line 403
    .line 404
    if-eqz v0, :cond_15

    .line 405
    .line 406
    invoke-virtual {v14}, LS/q;->b()LO0/i;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    shr-int/lit8 v4, v19, 0xc

    .line 411
    .line 412
    and-int/lit8 v4, v4, 0x70

    .line 413
    .line 414
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    invoke-virtual {v0, v3, v6, v4}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    :cond_15
    const/4 v5, 0x0

    .line 422
    invoke-virtual {v6, v5}, Lz0/q;->Y(Z)V

    .line 423
    .line 424
    .line 425
    invoke-static {v9, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 426
    .line 427
    .line 428
    move-result-object v3

    .line 429
    sget-object v4, LO0/c$a;->h:LO0/e;

    .line 430
    .line 431
    invoke-virtual {v14, v3, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    iget v8, v2, Lv7/F;->e:F

    .line 436
    .line 437
    const/4 v14, 0x0

    .line 438
    const/4 v4, 0x2

    .line 439
    invoke-static {v3, v8, v14, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    move-object/from16 v4, v20

    .line 444
    .line 445
    invoke-static {v4, v11, v6, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 446
    .line 447
    .line 448
    move-result-object v7

    .line 449
    iget-wide v14, v6, Lz0/q;->T:J

    .line 450
    .line 451
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 452
    .line 453
    .line 454
    move-result v5

    .line 455
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 456
    .line 457
    .line 458
    move-result-object v14

    .line 459
    invoke-static {v3, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 460
    .line 461
    .line 462
    move-result-object v3

    .line 463
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 464
    .line 465
    .line 466
    iget-boolean v15, v6, Lz0/q;->S:Z

    .line 467
    .line 468
    if-eqz v15, :cond_16

    .line 469
    .line 470
    invoke-virtual {v6, v1}, Lz0/q;->H(Loi/a;)V

    .line 471
    .line 472
    .line 473
    :goto_e
    move-object/from16 v15, v21

    .line 474
    .line 475
    goto :goto_f

    .line 476
    :cond_16
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 477
    .line 478
    .line 479
    goto :goto_e

    .line 480
    :goto_f
    invoke-static {v7, v15, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 481
    .line 482
    .line 483
    move-object/from16 v7, v22

    .line 484
    .line 485
    invoke-static {v14, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 486
    .line 487
    .line 488
    invoke-static {v5, v6, v13, v6, v12}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 489
    .line 490
    .line 491
    invoke-static {v3, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 492
    .line 493
    .line 494
    const/high16 v3, 0x3f800000    # 1.0f

    .line 495
    .line 496
    invoke-static {v9, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 497
    .line 498
    .line 499
    move-result-object v5

    .line 500
    const/4 v14, 0x0

    .line 501
    move/from16 v3, v16

    .line 502
    .line 503
    invoke-static {v5, v14, v3}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 504
    .line 505
    .line 506
    move-result-object v5

    .line 507
    and-int/lit8 v3, v19, 0x70

    .line 508
    .line 509
    or-int/lit8 v3, v3, 0x6

    .line 510
    .line 511
    move/from16 v14, v19

    .line 512
    .line 513
    and-int/lit16 v0, v14, 0x380

    .line 514
    .line 515
    or-int/2addr v0, v3

    .line 516
    and-int/lit16 v3, v14, 0x1c00

    .line 517
    .line 518
    or-int/2addr v0, v3

    .line 519
    move-object v3, v2

    .line 520
    move-object v2, v5

    .line 521
    move-object/from16 v5, p3

    .line 522
    .line 523
    move-object v14, v7

    .line 524
    move v7, v0

    .line 525
    move-object v0, v4

    .line 526
    move-object/from16 v4, p2

    .line 527
    .line 528
    invoke-static/range {v2 .. v7}, Lv7/E;->h(LO0/i;Lv7/F;LH0/h;LH0/h;Lz0/n;I)V

    .line 529
    .line 530
    .line 531
    move-object v2, v3

    .line 532
    const/4 v3, 0x1

    .line 533
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 537
    .line 538
    .line 539
    const/high16 v7, 0x3f800000    # 1.0f

    .line 540
    .line 541
    invoke-static {v9, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 542
    .line 543
    .line 544
    move-result-object v4

    .line 545
    const/4 v5, 0x2

    .line 546
    const/4 v7, 0x0

    .line 547
    invoke-static {v4, v8, v7, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 548
    .line 549
    .line 550
    move-result-object v4

    .line 551
    const/4 v5, 0x0

    .line 552
    invoke-static {v0, v11, v6, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 553
    .line 554
    .line 555
    move-result-object v0

    .line 556
    iget-wide v7, v6, Lz0/q;->T:J

    .line 557
    .line 558
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 559
    .line 560
    .line 561
    move-result v5

    .line 562
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 563
    .line 564
    .line 565
    move-result-object v7

    .line 566
    invoke-static {v4, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 567
    .line 568
    .line 569
    move-result-object v4

    .line 570
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 571
    .line 572
    .line 573
    iget-boolean v8, v6, Lz0/q;->S:Z

    .line 574
    .line 575
    if-eqz v8, :cond_17

    .line 576
    .line 577
    invoke-virtual {v6, v1}, Lz0/q;->H(Loi/a;)V

    .line 578
    .line 579
    .line 580
    goto :goto_10

    .line 581
    :cond_17
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 582
    .line 583
    .line 584
    :goto_10
    invoke-static {v0, v15, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 585
    .line 586
    .line 587
    invoke-static {v7, v14, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 588
    .line 589
    .line 590
    invoke-static {v5, v6, v13, v6, v12}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 591
    .line 592
    .line 593
    invoke-static {v4, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 594
    .line 595
    .line 596
    const v0, -0x7f6f043a

    .line 597
    .line 598
    .line 599
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 600
    .line 601
    .line 602
    if-nez p6, :cond_18

    .line 603
    .line 604
    move-object/from16 v7, p6

    .line 605
    .line 606
    :goto_11
    const/4 v5, 0x0

    .line 607
    goto :goto_12

    .line 608
    :cond_18
    shr-int/lit8 v0, v19, 0x12

    .line 609
    .line 610
    and-int/lit8 v0, v0, 0xe

    .line 611
    .line 612
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    move-object/from16 v7, p6

    .line 617
    .line 618
    invoke-virtual {v7, v6, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 622
    .line 623
    goto :goto_11

    .line 624
    :goto_12
    invoke-virtual {v6, v5}, Lz0/q;->Y(Z)V

    .line 625
    .line 626
    .line 627
    const/16 v16, 0x3

    .line 628
    .line 629
    shr-int/lit8 v0, v19, 0x3

    .line 630
    .line 631
    and-int/lit8 v0, v0, 0xe

    .line 632
    .line 633
    const/4 v1, 0x0

    .line 634
    const/4 v4, 0x2

    .line 635
    invoke-static {v2, v1, v6, v0, v4}, Lv7/E;->c(Lv7/F;LO0/i;Lz0/n;II)V

    .line 636
    .line 637
    .line 638
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 639
    .line 640
    .line 641
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 642
    .line 643
    .line 644
    :goto_13
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 645
    .line 646
    .line 647
    move-result-object v10

    .line 648
    if-eqz v10, :cond_19

    .line 649
    .line 650
    new-instance v0, Lv7/z;

    .line 651
    .line 652
    move-object/from16 v1, p0

    .line 653
    .line 654
    move-object/from16 v3, p2

    .line 655
    .line 656
    move-object/from16 v4, p3

    .line 657
    .line 658
    move-object/from16 v5, p4

    .line 659
    .line 660
    move-object/from16 v6, p5

    .line 661
    .line 662
    move-object/from16 v8, p7

    .line 663
    .line 664
    move/from16 v9, p9

    .line 665
    .line 666
    invoke-direct/range {v0 .. v9}, Lv7/z;-><init>(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;I)V

    .line 667
    .line 668
    .line 669
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 670
    .line 671
    :cond_19
    return-void
.end method

.method public static final j(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;Lz0/n;I)V
    .locals 34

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
    move-object/from16 v0, p5

    .line 12
    .line 13
    move/from16 v11, p7

    .line 14
    .line 15
    const/16 v6, 0x30

    .line 16
    .line 17
    const v7, -0x5e3640c3

    .line 18
    .line 19
    .line 20
    move-object/from16 v8, p6

    .line 21
    .line 22
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v9

    .line 26
    const/4 v13, 0x6

    .line 27
    and-int/lit8 v7, v11, 0x6

    .line 28
    .line 29
    if-nez v7, :cond_1

    .line 30
    .line 31
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    if-eqz v7, :cond_0

    .line 36
    .line 37
    const/4 v7, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v7, 0x2

    .line 40
    :goto_0
    or-int/2addr v7, v11

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v7, v11

    .line 43
    :goto_1
    and-int/lit8 v8, v11, 0x30

    .line 44
    .line 45
    if-nez v8, :cond_3

    .line 46
    .line 47
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    if-eqz v8, :cond_2

    .line 52
    .line 53
    const/16 v8, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v8, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v7, v8

    .line 59
    :cond_3
    and-int/lit16 v8, v11, 0x180

    .line 60
    .line 61
    if-nez v8, :cond_5

    .line 62
    .line 63
    invoke-virtual {v9, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_4

    .line 68
    .line 69
    const/16 v8, 0x100

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const/16 v8, 0x80

    .line 73
    .line 74
    :goto_3
    or-int/2addr v7, v8

    .line 75
    :cond_5
    and-int/lit16 v8, v11, 0xc00

    .line 76
    .line 77
    if-nez v8, :cond_7

    .line 78
    .line 79
    invoke-virtual {v9, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    if-eqz v8, :cond_6

    .line 84
    .line 85
    const/16 v8, 0x800

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v8, 0x400

    .line 89
    .line 90
    :goto_4
    or-int/2addr v7, v8

    .line 91
    :cond_7
    and-int/lit16 v8, v11, 0x6000

    .line 92
    .line 93
    if-nez v8, :cond_9

    .line 94
    .line 95
    invoke-virtual {v9, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    if-eqz v8, :cond_8

    .line 100
    .line 101
    const/16 v8, 0x4000

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_8
    const/16 v8, 0x2000

    .line 105
    .line 106
    :goto_5
    or-int/2addr v7, v8

    .line 107
    :cond_9
    const/high16 v8, 0x30000

    .line 108
    .line 109
    and-int/2addr v8, v11

    .line 110
    if-nez v8, :cond_b

    .line 111
    .line 112
    invoke-virtual {v9, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-eqz v8, :cond_a

    .line 117
    .line 118
    const/high16 v8, 0x20000

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_a
    const/high16 v8, 0x10000

    .line 122
    .line 123
    :goto_6
    or-int/2addr v7, v8

    .line 124
    :cond_b
    move v15, v7

    .line 125
    const v7, 0x12493

    .line 126
    .line 127
    .line 128
    and-int/2addr v7, v15

    .line 129
    const v8, 0x12492

    .line 130
    .line 131
    .line 132
    if-ne v7, v8, :cond_d

    .line 133
    .line 134
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 135
    .line 136
    .line 137
    move-result v7

    .line 138
    if-nez v7, :cond_c

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :cond_c
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 142
    .line 143
    .line 144
    move-object v5, v0

    .line 145
    move-object v7, v4

    .line 146
    goto/16 :goto_11

    .line 147
    .line 148
    :cond_d
    :goto_7
    const/high16 v7, 0x3f800000    # 1.0f

    .line 149
    .line 150
    invoke-static {v1, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    sget-object v10, LS/e;->c:LS/e$l;

    .line 155
    .line 156
    sget-object v13, LO0/c$a;->m:LO0/e$a;

    .line 157
    .line 158
    const/4 v12, 0x0

    .line 159
    invoke-static {v10, v13, v9, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 160
    .line 161
    .line 162
    move-result-object v13

    .line 163
    move/from16 v17, v15

    .line 164
    .line 165
    iget-wide v14, v9, Lz0/q;->T:J

    .line 166
    .line 167
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 168
    .line 169
    .line 170
    move-result v14

    .line 171
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 172
    .line 173
    .line 174
    move-result-object v15

    .line 175
    invoke-static {v8, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    sget-object v18, Lo1/g;->I:Lo1/g$a;

    .line 180
    .line 181
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 185
    .line 186
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 187
    .line 188
    .line 189
    iget-boolean v6, v9, Lz0/q;->S:Z

    .line 190
    .line 191
    if-eqz v6, :cond_e

    .line 192
    .line 193
    invoke-virtual {v9, v12}, Lz0/q;->H(Loi/a;)V

    .line 194
    .line 195
    .line 196
    goto :goto_8

    .line 197
    :cond_e
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 198
    .line 199
    .line 200
    :goto_8
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 201
    .line 202
    invoke-static {v13, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    sget-object v13, Lo1/g$a;->e:Lo1/g$a$e;

    .line 206
    .line 207
    invoke-static {v15, v13, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v14

    .line 214
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 215
    .line 216
    invoke-static {v9, v14, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 217
    .line 218
    .line 219
    sget-object v14, Lo1/g$a;->h:Lo1/g$a$a;

    .line 220
    .line 221
    invoke-static {v9, v14}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 222
    .line 223
    .line 224
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 225
    .line 226
    invoke-static {v8, v7, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 227
    .line 228
    .line 229
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 230
    .line 231
    const/high16 v1, 0x3f800000    # 1.0f

    .line 232
    .line 233
    invoke-static {v8, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 234
    .line 235
    .line 236
    move-result-object v19

    .line 237
    const/16 v21, 0x0

    .line 238
    .line 239
    const/16 v22, 0x0

    .line 240
    .line 241
    const/16 v20, 0x0

    .line 242
    .line 243
    iget v1, v2, Lv7/F;->f:F

    .line 244
    .line 245
    const/16 v24, 0x7

    .line 246
    .line 247
    move/from16 v23, v1

    .line 248
    .line 249
    invoke-static/range {v19 .. v24}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    iget-object v5, v2, Lv7/F;->k:Lv7/s;

    .line 254
    .line 255
    iget v5, v5, Lv7/s;->b:F

    .line 256
    .line 257
    const/4 v11, 0x0

    .line 258
    move-object/from16 v19, v10

    .line 259
    .line 260
    const/4 v10, 0x2

    .line 261
    invoke-static {v1, v5, v11, v10}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    sget-object v10, LO0/c$a;->j:LO0/e$b;

    .line 266
    .line 267
    sget-object v11, LS/e;->a:LS/e$k;

    .line 268
    .line 269
    const/16 v4, 0x30

    .line 270
    .line 271
    invoke-static {v11, v10, v9, v4}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    iget-wide v10, v9, Lz0/q;->T:J

    .line 276
    .line 277
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 278
    .line 279
    .line 280
    move-result v10

    .line 281
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 282
    .line 283
    .line 284
    move-result-object v11

    .line 285
    invoke-static {v1, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 290
    .line 291
    .line 292
    iget-boolean v0, v9, Lz0/q;->S:Z

    .line 293
    .line 294
    if-eqz v0, :cond_f

    .line 295
    .line 296
    invoke-virtual {v9, v12}, Lz0/q;->H(Loi/a;)V

    .line 297
    .line 298
    .line 299
    goto :goto_9

    .line 300
    :cond_f
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 301
    .line 302
    .line 303
    :goto_9
    invoke-static {v4, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 304
    .line 305
    .line 306
    invoke-static {v11, v13, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 307
    .line 308
    .line 309
    invoke-static {v10, v9, v15, v9, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 310
    .line 311
    .line 312
    invoke-static {v1, v7, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 313
    .line 314
    .line 315
    const v0, -0x7d3979e

    .line 316
    .line 317
    .line 318
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 319
    .line 320
    .line 321
    const/4 v0, 0x0

    .line 322
    if-eqz p4, :cond_11

    .line 323
    .line 324
    const/4 v1, 0x3

    .line 325
    invoke-static {v8, v0, v1}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    invoke-static {v4, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    move-object v4, v7

    .line 334
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 335
    .line 336
    const v5, -0x7d37ff0

    .line 337
    .line 338
    .line 339
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 347
    .line 348
    if-ne v5, v10, :cond_10

    .line 349
    .line 350
    new-instance v5, LSa/n;

    .line 351
    .line 352
    const/4 v10, 0x5

    .line 353
    invoke-direct {v5, v10}, LSa/n;-><init>(I)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v9, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    :cond_10
    check-cast v5, Loi/a;

    .line 360
    .line 361
    const/4 v11, 0x0

    .line 362
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 363
    .line 364
    .line 365
    const/16 v16, 0x3

    .line 366
    .line 367
    shr-int/lit8 v10, v17, 0x3

    .line 368
    .line 369
    and-int/lit16 v10, v10, 0x1c00

    .line 370
    .line 371
    or-int/lit16 v10, v10, 0x1b0

    .line 372
    .line 373
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 374
    .line 375
    .line 376
    move-result-object v10

    .line 377
    move-object/from16 v26, v4

    .line 378
    .line 379
    move-object/from16 v25, v6

    .line 380
    .line 381
    move-object/from16 v27, v8

    .line 382
    .line 383
    move-object/from16 v4, v19

    .line 384
    .line 385
    move-object v6, v1

    .line 386
    move-object v8, v5

    .line 387
    const/high16 v1, 0x3f800000    # 1.0f

    .line 388
    .line 389
    move-object/from16 v5, p4

    .line 390
    .line 391
    invoke-virtual/range {v5 .. v10}, LH0/h;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    goto :goto_a

    .line 395
    :cond_11
    move-object/from16 v25, v6

    .line 396
    .line 397
    move-object/from16 v26, v7

    .line 398
    .line 399
    move-object/from16 v27, v8

    .line 400
    .line 401
    move-object/from16 v4, v19

    .line 402
    .line 403
    const/high16 v1, 0x3f800000    # 1.0f

    .line 404
    .line 405
    const/4 v11, 0x0

    .line 406
    :goto_a
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 407
    .line 408
    .line 409
    float-to-double v5, v1

    .line 410
    const-wide/16 v7, 0x0

    .line 411
    .line 412
    cmpl-double v5, v5, v7

    .line 413
    .line 414
    if-lez v5, :cond_12

    .line 415
    .line 416
    goto :goto_b

    .line 417
    :cond_12
    const-string v5, "invalid weight; must be greater than zero"

    .line 418
    .line 419
    invoke-static {v5}, LT/a;->a(Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    :goto_b
    new-instance v5, LS/x0;

    .line 423
    .line 424
    const/4 v6, 0x1

    .line 425
    invoke-direct {v5, v1, v6}, LS/x0;-><init>(FZ)V

    .line 426
    .line 427
    .line 428
    iget v7, v2, Lv7/F;->e:F

    .line 429
    .line 430
    const/16 v32, 0x0

    .line 431
    .line 432
    const/16 v29, 0x0

    .line 433
    .line 434
    const/16 v30, 0x0

    .line 435
    .line 436
    const/16 v33, 0xb

    .line 437
    .line 438
    move-object/from16 v28, v5

    .line 439
    .line 440
    move/from16 v31, v7

    .line 441
    .line 442
    invoke-static/range {v28 .. v33}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 443
    .line 444
    .line 445
    move-result-object v5

    .line 446
    const/4 v7, 0x7

    .line 447
    const/4 v8, 0x0

    .line 448
    invoke-static {v8, v8, v0, v7}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    const/4 v10, 0x2

    .line 453
    invoke-static {v5, v0, v10}, LH/W;->a(LO0/i;LI/l0;I)LO0/i;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    iget-object v5, v2, Lv7/F;->c:LO0/e$a;

    .line 458
    .line 459
    const/4 v11, 0x0

    .line 460
    invoke-static {v4, v5, v9, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 461
    .line 462
    .line 463
    move-result-object v4

    .line 464
    iget-wide v7, v9, Lz0/q;->T:J

    .line 465
    .line 466
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 467
    .line 468
    .line 469
    move-result v7

    .line 470
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 471
    .line 472
    .line 473
    move-result-object v8

    .line 474
    invoke-static {v0, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 479
    .line 480
    .line 481
    iget-boolean v10, v9, Lz0/q;->S:Z

    .line 482
    .line 483
    if-eqz v10, :cond_13

    .line 484
    .line 485
    invoke-virtual {v9, v12}, Lz0/q;->H(Loi/a;)V

    .line 486
    .line 487
    .line 488
    :goto_c
    move-object/from16 v10, v25

    .line 489
    .line 490
    goto :goto_d

    .line 491
    :cond_13
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 492
    .line 493
    .line 494
    goto :goto_c

    .line 495
    :goto_d
    invoke-static {v4, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 496
    .line 497
    .line 498
    invoke-static {v8, v13, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 499
    .line 500
    .line 501
    invoke-static {v7, v9, v15, v9, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 502
    .line 503
    .line 504
    move-object/from16 v4, v26

    .line 505
    .line 506
    invoke-static {v0, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 507
    .line 508
    .line 509
    move-object/from16 v0, v27

    .line 510
    .line 511
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 512
    .line 513
    .line 514
    move-result-object v1

    .line 515
    iget v7, v2, Lv7/F;->g:F

    .line 516
    .line 517
    const/4 v8, 0x2

    .line 518
    const/4 v11, 0x0

    .line 519
    invoke-static {v1, v7, v11, v8}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    sget-object v7, LS/e;->e:LS/e$c;

    .line 524
    .line 525
    const/4 v8, 0x6

    .line 526
    invoke-static {v7, v5, v9, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 527
    .line 528
    .line 529
    move-result-object v5

    .line 530
    iget-wide v7, v9, Lz0/q;->T:J

    .line 531
    .line 532
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 533
    .line 534
    .line 535
    move-result v7

    .line 536
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 537
    .line 538
    .line 539
    move-result-object v8

    .line 540
    invoke-static {v1, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 541
    .line 542
    .line 543
    move-result-object v1

    .line 544
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 545
    .line 546
    .line 547
    iget-boolean v11, v9, Lz0/q;->S:Z

    .line 548
    .line 549
    if-eqz v11, :cond_14

    .line 550
    .line 551
    invoke-virtual {v9, v12}, Lz0/q;->H(Loi/a;)V

    .line 552
    .line 553
    .line 554
    goto :goto_e

    .line 555
    :cond_14
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 556
    .line 557
    .line 558
    :goto_e
    invoke-static {v5, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 559
    .line 560
    .line 561
    invoke-static {v8, v13, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 562
    .line 563
    .line 564
    invoke-static {v7, v9, v15, v9, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 565
    .line 566
    .line 567
    invoke-static {v1, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 568
    .line 569
    .line 570
    sget-object v1, LS/B;->a:LS/B;

    .line 571
    .line 572
    const/16 v16, 0x3

    .line 573
    .line 574
    shr-int/lit8 v4, v17, 0x3

    .line 575
    .line 576
    and-int/lit8 v5, v4, 0x70

    .line 577
    .line 578
    const/4 v8, 0x6

    .line 579
    or-int/2addr v5, v8

    .line 580
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 581
    .line 582
    .line 583
    move-result-object v5

    .line 584
    invoke-virtual {v3, v1, v9, v5}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 588
    .line 589
    .line 590
    const v1, -0x2212d0e5

    .line 591
    .line 592
    .line 593
    invoke-virtual {v9, v1}, Lz0/q;->P(I)V

    .line 594
    .line 595
    .line 596
    if-nez p5, :cond_15

    .line 597
    .line 598
    move-object/from16 v5, p5

    .line 599
    .line 600
    :goto_f
    const/4 v11, 0x0

    .line 601
    goto :goto_10

    .line 602
    :cond_15
    shr-int/lit8 v1, v17, 0xf

    .line 603
    .line 604
    and-int/lit8 v1, v1, 0xe

    .line 605
    .line 606
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 607
    .line 608
    .line 609
    move-result-object v1

    .line 610
    move-object/from16 v5, p5

    .line 611
    .line 612
    invoke-virtual {v5, v9, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 616
    .line 617
    goto :goto_f

    .line 618
    :goto_10
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 619
    .line 620
    .line 621
    shr-int/lit8 v1, v17, 0x9

    .line 622
    .line 623
    and-int/lit8 v1, v1, 0xe

    .line 624
    .line 625
    move-object/from16 v7, p3

    .line 626
    .line 627
    invoke-static {v1, v7, v9, v6, v6}, LG4/c;->e(ILH0/h;Lz0/q;ZZ)V

    .line 628
    .line 629
    .line 630
    iget v1, v2, Lv7/F;->e:F

    .line 631
    .line 632
    const/4 v8, 0x0

    .line 633
    const/4 v10, 0x2

    .line 634
    invoke-static {v0, v1, v8, v10}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 635
    .line 636
    .line 637
    move-result-object v0

    .line 638
    and-int/lit8 v1, v4, 0xe

    .line 639
    .line 640
    invoke-static {v2, v0, v9, v1, v11}, Lv7/E;->c(Lv7/F;LO0/i;Lz0/n;II)V

    .line 641
    .line 642
    .line 643
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 644
    .line 645
    .line 646
    :goto_11
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 647
    .line 648
    .line 649
    move-result-object v8

    .line 650
    if-eqz v8, :cond_16

    .line 651
    .line 652
    new-instance v0, LH0/g;

    .line 653
    .line 654
    move-object/from16 v1, p0

    .line 655
    .line 656
    move-object v6, v5

    .line 657
    move-object v4, v7

    .line 658
    move-object/from16 v5, p4

    .line 659
    .line 660
    move/from16 v7, p7

    .line 661
    .line 662
    invoke-direct/range {v0 .. v7}, LH0/g;-><init>(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;I)V

    .line 663
    .line 664
    .line 665
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 666
    .line 667
    :cond_16
    return-void
.end method
