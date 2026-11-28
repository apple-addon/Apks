.class public final LY5/r;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/Object;LO0/i;LZ0/c;LZ0/c;Loi/l;Lm1/k;LV0/B;ILz0/n;III)V
    .locals 17

    .line 1
    move-object/from16 v11, p8

    .line 2
    .line 3
    move/from16 v0, p11

    .line 4
    .line 5
    const v1, 0x64f5e82f

    .line 6
    .line 7
    .line 8
    invoke-interface {v11, v1}, Lz0/n;->z(I)V

    .line 9
    .line 10
    .line 11
    and-int/lit8 v1, v0, 0x8

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object/from16 v1, p2

    .line 18
    .line 19
    :goto_0
    and-int/lit8 v3, v0, 0x10

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object/from16 v3, p3

    .line 26
    .line 27
    :goto_1
    and-int/lit16 v4, v0, 0x100

    .line 28
    .line 29
    if-eqz v4, :cond_2

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move-object/from16 v4, p4

    .line 34
    .line 35
    :goto_2
    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 36
    .line 37
    and-int/lit16 v6, v0, 0x400

    .line 38
    .line 39
    if-eqz v6, :cond_3

    .line 40
    .line 41
    sget-object v6, Lm1/k$a;->b:Lm1/k$a$e;

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_3
    move-object/from16 v6, p5

    .line 45
    .line 46
    :goto_3
    and-int/lit16 v7, v0, 0x1000

    .line 47
    .line 48
    if-eqz v7, :cond_4

    .line 49
    .line 50
    const/4 v8, 0x0

    .line 51
    goto :goto_4

    .line 52
    :cond_4
    move-object/from16 v8, p6

    .line 53
    .line 54
    :goto_4
    and-int/lit16 v0, v0, 0x2000

    .line 55
    .line 56
    if-eqz v0, :cond_5

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    move v9, v0

    .line 60
    goto :goto_5

    .line 61
    :cond_5
    move/from16 v9, p7

    .line 62
    .line 63
    :goto_5
    sget-object v0, LY5/n;->a:LY5/n$a;

    .line 64
    .line 65
    sget-object v7, LY5/q;->a:Lz0/E1;

    .line 66
    .line 67
    invoke-static {v7, v11}, LY5/p;->a(Lz0/E1;Lz0/n;)LX5/g;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    and-int/lit8 v10, p9, 0x70

    .line 72
    .line 73
    const v12, 0x248208

    .line 74
    .line 75
    .line 76
    or-int/2addr v10, v12

    .line 77
    shl-int/lit8 v12, p9, 0x3

    .line 78
    .line 79
    and-int/lit16 v13, v12, 0x1c00

    .line 80
    .line 81
    or-int/2addr v10, v13

    .line 82
    const/high16 v13, 0x1c00000

    .line 83
    .line 84
    and-int v14, v12, v13

    .line 85
    .line 86
    or-int/2addr v10, v14

    .line 87
    const/high16 v14, 0xe000000

    .line 88
    .line 89
    and-int v15, v12, v14

    .line 90
    .line 91
    or-int/2addr v10, v15

    .line 92
    const/high16 v15, 0x70000000

    .line 93
    .line 94
    and-int/2addr v12, v15

    .line 95
    or-int/2addr v10, v12

    .line 96
    shr-int/lit8 v12, p9, 0x1b

    .line 97
    .line 98
    and-int/lit8 v12, v12, 0xe

    .line 99
    .line 100
    shl-int/lit8 v2, p10, 0x3

    .line 101
    .line 102
    and-int/lit8 v16, v2, 0x70

    .line 103
    .line 104
    or-int v12, v12, v16

    .line 105
    .line 106
    move/from16 p2, v13

    .line 107
    .line 108
    and-int/lit16 v13, v2, 0x380

    .line 109
    .line 110
    or-int/2addr v12, v13

    .line 111
    and-int/lit16 v13, v2, 0x1c00

    .line 112
    .line 113
    or-int/2addr v12, v13

    .line 114
    const v13, 0xe000

    .line 115
    .line 116
    .line 117
    and-int/2addr v13, v2

    .line 118
    or-int/2addr v12, v13

    .line 119
    const/high16 v13, 0x70000

    .line 120
    .line 121
    and-int v16, v2, v13

    .line 122
    .line 123
    or-int v12, v12, v16

    .line 124
    .line 125
    const/high16 v16, 0x380000

    .line 126
    .line 127
    and-int v2, v2, v16

    .line 128
    .line 129
    or-int/2addr v2, v12

    .line 130
    const v12, -0x584ea448

    .line 131
    .line 132
    .line 133
    invoke-interface {v11, v12}, Lz0/n;->z(I)V

    .line 134
    .line 135
    .line 136
    new-instance v12, LY5/g;

    .line 137
    .line 138
    move/from16 p3, v13

    .line 139
    .line 140
    move-object/from16 v13, p0

    .line 141
    .line 142
    invoke-direct {v12, v13, v0, v7}, LY5/g;-><init>(Ljava/lang/Object;LY5/m;LX5/g;)V

    .line 143
    .line 144
    .line 145
    sget-object v0, LY5/w;->b:Lj6/d;

    .line 146
    .line 147
    if-nez v1, :cond_7

    .line 148
    .line 149
    if-nez v3, :cond_7

    .line 150
    .line 151
    if-eqz v3, :cond_6

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :cond_6
    sget-object v0, LY5/b;->W:LY5/b$a;

    .line 155
    .line 156
    :goto_6
    move-object v3, v0

    .line 157
    goto :goto_8

    .line 158
    :cond_7
    :goto_7
    new-instance v0, LY5/v;

    .line 159
    .line 160
    invoke-direct {v0, v1, v3, v3}, LY5/v;-><init>(LZ0/c;LZ0/c;LZ0/c;)V

    .line 161
    .line 162
    .line 163
    goto :goto_6

    .line 164
    :goto_8
    if-eqz v4, :cond_8

    .line 165
    .line 166
    new-instance v0, LY5/u;

    .line 167
    .line 168
    invoke-direct {v0, v4}, LY5/u;-><init>(Loi/l;)V

    .line 169
    .line 170
    .line 171
    move-object v4, v0

    .line 172
    goto :goto_9

    .line 173
    :cond_8
    const/4 v4, 0x0

    .line 174
    :goto_9
    and-int/lit8 v0, v10, 0x70

    .line 175
    .line 176
    shr-int/lit8 v1, v10, 0x3

    .line 177
    .line 178
    and-int/lit16 v1, v1, 0x380

    .line 179
    .line 180
    or-int/2addr v0, v1

    .line 181
    shl-int/lit8 v1, v2, 0xf

    .line 182
    .line 183
    and-int v7, v1, p3

    .line 184
    .line 185
    or-int/2addr v0, v7

    .line 186
    and-int v7, v1, v16

    .line 187
    .line 188
    or-int/2addr v0, v7

    .line 189
    and-int v7, v1, p2

    .line 190
    .line 191
    or-int/2addr v0, v7

    .line 192
    and-int v7, v1, v14

    .line 193
    .line 194
    or-int/2addr v0, v7

    .line 195
    and-int/2addr v1, v15

    .line 196
    or-int/2addr v0, v1

    .line 197
    shr-int/lit8 v1, v2, 0xf

    .line 198
    .line 199
    and-int/lit8 v13, v1, 0xe

    .line 200
    .line 201
    const/4 v1, 0x0

    .line 202
    const/high16 v7, 0x3f800000    # 1.0f

    .line 203
    .line 204
    const/4 v10, 0x1

    .line 205
    move-object v2, v12

    .line 206
    move v12, v0

    .line 207
    move-object v0, v2

    .line 208
    move-object/from16 v2, p1

    .line 209
    .line 210
    invoke-static/range {v0 .. v13}, LY5/a;->a(LY5/g;Ljava/lang/String;LO0/i;Loi/l;Loi/l;LO0/c;Lm1/k;FLV0/z;IZLz0/n;II)V

    .line 211
    .line 212
    .line 213
    invoke-interface/range {p8 .. p8}, Lz0/n;->N()V

    .line 214
    .line 215
    .line 216
    invoke-interface/range {p8 .. p8}, Lz0/n;->N()V

    .line 217
    .line 218
    .line 219
    return-void
.end method

.method public static final b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V
    .locals 12

    .line 1
    move-object/from16 v8, p5

    .line 2
    .line 3
    move/from16 v0, p7

    .line 4
    .line 5
    const v1, 0x567d9ae5

    .line 6
    .line 7
    .line 8
    invoke-interface {v8, v1}, Lz0/n;->z(I)V

    .line 9
    .line 10
    .line 11
    and-int/lit8 v1, v0, 0x4

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 16
    .line 17
    :cond_0
    move-object v3, p2

    .line 18
    sget-object v4, LY5/b;->W:LY5/b$a;

    .line 19
    .line 20
    and-int/lit8 p2, v0, 0x40

    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    sget-object p3, Lm1/k$a;->b:Lm1/k$a$e;

    .line 25
    .line 26
    :cond_1
    move-object v6, p3

    .line 27
    and-int/lit16 p2, v0, 0x100

    .line 28
    .line 29
    if-eqz p2, :cond_2

    .line 30
    .line 31
    const/4 p2, 0x0

    .line 32
    move-object v7, p2

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    move-object/from16 v7, p4

    .line 35
    .line 36
    :goto_0
    sget-object p2, LY5/q;->a:Lz0/E1;

    .line 37
    .line 38
    invoke-static {p2, v8}, LY5/p;->a(Lz0/E1;Lz0/n;)LX5/g;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    and-int/lit8 p2, p6, 0x70

    .line 43
    .line 44
    or-int/lit16 p2, p2, 0x208

    .line 45
    .line 46
    shl-int/lit8 p3, p6, 0x3

    .line 47
    .line 48
    and-int/lit16 v0, p3, 0x1c00

    .line 49
    .line 50
    or-int/2addr p2, v0

    .line 51
    const v0, 0xe000

    .line 52
    .line 53
    .line 54
    and-int/2addr v0, p3

    .line 55
    or-int/2addr p2, v0

    .line 56
    const/high16 v0, 0x70000

    .line 57
    .line 58
    and-int/2addr v0, p3

    .line 59
    or-int/2addr p2, v0

    .line 60
    const/high16 v0, 0x380000

    .line 61
    .line 62
    and-int/2addr v0, p3

    .line 63
    or-int/2addr p2, v0

    .line 64
    const/high16 v0, 0x1c00000

    .line 65
    .line 66
    and-int/2addr v0, p3

    .line 67
    or-int/2addr p2, v0

    .line 68
    const/high16 v0, 0xe000000

    .line 69
    .line 70
    and-int/2addr v0, p3

    .line 71
    or-int/2addr p2, v0

    .line 72
    const/high16 v0, 0x70000000

    .line 73
    .line 74
    and-int/2addr p3, v0

    .line 75
    or-int v9, p2, p3

    .line 76
    .line 77
    shr-int/lit8 p2, p6, 0x1b

    .line 78
    .line 79
    and-int/lit8 v10, p2, 0xe

    .line 80
    .line 81
    const/4 v11, 0x0

    .line 82
    const/4 v5, 0x0

    .line 83
    move-object v0, p0

    .line 84
    move-object v1, p1

    .line 85
    invoke-static/range {v0 .. v11}, LY5/a;->b(Ljava/lang/Object;Ljava/lang/String;LX5/g;LO0/i;LY5/b$a;Loi/l;Lm1/k;LV0/z;Lz0/n;III)V

    .line 86
    .line 87
    .line 88
    invoke-interface/range {p5 .. p5}, Lz0/n;->N()V

    .line 89
    .line 90
    .line 91
    return-void
.end method
