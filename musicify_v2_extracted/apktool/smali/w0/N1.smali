.class public final Lw0/N1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;LV0/f0;Lw0/H1;LH0/h;Lz0/n;I)V
    .locals 8

    .line 1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 2
    .line 3
    const v1, -0x17caf9fa

    .line 4
    .line 5
    .line 6
    invoke-interface {p4, v1}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v6

    .line 10
    and-int/lit8 p4, p5, 0x6

    .line 11
    .line 12
    if-nez p4, :cond_1

    .line 13
    .line 14
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p4

    .line 18
    if-eqz p4, :cond_0

    .line 19
    .line 20
    const/4 p4, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p4, 0x2

    .line 23
    :goto_0
    or-int/2addr p4, p5

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move p4, p5

    .line 26
    :goto_1
    and-int/lit8 v1, p5, 0x30

    .line 27
    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x20

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x10

    .line 40
    .line 41
    :goto_2
    or-int/2addr p4, v0

    .line 42
    :cond_3
    and-int/lit16 v0, p5, 0x180

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    if-nez v0, :cond_5

    .line 46
    .line 47
    invoke-virtual {v6, v1}, Lz0/q;->c(Z)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    const/16 v0, 0x100

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_4
    const/16 v0, 0x80

    .line 57
    .line 58
    :goto_3
    or-int/2addr p4, v0

    .line 59
    :cond_5
    and-int/lit16 v0, p5, 0xc00

    .line 60
    .line 61
    if-nez v0, :cond_6

    .line 62
    .line 63
    or-int/lit16 p4, p4, 0x400

    .line 64
    .line 65
    :cond_6
    and-int/lit16 v0, p5, 0x6000

    .line 66
    .line 67
    if-nez v0, :cond_8

    .line 68
    .line 69
    invoke-virtual {v6, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_7

    .line 74
    .line 75
    const/16 v0, 0x4000

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_7
    const/16 v0, 0x2000

    .line 79
    .line 80
    :goto_4
    or-int/2addr p4, v0

    .line 81
    :cond_8
    const/high16 v0, 0x30000

    .line 82
    .line 83
    or-int/2addr p4, v0

    .line 84
    const/high16 v2, 0x180000

    .line 85
    .line 86
    and-int/2addr v2, p5

    .line 87
    if-nez v2, :cond_a

    .line 88
    .line 89
    invoke-virtual {v6, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_9

    .line 94
    .line 95
    const/high16 v2, 0x100000

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_9
    const/high16 v2, 0x80000

    .line 99
    .line 100
    :goto_5
    or-int/2addr p4, v2

    .line 101
    :cond_a
    const v2, 0x92493

    .line 102
    .line 103
    .line 104
    and-int/2addr v2, p4

    .line 105
    const v3, 0x92492

    .line 106
    .line 107
    .line 108
    if-eq v2, v3, :cond_b

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_b
    const/4 v1, 0x0

    .line 112
    :goto_6
    and-int/lit8 v2, p4, 0x1

    .line 113
    .line 114
    invoke-virtual {v6, v2, v1}, Lz0/q;->s(IZ)Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_e

    .line 119
    .line 120
    invoke-virtual {v6}, Lz0/q;->z0()V

    .line 121
    .line 122
    .line 123
    and-int/lit8 v1, p5, 0x1

    .line 124
    .line 125
    if-eqz v1, :cond_d

    .line 126
    .line 127
    invoke-virtual {v6}, Lz0/q;->g0()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_c

    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_c
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 135
    .line 136
    .line 137
    :goto_7
    and-int/lit16 p4, p4, -0x1c01

    .line 138
    .line 139
    move-object v3, p1

    .line 140
    goto :goto_9

    .line 141
    :cond_d
    :goto_8
    sget-object p1, Ly0/N;->b:Ly0/J;

    .line 142
    .line 143
    invoke-static {p1, v6}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    goto :goto_7

    .line 148
    :goto_9
    invoke-virtual {v6}, Lz0/q;->Z()V

    .line 149
    .line 150
    .line 151
    and-int/lit8 p1, p4, 0xe

    .line 152
    .line 153
    or-int/2addr p1, v0

    .line 154
    and-int/lit8 v0, p4, 0x70

    .line 155
    .line 156
    or-int/2addr p1, v0

    .line 157
    and-int/lit16 v0, p4, 0x380

    .line 158
    .line 159
    or-int/2addr p1, v0

    .line 160
    const v0, 0xe000

    .line 161
    .line 162
    .line 163
    and-int/2addr v0, p4

    .line 164
    or-int/2addr p1, v0

    .line 165
    shl-int/lit8 p4, p4, 0x3

    .line 166
    .line 167
    const/high16 v0, 0x380000

    .line 168
    .line 169
    and-int/2addr v0, p4

    .line 170
    or-int/2addr p1, v0

    .line 171
    const/high16 v0, 0x1c00000

    .line 172
    .line 173
    and-int/2addr p4, v0

    .line 174
    or-int v7, p1, p4

    .line 175
    .line 176
    move-object v2, p0

    .line 177
    move-object v4, p2

    .line 178
    move-object v5, p3

    .line 179
    invoke-static/range {v2 .. v7}, Lw0/N1;->d(Loi/a;LV0/f0;Lw0/H1;LH0/h;Lz0/n;I)V

    .line 180
    .line 181
    .line 182
    move-object p3, v4

    .line 183
    move-object p4, v5

    .line 184
    move-object p2, v3

    .line 185
    goto :goto_a

    .line 186
    :cond_e
    move-object v2, p0

    .line 187
    move-object p4, p3

    .line 188
    move-object p3, p2

    .line 189
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 190
    .line 191
    .line 192
    move-object p2, p1

    .line 193
    :goto_a
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    if-eqz v0, :cond_f

    .line 198
    .line 199
    new-instance p0, Lw0/L1;

    .line 200
    .line 201
    move-object p1, v2

    .line 202
    invoke-direct/range {p0 .. p5}, Lw0/L1;-><init>(Loi/a;LV0/f0;Lw0/H1;LH0/h;I)V

    .line 203
    .line 204
    .line 205
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 206
    .line 207
    :cond_f
    return-void
.end method

.method public static final b(Loi/a;LO0/i;ZLw0/H1;LV0/f0;LH0/h;Lz0/n;II)V
    .locals 16

    .line 1
    move/from16 v7, p7

    .line 2
    .line 3
    const v0, 0x5438da46

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p6

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v14

    .line 12
    and-int/lit8 v0, v7, 0x6

    .line 13
    .line 14
    move-object/from16 v9, p0

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v14, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    and-int/lit8 v1, p8, 0x2

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    or-int/lit8 v0, v0, 0x30

    .line 35
    .line 36
    :cond_2
    move-object/from16 v2, p1

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v2, v7, 0x30

    .line 40
    .line 41
    if-nez v2, :cond_2

    .line 42
    .line 43
    move-object/from16 v2, p1

    .line 44
    .line 45
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_4

    .line 50
    .line 51
    const/16 v3, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v3, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v0, v3

    .line 57
    :goto_3
    and-int/lit8 v3, p8, 0x4

    .line 58
    .line 59
    if-eqz v3, :cond_6

    .line 60
    .line 61
    or-int/lit16 v0, v0, 0x180

    .line 62
    .line 63
    :cond_5
    move/from16 v4, p2

    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_6
    and-int/lit16 v4, v7, 0x180

    .line 67
    .line 68
    if-nez v4, :cond_5

    .line 69
    .line 70
    move/from16 v4, p2

    .line 71
    .line 72
    invoke-virtual {v14, v4}, Lz0/q;->c(Z)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_7

    .line 77
    .line 78
    const/16 v5, 0x100

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_7
    const/16 v5, 0x80

    .line 82
    .line 83
    :goto_4
    or-int/2addr v0, v5

    .line 84
    :goto_5
    and-int/lit16 v5, v7, 0xc00

    .line 85
    .line 86
    if-nez v5, :cond_8

    .line 87
    .line 88
    or-int/lit16 v0, v0, 0x400

    .line 89
    .line 90
    :cond_8
    or-int/lit16 v5, v0, 0x6000

    .line 91
    .line 92
    const/high16 v6, 0x30000

    .line 93
    .line 94
    and-int/2addr v6, v7

    .line 95
    if-nez v6, :cond_9

    .line 96
    .line 97
    const v5, 0x16000

    .line 98
    .line 99
    .line 100
    or-int/2addr v5, v0

    .line 101
    :cond_9
    const/high16 v0, 0x180000

    .line 102
    .line 103
    and-int/2addr v0, v7

    .line 104
    move-object/from16 v13, p5

    .line 105
    .line 106
    if-nez v0, :cond_b

    .line 107
    .line 108
    invoke-virtual {v14, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_a

    .line 113
    .line 114
    const/high16 v0, 0x100000

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_a
    const/high16 v0, 0x80000

    .line 118
    .line 119
    :goto_6
    or-int/2addr v5, v0

    .line 120
    :cond_b
    const v0, 0x92493

    .line 121
    .line 122
    .line 123
    and-int/2addr v0, v5

    .line 124
    const v6, 0x92492

    .line 125
    .line 126
    .line 127
    const/4 v8, 0x1

    .line 128
    if-eq v0, v6, :cond_c

    .line 129
    .line 130
    move v0, v8

    .line 131
    goto :goto_7

    .line 132
    :cond_c
    const/4 v0, 0x0

    .line 133
    :goto_7
    and-int/lit8 v6, v5, 0x1

    .line 134
    .line 135
    invoke-virtual {v14, v6, v0}, Lz0/q;->s(IZ)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_11

    .line 140
    .line 141
    invoke-virtual {v14}, Lz0/q;->z0()V

    .line 142
    .line 143
    .line 144
    and-int/lit8 v0, v7, 0x1

    .line 145
    .line 146
    const v6, -0x71c01

    .line 147
    .line 148
    .line 149
    if-eqz v0, :cond_e

    .line 150
    .line 151
    invoke-virtual {v14}, Lz0/q;->g0()Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_d

    .line 156
    .line 157
    goto :goto_8

    .line 158
    :cond_d
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 159
    .line 160
    .line 161
    and-int v0, v5, v6

    .line 162
    .line 163
    move-object/from16 v12, p3

    .line 164
    .line 165
    move-object/from16 v11, p4

    .line 166
    .line 167
    move-object v8, v2

    .line 168
    move v10, v4

    .line 169
    goto :goto_b

    .line 170
    :cond_e
    :goto_8
    if-eqz v1, :cond_f

    .line 171
    .line 172
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 173
    .line 174
    goto :goto_9

    .line 175
    :cond_f
    move-object v0, v2

    .line 176
    :goto_9
    if-eqz v3, :cond_10

    .line 177
    .line 178
    goto :goto_a

    .line 179
    :cond_10
    move v8, v4

    .line 180
    :goto_a
    invoke-static {v14}, Lw0/I1;->a(Lz0/n;)Lw0/H1;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    sget-object v2, Ly0/N;->b:Ly0/J;

    .line 185
    .line 186
    invoke-static {v2, v14}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    and-int v3, v5, v6

    .line 191
    .line 192
    move-object v12, v1

    .line 193
    move-object v11, v2

    .line 194
    move v10, v8

    .line 195
    move-object v8, v0

    .line 196
    move v0, v3

    .line 197
    :goto_b
    invoke-virtual {v14}, Lz0/q;->Z()V

    .line 198
    .line 199
    .line 200
    shr-int/lit8 v1, v0, 0x3

    .line 201
    .line 202
    and-int/lit8 v1, v1, 0xe

    .line 203
    .line 204
    shl-int/lit8 v2, v0, 0x3

    .line 205
    .line 206
    and-int/lit8 v3, v2, 0x70

    .line 207
    .line 208
    or-int/2addr v1, v3

    .line 209
    and-int/lit16 v3, v0, 0x380

    .line 210
    .line 211
    or-int/2addr v1, v3

    .line 212
    const/high16 v3, 0x70000

    .line 213
    .line 214
    and-int/2addr v2, v3

    .line 215
    or-int/2addr v1, v2

    .line 216
    const/high16 v2, 0x380000

    .line 217
    .line 218
    and-int/2addr v0, v2

    .line 219
    or-int v15, v1, v0

    .line 220
    .line 221
    invoke-static/range {v8 .. v15}, Lw0/N1;->c(LO0/i;Loi/a;ZLV0/f0;Lw0/H1;LH0/h;Lz0/n;I)V

    .line 222
    .line 223
    .line 224
    move-object v2, v8

    .line 225
    move v3, v10

    .line 226
    move-object v5, v11

    .line 227
    move-object v4, v12

    .line 228
    goto :goto_c

    .line 229
    :cond_11
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 230
    .line 231
    .line 232
    move-object/from16 v5, p4

    .line 233
    .line 234
    move v3, v4

    .line 235
    move-object/from16 v4, p3

    .line 236
    .line 237
    :goto_c
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 238
    .line 239
    .line 240
    move-result-object v9

    .line 241
    if-eqz v9, :cond_12

    .line 242
    .line 243
    new-instance v0, Lw0/J1;

    .line 244
    .line 245
    move-object/from16 v1, p0

    .line 246
    .line 247
    move-object/from16 v6, p5

    .line 248
    .line 249
    move/from16 v8, p8

    .line 250
    .line 251
    invoke-direct/range {v0 .. v8}, Lw0/J1;-><init>(Loi/a;LO0/i;ZLw0/H1;LV0/f0;LH0/h;II)V

    .line 252
    .line 253
    .line 254
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 255
    .line 256
    :cond_12
    return-void
.end method

.method public static final c(LO0/i;Loi/a;ZLV0/f0;Lw0/H1;LH0/h;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    move-object/from16 v9, p4

    .line 8
    .line 9
    move-object/from16 v10, p5

    .line 10
    .line 11
    move/from16 v11, p7

    .line 12
    .line 13
    const/4 v12, 0x1

    .line 14
    const v2, -0x439bfd92

    .line 15
    .line 16
    .line 17
    move-object/from16 v4, p6

    .line 18
    .line 19
    invoke-interface {v4, v2}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v13

    .line 23
    and-int/lit8 v2, v11, 0x6

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v11

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v2, v11

    .line 39
    :goto_1
    and-int/lit8 v4, v11, 0x30

    .line 40
    .line 41
    move-object/from16 v7, p1

    .line 42
    .line 43
    if-nez v4, :cond_3

    .line 44
    .line 45
    invoke-virtual {v13, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    const/16 v4, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v4, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v2, v4

    .line 57
    :cond_3
    and-int/lit16 v4, v11, 0x180

    .line 58
    .line 59
    if-nez v4, :cond_5

    .line 60
    .line 61
    invoke-virtual {v13, v3}, Lz0/q;->c(Z)Z

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_4

    .line 66
    .line 67
    const/16 v4, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v4, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v2, v4

    .line 73
    :cond_5
    and-int/lit16 v4, v11, 0xc00

    .line 74
    .line 75
    if-nez v4, :cond_7

    .line 76
    .line 77
    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-eqz v4, :cond_6

    .line 82
    .line 83
    const/16 v4, 0x800

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/16 v4, 0x400

    .line 87
    .line 88
    :goto_4
    or-int/2addr v2, v4

    .line 89
    :cond_7
    and-int/lit16 v4, v11, 0x6000

    .line 90
    .line 91
    if-nez v4, :cond_9

    .line 92
    .line 93
    invoke-virtual {v13, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_8

    .line 98
    .line 99
    const/16 v4, 0x4000

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_8
    const/16 v4, 0x2000

    .line 103
    .line 104
    :goto_5
    or-int/2addr v2, v4

    .line 105
    :cond_9
    const/high16 v4, 0x30000

    .line 106
    .line 107
    and-int/2addr v4, v11

    .line 108
    if-nez v4, :cond_b

    .line 109
    .line 110
    const/4 v4, 0x0

    .line 111
    invoke-virtual {v13, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_a

    .line 116
    .line 117
    const/high16 v4, 0x20000

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_a
    const/high16 v4, 0x10000

    .line 121
    .line 122
    :goto_6
    or-int/2addr v2, v4

    .line 123
    :cond_b
    const/high16 v4, 0x180000

    .line 124
    .line 125
    and-int/2addr v4, v11

    .line 126
    if-nez v4, :cond_d

    .line 127
    .line 128
    invoke-virtual {v13, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-eqz v4, :cond_c

    .line 133
    .line 134
    const/high16 v4, 0x100000

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_c
    const/high16 v4, 0x80000

    .line 138
    .line 139
    :goto_7
    or-int/2addr v2, v4

    .line 140
    :cond_d
    move v14, v2

    .line 141
    const v2, 0x92493

    .line 142
    .line 143
    .line 144
    and-int/2addr v2, v14

    .line 145
    const v4, 0x92492

    .line 146
    .line 147
    .line 148
    const/4 v15, 0x0

    .line 149
    if-eq v2, v4, :cond_e

    .line 150
    .line 151
    move v2, v12

    .line 152
    goto :goto_8

    .line 153
    :cond_e
    move v2, v15

    .line 154
    :goto_8
    and-int/lit8 v4, v14, 0x1

    .line 155
    .line 156
    invoke-virtual {v13, v4, v2}, Lz0/q;->s(IZ)Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    if-eqz v2, :cond_15

    .line 161
    .line 162
    const v2, 0x3a3c87ed

    .line 163
    .line 164
    .line 165
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 173
    .line 174
    if-ne v2, v4, :cond_f

    .line 175
    .line 176
    invoke-static {v13}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    :cond_f
    check-cast v2, LQ/k;

    .line 181
    .line 182
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 183
    .line 184
    .line 185
    sget-object v4, Lw0/W1;->a:Lm1/o;

    .line 186
    .line 187
    sget-object v4, Lw0/k2;->a:Lw0/k2;

    .line 188
    .line 189
    invoke-interface {v1, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    invoke-static {}, Lw0/I1;->b()J

    .line 194
    .line 195
    .line 196
    move-result-wide v5

    .line 197
    invoke-static {v5, v6, v4}, LS/f1;->o(JLO0/i;)LO0/i;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    invoke-static {v4, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    if-eqz v3, :cond_10

    .line 206
    .line 207
    iget-wide v5, v9, Lw0/H1;->a:J

    .line 208
    .line 209
    goto :goto_9

    .line 210
    :cond_10
    iget-wide v5, v9, Lw0/H1;->c:J

    .line 211
    .line 212
    :goto_9
    invoke-static {v4, v5, v6, v0}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    const/4 v5, 0x0

    .line 217
    move-object/from16 p6, v13

    .line 218
    .line 219
    const-wide/16 v12, 0x0

    .line 220
    .line 221
    const/4 v6, 0x7

    .line 222
    invoke-static {v5, v6, v12, v13, v15}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    new-instance v6, Lw1/l;

    .line 227
    .line 228
    invoke-direct {v6, v15}, Lw1/l;-><init>(I)V

    .line 229
    .line 230
    .line 231
    const/16 v8, 0x8

    .line 232
    .line 233
    move/from16 v16, v3

    .line 234
    .line 235
    move-object v3, v2

    .line 236
    move-object v2, v4

    .line 237
    move-object v4, v5

    .line 238
    move/from16 v5, v16

    .line 239
    .line 240
    invoke-static/range {v2 .. v8}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    invoke-static {v2}, LRe/M;->c(LO0/i;)LO0/i;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 249
    .line 250
    invoke-static {v3, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-interface/range {p6 .. p6}, Lz0/n;->K()I

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    invoke-virtual/range {p6 .. p6}, Lz0/q;->T()Lz0/J0;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    move-object/from16 v6, p6

    .line 263
    .line 264
    invoke-static {v2, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 269
    .line 270
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 271
    .line 272
    .line 273
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 274
    .line 275
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 276
    .line 277
    .line 278
    iget-boolean v8, v6, Lz0/q;->S:Z

    .line 279
    .line 280
    if-eqz v8, :cond_11

    .line 281
    .line 282
    invoke-virtual {v6, v7}, Lz0/q;->H(Loi/a;)V

    .line 283
    .line 284
    .line 285
    goto :goto_a

    .line 286
    :cond_11
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 287
    .line 288
    .line 289
    :goto_a
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 290
    .line 291
    invoke-static {v3, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 292
    .line 293
    .line 294
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 295
    .line 296
    invoke-static {v5, v3, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 297
    .line 298
    .line 299
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 300
    .line 301
    iget-boolean v5, v6, Lz0/q;->S:Z

    .line 302
    .line 303
    if-nez v5, :cond_12

    .line 304
    .line 305
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v5

    .line 317
    if-nez v5, :cond_13

    .line 318
    .line 319
    :cond_12
    invoke-static {v4, v6, v4, v3}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 320
    .line 321
    .line 322
    :cond_13
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 323
    .line 324
    invoke-static {v2, v3, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 325
    .line 326
    .line 327
    if-eqz p2, :cond_14

    .line 328
    .line 329
    iget-wide v2, v9, Lw0/H1;->b:J

    .line 330
    .line 331
    goto :goto_b

    .line 332
    :cond_14
    iget-wide v2, v9, Lw0/H1;->d:J

    .line 333
    .line 334
    :goto_b
    sget-object v4, Lw0/w0;->a:Lz0/T;

    .line 335
    .line 336
    new-instance v5, LV0/y;

    .line 337
    .line 338
    invoke-direct {v5, v2, v3}, LV0/y;-><init>(J)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v4, v5}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    shr-int/lit8 v3, v14, 0xf

    .line 346
    .line 347
    and-int/lit8 v3, v3, 0x70

    .line 348
    .line 349
    const/16 v4, 0x8

    .line 350
    .line 351
    or-int/2addr v3, v4

    .line 352
    invoke-static {v2, v10, v6, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 353
    .line 354
    .line 355
    const/4 v2, 0x1

    .line 356
    invoke-virtual {v6, v2}, Lz0/q;->Y(Z)V

    .line 357
    .line 358
    .line 359
    goto :goto_c

    .line 360
    :cond_15
    move-object v6, v13

    .line 361
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 362
    .line 363
    .line 364
    :goto_c
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 365
    .line 366
    .line 367
    move-result-object v8

    .line 368
    if-eqz v8, :cond_16

    .line 369
    .line 370
    new-instance v0, Lw0/K1;

    .line 371
    .line 372
    move-object/from16 v2, p1

    .line 373
    .line 374
    move/from16 v3, p2

    .line 375
    .line 376
    move-object/from16 v4, p3

    .line 377
    .line 378
    move-object v5, v9

    .line 379
    move-object v6, v10

    .line 380
    move v7, v11

    .line 381
    invoke-direct/range {v0 .. v7}, Lw0/K1;-><init>(LO0/i;Loi/a;ZLV0/f0;Lw0/H1;LH0/h;I)V

    .line 382
    .line 383
    .line 384
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 385
    .line 386
    :cond_16
    return-void
.end method

.method public static final d(Loi/a;LV0/f0;Lw0/H1;LH0/h;Lz0/n;I)V
    .locals 21

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v5, p5

    .line 6
    .line 7
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 8
    .line 9
    const v1, -0xa3f8573

    .line 10
    .line 11
    .line 12
    move-object/from16 v2, p4

    .line 13
    .line 14
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    and-int/lit8 v2, v5, 0x6

    .line 19
    .line 20
    move-object/from16 v6, p0

    .line 21
    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    const/4 v2, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v2, 0x2

    .line 33
    :goto_0
    or-int/2addr v2, v5

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v2, v5

    .line 36
    :goto_1
    and-int/lit8 v7, v5, 0x30

    .line 37
    .line 38
    if-nez v7, :cond_3

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-eqz v7, :cond_2

    .line 45
    .line 46
    const/16 v7, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v7, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v2, v7

    .line 52
    :cond_3
    and-int/lit16 v7, v5, 0x180

    .line 53
    .line 54
    const/4 v8, 0x1

    .line 55
    if-nez v7, :cond_5

    .line 56
    .line 57
    invoke-virtual {v1, v8}, Lz0/q;->c(Z)Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_4

    .line 62
    .line 63
    const/16 v7, 0x100

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/16 v7, 0x80

    .line 67
    .line 68
    :goto_3
    or-int/2addr v2, v7

    .line 69
    :cond_5
    and-int/lit16 v7, v5, 0xc00

    .line 70
    .line 71
    move-object/from16 v9, p1

    .line 72
    .line 73
    if-nez v7, :cond_7

    .line 74
    .line 75
    invoke-virtual {v1, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-eqz v7, :cond_6

    .line 80
    .line 81
    const/16 v7, 0x800

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    const/16 v7, 0x400

    .line 85
    .line 86
    :goto_4
    or-int/2addr v2, v7

    .line 87
    :cond_7
    and-int/lit16 v7, v5, 0x6000

    .line 88
    .line 89
    if-nez v7, :cond_9

    .line 90
    .line 91
    invoke-virtual {v1, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-eqz v7, :cond_8

    .line 96
    .line 97
    const/16 v7, 0x4000

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/16 v7, 0x2000

    .line 101
    .line 102
    :goto_5
    or-int/2addr v2, v7

    .line 103
    :cond_9
    const/high16 v7, 0x30000

    .line 104
    .line 105
    and-int/2addr v7, v5

    .line 106
    const/4 v15, 0x0

    .line 107
    if-nez v7, :cond_b

    .line 108
    .line 109
    invoke-virtual {v1, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-eqz v7, :cond_a

    .line 114
    .line 115
    const/high16 v7, 0x20000

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_a
    const/high16 v7, 0x10000

    .line 119
    .line 120
    :goto_6
    or-int/2addr v2, v7

    .line 121
    :cond_b
    const/high16 v7, 0x180000

    .line 122
    .line 123
    and-int/2addr v7, v5

    .line 124
    const/4 v10, 0x0

    .line 125
    if-nez v7, :cond_d

    .line 126
    .line 127
    invoke-virtual {v1, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    if-eqz v7, :cond_c

    .line 132
    .line 133
    const/high16 v7, 0x100000

    .line 134
    .line 135
    goto :goto_7

    .line 136
    :cond_c
    const/high16 v7, 0x80000

    .line 137
    .line 138
    :goto_7
    or-int/2addr v2, v7

    .line 139
    :cond_d
    const/high16 v7, 0xc00000

    .line 140
    .line 141
    and-int/2addr v7, v5

    .line 142
    if-nez v7, :cond_f

    .line 143
    .line 144
    invoke-virtual {v1, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    if-eqz v7, :cond_e

    .line 149
    .line 150
    const/high16 v7, 0x800000

    .line 151
    .line 152
    goto :goto_8

    .line 153
    :cond_e
    const/high16 v7, 0x400000

    .line 154
    .line 155
    :goto_8
    or-int/2addr v2, v7

    .line 156
    :cond_f
    const v7, 0x492493

    .line 157
    .line 158
    .line 159
    and-int/2addr v7, v2

    .line 160
    const v11, 0x492492

    .line 161
    .line 162
    .line 163
    const/4 v12, 0x1

    .line 164
    const/4 v13, 0x0

    .line 165
    if-eq v7, v11, :cond_10

    .line 166
    .line 167
    move v7, v12

    .line 168
    goto :goto_9

    .line 169
    :cond_10
    move v7, v13

    .line 170
    :goto_9
    and-int/lit8 v11, v2, 0x1

    .line 171
    .line 172
    invoke-virtual {v1, v11, v7}, Lz0/q;->s(IZ)Z

    .line 173
    .line 174
    .line 175
    move-result v7

    .line 176
    if-eqz v7, :cond_12

    .line 177
    .line 178
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 183
    .line 184
    if-ne v7, v11, :cond_11

    .line 185
    .line 186
    new-instance v7, LAa/g;

    .line 187
    .line 188
    const/16 v11, 0x8

    .line 189
    .line 190
    invoke-direct {v7, v11}, LAa/g;-><init>(I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v1, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :cond_11
    check-cast v7, Loi/l;

    .line 197
    .line 198
    invoke-static {v0, v13, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    new-instance v0, Lw0/M1;

    .line 203
    .line 204
    invoke-direct {v0, v4}, Lw0/M1;-><init>(LH0/h;)V

    .line 205
    .line 206
    .line 207
    const v11, 0x27e3aa62

    .line 208
    .line 209
    .line 210
    invoke-static {v11, v12, v0, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 211
    .line 212
    .line 213
    move-result-object v17

    .line 214
    and-int/lit16 v0, v2, 0x1f8e

    .line 215
    .line 216
    shl-int/lit8 v2, v2, 0x9

    .line 217
    .line 218
    const/high16 v11, 0xe000000

    .line 219
    .line 220
    and-int/2addr v11, v2

    .line 221
    or-int/2addr v0, v11

    .line 222
    const/high16 v11, 0x70000000

    .line 223
    .line 224
    and-int/2addr v2, v11

    .line 225
    or-int v19, v0, v2

    .line 226
    .line 227
    const/16 v20, 0xc0

    .line 228
    .line 229
    const/4 v14, 0x0

    .line 230
    move-object/from16 v16, v10

    .line 231
    .line 232
    iget-wide v10, v3, Lw0/H1;->a:J

    .line 233
    .line 234
    iget-wide v12, v3, Lw0/H1;->b:J

    .line 235
    .line 236
    move-object/from16 v18, v1

    .line 237
    .line 238
    invoke-static/range {v6 .. v20}, Lw0/m5;->c(Loi/a;LO0/i;ZLV0/f0;JJFLK/M;LQ/k;LH0/h;Lz0/n;II)V

    .line 239
    .line 240
    .line 241
    goto :goto_a

    .line 242
    :cond_12
    move-object/from16 v18, v1

    .line 243
    .line 244
    invoke-virtual/range {v18 .. v18}, Lz0/q;->I()V

    .line 245
    .line 246
    .line 247
    :goto_a
    invoke-virtual/range {v18 .. v18}, Lz0/q;->a0()Lz0/S0;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    if-eqz v6, :cond_13

    .line 252
    .line 253
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;

    .line 254
    .line 255
    move-object/from16 v1, p0

    .line 256
    .line 257
    move-object/from16 v2, p1

    .line 258
    .line 259
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;-><init>(Loi/a;LV0/f0;Lw0/H1;LH0/h;I)V

    .line 260
    .line 261
    .line 262
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 263
    .line 264
    :cond_13
    return-void
.end method
