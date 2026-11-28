.class public final LSb/i3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(FLw0/M4;LO0/i$a;Lw0/r4;ZLz0/n;I)V
    .locals 17

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v7, p3

    .line 6
    .line 7
    move/from16 v8, p4

    .line 8
    .line 9
    move/from16 v9, p6

    .line 10
    .line 11
    const-string v0, "sliderState"

    .line 12
    .line 13
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v0, -0x3c7306d0

    .line 17
    .line 18
    .line 19
    move-object/from16 v3, p5

    .line 20
    .line 21
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v10

    .line 25
    and-int/lit8 v0, v9, 0x6

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v10, v1}, Lz0/q;->d(F)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    move v0, v3

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x2

    .line 39
    :goto_0
    or-int/2addr v0, v9

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v0, v9

    .line 42
    :goto_1
    and-int/lit8 v4, v9, 0x30

    .line 43
    .line 44
    const/16 v5, 0x20

    .line 45
    .line 46
    if-nez v4, :cond_4

    .line 47
    .line 48
    and-int/lit8 v4, v9, 0x40

    .line 49
    .line 50
    if-nez v4, :cond_2

    .line 51
    .line 52
    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    invoke-virtual {v10, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    :goto_2
    if-eqz v4, :cond_3

    .line 62
    .line 63
    move v4, v5

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    const/16 v4, 0x10

    .line 66
    .line 67
    :goto_3
    or-int/2addr v0, v4

    .line 68
    :cond_4
    or-int/lit16 v0, v0, 0x180

    .line 69
    .line 70
    and-int/lit16 v4, v9, 0xc00

    .line 71
    .line 72
    if-nez v4, :cond_6

    .line 73
    .line 74
    invoke-virtual {v10, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_5

    .line 79
    .line 80
    const/16 v4, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_5
    const/16 v4, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v4

    .line 86
    :cond_6
    and-int/lit16 v4, v9, 0x6000

    .line 87
    .line 88
    if-nez v4, :cond_8

    .line 89
    .line 90
    invoke-virtual {v10, v8}, Lz0/q;->c(Z)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_7

    .line 95
    .line 96
    const/16 v4, 0x4000

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_7
    const/16 v4, 0x2000

    .line 100
    .line 101
    :goto_5
    or-int/2addr v0, v4

    .line 102
    :cond_8
    and-int/lit16 v4, v0, 0x2493

    .line 103
    .line 104
    const/16 v6, 0x2492

    .line 105
    .line 106
    if-ne v4, v6, :cond_a

    .line 107
    .line 108
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-nez v4, :cond_9

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_9
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 116
    .line 117
    .line 118
    move-object/from16 v3, p2

    .line 119
    .line 120
    goto/16 :goto_b

    .line 121
    .line 122
    :cond_a
    :goto_6
    invoke-virtual {v10}, Lz0/q;->z0()V

    .line 123
    .line 124
    .line 125
    and-int/lit8 v4, v9, 0x1

    .line 126
    .line 127
    if-eqz v4, :cond_c

    .line 128
    .line 129
    invoke-virtual {v10}, Lz0/q;->g0()Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_b

    .line 134
    .line 135
    goto :goto_7

    .line 136
    :cond_b
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 137
    .line 138
    .line 139
    move-object/from16 v11, p2

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_c
    :goto_7
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 143
    .line 144
    move-object v11, v4

    .line 145
    :goto_8
    invoke-virtual {v10}, Lz0/q;->Z()V

    .line 146
    .line 147
    .line 148
    const/4 v12, 0x0

    .line 149
    invoke-virtual {v7, v8, v12}, Lw0/r4;->a(ZZ)J

    .line 150
    .line 151
    .line 152
    move-result-wide v13

    .line 153
    const/4 v4, 0x1

    .line 154
    move-wide v15, v13

    .line 155
    invoke-virtual {v7, v8, v4}, Lw0/r4;->a(ZZ)J

    .line 156
    .line 157
    .line 158
    move-result-wide v12

    .line 159
    const/high16 v6, 0x3f800000    # 1.0f

    .line 160
    .line 161
    invoke-static {v11, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    invoke-static {v6, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 166
    .line 167
    .line 168
    move-result-object v14

    .line 169
    const v6, 0x3d9fea88

    .line 170
    .line 171
    .line 172
    invoke-virtual {v10, v6}, Lz0/q;->P(I)V

    .line 173
    .line 174
    .line 175
    and-int/lit8 v6, v0, 0xe

    .line 176
    .line 177
    if-ne v6, v3, :cond_d

    .line 178
    .line 179
    move v3, v4

    .line 180
    goto :goto_9

    .line 181
    :cond_d
    const/4 v3, 0x0

    .line 182
    :goto_9
    and-int/lit8 v6, v0, 0x70

    .line 183
    .line 184
    if-eq v6, v5, :cond_f

    .line 185
    .line 186
    and-int/lit8 v0, v0, 0x40

    .line 187
    .line 188
    if-eqz v0, :cond_e

    .line 189
    .line 190
    invoke-virtual {v10, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_e

    .line 195
    .line 196
    goto :goto_a

    .line 197
    :cond_e
    const/4 v4, 0x0

    .line 198
    :cond_f
    :goto_a
    or-int v0, v3, v4

    .line 199
    .line 200
    move-wide v3, v15

    .line 201
    invoke-virtual {v10, v3, v4}, Lz0/q;->f(J)Z

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    or-int/2addr v0, v5

    .line 206
    invoke-virtual {v10, v12, v13}, Lz0/q;->f(J)Z

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    or-int/2addr v0, v5

    .line 211
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    if-nez v0, :cond_10

    .line 216
    .line 217
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 218
    .line 219
    if-ne v5, v0, :cond_11

    .line 220
    .line 221
    :cond_10
    new-instance v0, LSb/g3;

    .line 222
    .line 223
    move-wide v5, v12

    .line 224
    invoke-direct/range {v0 .. v6}, LSb/g3;-><init>(FLw0/M4;JJ)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    move-object v5, v0

    .line 231
    :cond_11
    check-cast v5, Loi/l;

    .line 232
    .line 233
    const/4 v0, 0x0

    .line 234
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 235
    .line 236
    .line 237
    invoke-static {v14, v5, v10, v0}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 238
    .line 239
    .line 240
    move-object v3, v11

    .line 241
    :goto_b
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 242
    .line 243
    .line 244
    move-result-object v10

    .line 245
    if-eqz v10, :cond_12

    .line 246
    .line 247
    new-instance v0, LSb/h3;

    .line 248
    .line 249
    move/from16 v1, p0

    .line 250
    .line 251
    move-object/from16 v2, p1

    .line 252
    .line 253
    move-object v4, v7

    .line 254
    move v5, v8

    .line 255
    move v6, v9

    .line 256
    invoke-direct/range {v0 .. v6}, LSb/h3;-><init>(FLw0/M4;LO0/i$a;Lw0/r4;ZI)V

    .line 257
    .line 258
    .line 259
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 260
    .line 261
    :cond_12
    return-void
.end method
