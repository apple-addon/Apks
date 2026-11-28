.class public final LSb/p3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;La0/g;JJLz0/n;I)V
    .locals 30

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "text"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v1, 0x1c6b04cb

    .line 9
    .line 10
    .line 11
    move-object/from16 v2, p7

    .line 12
    .line 13
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    or-int/lit8 v2, p8, 0x6

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/16 v3, 0x20

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/16 v3, 0x10

    .line 29
    .line 30
    :goto_0
    or-int/2addr v2, v3

    .line 31
    or-int/lit16 v2, v2, 0x2480

    .line 32
    .line 33
    and-int/lit16 v3, v2, 0x2493

    .line 34
    .line 35
    const/16 v4, 0x2492

    .line 36
    .line 37
    if-ne v3, v4, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 47
    .line 48
    .line 49
    move-object/from16 v3, p2

    .line 50
    .line 51
    move-wide/from16 v4, p3

    .line 52
    .line 53
    move-wide/from16 v6, p5

    .line 54
    .line 55
    move-object/from16 v21, v1

    .line 56
    .line 57
    move-object/from16 v1, p0

    .line 58
    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_2
    :goto_1
    invoke-virtual {v1}, Lz0/q;->z0()V

    .line 62
    .line 63
    .line 64
    and-int/lit8 v3, p8, 0x1

    .line 65
    .line 66
    const v4, -0xff81

    .line 67
    .line 68
    .line 69
    if-eqz v3, :cond_4

    .line 70
    .line 71
    invoke-virtual {v1}, Lz0/q;->g0()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_3

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 79
    .line 80
    .line 81
    and-int/2addr v2, v4

    .line 82
    move-object/from16 v3, p2

    .line 83
    .line 84
    move-wide/from16 v4, p3

    .line 85
    .line 86
    move-wide/from16 v9, p5

    .line 87
    .line 88
    move v6, v2

    .line 89
    move-object/from16 v2, p0

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_4
    :goto_2
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 93
    .line 94
    sget-object v5, LRb/n;->f:Lz0/E1;

    .line 95
    .line 96
    invoke-virtual {v1, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Lbc/f;

    .line 101
    .line 102
    iget-object v5, v5, Lbc/f;->k:La0/g;

    .line 103
    .line 104
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 105
    .line 106
    invoke-virtual {v1, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    check-cast v7, Lbc/a;

    .line 111
    .line 112
    iget-wide v7, v7, Lbc/a;->J:J

    .line 113
    .line 114
    invoke-virtual {v1, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    check-cast v6, Lbc/a;

    .line 119
    .line 120
    iget-wide v9, v6, Lbc/a;->l:J

    .line 121
    .line 122
    and-int/2addr v2, v4

    .line 123
    move v6, v2

    .line 124
    move-object v2, v3

    .line 125
    move-object v3, v5

    .line 126
    move-wide v4, v7

    .line 127
    :goto_3
    invoke-virtual {v1}, Lz0/q;->Z()V

    .line 128
    .line 129
    .line 130
    invoke-static {v2, v4, v5, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    sget v8, LSb/q3;->a:F

    .line 135
    .line 136
    const/4 v11, 0x0

    .line 137
    const/4 v12, 0x2

    .line 138
    invoke-static {v7, v8, v11, v12}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    sget-object v8, LRb/n;->e:Lz0/E1;

    .line 143
    .line 144
    invoke-virtual {v1, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    check-cast v8, Lbc/g;

    .line 149
    .line 150
    iget-object v8, v8, Lbc/g;->C:Lg8/a;

    .line 151
    .line 152
    invoke-virtual {v8, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 153
    .line 154
    .line 155
    move-result-object v20

    .line 156
    shr-int/lit8 v6, v6, 0x3

    .line 157
    .line 158
    and-int/lit8 v22, v6, 0xe

    .line 159
    .line 160
    const/16 v18, 0x0

    .line 161
    .line 162
    const/16 v19, 0x0

    .line 163
    .line 164
    move-wide v11, v4

    .line 165
    const-wide/16 v4, 0x0

    .line 166
    .line 167
    const/4 v6, 0x0

    .line 168
    move-object/from16 v21, v1

    .line 169
    .line 170
    move-object v1, v7

    .line 171
    const/4 v7, 0x0

    .line 172
    const/4 v8, 0x0

    .line 173
    move-object v13, v2

    .line 174
    move-object v14, v3

    .line 175
    move-wide v2, v9

    .line 176
    const-wide/16 v9, 0x0

    .line 177
    .line 178
    move-wide v15, v11

    .line 179
    const/4 v11, 0x0

    .line 180
    const/4 v12, 0x0

    .line 181
    move-object/from16 v17, v13

    .line 182
    .line 183
    move-object/from16 v23, v14

    .line 184
    .line 185
    const-wide/16 v13, 0x0

    .line 186
    .line 187
    move-wide/from16 v24, v15

    .line 188
    .line 189
    const/4 v15, 0x0

    .line 190
    const/16 v16, 0x0

    .line 191
    .line 192
    move-object/from16 v26, v17

    .line 193
    .line 194
    const/16 v17, 0x1

    .line 195
    .line 196
    move-object/from16 v27, v23

    .line 197
    .line 198
    const/16 v23, 0x6000

    .line 199
    .line 200
    move-wide/from16 v28, v24

    .line 201
    .line 202
    const v24, 0x1bff8

    .line 203
    .line 204
    .line 205
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 206
    .line 207
    .line 208
    move-wide v6, v2

    .line 209
    move-object/from16 v1, v26

    .line 210
    .line 211
    move-object/from16 v3, v27

    .line 212
    .line 213
    move-wide/from16 v4, v28

    .line 214
    .line 215
    :goto_4
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 216
    .line 217
    .line 218
    move-result-object v9

    .line 219
    if-eqz v9, :cond_5

    .line 220
    .line 221
    new-instance v0, LSb/o3;

    .line 222
    .line 223
    move-object/from16 v2, p1

    .line 224
    .line 225
    move/from16 v8, p8

    .line 226
    .line 227
    invoke-direct/range {v0 .. v8}, LSb/o3;-><init>(LO0/i;Ljava/lang/String;La0/g;JJI)V

    .line 228
    .line 229
    .line 230
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 231
    .line 232
    :cond_5
    return-void
.end method
