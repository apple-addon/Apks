.class public final LTb/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;JJLX0/j;FILz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p5

    .line 4
    .line 5
    const v0, 0x9a52d84

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p8

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v2, 0x4

    .line 19
    const/4 v3, 0x2

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    move v0, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v0, v3

    .line 25
    :goto_0
    or-int v0, p9, v0

    .line 26
    .line 27
    move-wide/from16 v4, p1

    .line 28
    .line 29
    invoke-virtual {v12, v4, v5}, Lz0/q;->f(J)Z

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-eqz v7, :cond_1

    .line 34
    .line 35
    const/16 v7, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v7, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v0, v7

    .line 41
    move-wide/from16 v7, p3

    .line 42
    .line 43
    invoke-virtual {v12, v7, v8}, Lz0/q;->f(J)Z

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    const/16 v10, 0x100

    .line 48
    .line 49
    if-eqz v9, :cond_2

    .line 50
    .line 51
    move v9, v10

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v9, 0x80

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v9

    .line 56
    invoke-virtual {v12, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    const/16 v11, 0x800

    .line 61
    .line 62
    if-eqz v9, :cond_3

    .line 63
    .line 64
    move v9, v11

    .line 65
    goto :goto_3

    .line 66
    :cond_3
    const/16 v9, 0x400

    .line 67
    .line 68
    :goto_3
    or-int/2addr v0, v9

    .line 69
    const v9, 0x36000

    .line 70
    .line 71
    .line 72
    or-int/2addr v0, v9

    .line 73
    const v9, 0x12493

    .line 74
    .line 75
    .line 76
    and-int/2addr v9, v0

    .line 77
    const v13, 0x12492

    .line 78
    .line 79
    .line 80
    if-ne v9, v13, :cond_5

    .line 81
    .line 82
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    if-nez v9, :cond_4

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    move/from16 v7, p6

    .line 93
    .line 94
    move/from16 v8, p7

    .line 95
    .line 96
    goto/16 :goto_b

    .line 97
    .line 98
    :cond_5
    :goto_4
    const-string v9, "downloadProgressLoop"

    .line 99
    .line 100
    const/4 v13, 0x0

    .line 101
    invoke-static {v9, v12, v13}, LI/V;->c(Ljava/lang/String;Lz0/n;I)LI/O;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    sget-object v14, LI/D;->d:LI/C;

    .line 106
    .line 107
    const/16 v15, 0x1f4

    .line 108
    .line 109
    invoke-static {v15, v13, v14, v3}, LI/m;->f(IILI/B;I)LI/R0;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    sget-object v14, LI/h0;->Restart:LI/h0;

    .line 114
    .line 115
    invoke-static {v3, v14, v2}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    move-object v7, v9

    .line 120
    const/high16 v9, 0x43b40000    # 360.0f

    .line 121
    .line 122
    move v3, v11

    .line 123
    const-string v11, "downloadRotation"

    .line 124
    .line 125
    const/4 v8, 0x0

    .line 126
    move v14, v13

    .line 127
    const/16 v13, 0x71b8

    .line 128
    .line 129
    move/from16 v16, v14

    .line 130
    .line 131
    const/4 v14, 0x0

    .line 132
    move/from16 v17, v10

    .line 133
    .line 134
    move-object v10, v2

    .line 135
    move/from16 v2, v17

    .line 136
    .line 137
    invoke-static/range {v7 .. v14}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    const v7, 0xe83b505

    .line 142
    .line 143
    .line 144
    invoke-virtual {v12, v7}, Lz0/q;->P(I)V

    .line 145
    .line 146
    .line 147
    and-int/lit16 v7, v0, 0x1c00

    .line 148
    .line 149
    const/4 v13, 0x1

    .line 150
    if-eq v7, v3, :cond_7

    .line 151
    .line 152
    invoke-virtual {v12, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-eqz v3, :cond_6

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_6
    move/from16 v3, v16

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_7
    :goto_5
    move v3, v13

    .line 163
    :goto_6
    and-int/lit8 v7, v0, 0x70

    .line 164
    .line 165
    const/16 v8, 0x20

    .line 166
    .line 167
    if-ne v7, v8, :cond_8

    .line 168
    .line 169
    move v7, v13

    .line 170
    goto :goto_7

    .line 171
    :cond_8
    move/from16 v7, v16

    .line 172
    .line 173
    :goto_7
    or-int/2addr v3, v7

    .line 174
    and-int/lit16 v7, v0, 0x380

    .line 175
    .line 176
    if-ne v7, v2, :cond_9

    .line 177
    .line 178
    goto :goto_8

    .line 179
    :cond_9
    move/from16 v13, v16

    .line 180
    .line 181
    :goto_8
    or-int v2, v3, v13

    .line 182
    .line 183
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    or-int/2addr v2, v3

    .line 188
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    const/high16 v8, 0x42b40000    # 90.0f

    .line 193
    .line 194
    if-nez v2, :cond_b

    .line 195
    .line 196
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 197
    .line 198
    if-ne v3, v2, :cond_a

    .line 199
    .line 200
    goto :goto_9

    .line 201
    :cond_a
    move/from16 v14, v16

    .line 202
    .line 203
    goto :goto_a

    .line 204
    :cond_b
    :goto_9
    new-instance v2, LTb/a;

    .line 205
    .line 206
    move-object v3, v6

    .line 207
    move/from16 v14, v16

    .line 208
    .line 209
    move-wide/from16 v6, p3

    .line 210
    .line 211
    invoke-direct/range {v2 .. v9}, LTb/a;-><init>(LX0/j;JJFLI/O$a;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v12, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    move-object v3, v2

    .line 218
    :goto_a
    check-cast v3, Loi/l;

    .line 219
    .line 220
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 221
    .line 222
    .line 223
    and-int/lit8 v0, v0, 0xe

    .line 224
    .line 225
    invoke-static {v1, v3, v12, v0}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 226
    .line 227
    .line 228
    move v7, v8

    .line 229
    move v8, v15

    .line 230
    :goto_b
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 231
    .line 232
    .line 233
    move-result-object v10

    .line 234
    if-eqz v10, :cond_c

    .line 235
    .line 236
    new-instance v0, LTb/b;

    .line 237
    .line 238
    move-wide/from16 v2, p1

    .line 239
    .line 240
    move-wide/from16 v4, p3

    .line 241
    .line 242
    move-object/from16 v6, p5

    .line 243
    .line 244
    move/from16 v9, p9

    .line 245
    .line 246
    invoke-direct/range {v0 .. v9}, LTb/b;-><init>(LO0/i;JJLX0/j;FII)V

    .line 247
    .line 248
    .line 249
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 250
    .line 251
    :cond_c
    return-void
.end method
