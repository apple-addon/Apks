.class public final Ly7/B;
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
.field public final synthetic a:LD7/n;

.field public final synthetic b:LSb/z5;

.field public final synthetic c:Z

.field public final synthetic d:LSb/B5;


# direct methods
.method public constructor <init>(LD7/n;LSb/z5;ZLSb/B5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/B;->a:LD7/n;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/B;->b:LSb/z5;

    .line 7
    .line 8
    iput-boolean p3, p0, Ly7/B;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Ly7/B;->d:LSb/B5;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    check-cast v5, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    sget-object v1, LS/e;->a:LS/e$k;

    .line 35
    .line 36
    sget-object v2, LO0/c$a;->j:LO0/e$b;

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-static {v1, v2, v5, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v5}, Lz0/n;->m()J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v7, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 60
    .line 61
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 65
    .line 66
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    if-eqz v8, :cond_7

    .line 71
    .line 72
    invoke-interface {v5}, Lz0/n;->G()V

    .line 73
    .line 74
    .line 75
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_2

    .line 80
    .line 81
    invoke-interface {v5, v6}, Lz0/n;->H(Loi/a;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    invoke-interface {v5}, Lz0/n;->r()V

    .line 86
    .line 87
    .line 88
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 89
    .line 90
    invoke-static {v1, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 91
    .line 92
    .line 93
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 94
    .line 95
    invoke-static {v3, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 103
    .line 104
    invoke-static {v5, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 105
    .line 106
    .line 107
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 108
    .line 109
    invoke-static {v5, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 110
    .line 111
    .line 112
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 113
    .line 114
    invoke-static {v4, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    const v1, -0x668fd075

    .line 118
    .line 119
    .line 120
    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    .line 121
    .line 122
    .line 123
    iget-object v8, v0, Ly7/B;->a:LD7/n;

    .line 124
    .line 125
    iget-boolean v1, v8, LD7/n;->g:Z

    .line 126
    .line 127
    iget-object v9, v0, Ly7/B;->b:LSb/z5;

    .line 128
    .line 129
    iget-boolean v10, v0, Ly7/B;->c:Z

    .line 130
    .line 131
    if-eqz v1, :cond_3

    .line 132
    .line 133
    sget-object v1, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 134
    .line 135
    new-instance v11, LS/D1;

    .line 136
    .line 137
    invoke-direct {v11, v1}, LS/D1;-><init>(Lm1/o;)V

    .line 138
    .line 139
    .line 140
    sget v14, Ly7/G;->p:F

    .line 141
    .line 142
    const/4 v12, 0x0

    .line 143
    const/16 v16, 0xb

    .line 144
    .line 145
    const/4 v13, 0x0

    .line 146
    const/4 v15, 0x0

    .line 147
    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    const-string v2, "<this>"

    .line 152
    .line 153
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    new-instance v2, Lcom/apple/android/music/utils/d0;

    .line 157
    .line 158
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 159
    .line 160
    .line 161
    invoke-static {v1, v2}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    iget-object v2, v9, LSb/z5;->b:Lbc/s;

    .line 166
    .line 167
    invoke-virtual {v2, v10}, Lbc/s;->a(Z)J

    .line 168
    .line 169
    .line 170
    move-result-wide v2

    .line 171
    const/4 v4, 0x0

    .line 172
    const/4 v6, 0x0

    .line 173
    invoke-static/range {v1 .. v6}, LSb/Z1;->a(LO0/i;JFLz0/n;I)V

    .line 174
    .line 175
    .line 176
    :cond_3
    invoke-interface {v5}, Lz0/n;->J()V

    .line 177
    .line 178
    .line 179
    const/high16 v1, 0x3f800000    # 1.0f

    .line 180
    .line 181
    float-to-double v2, v1

    .line 182
    const-wide/16 v11, 0x0

    .line 183
    .line 184
    cmpl-double v2, v2, v11

    .line 185
    .line 186
    if-lez v2, :cond_4

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_4
    const-string v2, "invalid weight; must be greater than zero"

    .line 190
    .line 191
    invoke-static {v2}, LT/a;->a(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    :goto_2
    new-instance v2, LS/x0;

    .line 195
    .line 196
    const v3, 0x7f7fffff    # Float.MAX_VALUE

    .line 197
    .line 198
    .line 199
    cmpl-float v4, v1, v3

    .line 200
    .line 201
    if-lez v4, :cond_5

    .line 202
    .line 203
    move v1, v3

    .line 204
    :cond_5
    const/4 v3, 0x1

    .line 205
    invoke-direct {v2, v1, v3}, LS/x0;-><init>(FZ)V

    .line 206
    .line 207
    .line 208
    sget-object v1, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 209
    .line 210
    new-instance v3, LS/D1;

    .line 211
    .line 212
    invoke-direct {v3, v1}, LS/D1;-><init>(Lm1/o;)V

    .line 213
    .line 214
    .line 215
    invoke-interface {v2, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    const-string v2, "com.apple.android.music:id/title"

    .line 220
    .line 221
    invoke-static {v7, v2, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    new-instance v3, LSb/X5;

    .line 226
    .line 227
    iget-object v4, v9, LSb/z5;->a:Lbc/s;

    .line 228
    .line 229
    invoke-virtual {v4, v10}, Lbc/s;->a(Z)J

    .line 230
    .line 231
    .line 232
    move-result-wide v13

    .line 233
    iget-object v0, v0, Ly7/B;->d:LSb/B5;

    .line 234
    .line 235
    invoke-interface {v0}, LSb/B5;->c()Lz1/X;

    .line 236
    .line 237
    .line 238
    move-result-object v15

    .line 239
    invoke-interface {v0}, LSb/B5;->e()I

    .line 240
    .line 241
    .line 242
    move-result v16

    .line 243
    iget-object v12, v8, LD7/n;->c:Ljava/lang/String;

    .line 244
    .line 245
    move-object v11, v3

    .line 246
    invoke-direct/range {v11 .. v16}, LSb/X5;-><init>(Ljava/lang/String;JLz1/X;I)V

    .line 247
    .line 248
    .line 249
    iget-object v4, v9, LSb/z5;->b:Lbc/s;

    .line 250
    .line 251
    move-object v6, v5

    .line 252
    const/4 v5, 0x0

    .line 253
    iget-object v12, v8, LD7/n;->d:Ljava/lang/String;

    .line 254
    .line 255
    if-eqz v12, :cond_6

    .line 256
    .line 257
    new-instance v11, LSb/X5;

    .line 258
    .line 259
    invoke-virtual {v4, v10}, Lbc/s;->a(Z)J

    .line 260
    .line 261
    .line 262
    move-result-wide v13

    .line 263
    invoke-interface {v0}, LSb/B5;->b()Lz1/X;

    .line 264
    .line 265
    .line 266
    move-result-object v15

    .line 267
    invoke-interface {v0}, LSb/B5;->d()I

    .line 268
    .line 269
    .line 270
    move-result v16

    .line 271
    invoke-direct/range {v11 .. v16}, LSb/X5;-><init>(Ljava/lang/String;JLz1/X;I)V

    .line 272
    .line 273
    .line 274
    move-object v4, v11

    .line 275
    goto :goto_3

    .line 276
    :cond_6
    move-object v4, v5

    .line 277
    :goto_3
    iget-object v7, v9, LSb/z5;->d:Lbc/s;

    .line 278
    .line 279
    invoke-virtual {v7, v10}, Lbc/s;->a(Z)J

    .line 280
    .line 281
    .line 282
    move-result-wide v9

    .line 283
    iget-boolean v8, v8, LD7/n;->h:Z

    .line 284
    .line 285
    move-wide/from16 v17, v9

    .line 286
    .line 287
    move-object v9, v6

    .line 288
    move-wide/from16 v6, v17

    .line 289
    .line 290
    const/4 v10, 0x0

    .line 291
    const/4 v11, 0x0

    .line 292
    move-object/from16 v17, v2

    .line 293
    .line 294
    move-object v2, v0

    .line 295
    move-object v0, v1

    .line 296
    move-object/from16 v1, v17

    .line 297
    .line 298
    invoke-static/range {v0 .. v11}, LSb/W5;->e(LO0/i;LO0/i;LSb/B5;LSb/X5;LSb/X5;LSb/X5;JZLz0/n;II)V

    .line 299
    .line 300
    .line 301
    move-object v5, v9

    .line 302
    invoke-interface {v5}, Lz0/n;->u()V

    .line 303
    .line 304
    .line 305
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 306
    .line 307
    return-object v0

    .line 308
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 309
    .line 310
    .line 311
    const/4 v0, 0x0

    .line 312
    throw v0
.end method
