.class public final Lw0/Z1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/E1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LSa/l;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LSa/l;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 8
    .line 9
    .line 10
    new-instance v0, LSa/m;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-direct {v0, v1}, LSa/m;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lz0/E1;

    .line 17
    .line 18
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 19
    .line 20
    .line 21
    sput-object v1, Lw0/Z1;->a:Lz0/E1;

    .line 22
    .line 23
    return-void
.end method

.method public static final a(Lw0/o0;Lw0/T2;Lw0/c4;Lw0/n6;LH0/h;Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move/from16 v6, p6

    .line 12
    .line 13
    const v0, 0x35e9c094

    .line 14
    .line 15
    .line 16
    move-object/from16 v7, p5

    .line 17
    .line 18
    invoke-interface {v7, v0}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    and-int/lit8 v7, v6, 0x6

    .line 23
    .line 24
    if-nez v7, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    if-eqz v7, :cond_0

    .line 31
    .line 32
    const/4 v7, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v7, 0x2

    .line 35
    :goto_0
    or-int/2addr v7, v6

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v7, v6

    .line 38
    :goto_1
    and-int/lit8 v8, v6, 0x30

    .line 39
    .line 40
    if-nez v8, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    if-eqz v8, :cond_2

    .line 47
    .line 48
    const/16 v8, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v8, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v7, v8

    .line 54
    :cond_3
    and-int/lit16 v8, v6, 0x180

    .line 55
    .line 56
    if-nez v8, :cond_5

    .line 57
    .line 58
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_4

    .line 63
    .line 64
    const/16 v8, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v8, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v7, v8

    .line 70
    :cond_5
    and-int/lit16 v8, v6, 0xc00

    .line 71
    .line 72
    if-nez v8, :cond_7

    .line 73
    .line 74
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_6

    .line 79
    .line 80
    const/16 v8, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v8, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v7, v8

    .line 86
    :cond_7
    and-int/lit16 v8, v6, 0x6000

    .line 87
    .line 88
    if-nez v8, :cond_9

    .line 89
    .line 90
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-eqz v8, :cond_8

    .line 95
    .line 96
    const/16 v8, 0x4000

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/16 v8, 0x2000

    .line 100
    .line 101
    :goto_5
    or-int/2addr v7, v8

    .line 102
    :cond_9
    and-int/lit16 v8, v7, 0x2493

    .line 103
    .line 104
    const/16 v9, 0x2492

    .line 105
    .line 106
    const/4 v10, 0x0

    .line 107
    const/4 v11, 0x1

    .line 108
    if-eq v8, v9, :cond_a

    .line 109
    .line 110
    move v8, v11

    .line 111
    goto :goto_6

    .line 112
    :cond_a
    move v8, v10

    .line 113
    :goto_6
    and-int/2addr v7, v11

    .line 114
    invoke-virtual {v0, v7, v8}, Lz0/q;->s(IZ)Z

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-eqz v7, :cond_f

    .line 119
    .line 120
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 121
    .line 122
    .line 123
    and-int/lit8 v7, v6, 0x1

    .line 124
    .line 125
    if-eqz v7, :cond_c

    .line 126
    .line 127
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    if-eqz v7, :cond_b

    .line 132
    .line 133
    goto :goto_7

    .line 134
    :cond_b
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 135
    .line 136
    .line 137
    :cond_c
    :goto_7
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 138
    .line 139
    .line 140
    const/4 v7, 0x0

    .line 141
    const-wide/16 v8, 0x0

    .line 142
    .line 143
    const/4 v12, 0x7

    .line 144
    invoke-static {v7, v12, v8, v9, v10}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    iget-wide v8, v1, Lw0/o0;->a:J

    .line 149
    .line 150
    invoke-virtual {v0, v8, v9}, Lz0/q;->f(J)Z

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v12

    .line 158
    if-nez v10, :cond_d

    .line 159
    .line 160
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 161
    .line 162
    if-ne v12, v10, :cond_e

    .line 163
    .line 164
    :cond_d
    new-instance v12, Lp0/A0;

    .line 165
    .line 166
    const v10, 0x3ecccccd    # 0.4f

    .line 167
    .line 168
    .line 169
    invoke-static {v8, v9, v10}, LV0/y;->b(JF)J

    .line 170
    .line 171
    .line 172
    move-result-wide v13

    .line 173
    invoke-direct {v12, v8, v9, v13, v14}, Lp0/A0;-><init>(JJ)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_e
    check-cast v12, Lp0/A0;

    .line 180
    .line 181
    sget-object v8, Lw0/q0;->a:Lz0/E1;

    .line 182
    .line 183
    invoke-virtual {v8, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 184
    .line 185
    .line 186
    move-result-object v13

    .line 187
    sget-object v8, Lw0/Z1;->a:Lz0/E1;

    .line 188
    .line 189
    invoke-virtual {v8, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    sget-object v8, LK/E0;->a:Lz0/T;

    .line 194
    .line 195
    invoke-virtual {v8, v7}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 196
    .line 197
    .line 198
    move-result-object v15

    .line 199
    sget-object v7, Lw0/d4;->a:Lz0/E1;

    .line 200
    .line 201
    invoke-virtual {v7, v3}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 202
    .line 203
    .line 204
    move-result-object v16

    .line 205
    sget-object v7, Lp0/B0;->a:Lz0/T;

    .line 206
    .line 207
    invoke-virtual {v7, v12}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 208
    .line 209
    .line 210
    move-result-object v17

    .line 211
    sget-object v7, Lw0/o6;->a:Lz0/E1;

    .line 212
    .line 213
    invoke-virtual {v7, v4}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 214
    .line 215
    .line 216
    move-result-object v18

    .line 217
    filled-new-array/range {v13 .. v18}, [Lz0/P0;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    new-instance v8, Lw0/Y1;

    .line 222
    .line 223
    const/4 v9, 0x0

    .line 224
    invoke-direct {v8, v4, v9, v5}, Lw0/Y1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    const v9, -0x68571c2c

    .line 228
    .line 229
    .line 230
    invoke-static {v9, v11, v8, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 231
    .line 232
    .line 233
    move-result-object v8

    .line 234
    const/16 v9, 0x38

    .line 235
    .line 236
    invoke-static {v7, v8, v0, v9}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 237
    .line 238
    .line 239
    goto :goto_8

    .line 240
    :cond_f
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 241
    .line 242
    .line 243
    :goto_8
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    if-eqz v7, :cond_10

    .line 248
    .line 249
    new-instance v0, Lw0/X1;

    .line 250
    .line 251
    invoke-direct/range {v0 .. v6}, Lw0/X1;-><init>(Lw0/o0;Lw0/T2;Lw0/c4;Lw0/n6;LH0/h;I)V

    .line 252
    .line 253
    .line 254
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 255
    .line 256
    :cond_10
    return-void
.end method

.method public static final b(Lw0/o0;Lw0/c4;Lw0/n6;LH0/h;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, -0x1ace2e0b

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    if-eqz p4, :cond_0

    .line 13
    .line 14
    const/4 p4, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p4, 0x2

    .line 17
    :goto_0
    or-int/2addr p4, p5

    .line 18
    or-int/lit16 p4, p4, 0x90

    .line 19
    .line 20
    and-int/lit16 v0, p4, 0x493

    .line 21
    .line 22
    const/16 v1, 0x492

    .line 23
    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    :goto_1
    and-int/lit8 v1, p4, 0x1

    .line 30
    .line 31
    invoke-virtual {v6, v1, v0}, Lz0/q;->s(IZ)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    invoke-virtual {v6}, Lz0/q;->z0()V

    .line 38
    .line 39
    .line 40
    and-int/lit8 v0, p5, 0x1

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {v6}, Lz0/q;->g0()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_2
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 52
    .line 53
    .line 54
    :goto_2
    and-int/lit16 p4, p4, -0x3f1

    .line 55
    .line 56
    move-object v3, p1

    .line 57
    move-object v4, p2

    .line 58
    goto :goto_4

    .line 59
    :cond_3
    :goto_3
    sget-object p1, Lw0/d4;->a:Lz0/E1;

    .line 60
    .line 61
    invoke-virtual {v6, p1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lw0/c4;

    .line 66
    .line 67
    sget-object p2, Lw0/o6;->a:Lz0/E1;

    .line 68
    .line 69
    invoke-virtual {v6, p2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    check-cast p2, Lw0/n6;

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :goto_4
    invoke-virtual {v6}, Lz0/q;->Z()V

    .line 77
    .line 78
    .line 79
    sget-object p1, Lw0/Z1;->a:Lz0/E1;

    .line 80
    .line 81
    invoke-virtual {v6, p1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    move-object v2, p1

    .line 86
    check-cast v2, Lw0/T2;

    .line 87
    .line 88
    and-int/lit8 p1, p4, 0xe

    .line 89
    .line 90
    or-int/lit16 v7, p1, 0x6000

    .line 91
    .line 92
    move-object v1, p0

    .line 93
    move-object v5, p3

    .line 94
    invoke-static/range {v1 .. v7}, Lw0/Z1;->a(Lw0/o0;Lw0/T2;Lw0/c4;Lw0/n6;LH0/h;Lz0/n;I)V

    .line 95
    .line 96
    .line 97
    move-object p4, v5

    .line 98
    move-object p2, v3

    .line 99
    move-object p3, v4

    .line 100
    goto :goto_5

    .line 101
    :cond_4
    move-object v1, p0

    .line 102
    move-object p4, p3

    .line 103
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 104
    .line 105
    .line 106
    move-object p3, p2

    .line 107
    move-object p2, p1

    .line 108
    :goto_5
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_5

    .line 113
    .line 114
    new-instance p0, LWb/v;

    .line 115
    .line 116
    move-object p1, v1

    .line 117
    invoke-direct/range {p0 .. p5}, LWb/v;-><init>(Lw0/o0;Lw0/c4;Lw0/n6;LH0/h;I)V

    .line 118
    .line 119
    .line 120
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 121
    .line 122
    :cond_5
    return-void
.end method
