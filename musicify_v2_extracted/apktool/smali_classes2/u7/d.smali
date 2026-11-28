.class public final Lu7/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LA7/a;LH0/h;LH0/h;LH0/h;LH0/h;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, 0x1295ff40

    .line 2
    .line 3
    .line 4
    invoke-interface {p6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p6

    .line 8
    invoke-virtual {p6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p7

    .line 18
    invoke-virtual {p6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v1, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v0, v1

    .line 30
    invoke-virtual {p6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    const/16 v1, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v1, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr v0, v1

    .line 42
    invoke-virtual {p6, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    const/16 v1, 0x800

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/16 v1, 0x400

    .line 52
    .line 53
    :goto_3
    or-int/2addr v0, v1

    .line 54
    invoke-virtual {p6, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    const/16 v1, 0x4000

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_4
    const/16 v1, 0x2000

    .line 64
    .line 65
    :goto_4
    or-int/2addr v0, v1

    .line 66
    invoke-virtual {p6, p5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_5

    .line 71
    .line 72
    const/high16 v1, 0x20000

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_5
    const/high16 v1, 0x10000

    .line 76
    .line 77
    :goto_5
    or-int/2addr v0, v1

    .line 78
    const v1, 0x12493

    .line 79
    .line 80
    .line 81
    and-int/2addr v1, v0

    .line 82
    const v2, 0x12492

    .line 83
    .line 84
    .line 85
    if-ne v1, v2, :cond_7

    .line 86
    .line 87
    invoke-virtual {p6}, Lz0/q;->j()Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-nez v1, :cond_6

    .line 92
    .line 93
    goto :goto_6

    .line 94
    :cond_6
    invoke-virtual {p6}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_8

    .line 98
    .line 99
    :cond_7
    :goto_6
    sget-object v1, LS/e;->c:LS/e$l;

    .line 100
    .line 101
    sget-object v2, LO0/c$a;->m:LO0/e$a;

    .line 102
    .line 103
    const/4 v3, 0x0

    .line 104
    invoke-static {v1, v2, p6, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    iget-wide v4, p6, Lz0/q;->T:J

    .line 109
    .line 110
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    invoke-virtual {p6}, Lz0/q;->T()Lz0/J0;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-static {p0, p6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 123
    .line 124
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 128
    .line 129
    invoke-virtual {p6}, Lz0/q;->G()V

    .line 130
    .line 131
    .line 132
    iget-boolean v7, p6, Lz0/q;->S:Z

    .line 133
    .line 134
    if-eqz v7, :cond_8

    .line 135
    .line 136
    invoke-virtual {p6, v6}, Lz0/q;->H(Loi/a;)V

    .line 137
    .line 138
    .line 139
    goto :goto_7

    .line 140
    :cond_8
    invoke-virtual {p6}, Lz0/q;->r()V

    .line 141
    .line 142
    .line 143
    :goto_7
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 144
    .line 145
    invoke-static {v1, v6, p6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 149
    .line 150
    invoke-static {v4, v1, p6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 151
    .line 152
    .line 153
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 158
    .line 159
    invoke-static {p6, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 160
    .line 161
    .line 162
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 163
    .line 164
    invoke-static {p6, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 165
    .line 166
    .line 167
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 168
    .line 169
    invoke-static {v5, v1, p6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 170
    .line 171
    .line 172
    const v1, 0x5d6958a5

    .line 173
    .line 174
    .line 175
    invoke-virtual {p6, v1}, Lz0/q;->P(I)V

    .line 176
    .line 177
    .line 178
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 179
    .line 180
    if-eqz p2, :cond_9

    .line 181
    .line 182
    shr-int/lit8 v2, v0, 0x6

    .line 183
    .line 184
    and-int/lit8 v2, v2, 0xe

    .line 185
    .line 186
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {p2, p6, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    sget v2, Lu7/e;->a:F

    .line 194
    .line 195
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-static {v2, p6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 200
    .line 201
    .line 202
    :cond_9
    invoke-virtual {p6, v3}, Lz0/q;->Y(Z)V

    .line 203
    .line 204
    .line 205
    const v2, 0x5d69765b

    .line 206
    .line 207
    .line 208
    invoke-virtual {p6, v2}, Lz0/q;->P(I)V

    .line 209
    .line 210
    .line 211
    if-eqz p1, :cond_a

    .line 212
    .line 213
    shr-int/lit8 v2, v0, 0x3

    .line 214
    .line 215
    and-int/lit8 v2, v2, 0xe

    .line 216
    .line 217
    shr-int/lit8 v4, v0, 0x9

    .line 218
    .line 219
    and-int/lit8 v5, v4, 0x70

    .line 220
    .line 221
    or-int/2addr v2, v5

    .line 222
    and-int/lit16 v4, v4, 0x380

    .line 223
    .line 224
    or-int/2addr v2, v4

    .line 225
    invoke-static {p1, p4, p5, p6, v2}, Lu7/d;->b(LA7/a;LH0/h;LH0/h;Lz0/n;I)V

    .line 226
    .line 227
    .line 228
    :cond_a
    invoke-virtual {p6, v3}, Lz0/q;->Y(Z)V

    .line 229
    .line 230
    .line 231
    const v2, 0x5d698f1f

    .line 232
    .line 233
    .line 234
    invoke-virtual {p6, v2}, Lz0/q;->P(I)V

    .line 235
    .line 236
    .line 237
    if-eqz p3, :cond_b

    .line 238
    .line 239
    sget v2, Lu7/e;->a:F

    .line 240
    .line 241
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-static {v1, p6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 246
    .line 247
    .line 248
    shr-int/lit8 v0, v0, 0x9

    .line 249
    .line 250
    and-int/lit8 v0, v0, 0xe

    .line 251
    .line 252
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-virtual {p3, p6, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    :cond_b
    invoke-virtual {p6, v3}, Lz0/q;->Y(Z)V

    .line 260
    .line 261
    .line 262
    const/4 v0, 0x1

    .line 263
    invoke-virtual {p6, v0}, Lz0/q;->Y(Z)V

    .line 264
    .line 265
    .line 266
    :goto_8
    invoke-virtual {p6}, Lz0/q;->a0()Lz0/S0;

    .line 267
    .line 268
    .line 269
    move-result-object p6

    .line 270
    if-eqz p6, :cond_c

    .line 271
    .line 272
    new-instance v0, Lu7/a;

    .line 273
    .line 274
    move-object v1, p0

    .line 275
    move-object v2, p1

    .line 276
    move-object v3, p2

    .line 277
    move-object v4, p3

    .line 278
    move-object v5, p4

    .line 279
    move-object v6, p5

    .line 280
    move v7, p7

    .line 281
    invoke-direct/range {v0 .. v7}, Lu7/a;-><init>(LO0/i;LA7/a;LH0/h;LH0/h;LH0/h;LH0/h;I)V

    .line 282
    .line 283
    .line 284
    iput-object v0, p6, Lz0/S0;->d:Loi/p;

    .line 285
    .line 286
    :cond_c
    return-void
.end method

.method public static final b(LA7/a;LH0/h;LH0/h;Lz0/n;I)V
    .locals 10

    .line 1
    const-string v0, "footerData"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x695ea3de

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v7

    .line 13
    and-int/lit8 p3, p4, 0x6

    .line 14
    .line 15
    if-nez p3, :cond_2

    .line 16
    .line 17
    and-int/lit8 p3, p4, 0x8

    .line 18
    .line 19
    if-nez p3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v7, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    :goto_0
    if-eqz p3, :cond_1

    .line 31
    .line 32
    const/4 p3, 0x4

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 p3, 0x2

    .line 35
    :goto_1
    or-int/2addr p3, p4

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move p3, p4

    .line 38
    :goto_2
    and-int/lit8 v0, p4, 0x30

    .line 39
    .line 40
    if-nez v0, :cond_4

    .line 41
    .line 42
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const/16 v0, 0x20

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/16 v0, 0x10

    .line 52
    .line 53
    :goto_3
    or-int/2addr p3, v0

    .line 54
    :cond_4
    and-int/lit16 v0, p4, 0x180

    .line 55
    .line 56
    if-nez v0, :cond_6

    .line 57
    .line 58
    invoke-virtual {v7, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    const/16 v0, 0x100

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_5
    const/16 v0, 0x80

    .line 68
    .line 69
    :goto_4
    or-int/2addr p3, v0

    .line 70
    :cond_6
    and-int/lit16 v0, p3, 0x93

    .line 71
    .line 72
    const/16 v1, 0x92

    .line 73
    .line 74
    if-ne v0, v1, :cond_8

    .line 75
    .line 76
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_7

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_7
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 84
    .line 85
    .line 86
    goto :goto_6

    .line 87
    :cond_8
    :goto_5
    invoke-static {v7}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object v0, v0, LRb/b;->d:Lm7/d$a;

    .line 92
    .line 93
    iget v0, v0, Lm7/d$a;->b:I

    .line 94
    .line 95
    invoke-static {v0}, LF3/m;->c(I)J

    .line 96
    .line 97
    .line 98
    move-result-wide v4

    .line 99
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 100
    .line 101
    invoke-virtual {v7, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Lbc/g;

    .line 106
    .line 107
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 108
    .line 109
    invoke-virtual {v0, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    const v0, 0x4c120688    # 3.827971E7f

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 117
    .line 118
    .line 119
    if-eqz p1, :cond_9

    .line 120
    .line 121
    shr-int/lit8 v0, p3, 0x3

    .line 122
    .line 123
    and-int/lit8 v0, v0, 0xe

    .line 124
    .line 125
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {p1, v7, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    :cond_9
    const/4 v0, 0x0

    .line 133
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 134
    .line 135
    .line 136
    const v1, 0x4c120ed8    # 3.8288224E7f

    .line 137
    .line 138
    .line 139
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p0}, LA7/a;->a()J

    .line 143
    .line 144
    .line 145
    move-result-wide v1

    .line 146
    const-wide/16 v8, 0x0

    .line 147
    .line 148
    cmp-long v1, v1, v8

    .line 149
    .line 150
    if-lez v1, :cond_a

    .line 151
    .line 152
    invoke-interface {p0}, LA7/a;->b()I

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    invoke-interface {p0}, LA7/a;->a()J

    .line 157
    .line 158
    .line 159
    move-result-wide v2

    .line 160
    const/4 v8, 0x0

    .line 161
    invoke-static/range {v1 .. v8}, Lu7/d;->c(IJJLz1/X;Lz0/n;I)V

    .line 162
    .line 163
    .line 164
    :cond_a
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 165
    .line 166
    .line 167
    if-eqz p2, :cond_b

    .line 168
    .line 169
    shr-int/lit8 p3, p3, 0x6

    .line 170
    .line 171
    and-int/lit8 p3, p3, 0xe

    .line 172
    .line 173
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object p3

    .line 177
    invoke-virtual {p2, v7, p3}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    :cond_b
    :goto_6
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 181
    .line 182
    .line 183
    move-result-object p3

    .line 184
    if-eqz p3, :cond_c

    .line 185
    .line 186
    new-instance v0, Lu7/b;

    .line 187
    .line 188
    invoke-direct {v0, p0, p1, p2, p4}, Lu7/b;-><init>(LA7/a;LH0/h;LH0/h;I)V

    .line 189
    .line 190
    .line 191
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 192
    .line 193
    :cond_c
    return-void
.end method

.method public static final c(IJJLz1/X;Lz0/n;I)V
    .locals 29

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    const v0, -0xaef8004

    .line 6
    .line 7
    .line 8
    move-object/from16 v4, p6

    .line 9
    .line 10
    invoke-interface {v4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, v1}, Lz0/q;->e(I)Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    const/4 v4, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v4, 0x2

    .line 23
    :goto_0
    or-int v4, p7, v4

    .line 24
    .line 25
    invoke-virtual {v0, v2, v3}, Lz0/q;->f(J)Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    const/16 v6, 0x20

    .line 30
    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    move v5, v6

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/16 v5, 0x10

    .line 36
    .line 37
    :goto_1
    or-int/2addr v4, v5

    .line 38
    move-wide/from16 v7, p3

    .line 39
    .line 40
    invoke-virtual {v0, v7, v8}, Lz0/q;->f(J)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    const/16 v5, 0x100

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x80

    .line 50
    .line 51
    :goto_2
    or-int/2addr v4, v5

    .line 52
    move-object/from16 v5, p5

    .line 53
    .line 54
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v9

    .line 58
    if-eqz v9, :cond_3

    .line 59
    .line 60
    const/16 v9, 0x800

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v9, 0x400

    .line 64
    .line 65
    :goto_3
    or-int/2addr v4, v9

    .line 66
    and-int/lit16 v9, v4, 0x493

    .line 67
    .line 68
    const/16 v10, 0x492

    .line 69
    .line 70
    if-ne v9, v10, :cond_5

    .line 71
    .line 72
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    if-nez v9, :cond_4

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 80
    .line 81
    .line 82
    move-object/from16 v25, v0

    .line 83
    .line 84
    goto/16 :goto_b

    .line 85
    .line 86
    :cond_5
    :goto_4
    const v9, -0x52f5ab3f

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v9}, Lz0/q;->P(I)V

    .line 90
    .line 91
    .line 92
    and-int/lit8 v9, v4, 0x70

    .line 93
    .line 94
    const/4 v10, 0x0

    .line 95
    if-ne v9, v6, :cond_6

    .line 96
    .line 97
    const/4 v12, 0x1

    .line 98
    goto :goto_5

    .line 99
    :cond_6
    move v12, v10

    .line 100
    :goto_5
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v13

    .line 104
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 105
    .line 106
    if-nez v12, :cond_7

    .line 107
    .line 108
    if-ne v13, v14, :cond_8

    .line 109
    .line 110
    :cond_7
    sget-object v12, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 111
    .line 112
    invoke-virtual {v12, v2, v3}, Ljava/util/concurrent/TimeUnit;->toHours(J)J

    .line 113
    .line 114
    .line 115
    move-result-wide v12

    .line 116
    long-to-int v12, v12

    .line 117
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v13

    .line 121
    invoke-virtual {v0, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_8
    check-cast v13, Ljava/lang/Number;

    .line 125
    .line 126
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 127
    .line 128
    .line 129
    move-result v12

    .line 130
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 131
    .line 132
    .line 133
    const v13, -0x52f59b38

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 137
    .line 138
    .line 139
    if-ne v9, v6, :cond_9

    .line 140
    .line 141
    const/4 v6, 0x1

    .line 142
    goto :goto_6

    .line 143
    :cond_9
    move v6, v10

    .line 144
    :goto_6
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    if-nez v6, :cond_b

    .line 149
    .line 150
    if-ne v9, v14, :cond_a

    .line 151
    .line 152
    goto :goto_7

    .line 153
    :cond_a
    move v15, v12

    .line 154
    goto :goto_9

    .line 155
    :cond_b
    :goto_7
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 156
    .line 157
    invoke-virtual {v6, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMinutes(J)J

    .line 158
    .line 159
    .line 160
    move-result-wide v13

    .line 161
    sget-object v9, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 162
    .line 163
    move v15, v12

    .line 164
    invoke-virtual {v6, v2, v3}, Ljava/util/concurrent/TimeUnit;->toHours(J)J

    .line 165
    .line 166
    .line 167
    move-result-wide v11

    .line 168
    invoke-virtual {v9, v11, v12}, Ljava/util/concurrent/TimeUnit;->toMinutes(J)J

    .line 169
    .line 170
    .line 171
    move-result-wide v11

    .line 172
    sub-long/2addr v13, v11

    .line 173
    long-to-int v6, v13

    .line 174
    if-nez v6, :cond_c

    .line 175
    .line 176
    if-nez v15, :cond_c

    .line 177
    .line 178
    const/4 v11, 0x1

    .line 179
    goto :goto_8

    .line 180
    :cond_c
    move v11, v6

    .line 181
    :goto_8
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    invoke-virtual {v0, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :goto_9
    check-cast v9, Ljava/lang/Number;

    .line 189
    .line 190
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 191
    .line 192
    .line 193
    move-result v6

    .line 194
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 195
    .line 196
    .line 197
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v9

    .line 205
    const v11, 0x7f120030

    .line 206
    .line 207
    .line 208
    invoke-static {v11, v1, v9, v0}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    const v11, 0x7f120013

    .line 213
    .line 214
    .line 215
    const v12, 0x7f120012

    .line 216
    .line 217
    .line 218
    if-lez v15, :cond_d

    .line 219
    .line 220
    if-lez v6, :cond_d

    .line 221
    .line 222
    const v13, -0xbb5e7b0

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 226
    .line 227
    .line 228
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 229
    .line 230
    .line 231
    move-result-object v13

    .line 232
    filled-new-array {v13}, [Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v13

    .line 236
    invoke-static {v12, v15, v13, v0}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v12

    .line 240
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object v13

    .line 244
    filled-new-array {v13}, [Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v13

    .line 248
    invoke-static {v11, v6, v13, v0}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    const v11, 0x7f14034f

    .line 253
    .line 254
    .line 255
    filled-new-array {v9, v12, v6}, [Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v6

    .line 259
    invoke-static {v11, v6, v0}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 264
    .line 265
    .line 266
    goto :goto_a

    .line 267
    :cond_d
    const v13, 0x7f14034e

    .line 268
    .line 269
    .line 270
    if-lez v15, :cond_e

    .line 271
    .line 272
    const v6, -0xbb096f5

    .line 273
    .line 274
    .line 275
    invoke-virtual {v0, v6}, Lz0/q;->P(I)V

    .line 276
    .line 277
    .line 278
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v6

    .line 282
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    invoke-static {v12, v15, v6, v0}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v6

    .line 290
    filled-new-array {v9, v6}, [Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    invoke-static {v13, v6, v0}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 299
    .line 300
    .line 301
    goto :goto_a

    .line 302
    :cond_e
    const v12, -0xbad31fd

    .line 303
    .line 304
    .line 305
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 306
    .line 307
    .line 308
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 309
    .line 310
    .line 311
    move-result-object v12

    .line 312
    filled-new-array {v12}, [Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v12

    .line 316
    invoke-static {v11, v6, v12, v0}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v6

    .line 320
    filled-new-array {v9, v6}, [Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v6

    .line 324
    invoke-static {v13, v6, v0}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v6

    .line 328
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 329
    .line 330
    .line 331
    :goto_a
    and-int/lit16 v9, v4, 0x380

    .line 332
    .line 333
    shl-int/lit8 v4, v4, 0xc

    .line 334
    .line 335
    const/high16 v10, 0x1c00000

    .line 336
    .line 337
    and-int v27, v4, v10

    .line 338
    .line 339
    const/16 v22, 0x0

    .line 340
    .line 341
    const/16 v23, 0x0

    .line 342
    .line 343
    const/4 v5, 0x0

    .line 344
    move/from16 v26, v9

    .line 345
    .line 346
    const-wide/16 v8, 0x0

    .line 347
    .line 348
    const/4 v10, 0x0

    .line 349
    const/4 v11, 0x0

    .line 350
    const/4 v12, 0x0

    .line 351
    const-wide/16 v13, 0x0

    .line 352
    .line 353
    const/4 v15, 0x0

    .line 354
    const/16 v16, 0x0

    .line 355
    .line 356
    const-wide/16 v17, 0x0

    .line 357
    .line 358
    const/16 v19, 0x0

    .line 359
    .line 360
    const/16 v20, 0x0

    .line 361
    .line 362
    const/16 v21, 0x0

    .line 363
    .line 364
    const v28, 0x1fffa

    .line 365
    .line 366
    .line 367
    move-object/from16 v24, p5

    .line 368
    .line 369
    move-object/from16 v25, v0

    .line 370
    .line 371
    move-object v4, v6

    .line 372
    move-wide/from16 v6, p3

    .line 373
    .line 374
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 375
    .line 376
    .line 377
    :goto_b
    invoke-virtual/range {v25 .. v25}, Lz0/q;->a0()Lz0/S0;

    .line 378
    .line 379
    .line 380
    move-result-object v8

    .line 381
    if-eqz v8, :cond_f

    .line 382
    .line 383
    new-instance v0, Lu7/c;

    .line 384
    .line 385
    move-wide/from16 v4, p3

    .line 386
    .line 387
    move-object/from16 v6, p5

    .line 388
    .line 389
    move/from16 v7, p7

    .line 390
    .line 391
    invoke-direct/range {v0 .. v7}, Lu7/c;-><init>(IJJLz1/X;I)V

    .line 392
    .line 393
    .line 394
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 395
    .line 396
    :cond_f
    return-void
.end method
