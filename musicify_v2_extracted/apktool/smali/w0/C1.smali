.class public final Lw0/C1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;FJLz0/n;II)V
    .locals 16

    .line 1
    move/from16 v5, p5

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    const/4 v1, 0x4

    .line 5
    const v2, 0x47a9d25

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p4

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v3, 0x1

    .line 15
    and-int/lit8 v4, p6, 0x1

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    or-int/lit8 v6, v5, 0x6

    .line 20
    .line 21
    move v7, v6

    .line 22
    move-object/from16 v6, p0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v6, v5, 0x6

    .line 26
    .line 27
    if-nez v6, :cond_2

    .line 28
    .line 29
    move-object/from16 v6, p0

    .line 30
    .line 31
    invoke-virtual {v2, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    if-eqz v7, :cond_1

    .line 36
    .line 37
    move v7, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move v7, v0

    .line 40
    :goto_0
    or-int/2addr v7, v5

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move-object/from16 v6, p0

    .line 43
    .line 44
    move v7, v5

    .line 45
    :goto_1
    and-int/lit8 v0, p6, 0x2

    .line 46
    .line 47
    const/16 v8, 0x20

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    or-int/lit8 v7, v7, 0x30

    .line 52
    .line 53
    :cond_3
    move/from16 v9, p1

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_4
    and-int/lit8 v9, v5, 0x30

    .line 57
    .line 58
    if-nez v9, :cond_3

    .line 59
    .line 60
    move/from16 v9, p1

    .line 61
    .line 62
    invoke-virtual {v2, v9}, Lz0/q;->d(F)Z

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    if-eqz v10, :cond_5

    .line 67
    .line 68
    move v10, v8

    .line 69
    goto :goto_2

    .line 70
    :cond_5
    const/16 v10, 0x10

    .line 71
    .line 72
    :goto_2
    or-int/2addr v7, v10

    .line 73
    :goto_3
    and-int/lit16 v10, v5, 0x180

    .line 74
    .line 75
    const/16 v11, 0x100

    .line 76
    .line 77
    if-nez v10, :cond_7

    .line 78
    .line 79
    and-int/lit8 v10, p6, 0x4

    .line 80
    .line 81
    move-wide/from16 v12, p2

    .line 82
    .line 83
    if-nez v10, :cond_6

    .line 84
    .line 85
    invoke-virtual {v2, v12, v13}, Lz0/q;->f(J)Z

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    if-eqz v10, :cond_6

    .line 90
    .line 91
    move v10, v11

    .line 92
    goto :goto_4

    .line 93
    :cond_6
    const/16 v10, 0x80

    .line 94
    .line 95
    :goto_4
    or-int/2addr v7, v10

    .line 96
    goto :goto_5

    .line 97
    :cond_7
    move-wide/from16 v12, p2

    .line 98
    .line 99
    :goto_5
    and-int/lit16 v10, v7, 0x93

    .line 100
    .line 101
    const/16 v14, 0x92

    .line 102
    .line 103
    const/4 v15, 0x0

    .line 104
    if-eq v10, v14, :cond_8

    .line 105
    .line 106
    move v10, v3

    .line 107
    goto :goto_6

    .line 108
    :cond_8
    move v10, v15

    .line 109
    :goto_6
    and-int/lit8 v14, v7, 0x1

    .line 110
    .line 111
    invoke-virtual {v2, v14, v10}, Lz0/q;->s(IZ)Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-eqz v10, :cond_15

    .line 116
    .line 117
    invoke-virtual {v2}, Lz0/q;->z0()V

    .line 118
    .line 119
    .line 120
    and-int/lit8 v10, v5, 0x1

    .line 121
    .line 122
    if-eqz v10, :cond_b

    .line 123
    .line 124
    invoke-virtual {v2}, Lz0/q;->g0()Z

    .line 125
    .line 126
    .line 127
    move-result v10

    .line 128
    if-eqz v10, :cond_9

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_9
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 132
    .line 133
    .line 134
    and-int/lit8 v0, p6, 0x4

    .line 135
    .line 136
    if-eqz v0, :cond_a

    .line 137
    .line 138
    and-int/lit16 v7, v7, -0x381

    .line 139
    .line 140
    :cond_a
    move-object v4, v6

    .line 141
    goto :goto_9

    .line 142
    :cond_b
    :goto_7
    if-eqz v4, :cond_c

    .line 143
    .line 144
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 145
    .line 146
    goto :goto_8

    .line 147
    :cond_c
    move-object v4, v6

    .line 148
    :goto_8
    if-eqz v0, :cond_d

    .line 149
    .line 150
    sget v0, Lw0/z1;->a:F

    .line 151
    .line 152
    move v9, v0

    .line 153
    :cond_d
    and-int/lit8 v0, p6, 0x4

    .line 154
    .line 155
    if-eqz v0, :cond_e

    .line 156
    .line 157
    sget v0, Lw0/z1;->a:F

    .line 158
    .line 159
    sget-object v0, Ly0/p;->a:Ly0/m;

    .line 160
    .line 161
    invoke-static {v0, v2}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 162
    .line 163
    .line 164
    move-result-wide v0

    .line 165
    and-int/lit16 v7, v7, -0x381

    .line 166
    .line 167
    move-wide v12, v0

    .line 168
    :cond_e
    :goto_9
    invoke-virtual {v2}, Lz0/q;->Z()V

    .line 169
    .line 170
    .line 171
    const/high16 v0, 0x3f800000    # 1.0f

    .line 172
    .line 173
    invoke-static {v4, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-static {v0, v9}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    and-int/lit8 v1, v7, 0x70

    .line 182
    .line 183
    if-ne v1, v8, :cond_f

    .line 184
    .line 185
    move v1, v3

    .line 186
    goto :goto_a

    .line 187
    :cond_f
    move v1, v15

    .line 188
    :goto_a
    and-int/lit16 v6, v7, 0x380

    .line 189
    .line 190
    xor-int/lit16 v6, v6, 0x180

    .line 191
    .line 192
    if-le v6, v11, :cond_10

    .line 193
    .line 194
    invoke-virtual {v2, v12, v13}, Lz0/q;->f(J)Z

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    if-nez v6, :cond_12

    .line 199
    .line 200
    :cond_10
    and-int/lit16 v6, v7, 0x180

    .line 201
    .line 202
    if-ne v6, v11, :cond_11

    .line 203
    .line 204
    goto :goto_b

    .line 205
    :cond_11
    move v3, v15

    .line 206
    :cond_12
    :goto_b
    or-int/2addr v1, v3

    .line 207
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    if-nez v1, :cond_13

    .line 212
    .line 213
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 214
    .line 215
    if-ne v3, v1, :cond_14

    .line 216
    .line 217
    :cond_13
    new-instance v3, Lw0/A1;

    .line 218
    .line 219
    invoke-direct {v3, v12, v13, v9}, Lw0/A1;-><init>(JF)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v2, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    :cond_14
    check-cast v3, Loi/l;

    .line 226
    .line 227
    invoke-static {v0, v3, v2, v15}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 228
    .line 229
    .line 230
    move-object v1, v4

    .line 231
    :goto_c
    move-object v0, v2

    .line 232
    move v2, v9

    .line 233
    move-wide v3, v12

    .line 234
    goto :goto_d

    .line 235
    :cond_15
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 236
    .line 237
    .line 238
    move-object v1, v6

    .line 239
    goto :goto_c

    .line 240
    :goto_d
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 241
    .line 242
    .line 243
    move-result-object v7

    .line 244
    if-eqz v7, :cond_16

    .line 245
    .line 246
    new-instance v0, Lw0/B1;

    .line 247
    .line 248
    move/from16 v6, p6

    .line 249
    .line 250
    invoke-direct/range {v0 .. v6}, Lw0/B1;-><init>(LO0/i;FJII)V

    .line 251
    .line 252
    .line 253
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 254
    .line 255
    :cond_16
    return-void
.end method
