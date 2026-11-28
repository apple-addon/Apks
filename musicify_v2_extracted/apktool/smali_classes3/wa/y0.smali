.class public final Lwa/y0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V
    .locals 27

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "message"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x5284220d

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p3

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    or-int/lit8 v3, v0, 0x6

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    const/16 v4, 0x20

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/16 v4, 0x10

    .line 31
    .line 32
    :goto_0
    or-int/2addr v3, v4

    .line 33
    and-int/lit8 v4, v3, 0x13

    .line 34
    .line 35
    const/16 v5, 0x12

    .line 36
    .line 37
    if-ne v4, v5, :cond_2

    .line 38
    .line 39
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-nez v4, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 47
    .line 48
    .line 49
    move-object/from16 v3, p1

    .line 50
    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :cond_2
    :goto_1
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 54
    .line 55
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 56
    .line 57
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    check-cast v4, Landroid/content/res/Configuration;

    .line 62
    .line 63
    iget v4, v4, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 64
    .line 65
    int-to-double v6, v4

    .line 66
    const-wide v8, 0x3fd0f5c28f5c28f6L    # 0.265

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    mul-double/2addr v6, v8

    .line 72
    double-to-int v4, v6

    .line 73
    const/high16 v6, 0x3f800000    # 1.0f

    .line 74
    .line 75
    invoke-static {v5, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    sget-object v7, LO0/c$a;->e:LO0/e;

    .line 80
    .line 81
    const/4 v8, 0x0

    .line 82
    invoke-static {v7, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    iget-wide v8, v2, Lz0/q;->T:J

    .line 87
    .line 88
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    invoke-virtual {v2}, Lz0/q;->T()Lz0/J0;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    invoke-static {v6, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 101
    .line 102
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 106
    .line 107
    invoke-virtual {v2}, Lz0/q;->G()V

    .line 108
    .line 109
    .line 110
    iget-boolean v11, v2, Lz0/q;->S:Z

    .line 111
    .line 112
    if-eqz v11, :cond_3

    .line 113
    .line 114
    invoke-virtual {v2, v10}, Lz0/q;->H(Loi/a;)V

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_3
    invoke-virtual {v2}, Lz0/q;->r()V

    .line 119
    .line 120
    .line 121
    :goto_2
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 122
    .line 123
    invoke-static {v7, v10, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 124
    .line 125
    .line 126
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 127
    .line 128
    invoke-static {v9, v7, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 136
    .line 137
    invoke-static {v2, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 138
    .line 139
    .line 140
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 141
    .line 142
    invoke-static {v2, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 143
    .line 144
    .line 145
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 146
    .line 147
    invoke-static {v6, v7, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 148
    .line 149
    .line 150
    int-to-float v7, v4

    .line 151
    const/4 v8, 0x0

    .line 152
    const/4 v9, 0x0

    .line 153
    const/4 v6, 0x0

    .line 154
    const/16 v10, 0xd

    .line 155
    .line 156
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    move-object/from16 v26, v5

    .line 161
    .line 162
    const v5, 0x3f4ccccd    # 0.8f

    .line 163
    .line 164
    .line 165
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 170
    .line 171
    invoke-virtual {v2, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    check-cast v5, Lbc/a;

    .line 176
    .line 177
    iget-wide v5, v5, Lbc/a;->z:J

    .line 178
    .line 179
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 180
    .line 181
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    check-cast v7, Lbc/g;

    .line 186
    .line 187
    iget-object v7, v7, Lbc/g;->i:Lg8/a;

    .line 188
    .line 189
    invoke-virtual {v7, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 190
    .line 191
    .line 192
    move-result-object v21

    .line 193
    new-instance v13, LK1/h;

    .line 194
    .line 195
    const/4 v7, 0x3

    .line 196
    invoke-direct {v13, v7}, LK1/h;-><init>(I)V

    .line 197
    .line 198
    .line 199
    shr-int/2addr v3, v7

    .line 200
    and-int/lit8 v23, v3, 0xe

    .line 201
    .line 202
    const/16 v19, 0x0

    .line 203
    .line 204
    const/16 v20, 0x0

    .line 205
    .line 206
    move-object/from16 v22, v2

    .line 207
    .line 208
    move-object v2, v4

    .line 209
    move-wide v3, v5

    .line 210
    const-wide/16 v5, 0x0

    .line 211
    .line 212
    const/4 v7, 0x0

    .line 213
    const/4 v8, 0x0

    .line 214
    const/4 v9, 0x0

    .line 215
    const-wide/16 v10, 0x0

    .line 216
    .line 217
    const/4 v12, 0x0

    .line 218
    const-wide/16 v14, 0x0

    .line 219
    .line 220
    const/16 v16, 0x0

    .line 221
    .line 222
    const/16 v17, 0x0

    .line 223
    .line 224
    const/16 v18, 0x0

    .line 225
    .line 226
    const/16 v24, 0x0

    .line 227
    .line 228
    const v25, 0x1fbf8

    .line 229
    .line 230
    .line 231
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 232
    .line 233
    .line 234
    move-object/from16 v2, v22

    .line 235
    .line 236
    const/4 v3, 0x1

    .line 237
    invoke-virtual {v2, v3}, Lz0/q;->Y(Z)V

    .line 238
    .line 239
    .line 240
    move-object/from16 v3, v26

    .line 241
    .line 242
    :goto_3
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    if-eqz v2, :cond_4

    .line 247
    .line 248
    new-instance v4, LX2/u;

    .line 249
    .line 250
    const/4 v5, 0x2

    .line 251
    invoke-direct {v4, v0, v5, v3, v1}, LX2/u;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    iput-object v4, v2, Lz0/S0;->d:Loi/p;

    .line 255
    .line 256
    :cond_4
    return-void
.end method

.method public static final b(LO0/i$a;Ljava/util/List;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, 0x3044b98f

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    or-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/16 v1, 0x20

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/16 v1, 0x10

    .line 20
    .line 21
    :goto_0
    or-int/2addr v0, v1

    .line 22
    and-int/lit16 v1, v0, 0x93

    .line 23
    .line 24
    const/16 v2, 0x92

    .line 25
    .line 26
    if-ne v1, v2, :cond_2

    .line 27
    .line 28
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    :goto_1
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 40
    .line 41
    sget-object p0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 42
    .line 43
    invoke-virtual {p2, p0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Landroid/content/res/Configuration;

    .line 48
    .line 49
    iget p0, p0, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 50
    .line 51
    int-to-double v3, p0

    .line 52
    const-wide v5, 0x3fd0f5c28f5c28f6L    # 0.265

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    mul-double/2addr v3, v5

    .line 58
    double-to-int p0, v3

    .line 59
    int-to-float v4, p0

    .line 60
    const/4 v5, 0x0

    .line 61
    const/4 v6, 0x0

    .line 62
    const/4 v3, 0x0

    .line 63
    const/16 v7, 0xd

    .line 64
    .line 65
    invoke-static/range {v2 .. v7}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    and-int/lit16 v0, v0, 0x3f0

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    invoke-static {p0, p1, v1, p2, v0}, LSb/f1;->b(LO0/i;Ljava/util/List;Loi/a;Lz0/n;I)V

    .line 73
    .line 74
    .line 75
    move-object p0, v2

    .line 76
    :goto_2
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    if-eqz p2, :cond_3

    .line 81
    .line 82
    new-instance v0, LO9/l;

    .line 83
    .line 84
    const/4 v1, 0x2

    .line 85
    invoke-direct {v0, p3, v1, p0, p1}, LO9/l;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 89
    .line 90
    :cond_3
    return-void
.end method

.method public static final c(Lz0/n;I)V
    .locals 7

    .line 1
    const v0, -0x7215f13a    # -1.442492E-30f

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/content/res/Configuration;

    .line 28
    .line 29
    iget v0, v0, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 30
    .line 31
    int-to-double v0, v0

    .line 32
    const-wide v2, 0x3fd0f5c28f5c28f6L    # 0.265

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    mul-double/2addr v0, v2

    .line 38
    double-to-int v0, v0

    .line 39
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 40
    .line 41
    int-to-float v3, v0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v2, 0x0

    .line 45
    const/16 v6, 0xd

    .line 46
    .line 47
    invoke-static/range {v1 .. v6}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-static {v0, p0, v1, v1}, LSb/E1;->b(LO0/i;Lz0/n;II)V

    .line 53
    .line 54
    .line 55
    :goto_1
    invoke-virtual {p0}, Lz0/q;->a0()Lz0/S0;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-eqz p0, :cond_2

    .line 60
    .line 61
    new-instance v0, LS/c;

    .line 62
    .line 63
    const/4 v1, 0x3

    .line 64
    invoke-direct {v0, p1, v1}, LS/c;-><init>(II)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 68
    .line 69
    :cond_2
    return-void
.end method
