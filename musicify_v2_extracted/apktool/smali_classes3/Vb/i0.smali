.class public final LVb/i0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;La0/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Lj7/a;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v0, "artworkShape"

    .line 6
    .line 7
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x229d249e

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p7

    .line 14
    .line 15
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x2

    .line 28
    :goto_0
    or-int v0, p8, v0

    .line 29
    .line 30
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    const/16 v3, 0x20

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v3, 0x10

    .line 40
    .line 41
    :goto_1
    or-int/2addr v0, v3

    .line 42
    move-object/from16 v10, p2

    .line 43
    .line 44
    invoke-virtual {v7, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    const/16 v3, 0x100

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v3, 0x80

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v3

    .line 56
    move-object/from16 v11, p3

    .line 57
    .line 58
    invoke-virtual {v7, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_3

    .line 63
    .line 64
    const/16 v3, 0x800

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    const/16 v3, 0x400

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v3

    .line 70
    move-object/from16 v12, p4

    .line 71
    .line 72
    invoke-virtual {v7, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_4

    .line 77
    .line 78
    const/16 v3, 0x4000

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    const/16 v3, 0x2000

    .line 82
    .line 83
    :goto_4
    or-int/2addr v0, v3

    .line 84
    move-object/from16 v13, p5

    .line 85
    .line 86
    invoke-virtual {v7, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_5

    .line 91
    .line 92
    const/high16 v3, 0x20000

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_5
    const/high16 v3, 0x10000

    .line 96
    .line 97
    :goto_5
    or-int/2addr v0, v3

    .line 98
    const/high16 v3, 0x180000

    .line 99
    .line 100
    or-int/2addr v0, v3

    .line 101
    const v3, 0x92493

    .line 102
    .line 103
    .line 104
    and-int/2addr v0, v3

    .line 105
    const v3, 0x92492

    .line 106
    .line 107
    .line 108
    if-ne v0, v3, :cond_7

    .line 109
    .line 110
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_6

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_6
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 118
    .line 119
    .line 120
    move-object/from16 v11, p6

    .line 121
    .line 122
    goto/16 :goto_7

    .line 123
    .line 124
    :cond_7
    :goto_6
    sget-object v0, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 125
    .line 126
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 127
    .line 128
    invoke-virtual {v7, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    check-cast v3, Lbc/l;

    .line 133
    .line 134
    iget v3, v3, Lbc/l;->k:F

    .line 135
    .line 136
    const/4 v4, 0x0

    .line 137
    invoke-static {v1, v3, v4}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 138
    .line 139
    .line 140
    move-result-object v14

    .line 141
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 142
    .line 143
    invoke-virtual {v7, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    check-cast v3, Lbc/f;

    .line 148
    .line 149
    iget-object v15, v3, Lbc/f;->h:La0/g;

    .line 150
    .line 151
    const v3, 0x7f0701bf

    .line 152
    .line 153
    .line 154
    invoke-static {v7, v3}, LE1/M;->f(Lz0/n;I)F

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 159
    .line 160
    invoke-virtual {v7, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    check-cast v5, Lbc/a;

    .line 165
    .line 166
    iget-wide v5, v5, Lbc/a;->P:J

    .line 167
    .line 168
    invoke-static {v5, v6, v3}, LBd/c;->b(JF)LK/M;

    .line 169
    .line 170
    .line 171
    move-result-object v16

    .line 172
    invoke-virtual {v7, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    check-cast v3, Lbc/a;

    .line 177
    .line 178
    iget-wide v3, v3, Lbc/a;->x:J

    .line 179
    .line 180
    const/16 v9, 0xe

    .line 181
    .line 182
    const-wide/16 v5, 0x0

    .line 183
    .line 184
    const/4 v8, 0x0

    .line 185
    invoke-static/range {v3 .. v9}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    new-instance v2, LVb/h0;

    .line 190
    .line 191
    move-object/from16 v5, p1

    .line 192
    .line 193
    move-object v3, v0

    .line 194
    move-object v0, v7

    .line 195
    move-object v7, v10

    .line 196
    move-object v8, v11

    .line 197
    move-object v4, v12

    .line 198
    move-object v6, v13

    .line 199
    invoke-direct/range {v2 .. v8}, LVb/h0;-><init>(Lj7/a;Ljava/lang/String;La0/g;LV0/y;Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    move-object v11, v3

    .line 203
    const v3, 0x7c5abb10

    .line 204
    .line 205
    .line 206
    const/4 v4, 0x1

    .line 207
    invoke-static {v3, v4, v2, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    const/16 v10, 0x8

    .line 212
    .line 213
    const/4 v5, 0x0

    .line 214
    move-object v4, v9

    .line 215
    const/high16 v9, 0x30000

    .line 216
    .line 217
    move-object v8, v0

    .line 218
    move-object v2, v14

    .line 219
    move-object v3, v15

    .line 220
    move-object/from16 v6, v16

    .line 221
    .line 222
    invoke-static/range {v2 .. v10}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 223
    .line 224
    .line 225
    move-object v7, v8

    .line 226
    :goto_7
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 227
    .line 228
    .line 229
    move-result-object v9

    .line 230
    if-eqz v9, :cond_8

    .line 231
    .line 232
    new-instance v0, LVb/g0;

    .line 233
    .line 234
    move-object/from16 v2, p1

    .line 235
    .line 236
    move-object/from16 v3, p2

    .line 237
    .line 238
    move-object/from16 v4, p3

    .line 239
    .line 240
    move-object/from16 v5, p4

    .line 241
    .line 242
    move-object/from16 v6, p5

    .line 243
    .line 244
    move/from16 v8, p8

    .line 245
    .line 246
    move-object v7, v11

    .line 247
    invoke-direct/range {v0 .. v8}, LVb/g0;-><init>(LO0/i;La0/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Lj7/a;I)V

    .line 248
    .line 249
    .line 250
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 251
    .line 252
    :cond_8
    return-void
.end method
