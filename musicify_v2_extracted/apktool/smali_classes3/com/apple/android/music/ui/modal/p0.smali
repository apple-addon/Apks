.class public final Lcom/apple/android/music/ui/modal/p0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x154

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lcom/apple/android/music/ui/modal/p0;->a:F

    .line 5
    .line 6
    const/16 v0, 0x4e

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lcom/apple/android/music/ui/modal/p0;->b:F

    .line 10
    .line 11
    return-void
.end method

.method public static final a(LO0/i;Lxh/Q;JLH0/h;JLH0/h;LH0/h;Lz0/n;I)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "modifier"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "sheetState"

    .line 11
    .line 12
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const v2, -0x28c4bd9f

    .line 16
    .line 17
    .line 18
    move-object/from16 v3, p9

    .line 19
    .line 20
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v3, 0x2

    .line 33
    :goto_0
    or-int v3, p10, v3

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    const/16 v4, 0x20

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v4, 0x10

    .line 45
    .line 46
    :goto_1
    or-int/2addr v3, v4

    .line 47
    move-wide/from16 v5, p2

    .line 48
    .line 49
    invoke-virtual {v2, v5, v6}, Lz0/q;->f(J)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_2

    .line 54
    .line 55
    const/16 v4, 0x100

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/16 v4, 0x80

    .line 59
    .line 60
    :goto_2
    or-int/2addr v3, v4

    .line 61
    const v4, 0x92493

    .line 62
    .line 63
    .line 64
    and-int/2addr v4, v3

    .line 65
    const v7, 0x92492

    .line 66
    .line 67
    .line 68
    if-ne v4, v7, :cond_4

    .line 69
    .line 70
    invoke-virtual {v2}, Lz0/q;->j()Z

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
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 78
    .line 79
    .line 80
    move-object/from16 v20, v2

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_4
    :goto_3
    invoke-virtual {v2}, Lz0/q;->z0()V

    .line 84
    .line 85
    .line 86
    and-int/lit8 v4, p10, 0x1

    .line 87
    .line 88
    if-eqz v4, :cond_6

    .line 89
    .line 90
    invoke-virtual {v2}, Lz0/q;->g0()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_5

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_5
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 98
    .line 99
    .line 100
    :cond_6
    :goto_4
    invoke-virtual {v2}, Lz0/q;->Z()V

    .line 101
    .line 102
    .line 103
    move-object v4, v0

    .line 104
    invoke-static {v4, v2}, Lxh/N;->d(Lxh/Q;Lz0/n;)Lxh/P;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    new-instance v7, Lcom/apple/android/music/ui/modal/j0;

    .line 109
    .line 110
    const/4 v8, 0x0

    .line 111
    move-object/from16 v9, p4

    .line 112
    .line 113
    invoke-direct {v7, v8, v9}, Lcom/apple/android/music/ui/modal/j0;-><init>(ILoi/p;)V

    .line 114
    .line 115
    .line 116
    const v8, -0x590ab431

    .line 117
    .line 118
    .line 119
    const/4 v10, 0x1

    .line 120
    invoke-static {v8, v10, v7, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    sget-object v11, Lcom/apple/android/music/ui/modal/O;->a:LH0/h;

    .line 125
    .line 126
    shl-int/lit8 v8, v3, 0x6

    .line 127
    .line 128
    and-int/lit16 v8, v8, 0x380

    .line 129
    .line 130
    const v10, 0x30000030

    .line 131
    .line 132
    .line 133
    or-int/2addr v8, v10

    .line 134
    shl-int/lit8 v3, v3, 0x9

    .line 135
    .line 136
    const/high16 v10, 0x70000

    .line 137
    .line 138
    and-int/2addr v3, v10

    .line 139
    or-int v21, v8, v3

    .line 140
    .line 141
    const/4 v14, 0x0

    .line 142
    const-wide/16 v17, 0x0

    .line 143
    .line 144
    const/4 v3, 0x0

    .line 145
    const/4 v4, 0x0

    .line 146
    move-object v1, v7

    .line 147
    const-wide/16 v7, 0x0

    .line 148
    .line 149
    const/4 v9, 0x0

    .line 150
    const/4 v10, 0x0

    .line 151
    const/4 v12, 0x0

    .line 152
    const v22, 0x30c30

    .line 153
    .line 154
    .line 155
    const/16 v23, 0x55d8

    .line 156
    .line 157
    move-wide/from16 v15, p5

    .line 158
    .line 159
    move-object/from16 v13, p7

    .line 160
    .line 161
    move-object/from16 v19, p8

    .line 162
    .line 163
    move-object/from16 v20, v2

    .line 164
    .line 165
    move-object/from16 v2, p0

    .line 166
    .line 167
    invoke-static/range {v0 .. v23}, Lxh/N;->a(Lxh/P;LH0/h;LO0/i;FLV0/f0;JJFFLH0/h;ZLH0/h;LH0/h;JJLH0/h;Lz0/n;III)V

    .line 168
    .line 169
    .line 170
    :goto_5
    invoke-virtual/range {v20 .. v20}, Lz0/q;->a0()Lz0/S0;

    .line 171
    .line 172
    .line 173
    move-result-object v11

    .line 174
    if-eqz v11, :cond_7

    .line 175
    .line 176
    new-instance v0, Lcom/apple/android/music/ui/modal/f0;

    .line 177
    .line 178
    move-object/from16 v1, p0

    .line 179
    .line 180
    move-object/from16 v2, p1

    .line 181
    .line 182
    move-wide/from16 v3, p2

    .line 183
    .line 184
    move-object/from16 v5, p4

    .line 185
    .line 186
    move-wide/from16 v6, p5

    .line 187
    .line 188
    move-object/from16 v8, p7

    .line 189
    .line 190
    move-object/from16 v9, p8

    .line 191
    .line 192
    move/from16 v10, p10

    .line 193
    .line 194
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/ui/modal/f0;-><init>(LO0/i;Lxh/Q;JLH0/h;JLH0/h;LH0/h;I)V

    .line 195
    .line 196
    .line 197
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 198
    .line 199
    :cond_7
    return-void
.end method

.method public static final b(IIJLO0/i;Lz0/n;)V
    .locals 15

    .line 1
    const v0, -0x2c9144d1

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p5

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v11

    .line 10
    and-int/lit8 v0, p0, 0x30

    .line 11
    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    and-int/lit8 v0, p1, 0x2

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    move-wide/from16 v0, p2

    .line 19
    .line 20
    invoke-virtual {v11, v0, v1}, Lz0/q;->f(J)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    const/16 v2, 0x20

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-wide/from16 v0, p2

    .line 30
    .line 31
    :cond_1
    const/16 v2, 0x10

    .line 32
    .line 33
    :goto_0
    or-int/2addr v2, p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move-wide/from16 v0, p2

    .line 36
    .line 37
    move v2, p0

    .line 38
    :goto_1
    and-int/lit8 v3, v2, 0x13

    .line 39
    .line 40
    const/16 v4, 0x12

    .line 41
    .line 42
    if-ne v3, v4, :cond_4

    .line 43
    .line 44
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_3

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_3
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 52
    .line 53
    .line 54
    move-object/from16 v14, p4

    .line 55
    .line 56
    move-wide v8, v0

    .line 57
    goto/16 :goto_7

    .line 58
    .line 59
    :cond_4
    :goto_2
    invoke-virtual {v11}, Lz0/q;->z0()V

    .line 60
    .line 61
    .line 62
    and-int/lit8 v3, p0, 0x1

    .line 63
    .line 64
    if-eqz v3, :cond_7

    .line 65
    .line 66
    invoke-virtual {v11}, Lz0/q;->g0()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_5

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_5
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 74
    .line 75
    .line 76
    and-int/lit8 v3, p1, 0x2

    .line 77
    .line 78
    if-eqz v3, :cond_6

    .line 79
    .line 80
    :goto_3
    and-int/lit8 v2, v2, -0x71

    .line 81
    .line 82
    :cond_6
    move-wide v3, v0

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    :goto_4
    and-int/lit8 v3, p1, 0x2

    .line 85
    .line 86
    if-eqz v3, :cond_6

    .line 87
    .line 88
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 89
    .line 90
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lbc/a;

    .line 95
    .line 96
    iget-wide v0, v0, Lbc/a;->D:J

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :goto_5
    invoke-virtual {v11}, Lz0/q;->Z()V

    .line 100
    .line 101
    .line 102
    const/4 v0, 0x0

    .line 103
    const/4 v1, 0x3

    .line 104
    move-object/from16 v14, p4

    .line 105
    .line 106
    invoke-static {v14, v0, v1}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const/high16 v5, 0x3f800000    # 1.0f

    .line 111
    .line 112
    invoke-static {v0, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 117
    .line 118
    const/4 v6, 0x0

    .line 119
    invoke-static {v5, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    iget-wide v6, v11, Lz0/q;->T:J

    .line 124
    .line 125
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    invoke-static {v0, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 138
    .line 139
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 143
    .line 144
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 145
    .line 146
    .line 147
    iget-boolean v9, v11, Lz0/q;->S:Z

    .line 148
    .line 149
    if-eqz v9, :cond_8

    .line 150
    .line 151
    invoke-virtual {v11, v8}, Lz0/q;->H(Loi/a;)V

    .line 152
    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_8
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 156
    .line 157
    .line 158
    :goto_6
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 159
    .line 160
    invoke-static {v5, v8, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 161
    .line 162
    .line 163
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 164
    .line 165
    invoke-static {v7, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 166
    .line 167
    .line 168
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 173
    .line 174
    invoke-static {v11, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 175
    .line 176
    .line 177
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 178
    .line 179
    invoke-static {v11, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 180
    .line 181
    .line 182
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 183
    .line 184
    invoke-static {v0, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 185
    .line 186
    .line 187
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 188
    .line 189
    const v5, 0x3dcccccd    # 0.1f

    .line 190
    .line 191
    .line 192
    invoke-static {v0, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    const v5, 0x3e4ccccd    # 0.2f

    .line 197
    .line 198
    .line 199
    invoke-static {v0, v5}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    const/16 v5, 0xc

    .line 204
    .line 205
    int-to-float v5, v5

    .line 206
    invoke-static {v5}, La0/h;->a(F)La0/g;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    sget-object v10, Lcom/apple/android/music/ui/modal/O;->b:LH0/h;

    .line 211
    .line 212
    shl-int/lit8 v1, v2, 0x3

    .line 213
    .line 214
    and-int/lit16 v1, v1, 0x380

    .line 215
    .line 216
    const v2, 0xc00006

    .line 217
    .line 218
    .line 219
    or-int v12, v1, v2

    .line 220
    .line 221
    const/4 v8, 0x0

    .line 222
    const/4 v9, 0x0

    .line 223
    move-object v2, v5

    .line 224
    const-wide/16 v5, 0x0

    .line 225
    .line 226
    const/4 v7, 0x0

    .line 227
    const/16 v13, 0x78

    .line 228
    .line 229
    move-object v1, v0

    .line 230
    invoke-static/range {v1 .. v13}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 231
    .line 232
    .line 233
    const/4 v0, 0x1

    .line 234
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 235
    .line 236
    .line 237
    move-wide v8, v3

    .line 238
    :goto_7
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    if-eqz v0, :cond_9

    .line 243
    .line 244
    new-instance v5, Lcom/apple/android/music/ui/modal/i0;

    .line 245
    .line 246
    move v6, p0

    .line 247
    move/from16 v7, p1

    .line 248
    .line 249
    move-object v10, v14

    .line 250
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/ui/modal/i0;-><init>(IIJLO0/i;)V

    .line 251
    .line 252
    .line 253
    iput-object v5, v0, Lz0/S0;->d:Loi/p;

    .line 254
    .line 255
    :cond_9
    return-void
.end method
