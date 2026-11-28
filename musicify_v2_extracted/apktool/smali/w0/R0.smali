.class public final Lw0/R0;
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
.field public final synthetic a:LH0/h;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:Lw0/F0;

.field public final synthetic e:Lz1/X;


# direct methods
.method public constructor <init>(LH0/h;LH0/h;LH0/h;Lw0/F0;Lz1/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/R0;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/R0;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/R0;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/R0;->d:Lw0/F0;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/R0;->e:Lz1/X;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    check-cast v4, Lz0/n;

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
    and-int/lit8 v2, v1, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x1

    .line 20
    if-eq v2, v3, :cond_0

    .line 21
    .line 22
    move v2, v6

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v2, v5

    .line 25
    :goto_0
    and-int/2addr v1, v6

    .line 26
    invoke-interface {v4, v1, v2}, Lz0/n;->s(IZ)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_f

    .line 31
    .line 32
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const/high16 v2, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    sget-object v7, LS/e;->c:LS/e$l;

    .line 41
    .line 42
    sget-object v8, LO0/c$a;->m:LO0/e$a;

    .line 43
    .line 44
    invoke-static {v7, v8, v4, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    invoke-interface {v4}, Lz0/n;->K()I

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    invoke-static {v3, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 61
    .line 62
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 66
    .line 67
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 68
    .line 69
    .line 70
    move-result-object v11

    .line 71
    const/4 v12, 0x0

    .line 72
    if-eqz v11, :cond_e

    .line 73
    .line 74
    invoke-interface {v4}, Lz0/n;->G()V

    .line 75
    .line 76
    .line 77
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 78
    .line 79
    .line 80
    move-result v11

    .line 81
    if-eqz v11, :cond_1

    .line 82
    .line 83
    invoke-interface {v4, v10}, Lz0/n;->H(Loi/a;)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    invoke-interface {v4}, Lz0/n;->r()V

    .line 88
    .line 89
    .line 90
    :goto_1
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 91
    .line 92
    invoke-static {v7, v11, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 93
    .line 94
    .line 95
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 96
    .line 97
    invoke-static {v9, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 98
    .line 99
    .line 100
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 101
    .line 102
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 103
    .line 104
    .line 105
    move-result v13

    .line 106
    if-nez v13, :cond_2

    .line 107
    .line 108
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v13

    .line 112
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v14

    .line 116
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v13

    .line 120
    if-nez v13, :cond_3

    .line 121
    .line 122
    :cond_2
    invoke-static {v8, v4, v8, v9}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 123
    .line 124
    .line 125
    :cond_3
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 126
    .line 127
    invoke-static {v3, v8, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    iget-object v3, v0, Lw0/R0;->a:LH0/h;

    .line 131
    .line 132
    iget-object v13, v0, Lw0/R0;->b:LH0/h;

    .line 133
    .line 134
    if-eqz v3, :cond_4

    .line 135
    .line 136
    if-eqz v13, :cond_4

    .line 137
    .line 138
    sget-object v14, LS/e;->g:LS/e$h;

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_4
    if-eqz v3, :cond_5

    .line 142
    .line 143
    sget-object v14, LS/e;->a:LS/e$k;

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_5
    sget-object v14, LS/e;->b:LS/e$d;

    .line 147
    .line 148
    :goto_2
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    sget-object v2, LO0/c$a;->k:LO0/e$b;

    .line 153
    .line 154
    const/16 v15, 0x30

    .line 155
    .line 156
    invoke-static {v14, v2, v4, v15}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-interface {v4}, Lz0/n;->K()I

    .line 161
    .line 162
    .line 163
    move-result v14

    .line 164
    move/from16 p1, v5

    .line 165
    .line 166
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 175
    .line 176
    .line 177
    move-result-object v16

    .line 178
    if-eqz v16, :cond_d

    .line 179
    .line 180
    invoke-interface {v4}, Lz0/n;->G()V

    .line 181
    .line 182
    .line 183
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 184
    .line 185
    .line 186
    move-result v12

    .line 187
    if-eqz v12, :cond_6

    .line 188
    .line 189
    invoke-interface {v4, v10}, Lz0/n;->H(Loi/a;)V

    .line 190
    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_6
    invoke-interface {v4}, Lz0/n;->r()V

    .line 194
    .line 195
    .line 196
    :goto_3
    invoke-static {v2, v11, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v5, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 200
    .line 201
    .line 202
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    if-nez v2, :cond_7

    .line 207
    .line 208
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-nez v2, :cond_8

    .line 221
    .line 222
    :cond_7
    invoke-static {v14, v4, v14, v9}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 223
    .line 224
    .line 225
    :cond_8
    invoke-static {v1, v8, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 226
    .line 227
    .line 228
    if-eqz v3, :cond_9

    .line 229
    .line 230
    const v1, -0x1ec1f78c

    .line 231
    .line 232
    .line 233
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 234
    .line 235
    .line 236
    new-instance v1, Lw0/Q0;

    .line 237
    .line 238
    invoke-direct {v1, v3}, Lw0/Q0;-><init>(LH0/h;)V

    .line 239
    .line 240
    .line 241
    const v2, -0x2c002c84

    .line 242
    .line 243
    .line 244
    invoke-static {v2, v6, v1, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    iget-object v2, v0, Lw0/R0;->e:Lz1/X;

    .line 249
    .line 250
    invoke-static {v2, v1, v4, v15}, Lw0/S5;->a(Lz1/X;LH0/h;Lz0/n;I)V

    .line 251
    .line 252
    .line 253
    invoke-interface {v4}, Lz0/n;->J()V

    .line 254
    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_9
    const v1, -0x1ebf1046

    .line 258
    .line 259
    .line 260
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v4}, Lz0/n;->J()V

    .line 264
    .line 265
    .line 266
    :goto_4
    if-nez v13, :cond_a

    .line 267
    .line 268
    const v1, -0x1ebe782f

    .line 269
    .line 270
    .line 271
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 272
    .line 273
    .line 274
    :goto_5
    invoke-interface {v4}, Lz0/n;->J()V

    .line 275
    .line 276
    .line 277
    goto :goto_6

    .line 278
    :cond_a
    const v1, 0xf863e30

    .line 279
    .line 280
    .line 281
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 282
    .line 283
    .line 284
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    invoke-virtual {v13, v4, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    goto :goto_5

    .line 292
    :goto_6
    invoke-interface {v4}, Lz0/n;->u()V

    .line 293
    .line 294
    .line 295
    iget-object v1, v0, Lw0/R0;->c:LH0/h;

    .line 296
    .line 297
    if-nez v1, :cond_c

    .line 298
    .line 299
    if-nez v3, :cond_c

    .line 300
    .line 301
    if-eqz v13, :cond_b

    .line 302
    .line 303
    goto :goto_7

    .line 304
    :cond_b
    const v0, -0xeeaf02a

    .line 305
    .line 306
    .line 307
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 308
    .line 309
    .line 310
    invoke-interface {v4}, Lz0/n;->J()V

    .line 311
    .line 312
    .line 313
    goto :goto_8

    .line 314
    :cond_c
    :goto_7
    const v1, -0xeec3300

    .line 315
    .line 316
    .line 317
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 318
    .line 319
    .line 320
    iget-object v0, v0, Lw0/R0;->d:Lw0/F0;

    .line 321
    .line 322
    const/4 v5, 0x0

    .line 323
    const/4 v6, 0x3

    .line 324
    const/4 v1, 0x0

    .line 325
    move-object v2, v1

    .line 326
    const/4 v1, 0x0

    .line 327
    iget-wide v7, v0, Lw0/F0;->x:J

    .line 328
    .line 329
    move-object v0, v2

    .line 330
    move-wide v2, v7

    .line 331
    invoke-static/range {v0 .. v6}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 332
    .line 333
    .line 334
    invoke-interface {v4}, Lz0/n;->J()V

    .line 335
    .line 336
    .line 337
    :goto_8
    invoke-interface {v4}, Lz0/n;->u()V

    .line 338
    .line 339
    .line 340
    goto :goto_9

    .line 341
    :cond_d
    invoke-static {}, LNj/K;->g()V

    .line 342
    .line 343
    .line 344
    throw v12

    .line 345
    :cond_e
    invoke-static {}, LNj/K;->g()V

    .line 346
    .line 347
    .line 348
    throw v12

    .line 349
    :cond_f
    invoke-interface {v4}, Lz0/n;->I()V

    .line 350
    .line 351
    .line 352
    :goto_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 353
    .line 354
    return-object v0
.end method
