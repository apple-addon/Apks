.class public final synthetic Lb0/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Z

.field public final synthetic L:Loi/l;

.field public final synthetic M:LE1/B;

.field public final synthetic Q:LO1/c;

.field public final synthetic a:Lb0/U0;

.field public final synthetic b:Lz1/X;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Lb0/J1;

.field public final synthetic f:LE1/L;

.field public final synthetic g:LE1/Z;

.field public final synthetic h:LO0/i;

.field public final synthetic j:LO0/i;

.field public final synthetic k:LO0/i;

.field public final synthetic l:LO0/i;

.field public final synthetic x:LY/a;

.field public final synthetic y:Lp0/p0;


# direct methods
.method public synthetic constructor <init>(Lb0/U0;Lz1/X;IILb0/J1;LE1/L;LE1/Z;LO0/i;LO0/i;LO0/i;LO0/i;LY/a;Lp0/p0;ZLoi/l;LE1/B;LO1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/k0;->a:Lb0/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/k0;->b:Lz1/X;

    .line 7
    .line 8
    iput p3, p0, Lb0/k0;->c:I

    .line 9
    .line 10
    iput p4, p0, Lb0/k0;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lb0/k0;->e:Lb0/J1;

    .line 13
    .line 14
    iput-object p6, p0, Lb0/k0;->f:LE1/L;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/k0;->g:LE1/Z;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/k0;->h:LO0/i;

    .line 19
    .line 20
    iput-object p9, p0, Lb0/k0;->j:LO0/i;

    .line 21
    .line 22
    iput-object p10, p0, Lb0/k0;->k:LO0/i;

    .line 23
    .line 24
    iput-object p11, p0, Lb0/k0;->l:LO0/i;

    .line 25
    .line 26
    iput-object p12, p0, Lb0/k0;->x:LY/a;

    .line 27
    .line 28
    iput-object p13, p0, Lb0/k0;->y:Lp0/p0;

    .line 29
    .line 30
    iput-boolean p14, p0, Lb0/k0;->H:Z

    .line 31
    .line 32
    iput-object p15, p0, Lb0/k0;->L:Loi/l;

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lb0/k0;->M:LE1/B;

    .line 37
    .line 38
    move-object/from16 p1, p17

    .line 39
    .line 40
    iput-object p1, p0, Lb0/k0;->Q:LO1/c;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    check-cast v3, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    and-int/lit8 v4, v3, 0x3

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    const/4 v6, 0x2

    .line 20
    if-eq v4, v6, :cond_0

    .line 21
    .line 22
    move v4, v5

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v4, 0x0

    .line 25
    :goto_0
    and-int/2addr v3, v5

    .line 26
    invoke-interface {v2, v3, v4}, Lz0/n;->s(IZ)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_7

    .line 31
    .line 32
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    iget-object v9, v0, Lb0/k0;->a:Lb0/U0;

    .line 35
    .line 36
    iget-object v4, v9, Lb0/U0;->g:Lz0/C0;

    .line 37
    .line 38
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, LO1/f;

    .line 43
    .line 44
    iget v4, v4, LO1/f;->a:F

    .line 45
    .line 46
    const/4 v7, 0x0

    .line 47
    invoke-static {v3, v4, v7, v6}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    sget-object v4, Lp1/G0;->a:Lp1/G0$a;

    .line 52
    .line 53
    new-instance v7, Lb0/H0;

    .line 54
    .line 55
    iget v8, v0, Lb0/k0;->c:I

    .line 56
    .line 57
    iget v15, v0, Lb0/k0;->d:I

    .line 58
    .line 59
    iget-object v10, v0, Lb0/k0;->b:Lz1/X;

    .line 60
    .line 61
    invoke-direct {v7, v8, v15, v10}, Lb0/H0;-><init>(IILz1/X;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v3, v4, v7}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-interface {v2, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    if-nez v7, :cond_1

    .line 77
    .line 78
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 79
    .line 80
    if-ne v8, v7, :cond_2

    .line 81
    .line 82
    :cond_1
    new-instance v8, LF7/l;

    .line 83
    .line 84
    invoke-direct {v8, v9, v1}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    check-cast v8, Loi/a;

    .line 91
    .line 92
    iget-object v1, v0, Lb0/k0;->e:Lb0/J1;

    .line 93
    .line 94
    iget-object v7, v1, Lb0/J1;->f:Lz0/C0;

    .line 95
    .line 96
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    check-cast v7, LO/D0;

    .line 101
    .line 102
    iget-object v12, v0, Lb0/k0;->f:LE1/L;

    .line 103
    .line 104
    iget-wide v13, v12, LE1/L;->b:J

    .line 105
    .line 106
    sget v11, Lz1/W;->c:I

    .line 107
    .line 108
    const/16 v11, 0x20

    .line 109
    .line 110
    move-object/from16 p2, v7

    .line 111
    .line 112
    shr-long v6, v13, v11

    .line 113
    .line 114
    long-to-int v6, v6

    .line 115
    move/from16 v16, v11

    .line 116
    .line 117
    move-object v7, v12

    .line 118
    iget-wide v11, v1, Lb0/J1;->e:J

    .line 119
    .line 120
    move/from16 v17, v6

    .line 121
    .line 122
    shr-long v5, v11, v16

    .line 123
    .line 124
    long-to-int v5, v5

    .line 125
    move/from16 v6, v17

    .line 126
    .line 127
    if-eq v6, v5, :cond_3

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_3
    const-wide v17, 0xffffffffL

    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    and-long v5, v13, v17

    .line 136
    .line 137
    long-to-int v6, v5

    .line 138
    and-long v11, v11, v17

    .line 139
    .line 140
    long-to-int v5, v11

    .line 141
    if-eq v6, v5, :cond_4

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_4
    invoke-static {v13, v14}, Lz1/W;->g(J)I

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    :goto_1
    iget-wide v11, v7, LE1/L;->b:J

    .line 149
    .line 150
    iput-wide v11, v1, Lb0/J1;->e:J

    .line 151
    .line 152
    iget-object v5, v7, LE1/L;->a:Lz1/c;

    .line 153
    .line 154
    iget-object v11, v0, Lb0/k0;->g:LE1/Z;

    .line 155
    .line 156
    invoke-static {v11, v5}, Lb0/b2;->a(LE1/Z;Lz1/c;)LE1/Y;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    sget-object v11, Lb0/H1$a;->a:[I

    .line 161
    .line 162
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    aget v11, v11, v12

    .line 167
    .line 168
    const/4 v12, 0x1

    .line 169
    if-eq v11, v12, :cond_6

    .line 170
    .line 171
    const/4 v12, 0x2

    .line 172
    if-ne v11, v12, :cond_5

    .line 173
    .line 174
    new-instance v11, Lb0/K0;

    .line 175
    .line 176
    invoke-direct {v11, v1, v6, v5, v8}, Lb0/K0;-><init>(Lb0/J1;ILE1/Y;Loi/a;)V

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_5
    new-instance v0, Lai/n;

    .line 181
    .line 182
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 183
    .line 184
    .line 185
    throw v0

    .line 186
    :cond_6
    new-instance v11, Lb0/d2;

    .line 187
    .line 188
    invoke-direct {v11, v1, v6, v5, v8}, Lb0/d2;-><init>(Lb0/J1;ILE1/Y;Loi/a;)V

    .line 189
    .line 190
    .line 191
    :goto_2
    invoke-static {v3}, LKf/f;->g(LO0/i;)LO0/i;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-interface {v1, v11}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    iget-object v3, v0, Lb0/k0;->h:LO0/i;

    .line 200
    .line 201
    invoke-interface {v1, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    iget-object v3, v0, Lb0/k0;->j:LO0/i;

    .line 206
    .line 207
    invoke-interface {v1, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    new-instance v3, Lb0/L1;

    .line 212
    .line 213
    invoke-direct {v3, v10}, Lb0/L1;-><init>(Lz1/X;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v1, v4, v3}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    iget-object v3, v0, Lb0/k0;->k:LO0/i;

    .line 221
    .line 222
    invoke-interface {v1, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    iget-object v3, v0, Lb0/k0;->l:LO0/i;

    .line 227
    .line 228
    invoke-interface {v1, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    iget-object v3, v0, Lb0/k0;->x:LY/a;

    .line 233
    .line 234
    invoke-static {v1, v3}, LY/e;->a(LO0/i;LY/a;)LO0/i;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    move-object v12, v7

    .line 239
    new-instance v7, Lb0/l0;

    .line 240
    .line 241
    iget-object v8, v0, Lb0/k0;->y:Lp0/p0;

    .line 242
    .line 243
    iget-object v13, v0, Lb0/k0;->M:LE1/B;

    .line 244
    .line 245
    iget-object v14, v0, Lb0/k0;->Q:LO1/c;

    .line 246
    .line 247
    iget-boolean v10, v0, Lb0/k0;->H:Z

    .line 248
    .line 249
    iget-object v11, v0, Lb0/k0;->L:Loi/l;

    .line 250
    .line 251
    invoke-direct/range {v7 .. v15}, Lb0/l0;-><init>(Lp0/p0;Lb0/U0;ZLoi/l;LE1/L;LE1/B;LO1/c;I)V

    .line 252
    .line 253
    .line 254
    const v0, 0x54340ce8

    .line 255
    .line 256
    .line 257
    const/4 v12, 0x1

    .line 258
    invoke-static {v0, v12, v7, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    const/16 v3, 0x30

    .line 263
    .line 264
    invoke-static {v1, v0, v2, v3}, Lp0/c0;->a(LO0/i;LH0/h;Lz0/n;I)V

    .line 265
    .line 266
    .line 267
    goto :goto_3

    .line 268
    :cond_7
    invoke-interface {v2}, Lz0/n;->I()V

    .line 269
    .line 270
    .line 271
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 272
    .line 273
    return-object v0
.end method
