.class public abstract Lmc/s;
.super Landroidx/fragment/app/o;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0008\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lmc/s;",
        "Landroidx/fragment/app/o;",
        "<init>",
        "()V",
        "",
        "titleHeight",
        "previewHeight",
        "settingsHeight",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d1(Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, -0x7d13c83d

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v8

    .line 14
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v2, v3

    .line 24
    :goto_0
    or-int/2addr v2, v1

    .line 25
    and-int/lit8 v2, v2, 0x3

    .line 26
    .line 27
    if-ne v2, v3, :cond_2

    .line 28
    .line 29
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_2
    :goto_1
    const v2, 0x7f14046c

    .line 42
    .line 43
    .line 44
    invoke-static {v8, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    sget-wide v2, LV0/y;->i:J

    .line 49
    .line 50
    new-instance v12, LV0/y;

    .line 51
    .line 52
    invoke-direct {v12, v2, v3}, LV0/y;-><init>(J)V

    .line 53
    .line 54
    .line 55
    const v2, 0xf0407ce

    .line 56
    .line 57
    .line 58
    invoke-virtual {v8, v2}, Lz0/q;->P(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 70
    .line 71
    if-nez v2, :cond_3

    .line 72
    .line 73
    if-ne v3, v4, :cond_4

    .line 74
    .line 75
    :cond_3
    new-instance v3, LI/x0;

    .line 76
    .line 77
    const/16 v2, 0xb

    .line 78
    .line 79
    invoke-direct {v3, v0, v2}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v8, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_4
    move-object v14, v3

    .line 86
    check-cast v14, Loi/a;

    .line 87
    .line 88
    const/4 v2, 0x0

    .line 89
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 90
    .line 91
    .line 92
    new-instance v9, LBa/C$d;

    .line 93
    .line 94
    const/4 v13, 0x0

    .line 95
    const/16 v15, 0x8

    .line 96
    .line 97
    const v11, 0x7f0804f0

    .line 98
    .line 99
    .line 100
    invoke-direct/range {v9 .. v15}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 101
    .line 102
    .line 103
    sget-object v3, LBa/C;->a:LBa/C;

    .line 104
    .line 105
    invoke-static {v9}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    sget-object v6, Ls0/b;->a:Lb1/d;

    .line 110
    .line 111
    if-eqz v6, :cond_5

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_5
    new-instance v9, Lb1/d$a;

    .line 115
    .line 116
    const-wide/16 v15, 0x0

    .line 117
    .line 118
    const/16 v19, 0x60

    .line 119
    .line 120
    const-string v10, "Filled.Close"

    .line 121
    .line 122
    const/high16 v11, 0x41c00000    # 24.0f

    .line 123
    .line 124
    const/high16 v12, 0x41c00000    # 24.0f

    .line 125
    .line 126
    const/high16 v13, 0x41c00000    # 24.0f

    .line 127
    .line 128
    const/high16 v14, 0x41c00000    # 24.0f

    .line 129
    .line 130
    const/16 v17, 0x0

    .line 131
    .line 132
    const/16 v18, 0x0

    .line 133
    .line 134
    invoke-direct/range {v9 .. v19}, Lb1/d$a;-><init>(Ljava/lang/String;FFFFJIZI)V

    .line 135
    .line 136
    .line 137
    sget v6, Lb1/l;->a:I

    .line 138
    .line 139
    new-instance v6, LV0/i0;

    .line 140
    .line 141
    sget-wide v10, LV0/y;->b:J

    .line 142
    .line 143
    invoke-direct {v6, v10, v11}, LV0/i0;-><init>(J)V

    .line 144
    .line 145
    .line 146
    new-instance v7, Lb1/e;

    .line 147
    .line 148
    invoke-direct {v7}, Lb1/e;-><init>()V

    .line 149
    .line 150
    .line 151
    const/high16 v10, 0x41980000    # 19.0f

    .line 152
    .line 153
    const v11, 0x40cd1eb8    # 6.41f

    .line 154
    .line 155
    .line 156
    invoke-virtual {v7, v10, v11}, Lb1/e;->f(FF)V

    .line 157
    .line 158
    .line 159
    const v12, 0x418cb852    # 17.59f

    .line 160
    .line 161
    .line 162
    const/high16 v13, 0x40a00000    # 5.0f

    .line 163
    .line 164
    invoke-virtual {v7, v12, v13}, Lb1/e;->d(FF)V

    .line 165
    .line 166
    .line 167
    const/high16 v14, 0x41400000    # 12.0f

    .line 168
    .line 169
    const v15, 0x412970a4    # 10.59f

    .line 170
    .line 171
    .line 172
    invoke-virtual {v7, v14, v15}, Lb1/e;->d(FF)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v7, v11, v13}, Lb1/e;->d(FF)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v7, v13, v11}, Lb1/e;->d(FF)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v7, v15, v14}, Lb1/e;->d(FF)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v7, v13, v12}, Lb1/e;->d(FF)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v7, v11, v10}, Lb1/e;->d(FF)V

    .line 188
    .line 189
    .line 190
    const v11, 0x41568f5c    # 13.41f

    .line 191
    .line 192
    .line 193
    invoke-virtual {v7, v14, v11}, Lb1/e;->d(FF)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v7, v12, v10}, Lb1/e;->d(FF)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v7, v10, v12}, Lb1/e;->d(FF)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v7, v11, v14}, Lb1/e;->d(FF)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v7}, Lb1/e;->a()V

    .line 206
    .line 207
    .line 208
    iget-object v7, v7, Lb1/e;->a:Ljava/util/ArrayList;

    .line 209
    .line 210
    invoke-static {v9, v7, v6}, Lb1/d$a;->a(Lb1/d$a;Ljava/util/ArrayList;LV0/i0;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v9}, Lb1/d$a;->b()Lb1/d;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    sput-object v6, Ls0/b;->a:Lb1/d;

    .line 218
    .line 219
    :goto_2
    const v7, 0xf04206d

    .line 220
    .line 221
    .line 222
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v9

    .line 233
    if-nez v7, :cond_6

    .line 234
    .line 235
    if-ne v9, v4, :cond_7

    .line 236
    .line 237
    :cond_6
    new-instance v9, LF7/b;

    .line 238
    .line 239
    const/16 v4, 0x8

    .line 240
    .line 241
    invoke-direct {v9, v0, v4}, LF7/b;-><init>(Ljava/lang/Object;I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v8, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :cond_7
    move-object v7, v9

    .line 248
    check-cast v7, Loi/a;

    .line 249
    .line 250
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 251
    .line 252
    .line 253
    const/4 v10, 0x2

    .line 254
    move-object v4, v5

    .line 255
    const/4 v5, 0x0

    .line 256
    const/16 v9, 0x6000

    .line 257
    .line 258
    invoke-virtual/range {v3 .. v10}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 259
    .line 260
    .line 261
    :goto_3
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    if-eqz v2, :cond_8

    .line 266
    .line 267
    new-instance v3, Lmc/q;

    .line 268
    .line 269
    invoke-direct {v3, v0, v1}, Lmc/q;-><init>(Lmc/s;I)V

    .line 270
    .line 271
    .line 272
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 273
    .line 274
    :cond_8
    return-void
.end method

.method public final e1(Lz0/n;I)V
    .locals 13

    .line 1
    const v0, 0x4aa01ac9    # 5246308.5f

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    invoke-virtual {v4, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p1, v0

    .line 18
    :goto_0
    or-int/2addr p1, p2

    .line 19
    and-int/lit8 p1, p1, 0x3

    .line 20
    .line 21
    if-ne p1, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 31
    .line 32
    .line 33
    move-object v11, p0

    .line 34
    goto/16 :goto_2

    .line 35
    .line 36
    :cond_2
    :goto_1
    invoke-static {v4}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    sget-object p1, LSb/v;->a:LSb/v;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    const/16 v1, 0x30

    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-static {p1, v4, v1, v2}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const v3, 0x7f0700e6

    .line 54
    .line 55
    .line 56
    invoke-static {v4, v3}, LE1/M;->f(Lz0/n;I)F

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    iget v1, v1, LS/T0;->e:F

    .line 61
    .line 62
    add-float v12, v3, v1

    .line 63
    .line 64
    const/16 v1, 0x186

    .line 65
    .line 66
    const/4 v3, 0x0

    .line 67
    invoke-static {v3, p1, v4, v1, v0}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const v0, -0x3912583c

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 82
    .line 83
    if-ne v0, v1, :cond_3

    .line 84
    .line 85
    new-instance v0, Lz0/A0;

    .line 86
    .line 87
    invoke-direct {v0, v3}, Lz0/A0;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    move-object v8, v0

    .line 94
    check-cast v8, Lz0/r0;

    .line 95
    .line 96
    const v0, -0x3912505c

    .line 97
    .line 98
    .line 99
    invoke-static {v0, v4, v3}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-ne v0, v1, :cond_4

    .line 104
    .line 105
    new-instance v0, Lz0/A0;

    .line 106
    .line 107
    invoke-direct {v0, v3}, Lz0/A0;-><init>(I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_4
    move-object v10, v0

    .line 114
    check-cast v10, Lz0/r0;

    .line 115
    .line 116
    const v0, -0x3912485c

    .line 117
    .line 118
    .line 119
    invoke-static {v0, v4, v3}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    if-ne v0, v1, :cond_5

    .line 124
    .line 125
    new-instance v0, Lz0/A0;

    .line 126
    .line 127
    invoke-direct {v0, v3}, Lz0/A0;-><init>(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    move-object v9, v0

    .line 134
    check-cast v9, Lz0/r0;

    .line 135
    .line 136
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 137
    .line 138
    .line 139
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 140
    .line 141
    const/high16 v1, 0x3f800000    # 1.0f

    .line 142
    .line 143
    invoke-static {v0, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    new-instance v5, Lmc/r;

    .line 148
    .line 149
    iget v6, p1, LS/T0;->c:F

    .line 150
    .line 151
    move-object v11, p0

    .line 152
    invoke-direct/range {v5 .. v12}, Lmc/r;-><init>(FLK/p1;Lz0/r0;Lz0/r0;Lz0/r0;Lmc/s;F)V

    .line 153
    .line 154
    .line 155
    const p0, 0x3d9bc933

    .line 156
    .line 157
    .line 158
    invoke-static {p0, v2, v5, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    const/4 v6, 0x6

    .line 163
    const/4 v2, 0x0

    .line 164
    const/16 v5, 0xc06

    .line 165
    .line 166
    invoke-static/range {v1 .. v6}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 167
    .line 168
    .line 169
    :goto_2
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    if-eqz p0, :cond_6

    .line 174
    .line 175
    new-instance p1, LSb/n;

    .line 176
    .line 177
    const/4 v0, 0x2

    .line 178
    invoke-direct {p1, p2, v0, v11}, LSb/n;-><init>(IILjava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 182
    .line 183
    :cond_6
    return-void
.end method

.method public final f1(Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const v3, 0x36a5ba0f

    .line 7
    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    const/4 v5, 0x2

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    move v4, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v4, v5

    .line 25
    :goto_0
    or-int/2addr v4, v1

    .line 26
    and-int/lit8 v4, v4, 0x3

    .line 27
    .line 28
    if-ne v4, v5, :cond_2

    .line 29
    .line 30
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-nez v4, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_2
    :goto_1
    invoke-virtual {v0}, Lmc/s;->i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v4}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->getPreviewReady()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_3

    .line 51
    .line 52
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_7

    .line 57
    .line 58
    new-instance v3, Lcom/apple/android/music/profiles/N;

    .line 59
    .line 60
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/profiles/N;-><init>(Lmc/s;I)V

    .line 61
    .line 62
    .line 63
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 67
    .line 68
    invoke-virtual {v3, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Landroid/content/Context;

    .line 73
    .line 74
    invoke-virtual {v0}, Lmc/s;->i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-virtual {v5}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->getUseDeviceTheme()Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-static {v3}, LB3/h;->m(Lz0/n;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    const v7, -0x1763ac27

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v7}, Lz0/q;->P(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v5}, Lz0/q;->c(Z)Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    invoke-virtual {v3, v6}, Lz0/q;->c(Z)Z

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    or-int/2addr v6, v7

    .line 101
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    if-nez v6, :cond_4

    .line 106
    .line 107
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 108
    .line 109
    if-ne v7, v6, :cond_6

    .line 110
    .line 111
    :cond_4
    sget-object v6, Lsc/q;->f:Lsc/q;

    .line 112
    .line 113
    const-string v6, "context"

    .line 114
    .line 115
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    if-eqz v5, :cond_5

    .line 119
    .line 120
    sget-object v5, Lf3/d;->B:Lf3/d;

    .line 121
    .line 122
    iget-object v6, v5, Lf3/a;->e:Lm3/a;

    .line 123
    .line 124
    invoke-interface {v6, v4}, Lm3/a;->a(Landroid/content/Context;)J

    .line 125
    .line 126
    .line 127
    move-result-wide v10

    .line 128
    new-instance v7, Lsc/q;

    .line 129
    .line 130
    iget-object v6, v5, Lf3/a;->t:Lm3/a;

    .line 131
    .line 132
    invoke-interface {v6, v4}, Lm3/a;->a(Landroid/content/Context;)J

    .line 133
    .line 134
    .line 135
    move-result-wide v8

    .line 136
    iget-object v6, v5, Lf3/a;->r:Lm3/a;

    .line 137
    .line 138
    invoke-interface {v6, v4}, Lm3/a;->a(Landroid/content/Context;)J

    .line 139
    .line 140
    .line 141
    move-result-wide v12

    .line 142
    iget-object v5, v5, Lf3/a;->A:Lm3/a;

    .line 143
    .line 144
    invoke-interface {v5, v4}, Lm3/a;->a(Landroid/content/Context;)J

    .line 145
    .line 146
    .line 147
    move-result-wide v4

    .line 148
    new-instance v14, LV0/y;

    .line 149
    .line 150
    invoke-direct {v14, v4, v5}, LV0/y;-><init>(J)V

    .line 151
    .line 152
    .line 153
    new-instance v15, LV0/y;

    .line 154
    .line 155
    invoke-direct {v15, v10, v11}, LV0/y;-><init>(J)V

    .line 156
    .line 157
    .line 158
    invoke-direct/range {v7 .. v15}, Lsc/q;-><init>(JJJLV0/y;LV0/y;)V

    .line 159
    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_5
    new-instance v8, Lsc/q;

    .line 163
    .line 164
    sget-object v5, Loc/a;->a:Lf3/b;

    .line 165
    .line 166
    iget-object v6, v5, Lf3/a;->t:Lm3/a;

    .line 167
    .line 168
    invoke-interface {v6, v4}, Lm3/a;->a(Landroid/content/Context;)J

    .line 169
    .line 170
    .line 171
    move-result-wide v9

    .line 172
    iget-object v6, v5, Lf3/a;->e:Lm3/a;

    .line 173
    .line 174
    invoke-interface {v6, v4}, Lm3/a;->a(Landroid/content/Context;)J

    .line 175
    .line 176
    .line 177
    move-result-wide v11

    .line 178
    iget-object v5, v5, Lf3/a;->r:Lm3/a;

    .line 179
    .line 180
    invoke-interface {v5, v4}, Lm3/a;->a(Landroid/content/Context;)J

    .line 181
    .line 182
    .line 183
    move-result-wide v13

    .line 184
    const/4 v15, 0x0

    .line 185
    const/16 v16, 0x0

    .line 186
    .line 187
    invoke-direct/range {v8 .. v16}, Lsc/q;-><init>(JJJLV0/y;LV0/y;)V

    .line 188
    .line 189
    .line 190
    move-object v7, v8

    .line 191
    :goto_2
    invoke-virtual {v3, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :cond_6
    check-cast v7, Lsc/q;

    .line 195
    .line 196
    const/4 v4, 0x0

    .line 197
    invoke-virtual {v3, v4}, Lz0/q;->Y(Z)V

    .line 198
    .line 199
    .line 200
    new-instance v4, Lmc/s$a;

    .line 201
    .line 202
    invoke-direct {v4, v0}, Lmc/s$a;-><init>(Lmc/s;)V

    .line 203
    .line 204
    .line 205
    const v5, 0x276c679c

    .line 206
    .line 207
    .line 208
    const/4 v6, 0x1

    .line 209
    invoke-static {v5, v6, v4, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    const/16 v5, 0x30

    .line 214
    .line 215
    invoke-static {v7, v4, v3, v5}, Lsc/A;->a(Lsc/q;LH0/h;Lz0/n;I)V

    .line 216
    .line 217
    .line 218
    :goto_3
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    if-eqz v3, :cond_7

    .line 223
    .line 224
    new-instance v4, Lcom/apple/android/music/commerce/fragments/Z;

    .line 225
    .line 226
    invoke-direct {v4, v1, v2, v0}, Lcom/apple/android/music/commerce/fragments/Z;-><init>(IILjava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 230
    .line 231
    :cond_7
    return-void
.end method

.method public abstract g1(Lz0/n;)V
.end method

.method public h1(Lz0/n;)Ljava/util/ArrayList;
    .locals 1

    .line 1
    const v0, 0x5127e116

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lmc/s;->j1(Lz0/n;)Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p1}, Lz0/n;->J()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public abstract i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;
.end method

.method public final j1(Lz0/n;)Ljava/util/ArrayList;
    .locals 9

    .line 1
    const v0, -0x5227e77f

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lmc/s;->i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->getUseDeviceTheme()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const v1, 0x7f1401eb

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const v1, 0x7f1401ea

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    const v1, 0x6303af2a

    .line 35
    .line 36
    .line 37
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    if-nez v1, :cond_0

    .line 49
    .line 50
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 51
    .line 52
    if-ne v2, v1, :cond_1

    .line 53
    .line 54
    :cond_0
    new-instance v2, LSb/w;

    .line 55
    .line 56
    const/4 v1, 0x4

    .line 57
    invoke-direct {v2, p0, v1}, LSb/w;-><init>(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    move-object v7, v2

    .line 64
    check-cast v7, Loi/l;

    .line 65
    .line 66
    invoke-interface {p1}, Lz0/n;->J()V

    .line 67
    .line 68
    .line 69
    new-instance v2, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 70
    .line 71
    const/4 v6, 0x0

    .line 72
    const/16 v8, 0x8

    .line 73
    .line 74
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    invoke-interface {p1}, Lz0/n;->J()V

    .line 81
    .line 82
    .line 83
    return-object v0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const-string v1, "appWidgetId"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move p1, v0

    .line 19
    :goto_0
    iput p1, p0, Lmc/s;->a:I

    .line 20
    .line 21
    if-nez p1, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/app/Activity;->setResult(I)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string p2, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroidx/compose/ui/platform/ComposeView;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const-string p3, "requireContext(...)"

    .line 13
    .line 14
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    const/4 v0, 0x0

    .line 19
    const/4 v1, 0x6

    .line 20
    invoke-direct {p1, p2, p3, v1, v0}, Landroidx/compose/ui/platform/ComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 21
    .line 22
    .line 23
    sget-object p2, Lp1/i1$c;->a:Lp1/i1$c;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 26
    .line 27
    .line 28
    new-instance p2, Lmc/s$b;

    .line 29
    .line 30
    invoke-direct {p2, p0}, Lmc/s$b;-><init>(Lmc/s;)V

    .line 31
    .line 32
    .line 33
    new-instance p0, LH0/h;

    .line 34
    .line 35
    const p3, 0x2e830a97

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-direct {p0, p3, p2, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p0}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 43
    .line 44
    .line 45
    return-object p1
.end method
