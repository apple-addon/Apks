.class public final LSb/R0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;LSb/z5;Loi/a;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v8, p3

    .line 8
    .line 9
    const-string v3, "text"

    .line 10
    .line 11
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v3, -0x62a4b807

    .line 15
    .line 16
    .line 17
    move-object/from16 v4, p4

    .line 18
    .line 19
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v9

    .line 23
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v10, 0x2

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v3, v10

    .line 33
    :goto_0
    or-int v3, p5, v3

    .line 34
    .line 35
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    const/16 v4, 0x20

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v4, 0x10

    .line 45
    .line 46
    :goto_1
    or-int/2addr v3, v4

    .line 47
    invoke-virtual {v9, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    const/16 v4, 0x100

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v4, 0x80

    .line 57
    .line 58
    :goto_2
    or-int/2addr v3, v4

    .line 59
    invoke-virtual {v9, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_3

    .line 64
    .line 65
    const/16 v4, 0x800

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    const/16 v4, 0x400

    .line 69
    .line 70
    :goto_3
    or-int v11, v3, v4

    .line 71
    .line 72
    and-int/lit16 v3, v11, 0x493

    .line 73
    .line 74
    const/16 v4, 0x492

    .line 75
    .line 76
    if-ne v3, v4, :cond_5

    .line 77
    .line 78
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-nez v3, :cond_4

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_4
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 86
    .line 87
    .line 88
    move-object/from16 v17, v9

    .line 89
    .line 90
    goto/16 :goto_7

    .line 91
    .line 92
    :cond_5
    :goto_4
    invoke-virtual {v9}, Lz0/q;->z0()V

    .line 93
    .line 94
    .line 95
    and-int/lit8 v3, p5, 0x1

    .line 96
    .line 97
    if-eqz v3, :cond_7

    .line 98
    .line 99
    invoke-virtual {v9}, Lz0/q;->g0()Z

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    if-eqz v3, :cond_6

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_6
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 107
    .line 108
    .line 109
    :cond_7
    :goto_5
    invoke-virtual {v9}, Lz0/q;->Z()V

    .line 110
    .line 111
    .line 112
    new-instance v14, LSb/X5;

    .line 113
    .line 114
    iget-object v3, v0, LSb/z5;->a:Lbc/s;

    .line 115
    .line 116
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 117
    .line 118
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    check-cast v4, Lbc/g;

    .line 123
    .line 124
    iget-object v4, v4, Lbc/g;->s:Lg8/a;

    .line 125
    .line 126
    invoke-virtual {v4, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    const v4, 0x147d5467

    .line 131
    .line 132
    .line 133
    invoke-virtual {v9, v4}, Lz0/q;->P(I)V

    .line 134
    .line 135
    .line 136
    invoke-static {v9}, Lcom/apple/android/music/utils/ExtensionsKt;->n(Lz0/n;)Z

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-eqz v4, :cond_8

    .line 141
    .line 142
    move v7, v10

    .line 143
    goto :goto_6

    .line 144
    :cond_8
    const/4 v4, 0x1

    .line 145
    move v7, v4

    .line 146
    :goto_6
    const/4 v4, 0x0

    .line 147
    invoke-virtual {v9, v4}, Lz0/q;->Y(Z)V

    .line 148
    .line 149
    .line 150
    iget-wide v4, v3, Lbc/s;->a:J

    .line 151
    .line 152
    move-object v3, v2

    .line 153
    move-object v2, v14

    .line 154
    invoke-direct/range {v2 .. v7}, LSb/X5;-><init>(Ljava/lang/String;JLz1/X;I)V

    .line 155
    .line 156
    .line 157
    iget-object v2, v0, LSb/z5;->d:Lbc/s;

    .line 158
    .line 159
    sget v3, Ly7/G;->a:F

    .line 160
    .line 161
    const/4 v4, 0x0

    .line 162
    invoke-static {v1, v3, v4, v10}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    const/high16 v4, 0x3f800000    # 1.0f

    .line 167
    .line 168
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    shr-int/lit8 v4, v11, 0x3

    .line 173
    .line 174
    and-int/lit16 v4, v4, 0x3f0

    .line 175
    .line 176
    invoke-static {v3, v0, v8, v9, v4}, Ly7/E;->e(LO0/i;LSb/z5;Loi/a;Lz0/n;I)LO0/i;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-static {v9}, Lcom/apple/android/music/utils/ExtensionsKt;->n(Lz0/n;)Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    sget v5, Ly7/G;->e:F

    .line 185
    .line 186
    if-eqz v4, :cond_9

    .line 187
    .line 188
    sget v4, Ly7/G;->f:F

    .line 189
    .line 190
    add-float/2addr v5, v4

    .line 191
    :cond_9
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 192
    .line 193
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    check-cast v4, Lbc/l;

    .line 198
    .line 199
    iget v4, v4, Lbc/l;->b:F

    .line 200
    .line 201
    invoke-static {v3, v4, v5}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    const/4 v15, 0x0

    .line 206
    const/16 v16, 0x0

    .line 207
    .line 208
    const/4 v10, 0x0

    .line 209
    const/4 v11, 0x0

    .line 210
    iget-wide v12, v2, Lbc/s;->a:J

    .line 211
    .line 212
    const/16 v18, 0x180

    .line 213
    .line 214
    const/16 v19, 0x62

    .line 215
    .line 216
    move-object/from16 v17, v9

    .line 217
    .line 218
    move-object v9, v3

    .line 219
    invoke-static/range {v9 .. v19}, LSb/W5;->b(LO0/i;LO0/i;ZJLSb/X5;LSb/X5;ZLz0/n;II)V

    .line 220
    .line 221
    .line 222
    :goto_7
    invoke-virtual/range {v17 .. v17}, Lz0/q;->a0()Lz0/S0;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    if-eqz v6, :cond_a

    .line 227
    .line 228
    new-instance v0, LSb/Q0;

    .line 229
    .line 230
    move-object/from16 v2, p1

    .line 231
    .line 232
    move-object/from16 v3, p2

    .line 233
    .line 234
    move/from16 v5, p5

    .line 235
    .line 236
    move-object v4, v8

    .line 237
    invoke-direct/range {v0 .. v5}, LSb/Q0;-><init>(LO0/i;Ljava/lang/String;LSb/z5;Loi/a;I)V

    .line 238
    .line 239
    .line 240
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 241
    .line 242
    :cond_a
    return-void
.end method
