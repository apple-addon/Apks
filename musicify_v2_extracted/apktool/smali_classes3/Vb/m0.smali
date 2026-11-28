.class public final LVb/m0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Lj7/a;Lz0/n;I)V
    .locals 19

    .line 1
    const v0, 0x71df6fd6

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p9

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v7

    .line 10
    move-object/from16 v9, p0

    .line 11
    .line 12
    invoke-virtual {v7, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int v0, p10, v0

    .line 22
    .line 23
    move-object/from16 v10, p1

    .line 24
    .line 25
    invoke-virtual {v7, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/16 v1, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v1, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr v0, v1

    .line 37
    move-object/from16 v11, p2

    .line 38
    .line 39
    invoke-virtual {v7, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    const/16 v1, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v1, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v1

    .line 51
    move-object/from16 v12, p3

    .line 52
    .line 53
    invoke-virtual {v7, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    const/16 v1, 0x800

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    const/16 v1, 0x400

    .line 63
    .line 64
    :goto_3
    or-int/2addr v0, v1

    .line 65
    move-object/from16 v13, p4

    .line 66
    .line 67
    invoke-virtual {v7, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    const/16 v1, 0x4000

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    const/16 v1, 0x2000

    .line 77
    .line 78
    :goto_4
    or-int/2addr v0, v1

    .line 79
    move-object/from16 v14, p5

    .line 80
    .line 81
    invoke-virtual {v7, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_5

    .line 86
    .line 87
    const/high16 v1, 0x20000

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_5
    const/high16 v1, 0x10000

    .line 91
    .line 92
    :goto_5
    or-int/2addr v0, v1

    .line 93
    move-object/from16 v15, p6

    .line 94
    .line 95
    invoke-virtual {v7, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_6

    .line 100
    .line 101
    const/high16 v1, 0x100000

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_6
    const/high16 v1, 0x80000

    .line 105
    .line 106
    :goto_6
    or-int/2addr v0, v1

    .line 107
    move-object/from16 v1, p7

    .line 108
    .line 109
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_7

    .line 114
    .line 115
    const/high16 v2, 0x800000

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_7
    const/high16 v2, 0x400000

    .line 119
    .line 120
    :goto_7
    or-int/2addr v0, v2

    .line 121
    const/high16 v2, 0x6000000

    .line 122
    .line 123
    or-int/2addr v0, v2

    .line 124
    const v2, 0x2492493

    .line 125
    .line 126
    .line 127
    and-int/2addr v2, v0

    .line 128
    const v3, 0x2492492

    .line 129
    .line 130
    .line 131
    if-ne v2, v3, :cond_9

    .line 132
    .line 133
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-nez v2, :cond_8

    .line 138
    .line 139
    goto :goto_8

    .line 140
    :cond_8
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 141
    .line 142
    .line 143
    move-object/from16 v17, p8

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_9
    :goto_8
    sget-object v11, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 147
    .line 148
    sget-object v2, LRb/n;->f:Lz0/E1;

    .line 149
    .line 150
    invoke-virtual {v7, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    check-cast v2, Lbc/f;

    .line 155
    .line 156
    iget-object v2, v2, Lbc/f;->i:La0/g;

    .line 157
    .line 158
    const v3, 0x7f0701bf

    .line 159
    .line 160
    .line 161
    invoke-static {v7, v3}, LE1/M;->f(Lz0/n;I)F

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 166
    .line 167
    invoke-virtual {v7, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    check-cast v4, Lbc/a;

    .line 172
    .line 173
    iget-wide v4, v4, Lbc/a;->P:J

    .line 174
    .line 175
    invoke-static {v4, v5, v3}, LBd/c;->b(JF)LK/M;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    new-instance v10, LVb/l0;

    .line 180
    .line 181
    move-object/from16 v16, v12

    .line 182
    .line 183
    move-object/from16 v17, v13

    .line 184
    .line 185
    move-object/from16 v18, v14

    .line 186
    .line 187
    move-object v12, v15

    .line 188
    move-object/from16 v14, p1

    .line 189
    .line 190
    move-object/from16 v15, p2

    .line 191
    .line 192
    move-object v13, v1

    .line 193
    invoke-direct/range {v10 .. v18}, LVb/l0;-><init>(Lj7/a;Ljava/lang/String;LV0/y;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    const v1, -0x4f55fc5c

    .line 197
    .line 198
    .line 199
    const/4 v3, 0x1

    .line 200
    invoke-static {v1, v3, v10, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    and-int/lit8 v0, v0, 0xe

    .line 205
    .line 206
    const/high16 v1, 0x30000

    .line 207
    .line 208
    or-int v8, v0, v1

    .line 209
    .line 210
    const/4 v3, 0x0

    .line 211
    const/4 v4, 0x0

    .line 212
    const/16 v9, 0xc

    .line 213
    .line 214
    move-object/from16 v1, p0

    .line 215
    .line 216
    invoke-static/range {v1 .. v9}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 217
    .line 218
    .line 219
    move-object/from16 v17, v11

    .line 220
    .line 221
    :goto_9
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    if-eqz v0, :cond_a

    .line 226
    .line 227
    new-instance v8, LVb/k0;

    .line 228
    .line 229
    move-object/from16 v9, p0

    .line 230
    .line 231
    move-object/from16 v10, p1

    .line 232
    .line 233
    move-object/from16 v11, p2

    .line 234
    .line 235
    move-object/from16 v12, p3

    .line 236
    .line 237
    move-object/from16 v13, p4

    .line 238
    .line 239
    move-object/from16 v14, p5

    .line 240
    .line 241
    move-object/from16 v15, p6

    .line 242
    .line 243
    move-object/from16 v16, p7

    .line 244
    .line 245
    move/from16 v18, p10

    .line 246
    .line 247
    invoke-direct/range {v8 .. v18}, LVb/k0;-><init>(LO0/i;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Lj7/a;I)V

    .line 248
    .line 249
    .line 250
    iput-object v8, v0, Lz0/S0;->d:Loi/p;

    .line 251
    .line 252
    :cond_a
    return-void
.end method
