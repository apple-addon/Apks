.class public final Lw0/T0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lw0/F0;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lw0/F0;ZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/T0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/T0;->b:Lw0/F0;

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/T0;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/T0;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/T0;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, Lw0/T0;->f:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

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
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/lit8 v3, v2, 0x3

    .line 16
    .line 17
    const/4 v4, 0x2

    .line 18
    const/4 v5, 0x1

    .line 19
    const/4 v6, 0x0

    .line 20
    if-eq v3, v4, :cond_0

    .line 21
    .line 22
    move v3, v5

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v3, v6

    .line 25
    :goto_0
    and-int/2addr v2, v5

    .line 26
    invoke-interface {v1, v2, v3}, Lz0/n;->s(IZ)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_d

    .line 31
    .line 32
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    sget v3, Ly0/n;->e:F

    .line 35
    .line 36
    sget v4, Ly0/n;->c:F

    .line 37
    .line 38
    invoke-static {v2, v3, v4}, LS/f1;->l(LO0/i;FF)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    sget-object v4, LO0/c$a;->e:LO0/e;

    .line 43
    .line 44
    invoke-static {v4, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-interface {v1}, Lz0/n;->K()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-static {v3, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 61
    .line 62
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 66
    .line 67
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    if-eqz v8, :cond_c

    .line 72
    .line 73
    invoke-interface {v1}, Lz0/n;->G()V

    .line 74
    .line 75
    .line 76
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-eqz v8, :cond_1

    .line 81
    .line 82
    invoke-interface {v1, v7}, Lz0/n;->H(Loi/a;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    invoke-interface {v1}, Lz0/n;->r()V

    .line 87
    .line 88
    .line 89
    :goto_1
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 90
    .line 91
    invoke-static {v4, v7, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 92
    .line 93
    .line 94
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 95
    .line 96
    invoke-static {v6, v4, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 97
    .line 98
    .line 99
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 100
    .line 101
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-nez v6, :cond_2

    .line 106
    .line 107
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    if-nez v6, :cond_3

    .line 120
    .line 121
    :cond_2
    invoke-static {v5, v1, v5, v4}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 122
    .line 123
    .line 124
    :cond_3
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 125
    .line 126
    invoke-static {v3, v4, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 134
    .line 135
    if-ne v3, v4, :cond_4

    .line 136
    .line 137
    new-instance v3, LSa/T;

    .line 138
    .line 139
    const/4 v4, 0x7

    .line 140
    invoke-direct {v3, v4}, LSa/T;-><init>(I)V

    .line 141
    .line 142
    .line 143
    invoke-interface {v1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_4
    check-cast v3, Loi/l;

    .line 147
    .line 148
    invoke-static {v2, v3}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    iget-object v3, v0, Lw0/T0;->b:Lw0/F0;

    .line 153
    .line 154
    iget-boolean v4, v0, Lw0/T0;->d:Z

    .line 155
    .line 156
    iget-boolean v5, v0, Lw0/T0;->e:Z

    .line 157
    .line 158
    iget-boolean v6, v0, Lw0/T0;->f:Z

    .line 159
    .line 160
    if-eqz v4, :cond_5

    .line 161
    .line 162
    if-eqz v6, :cond_5

    .line 163
    .line 164
    iget-wide v3, v3, Lw0/F0;->p:J

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_5
    if-eqz v4, :cond_6

    .line 168
    .line 169
    if-nez v6, :cond_6

    .line 170
    .line 171
    iget-wide v3, v3, Lw0/F0;->q:J

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_6
    if-eqz v5, :cond_7

    .line 175
    .line 176
    if-eqz v6, :cond_7

    .line 177
    .line 178
    iget-wide v3, v3, Lw0/F0;->w:J

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_7
    iget-wide v7, v3, Lw0/F0;->o:J

    .line 182
    .line 183
    if-eqz v5, :cond_9

    .line 184
    .line 185
    if-nez v6, :cond_9

    .line 186
    .line 187
    :cond_8
    move-wide v3, v7

    .line 188
    goto :goto_2

    .line 189
    :cond_9
    iget-boolean v4, v0, Lw0/T0;->c:Z

    .line 190
    .line 191
    if-eqz v4, :cond_a

    .line 192
    .line 193
    if-eqz v6, :cond_a

    .line 194
    .line 195
    iget-wide v3, v3, Lw0/F0;->t:J

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_a
    if-eqz v6, :cond_8

    .line 199
    .line 200
    iget-wide v3, v3, Lw0/F0;->n:J

    .line 201
    .line 202
    :goto_2
    if-eqz v5, :cond_b

    .line 203
    .line 204
    const v5, -0x39c9230c

    .line 205
    .line 206
    .line 207
    invoke-interface {v1, v5}, Lz0/n;->P(I)V

    .line 208
    .line 209
    .line 210
    new-instance v5, LV0/y;

    .line 211
    .line 212
    invoke-direct {v5, v3, v4}, LV0/y;-><init>(J)V

    .line 213
    .line 214
    .line 215
    invoke-static {v5, v1}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-interface {v1}, Lz0/n;->J()V

    .line 220
    .line 221
    .line 222
    goto :goto_3

    .line 223
    :cond_b
    const v5, -0x39c8238a

    .line 224
    .line 225
    .line 226
    invoke-interface {v1, v5}, Lz0/n;->P(I)V

    .line 227
    .line 228
    .line 229
    sget-object v5, Ly0/A;->DefaultEffects:Ly0/A;

    .line 230
    .line 231
    invoke-static {v5, v1}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    invoke-static {v3, v4, v5, v1}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-interface {v1}, Lz0/n;->J()V

    .line 240
    .line 241
    .line 242
    :goto_3
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    check-cast v3, LV0/y;

    .line 247
    .line 248
    iget-wide v3, v3, LV0/y;->a:J

    .line 249
    .line 250
    new-instance v12, LK1/h;

    .line 251
    .line 252
    const/4 v5, 0x3

    .line 253
    invoke-direct {v12, v5}, LK1/h;-><init>(I)V

    .line 254
    .line 255
    .line 256
    const/16 v23, 0x0

    .line 257
    .line 258
    const v24, 0x3fbf8

    .line 259
    .line 260
    .line 261
    iget-object v0, v0, Lw0/T0;->a:Ljava/lang/String;

    .line 262
    .line 263
    move-object/from16 v21, v1

    .line 264
    .line 265
    move-object v1, v2

    .line 266
    move-wide v2, v3

    .line 267
    const-wide/16 v4, 0x0

    .line 268
    .line 269
    const/4 v6, 0x0

    .line 270
    const/4 v7, 0x0

    .line 271
    const/4 v8, 0x0

    .line 272
    const-wide/16 v9, 0x0

    .line 273
    .line 274
    const/4 v11, 0x0

    .line 275
    const-wide/16 v13, 0x0

    .line 276
    .line 277
    const/4 v15, 0x0

    .line 278
    const/16 v16, 0x0

    .line 279
    .line 280
    const/16 v17, 0x0

    .line 281
    .line 282
    const/16 v18, 0x0

    .line 283
    .line 284
    const/16 v19, 0x0

    .line 285
    .line 286
    const/16 v20, 0x0

    .line 287
    .line 288
    const/16 v22, 0x0

    .line 289
    .line 290
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 291
    .line 292
    .line 293
    invoke-interface/range {v21 .. v21}, Lz0/n;->u()V

    .line 294
    .line 295
    .line 296
    goto :goto_4

    .line 297
    :cond_c
    invoke-static {}, LNj/K;->g()V

    .line 298
    .line 299
    .line 300
    const/4 v0, 0x0

    .line 301
    throw v0

    .line 302
    :cond_d
    move-object/from16 v21, v1

    .line 303
    .line 304
    invoke-interface/range {v21 .. v21}, Lz0/n;->I()V

    .line 305
    .line 306
    .line 307
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 308
    .line 309
    return-object v0
.end method
