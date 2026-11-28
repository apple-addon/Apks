.class public final synthetic Lb0/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Z

.field public final synthetic L:Lb0/T0;

.field public final synthetic a:Lk0/d;

.field public final synthetic b:Ll0/l1;

.field public final synthetic c:Lz1/X;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Ll0/m1;

.field public final synthetic g:Lm0/q;

.field public final synthetic h:LV0/i0;

.field public final synthetic j:Z

.field public final synthetic k:LK/p1;

.field public final synthetic l:LO/D0;

.field public final synthetic x:Lh0/q;

.field public final synthetic y:Lp0/s;


# direct methods
.method public synthetic constructor <init>(Lk0/d;Ll0/l1;Lz1/X;ZZLl0/m1;Lm0/q;LV0/i0;ZLK/p1;LO/D0;Lh0/q;Lp0/s;ZLb0/T0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/y;->a:Lk0/d;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/y;->b:Ll0/l1;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/y;->c:Lz1/X;

    .line 9
    .line 10
    iput-boolean p4, p0, Lb0/y;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lb0/y;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lb0/y;->f:Ll0/m1;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/y;->g:Lm0/q;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/y;->h:LV0/i0;

    .line 19
    .line 20
    iput-boolean p9, p0, Lb0/y;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Lb0/y;->k:LK/p1;

    .line 23
    .line 24
    iput-object p11, p0, Lb0/y;->l:LO/D0;

    .line 25
    .line 26
    iput-object p12, p0, Lb0/y;->x:Lh0/q;

    .line 27
    .line 28
    iput-object p13, p0, Lb0/y;->y:Lp0/s;

    .line 29
    .line 30
    iput-boolean p14, p0, Lb0/y;->H:Z

    .line 31
    .line 32
    iput-object p15, p0, Lb0/y;->L:Lb0/T0;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/lit8 v3, v2, 0x3

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    const/4 v6, 0x2

    .line 19
    if-eq v3, v6, :cond_0

    .line 20
    .line 21
    move v3, v5

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v3, 0x0

    .line 24
    :goto_0
    and-int/2addr v2, v5

    .line 25
    invoke-interface {v1, v2, v3}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_5

    .line 30
    .line 31
    iget-object v2, v0, Lb0/y;->a:Lk0/d;

    .line 32
    .line 33
    instance-of v3, v2, Lk0/d$b;

    .line 34
    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    check-cast v2, Lk0/d$b;

    .line 38
    .line 39
    iget v3, v2, Lk0/d$b;->b:I

    .line 40
    .line 41
    iget v2, v2, Lk0/d$b;->c:I

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move v2, v5

    .line 45
    move v3, v2

    .line 46
    :goto_1
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 47
    .line 48
    iget-object v9, v0, Lb0/y;->b:Ll0/l1;

    .line 49
    .line 50
    iget-object v8, v9, Ll0/l1;->f:Lz0/C0;

    .line 51
    .line 52
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    check-cast v8, LO1/f;

    .line 57
    .line 58
    iget v8, v8, LO1/f;->a:F

    .line 59
    .line 60
    const/4 v10, 0x0

    .line 61
    invoke-static {v7, v8, v10, v6}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    sget-object v7, Lp1/G0;->a:Lp1/G0$a;

    .line 66
    .line 67
    new-instance v8, Lb0/H0;

    .line 68
    .line 69
    iget-object v10, v0, Lb0/y;->c:Lz1/X;

    .line 70
    .line 71
    invoke-direct {v8, v3, v2, v10}, Lb0/H0;-><init>(IILz1/X;)V

    .line 72
    .line 73
    .line 74
    invoke-static {v6, v7, v8}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    new-instance v3, Lb0/L1;

    .line 79
    .line 80
    invoke-direct {v3, v10}, Lb0/L1;-><init>(Lz1/X;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v2, v7, v3}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-static {v2}, LKf/f;->g(LO0/i;)LO0/i;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    new-instance v8, Ll0/L0;

    .line 92
    .line 93
    iget-object v3, v0, Lb0/y;->x:Lh0/q;

    .line 94
    .line 95
    iget-object v6, v0, Lb0/y;->y:Lp0/s;

    .line 96
    .line 97
    move-object v11, v9

    .line 98
    iget-boolean v9, v0, Lb0/y;->d:Z

    .line 99
    .line 100
    move-object v7, v10

    .line 101
    iget-boolean v10, v0, Lb0/y;->e:Z

    .line 102
    .line 103
    iget-object v12, v0, Lb0/y;->f:Ll0/m1;

    .line 104
    .line 105
    iget-object v13, v0, Lb0/y;->g:Lm0/q;

    .line 106
    .line 107
    iget-object v14, v0, Lb0/y;->h:LV0/i0;

    .line 108
    .line 109
    iget-boolean v15, v0, Lb0/y;->j:Z

    .line 110
    .line 111
    iget-object v4, v0, Lb0/y;->k:LK/p1;

    .line 112
    .line 113
    iget-object v5, v0, Lb0/y;->l:LO/D0;

    .line 114
    .line 115
    move-object/from16 v18, v3

    .line 116
    .line 117
    move-object/from16 v16, v4

    .line 118
    .line 119
    move-object/from16 v17, v5

    .line 120
    .line 121
    move-object/from16 v19, v6

    .line 122
    .line 123
    invoke-direct/range {v8 .. v19}, Ll0/L0;-><init>(ZZLl0/l1;Ll0/m1;Lm0/q;LV0/i0;ZLK/p1;LO/D0;Lh0/q;Lp0/s;)V

    .line 124
    .line 125
    .line 126
    move v3, v9

    .line 127
    move-object v10, v12

    .line 128
    move-object v4, v13

    .line 129
    invoke-interface {v2, v8}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 134
    .line 135
    const/4 v6, 0x1

    .line 136
    invoke-static {v5, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-interface {v1}, Lz0/n;->m()J

    .line 141
    .line 142
    .line 143
    move-result-wide v8

    .line 144
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    invoke-static {v2, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 157
    .line 158
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 162
    .line 163
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 164
    .line 165
    .line 166
    move-result-object v12

    .line 167
    if-eqz v12, :cond_4

    .line 168
    .line 169
    invoke-interface {v1}, Lz0/n;->G()V

    .line 170
    .line 171
    .line 172
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    if-eqz v12, :cond_2

    .line 177
    .line 178
    invoke-interface {v1, v9}, Lz0/n;->H(Loi/a;)V

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_2
    invoke-interface {v1}, Lz0/n;->r()V

    .line 183
    .line 184
    .line 185
    :goto_2
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 186
    .line 187
    invoke-static {v5, v9, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 188
    .line 189
    .line 190
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 191
    .line 192
    invoke-static {v8, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 193
    .line 194
    .line 195
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 200
    .line 201
    invoke-static {v1, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 202
    .line 203
    .line 204
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 205
    .line 206
    invoke-static {v1, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 207
    .line 208
    .line 209
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 210
    .line 211
    invoke-static {v2, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 212
    .line 213
    .line 214
    new-instance v8, Ll0/j1;

    .line 215
    .line 216
    iget-object v13, v0, Lb0/y;->L:Lb0/T0;

    .line 217
    .line 218
    iget-boolean v12, v0, Lb0/y;->H:Z

    .line 219
    .line 220
    move-object v9, v11

    .line 221
    move-object v11, v7

    .line 222
    invoke-direct/range {v8 .. v13}, Ll0/j1;-><init>(Ll0/l1;Ll0/m1;Lz1/X;ZLb0/T0;)V

    .line 223
    .line 224
    .line 225
    const/4 v0, 0x0

    .line 226
    invoke-static {v8, v1, v0}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 227
    .line 228
    .line 229
    if-eqz v15, :cond_3

    .line 230
    .line 231
    if-eqz v3, :cond_3

    .line 232
    .line 233
    iget-object v2, v4, Lm0/q;->l:Lz0/C0;

    .line 234
    .line 235
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    check-cast v2, Ljava/lang/Boolean;

    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    if-eqz v2, :cond_3

    .line 246
    .line 247
    const v2, -0x30519934

    .line 248
    .line 249
    .line 250
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 251
    .line 252
    .line 253
    invoke-static {v4, v1, v0}, Lb0/J;->f(Lm0/q;Lz0/n;I)V

    .line 254
    .line 255
    .line 256
    const v2, -0x304fa899

    .line 257
    .line 258
    .line 259
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 260
    .line 261
    .line 262
    invoke-static {v4, v1, v0}, Lb0/J;->e(Lm0/q;Lz0/n;I)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v1}, Lz0/n;->J()V

    .line 266
    .line 267
    .line 268
    :goto_3
    invoke-interface {v1}, Lz0/n;->J()V

    .line 269
    .line 270
    .line 271
    goto :goto_4

    .line 272
    :cond_3
    const v0, -0x31f0e5e2

    .line 273
    .line 274
    .line 275
    invoke-interface {v1, v0}, Lz0/n;->P(I)V

    .line 276
    .line 277
    .line 278
    goto :goto_3

    .line 279
    :goto_4
    invoke-interface {v1}, Lz0/n;->u()V

    .line 280
    .line 281
    .line 282
    goto :goto_5

    .line 283
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 284
    .line 285
    .line 286
    const/4 v0, 0x0

    .line 287
    throw v0

    .line 288
    :cond_5
    invoke-interface {v1}, Lz0/n;->I()V

    .line 289
    .line 290
    .line 291
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 292
    .line 293
    return-object v0
.end method
