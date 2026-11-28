.class public final LSb/i;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LH0/h;Loi/a;ZJLz0/n;II)V
    .locals 14

    .line 1
    move/from16 v0, p6

    .line 2
    .line 3
    const-string v3, "onClick"

    .line 4
    .line 5
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v3, 0x29b12d9c

    .line 9
    .line 10
    .line 11
    move-object/from16 v4, p5

    .line 12
    .line 13
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v8

    .line 17
    and-int/lit8 v3, v0, 0x6

    .line 18
    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {v8, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v3, 0x2

    .line 30
    :goto_0
    or-int/2addr v3, v0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v3, v0

    .line 33
    :goto_1
    and-int/lit8 v4, v0, 0x30

    .line 34
    .line 35
    if-nez v4, :cond_3

    .line 36
    .line 37
    invoke-virtual {v8, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    const/16 v4, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v4, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v3, v4

    .line 49
    :cond_3
    and-int/lit8 v4, p7, 0x4

    .line 50
    .line 51
    const/16 v5, 0x100

    .line 52
    .line 53
    if-eqz v4, :cond_5

    .line 54
    .line 55
    or-int/lit16 v3, v3, 0x180

    .line 56
    .line 57
    :cond_4
    move/from16 v6, p2

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_5
    and-int/lit16 v6, v0, 0x180

    .line 61
    .line 62
    if-nez v6, :cond_4

    .line 63
    .line 64
    move/from16 v6, p2

    .line 65
    .line 66
    invoke-virtual {v8, v6}, Lz0/q;->c(Z)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_6

    .line 71
    .line 72
    move v7, v5

    .line 73
    goto :goto_3

    .line 74
    :cond_6
    const/16 v7, 0x80

    .line 75
    .line 76
    :goto_3
    or-int/2addr v3, v7

    .line 77
    :goto_4
    and-int/lit8 v7, p7, 0x8

    .line 78
    .line 79
    if-eqz v7, :cond_8

    .line 80
    .line 81
    or-int/lit16 v3, v3, 0xc00

    .line 82
    .line 83
    :cond_7
    move-wide/from16 v9, p3

    .line 84
    .line 85
    goto :goto_6

    .line 86
    :cond_8
    and-int/lit16 v9, v0, 0xc00

    .line 87
    .line 88
    if-nez v9, :cond_7

    .line 89
    .line 90
    move-wide/from16 v9, p3

    .line 91
    .line 92
    invoke-virtual {v8, v9, v10}, Lz0/q;->f(J)Z

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    if-eqz v11, :cond_9

    .line 97
    .line 98
    const/16 v11, 0x800

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_9
    const/16 v11, 0x400

    .line 102
    .line 103
    :goto_5
    or-int/2addr v3, v11

    .line 104
    :goto_6
    and-int/lit16 v11, v3, 0x493

    .line 105
    .line 106
    const/16 v12, 0x492

    .line 107
    .line 108
    if-ne v11, v12, :cond_b

    .line 109
    .line 110
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 111
    .line 112
    .line 113
    move-result v11

    .line 114
    if-nez v11, :cond_a

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_a
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 118
    .line 119
    .line 120
    move v3, v6

    .line 121
    move-wide v4, v9

    .line 122
    goto/16 :goto_b

    .line 123
    .line 124
    :cond_b
    :goto_7
    const/4 v11, 0x1

    .line 125
    if-eqz v4, :cond_c

    .line 126
    .line 127
    move v4, v11

    .line 128
    goto :goto_8

    .line 129
    :cond_c
    move v4, v6

    .line 130
    :goto_8
    if-eqz v7, :cond_d

    .line 131
    .line 132
    sget-wide v6, LV0/y;->h:J

    .line 133
    .line 134
    const v9, 0x3e4ccccd    # 0.2f

    .line 135
    .line 136
    .line 137
    invoke-static {v6, v7, v9}, LV0/y;->b(JF)J

    .line 138
    .line 139
    .line 140
    move-result-wide v6

    .line 141
    move-wide v12, v6

    .line 142
    goto :goto_9

    .line 143
    :cond_d
    move-wide v12, v9

    .line 144
    :goto_9
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 145
    .line 146
    const v7, 0x11956071

    .line 147
    .line 148
    .line 149
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 150
    .line 151
    .line 152
    and-int/lit16 v7, v3, 0x380

    .line 153
    .line 154
    const/4 v9, 0x0

    .line 155
    if-ne v7, v5, :cond_e

    .line 156
    .line 157
    move v5, v11

    .line 158
    goto :goto_a

    .line 159
    :cond_e
    move v5, v9

    .line 160
    :goto_a
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    if-nez v5, :cond_f

    .line 165
    .line 166
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 167
    .line 168
    if-ne v10, v5, :cond_10

    .line 169
    .line 170
    :cond_f
    new-instance v10, LSb/e;

    .line 171
    .line 172
    invoke-direct {v10, v4}, LSb/e;-><init>(Z)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v8, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_10
    check-cast v10, Loi/l;

    .line 179
    .line 180
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 181
    .line 182
    .line 183
    invoke-static {v6, v9, v10}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    new-instance v6, LSb/h;

    .line 188
    .line 189
    invoke-direct {v6, v12, v13, p0}, LSb/h;-><init>(JLH0/h;)V

    .line 190
    .line 191
    .line 192
    const v9, -0x371a6c6

    .line 193
    .line 194
    .line 195
    invoke-static {v9, v11, v6, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    shr-int/lit8 v3, v3, 0x3

    .line 200
    .line 201
    and-int/lit8 v3, v3, 0xe

    .line 202
    .line 203
    const/high16 v9, 0x180000

    .line 204
    .line 205
    or-int/2addr v3, v9

    .line 206
    or-int v9, v3, v7

    .line 207
    .line 208
    move-object v3, v5

    .line 209
    const/4 v5, 0x0

    .line 210
    move-object v7, v6

    .line 211
    const/4 v6, 0x0

    .line 212
    const/16 v10, 0x38

    .line 213
    .line 214
    move-object v2, p1

    .line 215
    invoke-static/range {v2 .. v10}, Lw0/N1;->b(Loi/a;LO0/i;ZLw0/H1;LV0/f0;LH0/h;Lz0/n;II)V

    .line 216
    .line 217
    .line 218
    move v3, v4

    .line 219
    move-wide v4, v12

    .line 220
    :goto_b
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 221
    .line 222
    .line 223
    move-result-object v8

    .line 224
    if-eqz v8, :cond_11

    .line 225
    .line 226
    new-instance v0, LSb/f;

    .line 227
    .line 228
    move-object v1, p0

    .line 229
    move-object v2, p1

    .line 230
    move/from16 v6, p6

    .line 231
    .line 232
    move/from16 v7, p7

    .line 233
    .line 234
    invoke-direct/range {v0 .. v7}, LSb/f;-><init>(LH0/h;Loi/a;ZJII)V

    .line 235
    .line 236
    .line 237
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 238
    .line 239
    :cond_11
    return-void
.end method
