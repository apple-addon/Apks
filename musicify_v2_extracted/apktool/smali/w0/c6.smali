.class public final Lw0/c6;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:LS/T0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Lw0/c6;->a:F

    .line 4
    .line 5
    const/16 v1, 0x18

    .line 6
    .line 7
    int-to-float v1, v1

    .line 8
    sput v1, Lw0/c6;->b:F

    .line 9
    .line 10
    const/16 v1, 0x28

    .line 11
    .line 12
    int-to-float v1, v1

    .line 13
    sput v1, Lw0/c6;->c:F

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    int-to-float v1, v1

    .line 18
    new-instance v2, LS/T0;

    .line 19
    .line 20
    invoke-direct {v2, v1, v0, v1, v0}, LS/T0;-><init>(FFFF)V

    .line 21
    .line 22
    .line 23
    sput-object v2, Lw0/c6;->d:LS/T0;

    .line 24
    .line 25
    return-void
.end method

.method public static final a(Lw0/e6;LO0/i$a;FLV0/f0;JJFFLH0/h;Lz0/n;I)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v11, p10

    .line 4
    .line 5
    move/from16 v12, p12

    .line 6
    .line 7
    const v0, -0x147d586e

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p11

    .line 11
    .line 12
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    and-int/lit8 v2, v12, 0x6

    .line 17
    .line 18
    if-nez v2, :cond_2

    .line 19
    .line 20
    and-int/lit8 v2, v12, 0x8

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    :goto_0
    if-eqz v2, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_1
    or-int/2addr v2, v12

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v2, v12

    .line 41
    :goto_2
    or-int/lit16 v3, v2, 0xdb0

    .line 42
    .line 43
    and-int/lit16 v4, v12, 0x6000

    .line 44
    .line 45
    if-nez v4, :cond_3

    .line 46
    .line 47
    or-int/lit16 v3, v2, 0x2db0

    .line 48
    .line 49
    :cond_3
    const/high16 v2, 0x30000

    .line 50
    .line 51
    and-int/2addr v2, v12

    .line 52
    if-nez v2, :cond_4

    .line 53
    .line 54
    const/high16 v2, 0x10000

    .line 55
    .line 56
    or-int/2addr v3, v2

    .line 57
    :cond_4
    const/high16 v2, 0x180000

    .line 58
    .line 59
    and-int/2addr v2, v12

    .line 60
    if-nez v2, :cond_5

    .line 61
    .line 62
    const/high16 v2, 0x80000

    .line 63
    .line 64
    or-int/2addr v3, v2

    .line 65
    :cond_5
    const/high16 v2, 0x6c00000

    .line 66
    .line 67
    or-int/2addr v2, v3

    .line 68
    const/high16 v3, 0x30000000

    .line 69
    .line 70
    and-int/2addr v3, v12

    .line 71
    if-nez v3, :cond_7

    .line 72
    .line 73
    invoke-virtual {v0, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_6

    .line 78
    .line 79
    const/high16 v3, 0x20000000

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_6
    const/high16 v3, 0x10000000

    .line 83
    .line 84
    :goto_3
    or-int/2addr v2, v3

    .line 85
    :cond_7
    const v3, 0x12492493

    .line 86
    .line 87
    .line 88
    and-int/2addr v3, v2

    .line 89
    const v4, 0x12492492

    .line 90
    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    const/4 v6, 0x1

    .line 94
    if-eq v3, v4, :cond_8

    .line 95
    .line 96
    move v3, v6

    .line 97
    goto :goto_4

    .line 98
    :cond_8
    move v3, v5

    .line 99
    :goto_4
    and-int/lit8 v4, v2, 0x1

    .line 100
    .line 101
    invoke-virtual {v0, v4, v3}, Lz0/q;->s(IZ)Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_b

    .line 106
    .line 107
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 108
    .line 109
    .line 110
    and-int/lit8 v3, v12, 0x1

    .line 111
    .line 112
    const v4, -0x3fe001

    .line 113
    .line 114
    .line 115
    if-eqz v3, :cond_a

    .line 116
    .line 117
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_9

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_9
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 125
    .line 126
    .line 127
    and-int/2addr v2, v4

    .line 128
    move-object/from16 v13, p1

    .line 129
    .line 130
    move/from16 v7, p2

    .line 131
    .line 132
    move-object/from16 v14, p3

    .line 133
    .line 134
    move-wide/from16 v9, p4

    .line 135
    .line 136
    move-wide/from16 v15, p6

    .line 137
    .line 138
    move/from16 v19, p8

    .line 139
    .line 140
    move/from16 v20, p9

    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_a
    :goto_5
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 144
    .line 145
    sget v7, Lw0/V5;->a:F

    .line 146
    .line 147
    sget-object v8, Ly0/F;->b:Ly0/J;

    .line 148
    .line 149
    invoke-static {v8, v0}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    sget-object v9, Ly0/F;->c:Ly0/m;

    .line 154
    .line 155
    invoke-static {v9, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 156
    .line 157
    .line 158
    move-result-wide v9

    .line 159
    sget-object v13, Ly0/F;->a:Ly0/m;

    .line 160
    .line 161
    invoke-static {v13, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 162
    .line 163
    .line 164
    move-result-wide v13

    .line 165
    and-int/2addr v2, v4

    .line 166
    int-to-float v4, v5

    .line 167
    int-to-float v15, v5

    .line 168
    move/from16 v19, v4

    .line 169
    .line 170
    move/from16 v20, v15

    .line 171
    .line 172
    move-wide v15, v13

    .line 173
    move-object v13, v3

    .line 174
    move-object v14, v8

    .line 175
    :goto_6
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 176
    .line 177
    .line 178
    const v3, -0x66828db7

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 185
    .line 186
    .line 187
    new-instance v3, Lw0/Y5;

    .line 188
    .line 189
    invoke-direct {v3, v7, v9, v10, v11}, Lw0/Y5;-><init>(FJLH0/h;)V

    .line 190
    .line 191
    .line 192
    const v4, -0x5dd15193

    .line 193
    .line 194
    .line 195
    invoke-static {v4, v6, v3, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 196
    .line 197
    .line 198
    move-result-object v22

    .line 199
    shr-int/lit8 v2, v2, 0x9

    .line 200
    .line 201
    const v3, 0xe000

    .line 202
    .line 203
    .line 204
    and-int/2addr v3, v2

    .line 205
    const/high16 v4, 0xc00000

    .line 206
    .line 207
    or-int/2addr v3, v4

    .line 208
    const/high16 v4, 0x70000

    .line 209
    .line 210
    and-int/2addr v2, v4

    .line 211
    or-int v24, v3, v2

    .line 212
    .line 213
    const-wide/16 v17, 0x0

    .line 214
    .line 215
    const/16 v21, 0x0

    .line 216
    .line 217
    const/16 v25, 0x48

    .line 218
    .line 219
    move-object/from16 v23, v0

    .line 220
    .line 221
    invoke-static/range {v13 .. v25}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 222
    .line 223
    .line 224
    move v3, v7

    .line 225
    move-wide v5, v9

    .line 226
    move-object v2, v13

    .line 227
    move-object v4, v14

    .line 228
    move-wide v7, v15

    .line 229
    move/from16 v9, v19

    .line 230
    .line 231
    move/from16 v10, v20

    .line 232
    .line 233
    goto :goto_7

    .line 234
    :cond_b
    move-object/from16 v23, v0

    .line 235
    .line 236
    invoke-virtual/range {v23 .. v23}, Lz0/q;->I()V

    .line 237
    .line 238
    .line 239
    move-object/from16 v2, p1

    .line 240
    .line 241
    move/from16 v3, p2

    .line 242
    .line 243
    move-object/from16 v4, p3

    .line 244
    .line 245
    move-wide/from16 v5, p4

    .line 246
    .line 247
    move-wide/from16 v7, p6

    .line 248
    .line 249
    move/from16 v9, p8

    .line 250
    .line 251
    move/from16 v10, p9

    .line 252
    .line 253
    :goto_7
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 254
    .line 255
    .line 256
    move-result-object v13

    .line 257
    if-eqz v13, :cond_c

    .line 258
    .line 259
    new-instance v0, Lw0/W5;

    .line 260
    .line 261
    invoke-direct/range {v0 .. v12}, Lw0/W5;-><init>(Lw0/e6;LO0/i$a;FLV0/f0;JJFFLH0/h;I)V

    .line 262
    .line 263
    .line 264
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 265
    .line 266
    :cond_c
    return-void
.end method

.method public static final b(Lw0/d6;LH0/h;Lw0/i6;LO0/i$a;ZLH0/h;Lz0/n;I)V
    .locals 12

    .line 1
    move-object/from16 v6, p5

    .line 2
    .line 3
    move/from16 v7, p7

    .line 4
    .line 5
    const v0, -0x11825480

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p6

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    and-int/lit8 v0, v7, 0x6

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v7

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v0, v7

    .line 30
    :goto_1
    and-int/lit8 v1, v7, 0x30

    .line 31
    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {v4, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    const/16 v1, 0x20

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/16 v1, 0x10

    .line 44
    .line 45
    :goto_2
    or-int/2addr v0, v1

    .line 46
    :cond_3
    and-int/lit16 v1, v7, 0x180

    .line 47
    .line 48
    if-nez v1, :cond_6

    .line 49
    .line 50
    and-int/lit16 v1, v7, 0x200

    .line 51
    .line 52
    if-nez v1, :cond_4

    .line 53
    .line 54
    invoke-virtual {v4, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    invoke-virtual {v4, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    :goto_3
    if-eqz v1, :cond_5

    .line 64
    .line 65
    const/16 v1, 0x100

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_5
    const/16 v1, 0x80

    .line 69
    .line 70
    :goto_4
    or-int/2addr v0, v1

    .line 71
    :cond_6
    const v1, 0xdb6c00

    .line 72
    .line 73
    .line 74
    or-int/2addr v0, v1

    .line 75
    const/high16 v1, 0x6000000

    .line 76
    .line 77
    and-int/2addr v1, v7

    .line 78
    if-nez v1, :cond_8

    .line 79
    .line 80
    invoke-virtual {v4, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_7

    .line 85
    .line 86
    const/high16 v1, 0x4000000

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_7
    const/high16 v1, 0x2000000

    .line 90
    .line 91
    :goto_5
    or-int/2addr v0, v1

    .line 92
    :cond_8
    const v1, 0x2492493

    .line 93
    .line 94
    .line 95
    and-int/2addr v1, v0

    .line 96
    const/4 v8, 0x1

    .line 97
    const v3, 0x2492492

    .line 98
    .line 99
    .line 100
    if-eq v1, v3, :cond_9

    .line 101
    .line 102
    move v1, v8

    .line 103
    goto :goto_6

    .line 104
    :cond_9
    const/4 v1, 0x0

    .line 105
    :goto_6
    and-int/lit8 v3, v0, 0x1

    .line 106
    .line 107
    invoke-virtual {v4, v3, v1}, Lz0/q;->s(IZ)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-eqz v1, :cond_c

    .line 112
    .line 113
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 114
    .line 115
    iget-object v1, p2, Lw0/i6;->b:LI/b0;

    .line 116
    .line 117
    const-string v3, "tooltip transition"

    .line 118
    .line 119
    const/16 v5, 0x30

    .line 120
    .line 121
    invoke-static {v1, v3, v4, v5}, LI/P0;->d(LI/b0;Ljava/lang/String;Lz0/n;I)LI/C0;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 130
    .line 131
    if-ne v3, v5, :cond_a

    .line 132
    .line 133
    const/4 v3, 0x0

    .line 134
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-virtual {v4, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_a
    check-cast v3, Lz0/t0;

    .line 142
    .line 143
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    if-ne v10, v5, :cond_b

    .line 148
    .line 149
    new-instance v10, Lw0/f6;

    .line 150
    .line 151
    new-instance v5, Lg0/s;

    .line 152
    .line 153
    const/4 v11, 0x1

    .line 154
    invoke-direct {v5, v3, v11}, Lg0/s;-><init>(Lz0/t0;I)V

    .line 155
    .line 156
    .line 157
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :cond_b
    check-cast v10, Lw0/f6;

    .line 164
    .line 165
    new-instance v5, Lw0/a6;

    .line 166
    .line 167
    invoke-direct {v5, v3, v6}, Lw0/a6;-><init>(Lz0/t0;LH0/h;)V

    .line 168
    .line 169
    .line 170
    const v3, -0x16cb6ae

    .line 171
    .line 172
    .line 173
    invoke-static {v3, v8, v5, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    new-instance v5, Lw0/Z5;

    .line 178
    .line 179
    invoke-direct {v5, v1, p1, v10}, Lw0/Z5;-><init>(LI/C0;LH0/h;Lw0/f6;)V

    .line 180
    .line 181
    .line 182
    const v1, -0x1f6f824a

    .line 183
    .line 184
    .line 185
    invoke-static {v1, v8, v5, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    and-int/lit8 v5, v0, 0xe

    .line 190
    .line 191
    const v10, 0x6000030

    .line 192
    .line 193
    .line 194
    or-int/2addr v5, v10

    .line 195
    and-int/lit16 v10, v0, 0x380

    .line 196
    .line 197
    or-int/2addr v5, v10

    .line 198
    and-int/lit16 v10, v0, 0x1c00

    .line 199
    .line 200
    or-int/2addr v5, v10

    .line 201
    const v10, 0xe000

    .line 202
    .line 203
    .line 204
    and-int/2addr v10, v0

    .line 205
    or-int/2addr v5, v10

    .line 206
    const/high16 v10, 0x70000

    .line 207
    .line 208
    and-int/2addr v10, v0

    .line 209
    or-int/2addr v5, v10

    .line 210
    const/high16 v10, 0x380000

    .line 211
    .line 212
    and-int/2addr v10, v0

    .line 213
    or-int/2addr v5, v10

    .line 214
    const/high16 v10, 0x1c00000

    .line 215
    .line 216
    and-int/2addr v0, v10

    .line 217
    or-int/2addr v5, v0

    .line 218
    move-object v0, p0

    .line 219
    move-object v2, p2

    .line 220
    invoke-static/range {v0 .. v5}, Lx0/K;->a(Lw0/d6;LH0/h;Lw0/i6;LH0/h;Lz0/n;I)V

    .line 221
    .line 222
    .line 223
    move v5, v8

    .line 224
    goto :goto_7

    .line 225
    :cond_c
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 226
    .line 227
    .line 228
    move-object v9, p3

    .line 229
    move/from16 v5, p4

    .line 230
    .line 231
    :goto_7
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    if-eqz v8, :cond_d

    .line 236
    .line 237
    new-instance v0, Lw0/X5;

    .line 238
    .line 239
    move-object v1, p0

    .line 240
    move-object v2, p1

    .line 241
    move-object v3, p2

    .line 242
    move-object v4, v9

    .line 243
    invoke-direct/range {v0 .. v7}, Lw0/X5;-><init>(Lw0/d6;LH0/h;Lw0/i6;LO0/i$a;ZLH0/h;I)V

    .line 244
    .line 245
    .line 246
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 247
    .line 248
    :cond_d
    return-void
.end method

.method public static final c(Lz0/n;)Lw0/i6;
    .locals 3

    .line 1
    sget-object v0, Lx0/y;->a:LK/Q0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p0, v1}, Lz0/n;->c(Z)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-interface {p0, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    or-int/2addr v1, v2

    .line 13
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 20
    .line 21
    if-ne v2, v1, :cond_1

    .line 22
    .line 23
    :cond_0
    new-instance v2, Lw0/i6;

    .line 24
    .line 25
    invoke-direct {v2, v0}, Lw0/i6;-><init>(LK/Q0;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p0, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    check-cast v2, Lw0/i6;

    .line 32
    .line 33
    return-object v2
.end method
