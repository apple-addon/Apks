.class public final Lsc/n;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;Lz0/n;I)V
    .locals 14

    .line 1
    move-object/from16 v7, p4

    .line 2
    .line 3
    move-object/from16 v6, p5

    .line 4
    .line 5
    move-object/from16 v8, p7

    .line 6
    .line 7
    const-string v0, "listItems"

    .line 8
    .line 9
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "listSectionTitle"

    .line 13
    .line 14
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, 0x48b0e568    # 362283.25f

    .line 18
    .line 19
    .line 20
    move-object/from16 v1, p8

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v9

    .line 26
    or-int/lit8 v0, p9, 0x6

    .line 27
    .line 28
    invoke-virtual {v9, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_0
    or-int/2addr v0, v1

    .line 40
    move-object/from16 v3, p2

    .line 41
    .line 42
    invoke-virtual {v9, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    const/16 v1, 0x100

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/16 v1, 0x80

    .line 52
    .line 53
    :goto_1
    or-int/2addr v0, v1

    .line 54
    move-object/from16 v1, p3

    .line 55
    .line 56
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    const/16 v4, 0x800

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const/16 v4, 0x400

    .line 66
    .line 67
    :goto_2
    or-int/2addr v0, v4

    .line 68
    invoke-virtual {v9, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_3

    .line 73
    .line 74
    const/16 v4, 0x4000

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    const/16 v4, 0x2000

    .line 78
    .line 79
    :goto_3
    or-int/2addr v0, v4

    .line 80
    invoke-virtual {v9, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_4

    .line 85
    .line 86
    const/high16 v4, 0x20000

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    const/high16 v4, 0x10000

    .line 90
    .line 91
    :goto_4
    or-int/2addr v0, v4

    .line 92
    move/from16 v4, p6

    .line 93
    .line 94
    invoke-virtual {v9, v4}, Lz0/q;->e(I)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_5

    .line 99
    .line 100
    const/high16 v5, 0x100000

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_5
    const/high16 v5, 0x80000

    .line 104
    .line 105
    :goto_5
    or-int/2addr v0, v5

    .line 106
    invoke-virtual {v9, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-eqz v5, :cond_6

    .line 111
    .line 112
    const/high16 v5, 0x800000

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_6
    const/high16 v5, 0x400000

    .line 116
    .line 117
    :goto_6
    or-int v10, v0, v5

    .line 118
    .line 119
    const v0, 0x492493

    .line 120
    .line 121
    .line 122
    and-int/2addr v0, v10

    .line 123
    const v5, 0x492492

    .line 124
    .line 125
    .line 126
    if-ne v0, v5, :cond_8

    .line 127
    .line 128
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-nez v0, :cond_7

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_7
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 136
    .line 137
    .line 138
    move-object v5, v9

    .line 139
    :goto_7
    move-object v1, p0

    .line 140
    goto :goto_c

    .line 141
    :cond_8
    :goto_8
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 142
    .line 143
    sget-object v0, Lsc/A;->a:Lz0/T;

    .line 144
    .line 145
    invoke-virtual {v9, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    check-cast v0, Lsc/q;

    .line 150
    .line 151
    const/4 v11, 0x1

    .line 152
    if-eqz v8, :cond_9

    .line 153
    .line 154
    move v12, v11

    .line 155
    goto :goto_9

    .line 156
    :cond_9
    const/4 v5, 0x0

    .line 157
    move v12, v5

    .line 158
    :goto_9
    if-eqz v8, :cond_a

    .line 159
    .line 160
    move-object v13, v6

    .line 161
    :goto_a
    move-object v4, v0

    .line 162
    goto :goto_b

    .line 163
    :cond_a
    const/4 v5, 0x0

    .line 164
    move-object v13, v5

    .line 165
    goto :goto_a

    .line 166
    :goto_b
    new-instance v0, Lsc/m;

    .line 167
    .line 168
    move/from16 v2, p6

    .line 169
    .line 170
    move-object v5, v3

    .line 171
    move-object v3, p1

    .line 172
    invoke-direct/range {v0 .. v7}, Lsc/m;-><init>(Ljava/lang/String;ILjava/lang/String;Lsc/q;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 173
    .line 174
    .line 175
    const v1, -0x25b61578

    .line 176
    .line 177
    .line 178
    invoke-static {v1, v11, v0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    shr-int/lit8 v0, v10, 0x9

    .line 183
    .line 184
    const v1, 0xe000

    .line 185
    .line 186
    .line 187
    and-int/2addr v0, v1

    .line 188
    const v1, 0x30006

    .line 189
    .line 190
    .line 191
    or-int v6, v1, v0

    .line 192
    .line 193
    const/16 v7, 0x8

    .line 194
    .line 195
    const/4 v2, 0x0

    .line 196
    move-object v3, v8

    .line 197
    move-object v5, v9

    .line 198
    move v1, v12

    .line 199
    move-object v0, v13

    .line 200
    invoke-static/range {v0 .. v7}, Lsc/y;->b(Ljava/lang/String;ZZLjava/lang/String;LH0/h;Lz0/n;II)V

    .line 201
    .line 202
    .line 203
    goto :goto_7

    .line 204
    :goto_c
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    if-eqz p0, :cond_b

    .line 209
    .line 210
    new-instance v0, Lsc/l;

    .line 211
    .line 212
    move-object v2, p1

    .line 213
    move-object/from16 v3, p2

    .line 214
    .line 215
    move-object/from16 v4, p3

    .line 216
    .line 217
    move-object/from16 v5, p4

    .line 218
    .line 219
    move-object/from16 v6, p5

    .line 220
    .line 221
    move/from16 v7, p6

    .line 222
    .line 223
    move-object/from16 v8, p7

    .line 224
    .line 225
    move/from16 v9, p9

    .line 226
    .line 227
    invoke-direct/range {v0 .. v9}, Lsc/l;-><init>(LO0/i$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;I)V

    .line 228
    .line 229
    .line 230
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 231
    .line 232
    :cond_b
    return-void
.end method
