.class public final LSb/l4;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lg8/a;JLa0/g;FLS/T0;Lz0/n;I)V
    .locals 17

    .line 1
    move/from16 v7, p7

    .line 2
    .line 3
    const v0, -0x310d08ac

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
    move-result-object v15

    .line 12
    or-int/lit16 v0, v7, 0x6c92

    .line 13
    .line 14
    and-int/lit16 v0, v0, 0x2493

    .line 15
    .line 16
    const/16 v1, 0x2492

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 28
    .line 29
    .line 30
    move-object/from16 v1, p0

    .line 31
    .line 32
    move-wide/from16 v2, p1

    .line 33
    .line 34
    move-object/from16 v4, p3

    .line 35
    .line 36
    move/from16 v5, p4

    .line 37
    .line 38
    move-object/from16 v6, p5

    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_1
    :goto_0
    invoke-virtual {v15}, Lz0/q;->z0()V

    .line 43
    .line 44
    .line 45
    and-int/lit8 v0, v7, 0x1

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    invoke-virtual {v15}, Lz0/q;->g0()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 57
    .line 58
    .line 59
    move-object/from16 v9, p0

    .line 60
    .line 61
    move-wide/from16 v10, p1

    .line 62
    .line 63
    move-object/from16 v12, p3

    .line 64
    .line 65
    move/from16 v13, p4

    .line 66
    .line 67
    move-object/from16 v14, p5

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    :goto_1
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 71
    .line 72
    invoke-virtual {v15, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Lbc/g;

    .line 77
    .line 78
    iget-object v0, v0, Lbc/g;->C:Lg8/a;

    .line 79
    .line 80
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 81
    .line 82
    invoke-virtual {v15, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Lbc/a;

    .line 87
    .line 88
    iget-wide v1, v1, Lbc/a;->z:J

    .line 89
    .line 90
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 91
    .line 92
    invoke-virtual {v15, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Lbc/f;

    .line 97
    .line 98
    iget-object v3, v3, Lbc/f;->e:La0/g;

    .line 99
    .line 100
    sget v4, LSb/h4;->a:F

    .line 101
    .line 102
    sget v5, LSb/h4;->b:F

    .line 103
    .line 104
    sget v6, LSb/h4;->c:F

    .line 105
    .line 106
    new-instance v8, LS/T0;

    .line 107
    .line 108
    invoke-direct {v8, v5, v6, v5, v6}, LS/T0;-><init>(FFFF)V

    .line 109
    .line 110
    .line 111
    move-object v9, v0

    .line 112
    move-wide v10, v1

    .line 113
    move-object v12, v3

    .line 114
    move v13, v4

    .line 115
    move-object v14, v8

    .line 116
    :goto_2
    invoke-virtual {v15}, Lz0/q;->Z()V

    .line 117
    .line 118
    .line 119
    const v0, 0x7f1409e1

    .line 120
    .line 121
    .line 122
    invoke-static {v15, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    const v16, 0x36000

    .line 127
    .line 128
    .line 129
    invoke-static/range {v8 .. v16}, LSb/l4;->b(Ljava/lang/String;Lg8/a;JLa0/g;FLS/T0;Lz0/n;I)V

    .line 130
    .line 131
    .line 132
    move-object v1, v9

    .line 133
    move-wide v2, v10

    .line 134
    move-object v4, v12

    .line 135
    move v5, v13

    .line 136
    move-object v6, v14

    .line 137
    :goto_3
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    if-eqz v8, :cond_4

    .line 142
    .line 143
    new-instance v0, LSb/i4;

    .line 144
    .line 145
    invoke-direct/range {v0 .. v7}, LSb/i4;-><init>(Lg8/a;JLa0/g;FLS/T0;I)V

    .line 146
    .line 147
    .line 148
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 149
    .line 150
    :cond_4
    return-void
.end method

.method public static final b(Ljava/lang/String;Lg8/a;JLa0/g;FLS/T0;Lz0/n;I)V
    .locals 28

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-wide/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v0, p4

    .line 6
    .line 7
    move/from16 v1, p5

    .line 8
    .line 9
    move-object/from16 v5, p6

    .line 10
    .line 11
    move/from16 v6, p8

    .line 12
    .line 13
    const v7, -0x519a224c

    .line 14
    .line 15
    .line 16
    move-object/from16 v8, p7

    .line 17
    .line 18
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    and-int/lit8 v8, v6, 0x6

    .line 23
    .line 24
    if-nez v8, :cond_1

    .line 25
    .line 26
    move-object/from16 v8, p0

    .line 27
    .line 28
    invoke-virtual {v7, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v9

    .line 32
    if-eqz v9, :cond_0

    .line 33
    .line 34
    const/4 v9, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v9, 0x2

    .line 37
    :goto_0
    or-int/2addr v9, v6

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object/from16 v8, p0

    .line 40
    .line 41
    move v9, v6

    .line 42
    :goto_1
    and-int/lit8 v10, v6, 0x30

    .line 43
    .line 44
    if-nez v10, :cond_3

    .line 45
    .line 46
    invoke-virtual {v7, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v10

    .line 50
    if-eqz v10, :cond_2

    .line 51
    .line 52
    const/16 v10, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v10, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v9, v10

    .line 58
    :cond_3
    and-int/lit16 v10, v6, 0x180

    .line 59
    .line 60
    if-nez v10, :cond_5

    .line 61
    .line 62
    invoke-virtual {v7, v3, v4}, Lz0/q;->f(J)Z

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    if-eqz v10, :cond_4

    .line 67
    .line 68
    const/16 v10, 0x100

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/16 v10, 0x80

    .line 72
    .line 73
    :goto_3
    or-int/2addr v9, v10

    .line 74
    :cond_5
    and-int/lit16 v10, v6, 0xc00

    .line 75
    .line 76
    if-nez v10, :cond_7

    .line 77
    .line 78
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    if-eqz v10, :cond_6

    .line 83
    .line 84
    const/16 v10, 0x800

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_6
    const/16 v10, 0x400

    .line 88
    .line 89
    :goto_4
    or-int/2addr v9, v10

    .line 90
    :cond_7
    and-int/lit16 v10, v6, 0x6000

    .line 91
    .line 92
    if-nez v10, :cond_9

    .line 93
    .line 94
    invoke-virtual {v7, v1}, Lz0/q;->d(F)Z

    .line 95
    .line 96
    .line 97
    move-result v10

    .line 98
    if-eqz v10, :cond_8

    .line 99
    .line 100
    const/16 v10, 0x4000

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_8
    const/16 v10, 0x2000

    .line 104
    .line 105
    :goto_5
    or-int/2addr v9, v10

    .line 106
    :cond_9
    const/high16 v10, 0x30000

    .line 107
    .line 108
    and-int/2addr v10, v6

    .line 109
    if-nez v10, :cond_b

    .line 110
    .line 111
    invoke-virtual {v7, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-eqz v10, :cond_a

    .line 116
    .line 117
    const/high16 v10, 0x20000

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_a
    const/high16 v10, 0x10000

    .line 121
    .line 122
    :goto_6
    or-int/2addr v9, v10

    .line 123
    :cond_b
    const v10, 0x12493

    .line 124
    .line 125
    .line 126
    and-int/2addr v10, v9

    .line 127
    const v11, 0x12492

    .line 128
    .line 129
    .line 130
    if-ne v10, v11, :cond_d

    .line 131
    .line 132
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    if-nez v10, :cond_c

    .line 137
    .line 138
    goto :goto_7

    .line 139
    :cond_c
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 140
    .line 141
    .line 142
    move-object/from16 v24, v7

    .line 143
    .line 144
    goto :goto_9

    .line 145
    :cond_d
    :goto_7
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 146
    .line 147
    .line 148
    and-int/lit8 v10, v6, 0x1

    .line 149
    .line 150
    if-eqz v10, :cond_f

    .line 151
    .line 152
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    if-eqz v10, :cond_e

    .line 157
    .line 158
    goto :goto_8

    .line 159
    :cond_e
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 160
    .line 161
    .line 162
    :cond_f
    :goto_8
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 163
    .line 164
    .line 165
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 166
    .line 167
    invoke-static {v1, v3, v4, v10, v0}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    invoke-static {v10, v5}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    invoke-virtual {v2, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 176
    .line 177
    .line 178
    move-result-object v23

    .line 179
    and-int/lit16 v9, v9, 0x38e

    .line 180
    .line 181
    const/16 v21, 0x0

    .line 182
    .line 183
    const/16 v22, 0x0

    .line 184
    .line 185
    move-object/from16 v24, v7

    .line 186
    .line 187
    const-wide/16 v7, 0x0

    .line 188
    .line 189
    move/from16 v25, v9

    .line 190
    .line 191
    const/4 v9, 0x0

    .line 192
    move-object v4, v10

    .line 193
    const/4 v10, 0x0

    .line 194
    const/4 v11, 0x0

    .line 195
    const-wide/16 v12, 0x0

    .line 196
    .line 197
    const/4 v14, 0x0

    .line 198
    const/4 v15, 0x0

    .line 199
    const-wide/16 v16, 0x0

    .line 200
    .line 201
    const/16 v18, 0x0

    .line 202
    .line 203
    const/16 v19, 0x0

    .line 204
    .line 205
    const/16 v20, 0x1

    .line 206
    .line 207
    const/16 v26, 0x6000

    .line 208
    .line 209
    const v27, 0x1bff8

    .line 210
    .line 211
    .line 212
    move-object/from16 v3, p0

    .line 213
    .line 214
    move-wide/from16 v5, p2

    .line 215
    .line 216
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 217
    .line 218
    .line 219
    :goto_9
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    if-eqz v9, :cond_10

    .line 224
    .line 225
    new-instance v0, LSb/k4;

    .line 226
    .line 227
    move-wide/from16 v3, p2

    .line 228
    .line 229
    move-object/from16 v5, p4

    .line 230
    .line 231
    move-object/from16 v7, p6

    .line 232
    .line 233
    move/from16 v8, p8

    .line 234
    .line 235
    move v6, v1

    .line 236
    move-object/from16 v1, p0

    .line 237
    .line 238
    invoke-direct/range {v0 .. v8}, LSb/k4;-><init>(Ljava/lang/String;Lg8/a;JLa0/g;FLS/T0;I)V

    .line 239
    .line 240
    .line 241
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 242
    .line 243
    :cond_10
    return-void
.end method

.method public static final c(Lg8/a;JLa0/g;FLS/T0;Lz0/n;I)V
    .locals 17

    .line 1
    move/from16 v7, p7

    .line 2
    .line 3
    const v0, -0x19f3fcb4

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
    move-result-object v15

    .line 12
    or-int/lit16 v0, v7, 0x6c92

    .line 13
    .line 14
    and-int/lit16 v0, v0, 0x2493

    .line 15
    .line 16
    const/16 v1, 0x2492

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 28
    .line 29
    .line 30
    move-object/from16 v1, p0

    .line 31
    .line 32
    move-wide/from16 v2, p1

    .line 33
    .line 34
    move-object/from16 v4, p3

    .line 35
    .line 36
    move/from16 v5, p4

    .line 37
    .line 38
    move-object/from16 v6, p5

    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_1
    :goto_0
    invoke-virtual {v15}, Lz0/q;->z0()V

    .line 43
    .line 44
    .line 45
    and-int/lit8 v0, v7, 0x1

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    invoke-virtual {v15}, Lz0/q;->g0()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 57
    .line 58
    .line 59
    move-object/from16 v9, p0

    .line 60
    .line 61
    move-wide/from16 v10, p1

    .line 62
    .line 63
    move-object/from16 v12, p3

    .line 64
    .line 65
    move/from16 v13, p4

    .line 66
    .line 67
    move-object/from16 v14, p5

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    :goto_1
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 71
    .line 72
    invoke-virtual {v15, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Lbc/g;

    .line 77
    .line 78
    iget-object v0, v0, Lbc/g;->C:Lg8/a;

    .line 79
    .line 80
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 81
    .line 82
    invoke-virtual {v15, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Lbc/a;

    .line 87
    .line 88
    iget-wide v1, v1, Lbc/a;->z:J

    .line 89
    .line 90
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 91
    .line 92
    invoke-virtual {v15, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Lbc/f;

    .line 97
    .line 98
    iget-object v3, v3, Lbc/f;->e:La0/g;

    .line 99
    .line 100
    sget v4, LSb/h4;->a:F

    .line 101
    .line 102
    sget v5, LSb/h4;->b:F

    .line 103
    .line 104
    sget v6, LSb/h4;->c:F

    .line 105
    .line 106
    new-instance v8, LS/T0;

    .line 107
    .line 108
    invoke-direct {v8, v5, v6, v5, v6}, LS/T0;-><init>(FFFF)V

    .line 109
    .line 110
    .line 111
    move-object v9, v0

    .line 112
    move-wide v10, v1

    .line 113
    move-object v12, v3

    .line 114
    move v13, v4

    .line 115
    move-object v14, v8

    .line 116
    :goto_2
    invoke-virtual {v15}, Lz0/q;->Z()V

    .line 117
    .line 118
    .line 119
    const v0, 0x7f1409ec

    .line 120
    .line 121
    .line 122
    invoke-static {v15, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    const v16, 0x36000

    .line 127
    .line 128
    .line 129
    invoke-static/range {v8 .. v16}, LSb/l4;->b(Ljava/lang/String;Lg8/a;JLa0/g;FLS/T0;Lz0/n;I)V

    .line 130
    .line 131
    .line 132
    move-object v1, v9

    .line 133
    move-wide v2, v10

    .line 134
    move-object v4, v12

    .line 135
    move v5, v13

    .line 136
    move-object v6, v14

    .line 137
    :goto_3
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    if-eqz v8, :cond_4

    .line 142
    .line 143
    new-instance v0, LSb/j4;

    .line 144
    .line 145
    invoke-direct/range {v0 .. v7}, LSb/j4;-><init>(Lg8/a;JLa0/g;FLS/T0;I)V

    .line 146
    .line 147
    .line 148
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 149
    .line 150
    :cond_4
    return-void
.end method
