.class public final Lac/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;Ljava/lang/String;Lz1/X;JILz0/n;II)V
    .locals 25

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
    const v1, -0x14cf1162

    .line 9
    .line 10
    .line 11
    move-object/from16 v2, p6

    .line 12
    .line 13
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    or-int/lit8 v2, p7, 0x6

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
    or-int/lit16 v2, v2, 0x80

    .line 32
    .line 33
    and-int/lit8 v3, p8, 0x8

    .line 34
    .line 35
    if-nez v3, :cond_1

    .line 36
    .line 37
    move-wide/from16 v3, p3

    .line 38
    .line 39
    invoke-virtual {v1, v3, v4}, Lz0/q;->f(J)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_2

    .line 44
    .line 45
    const/16 v5, 0x800

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-wide/from16 v3, p3

    .line 49
    .line 50
    :cond_2
    const/16 v5, 0x400

    .line 51
    .line 52
    :goto_1
    or-int/2addr v2, v5

    .line 53
    or-int/lit16 v2, v2, 0x6000

    .line 54
    .line 55
    and-int/lit16 v5, v2, 0x2493

    .line 56
    .line 57
    const/16 v6, 0x2492

    .line 58
    .line 59
    if-ne v5, v6, :cond_4

    .line 60
    .line 61
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-nez v5, :cond_3

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 69
    .line 70
    .line 71
    move/from16 v6, p5

    .line 72
    .line 73
    move-object/from16 v21, v1

    .line 74
    .line 75
    move-wide v4, v3

    .line 76
    move-object/from16 v1, p0

    .line 77
    .line 78
    move-object/from16 v3, p2

    .line 79
    .line 80
    goto/16 :goto_5

    .line 81
    .line 82
    :cond_4
    :goto_2
    invoke-virtual {v1}, Lz0/q;->z0()V

    .line 83
    .line 84
    .line 85
    and-int/lit8 v5, p7, 0x1

    .line 86
    .line 87
    if-eqz v5, :cond_7

    .line 88
    .line 89
    invoke-virtual {v1}, Lz0/q;->g0()Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-eqz v5, :cond_5

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_5
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 97
    .line 98
    .line 99
    and-int/lit16 v5, v2, -0x381

    .line 100
    .line 101
    and-int/lit8 v6, p8, 0x8

    .line 102
    .line 103
    if-eqz v6, :cond_6

    .line 104
    .line 105
    and-int/lit16 v5, v2, -0x1f81

    .line 106
    .line 107
    :cond_6
    move-object/from16 v20, p2

    .line 108
    .line 109
    move/from16 v18, p5

    .line 110
    .line 111
    move-wide v2, v3

    .line 112
    move v7, v5

    .line 113
    move-object/from16 v5, p0

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_7
    :goto_3
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 117
    .line 118
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 119
    .line 120
    invoke-virtual {v1, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    check-cast v6, Lbc/g;

    .line 125
    .line 126
    iget-object v6, v6, Lbc/g;->t:Lg8/a;

    .line 127
    .line 128
    invoke-virtual {v6, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    and-int/lit16 v7, v2, -0x381

    .line 133
    .line 134
    and-int/lit8 v8, p8, 0x8

    .line 135
    .line 136
    if-eqz v8, :cond_8

    .line 137
    .line 138
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 139
    .line 140
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    check-cast v3, Lbc/a;

    .line 145
    .line 146
    iget-wide v3, v3, Lbc/a;->z:J

    .line 147
    .line 148
    and-int/lit16 v2, v2, -0x1f81

    .line 149
    .line 150
    move v7, v2

    .line 151
    :cond_8
    const/4 v2, 0x1

    .line 152
    move/from16 v18, v2

    .line 153
    .line 154
    move-wide v2, v3

    .line 155
    move-object/from16 v20, v6

    .line 156
    .line 157
    :goto_4
    invoke-virtual {v1}, Lz0/q;->Z()V

    .line 158
    .line 159
    .line 160
    shr-int/lit8 v4, v7, 0x3

    .line 161
    .line 162
    and-int/lit8 v6, v4, 0xe

    .line 163
    .line 164
    or-int/lit8 v6, v6, 0x30

    .line 165
    .line 166
    and-int/lit16 v4, v4, 0x380

    .line 167
    .line 168
    or-int v22, v6, v4

    .line 169
    .line 170
    const/16 v17, 0x0

    .line 171
    .line 172
    const/16 v19, 0x0

    .line 173
    .line 174
    move-object/from16 v21, v1

    .line 175
    .line 176
    move-object v1, v5

    .line 177
    const-wide/16 v4, 0x0

    .line 178
    .line 179
    const/4 v6, 0x0

    .line 180
    const/4 v7, 0x0

    .line 181
    const/4 v8, 0x0

    .line 182
    const-wide/16 v9, 0x0

    .line 183
    .line 184
    const/4 v11, 0x0

    .line 185
    const/4 v12, 0x0

    .line 186
    const-wide/16 v13, 0x0

    .line 187
    .line 188
    const/4 v15, 0x0

    .line 189
    const/16 v16, 0x0

    .line 190
    .line 191
    const/high16 v23, 0x30000

    .line 192
    .line 193
    const v24, 0x17ff8

    .line 194
    .line 195
    .line 196
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 197
    .line 198
    .line 199
    move-wide v4, v2

    .line 200
    move/from16 v6, v18

    .line 201
    .line 202
    move-object/from16 v3, v20

    .line 203
    .line 204
    :goto_5
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 205
    .line 206
    .line 207
    move-result-object v9

    .line 208
    if-eqz v9, :cond_9

    .line 209
    .line 210
    new-instance v0, Lac/d;

    .line 211
    .line 212
    move-object/from16 v2, p1

    .line 213
    .line 214
    move/from16 v7, p7

    .line 215
    .line 216
    move/from16 v8, p8

    .line 217
    .line 218
    invoke-direct/range {v0 .. v8}, Lac/d;-><init>(LO0/i$a;Ljava/lang/String;Lz1/X;JIII)V

    .line 219
    .line 220
    .line 221
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 222
    .line 223
    :cond_9
    return-void
.end method
