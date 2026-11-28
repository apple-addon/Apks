.class public final LSb/U;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/time/LocalDateTime;LSb/V$a;ZLz0/n;II)V
    .locals 20

    .line 1
    move/from16 v5, p5

    .line 2
    .line 3
    const v0, 0x5c41584a

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p4

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    and-int/lit8 v1, p6, 0x1

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    or-int/lit8 v2, v5, 0x6

    .line 17
    .line 18
    move v3, v2

    .line 19
    move-object/from16 v2, p0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v2, v5, 0x6

    .line 23
    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    move-object/from16 v2, p0

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v5

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v2, p0

    .line 40
    .line 41
    move v3, v5

    .line 42
    :goto_1
    and-int/lit8 v4, v5, 0x30

    .line 43
    .line 44
    if-nez v4, :cond_4

    .line 45
    .line 46
    move-object/from16 v4, p1

    .line 47
    .line 48
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    if-eqz v7, :cond_3

    .line 53
    .line 54
    const/16 v7, 0x20

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    const/16 v7, 0x10

    .line 58
    .line 59
    :goto_2
    or-int/2addr v3, v7

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    move-object/from16 v4, p1

    .line 62
    .line 63
    :goto_3
    and-int/lit16 v7, v5, 0x180

    .line 64
    .line 65
    move-object/from16 v10, p2

    .line 66
    .line 67
    if-nez v7, :cond_6

    .line 68
    .line 69
    invoke-virtual {v0, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eqz v7, :cond_5

    .line 74
    .line 75
    const/16 v7, 0x100

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_5
    const/16 v7, 0x80

    .line 79
    .line 80
    :goto_4
    or-int/2addr v3, v7

    .line 81
    :cond_6
    and-int/lit16 v7, v5, 0xc00

    .line 82
    .line 83
    if-nez v7, :cond_9

    .line 84
    .line 85
    and-int/lit8 v7, p6, 0x8

    .line 86
    .line 87
    if-nez v7, :cond_7

    .line 88
    .line 89
    move/from16 v7, p3

    .line 90
    .line 91
    invoke-virtual {v0, v7}, Lz0/q;->c(Z)Z

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    if-eqz v8, :cond_8

    .line 96
    .line 97
    const/16 v8, 0x800

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_7
    move/from16 v7, p3

    .line 101
    .line 102
    :cond_8
    const/16 v8, 0x400

    .line 103
    .line 104
    :goto_5
    or-int/2addr v3, v8

    .line 105
    goto :goto_6

    .line 106
    :cond_9
    move/from16 v7, p3

    .line 107
    .line 108
    :goto_6
    and-int/lit16 v8, v3, 0x493

    .line 109
    .line 110
    const/16 v9, 0x492

    .line 111
    .line 112
    if-ne v8, v9, :cond_b

    .line 113
    .line 114
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    if-nez v8, :cond_a

    .line 119
    .line 120
    goto :goto_8

    .line 121
    :cond_a
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 122
    .line 123
    .line 124
    move-object v1, v2

    .line 125
    :goto_7
    move v4, v7

    .line 126
    goto/16 :goto_c

    .line 127
    .line 128
    :cond_b
    :goto_8
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 129
    .line 130
    .line 131
    and-int/lit8 v8, v5, 0x1

    .line 132
    .line 133
    if-eqz v8, :cond_e

    .line 134
    .line 135
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 136
    .line 137
    .line 138
    move-result v8

    .line 139
    if-eqz v8, :cond_c

    .line 140
    .line 141
    goto :goto_9

    .line 142
    :cond_c
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 143
    .line 144
    .line 145
    and-int/lit8 v1, p6, 0x8

    .line 146
    .line 147
    if-eqz v1, :cond_d

    .line 148
    .line 149
    and-int/lit16 v3, v3, -0x1c01

    .line 150
    .line 151
    :cond_d
    move-object v9, v2

    .line 152
    goto :goto_b

    .line 153
    :cond_e
    :goto_9
    if-eqz v1, :cond_f

    .line 154
    .line 155
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 156
    .line 157
    goto :goto_a

    .line 158
    :cond_f
    move-object v1, v2

    .line 159
    :goto_a
    and-int/lit8 v2, p6, 0x8

    .line 160
    .line 161
    if-eqz v2, :cond_10

    .line 162
    .line 163
    invoke-static {v0}, LB3/h;->m(Lz0/n;)Z

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    and-int/lit16 v3, v3, -0x1c01

    .line 168
    .line 169
    move-object v9, v1

    .line 170
    move v7, v2

    .line 171
    goto :goto_b

    .line 172
    :cond_10
    move-object v9, v1

    .line 173
    :goto_b
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v4}, Ljava/time/LocalDateTime;->getMonth()Ljava/time/Month;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    sget-object v2, Ljava/time/format/TextStyle;->SHORT_STANDALONE:Ljava/time/format/TextStyle;

    .line 181
    .line 182
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    invoke-virtual {v1, v2, v8}, Ljava/time/Month;->getDisplayName(Ljava/time/format/TextStyle;Ljava/util/Locale;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v11

    .line 190
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-static {v1}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-virtual {v4}, Ljava/time/LocalDateTime;->getDayOfMonth()I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-virtual {v1, v2}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v13

    .line 210
    new-instance v12, LV0/e0;

    .line 211
    .line 212
    sget-wide v1, LV0/y;->b:J

    .line 213
    .line 214
    const v8, 0x3dcccccd    # 0.1f

    .line 215
    .line 216
    .line 217
    invoke-static {v1, v2, v8}, LV0/y;->b(JF)J

    .line 218
    .line 219
    .line 220
    move-result-wide v15

    .line 221
    const/4 v1, 0x0

    .line 222
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    int-to-long v1, v1

    .line 227
    const/high16 v8, 0x3f800000    # 1.0f

    .line 228
    .line 229
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 230
    .line 231
    .line 232
    move-result v8

    .line 233
    move/from16 p0, v7

    .line 234
    .line 235
    const/16 p4, 0x20

    .line 236
    .line 237
    int-to-long v6, v8

    .line 238
    shl-long v1, v1, p4

    .line 239
    .line 240
    const-wide v17, 0xffffffffL

    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    and-long v6, v6, v17

    .line 246
    .line 247
    or-long v17, v1, v6

    .line 248
    .line 249
    const/high16 v19, 0x40800000    # 4.0f

    .line 250
    .line 251
    move-object v14, v12

    .line 252
    invoke-direct/range {v14 .. v19}, LV0/e0;-><init>(JJF)V

    .line 253
    .line 254
    .line 255
    new-instance v8, LSb/U$a;

    .line 256
    .line 257
    invoke-direct/range {v8 .. v13}, LSb/U$a;-><init>(LO0/i;LSb/V$a;Ljava/lang/String;LV0/e0;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    const v1, -0x6f210124

    .line 261
    .line 262
    .line 263
    const/4 v2, 0x1

    .line 264
    invoke-static {v1, v2, v8, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    shr-int/lit8 v2, v3, 0x9

    .line 269
    .line 270
    and-int/lit8 v2, v2, 0xe

    .line 271
    .line 272
    or-int/lit8 v2, v2, 0x30

    .line 273
    .line 274
    const/4 v3, 0x0

    .line 275
    move/from16 v7, p0

    .line 276
    .line 277
    invoke-static {v7, v1, v0, v2, v3}, Lbc/e;->b(ZLH0/h;Lz0/n;II)V

    .line 278
    .line 279
    .line 280
    move-object v1, v9

    .line 281
    goto/16 :goto_7

    .line 282
    .line 283
    :goto_c
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    if-eqz v7, :cond_11

    .line 288
    .line 289
    new-instance v0, LSb/S;

    .line 290
    .line 291
    move-object/from16 v2, p1

    .line 292
    .line 293
    move-object/from16 v3, p2

    .line 294
    .line 295
    move/from16 v6, p6

    .line 296
    .line 297
    invoke-direct/range {v0 .. v6}, LSb/S;-><init>(LO0/i;Ljava/time/LocalDateTime;LSb/V$a;ZII)V

    .line 298
    .line 299
    .line 300
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 301
    .line 302
    :cond_11
    return-void
.end method

.method public static final b(LO0/i;LSb/V$a;Ljava/time/LocalDateTime;Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x2774cec4

    .line 2
    .line 3
    .line 4
    move-object v2, p3

    .line 5
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x2

    .line 18
    :goto_0
    or-int v0, p4, v0

    .line 19
    .line 20
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    const/16 v3, 0x20

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/16 v3, 0x10

    .line 30
    .line 31
    :goto_1
    or-int/2addr v0, v3

    .line 32
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    const/16 v4, 0x100

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    const/16 v4, 0x80

    .line 42
    .line 43
    :goto_2
    or-int/2addr v0, v4

    .line 44
    and-int/lit16 v4, v0, 0x93

    .line 45
    .line 46
    const/16 v5, 0x92

    .line 47
    .line 48
    if-ne v4, v5, :cond_4

    .line 49
    .line 50
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-nez v4, :cond_3

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_3
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 58
    .line 59
    .line 60
    goto :goto_5

    .line 61
    :cond_4
    :goto_3
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 62
    .line 63
    const/4 v5, 0x0

    .line 64
    invoke-static {v4, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    iget-wide v7, v6, Lz0/q;->T:J

    .line 69
    .line 70
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    invoke-static {p0, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 83
    .line 84
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 88
    .line 89
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 90
    .line 91
    .line 92
    iget-boolean v11, v6, Lz0/q;->S:Z

    .line 93
    .line 94
    if-eqz v11, :cond_5

    .line 95
    .line 96
    invoke-virtual {v6, v10}, Lz0/q;->H(Loi/a;)V

    .line 97
    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_5
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 101
    .line 102
    .line 103
    :goto_4
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 104
    .line 105
    invoke-static {v5, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 109
    .line 110
    invoke-static {v8, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 118
    .line 119
    invoke-static {v6, v5, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 120
    .line 121
    .line 122
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 123
    .line 124
    invoke-static {v6, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 125
    .line 126
    .line 127
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 128
    .line 129
    invoke-static {v9, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object v5, LS/q;->a:LS/q;

    .line 133
    .line 134
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 135
    .line 136
    invoke-virtual {v5, v7, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    shr-int/lit8 v5, v0, 0x3

    .line 141
    .line 142
    and-int/lit8 v5, v5, 0x70

    .line 143
    .line 144
    shl-int/lit8 v0, v0, 0x3

    .line 145
    .line 146
    and-int/lit16 v0, v0, 0x380

    .line 147
    .line 148
    or-int v7, v5, v0

    .line 149
    .line 150
    const/16 v8, 0x8

    .line 151
    .line 152
    const/4 v5, 0x0

    .line 153
    move-object v3, p2

    .line 154
    move-object v2, v4

    .line 155
    move-object v4, p1

    .line 156
    invoke-static/range {v2 .. v8}, LSb/U;->a(LO0/i;Ljava/time/LocalDateTime;LSb/V$a;ZLz0/n;II)V

    .line 157
    .line 158
    .line 159
    const/4 v0, 0x1

    .line 160
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 161
    .line 162
    .line 163
    :goto_5
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    if-eqz v6, :cond_6

    .line 168
    .line 169
    new-instance v0, LBa/p;

    .line 170
    .line 171
    const/4 v5, 0x1

    .line 172
    move-object v1, p0

    .line 173
    move-object v2, p1

    .line 174
    move-object v3, p2

    .line 175
    move/from16 v4, p4

    .line 176
    .line 177
    invoke-direct/range {v0 .. v5}, LBa/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 178
    .line 179
    .line 180
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 181
    .line 182
    :cond_6
    return-void
.end method
