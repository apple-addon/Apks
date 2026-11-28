.class public final Lcom/apple/android/music/library3/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/g1;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LU/d;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v2, p3

    .line 10
    .line 11
    check-cast v2, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const-string v3, "$this$item"

    .line 18
    .line 19
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v0, v2, 0x11

    .line 23
    .line 24
    const/16 v2, 0x10

    .line 25
    .line 26
    if-ne v0, v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 41
    .line 42
    const v2, 0x7f0700e6

    .line 43
    .line 44
    .line 45
    invoke-static {v1, v2}, LE1/M;->f(Lz0/n;I)F

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 50
    .line 51
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Lbc/l;

    .line 56
    .line 57
    iget v3, v3, Lbc/l;->b:F

    .line 58
    .line 59
    invoke-static {v0, v3, v2}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    sget-object v3, LS/e;->c:LS/e$l;

    .line 64
    .line 65
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    invoke-static {v3, v4, v1, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-interface {v1}, Lz0/n;->m()J

    .line 73
    .line 74
    .line 75
    move-result-wide v4

    .line 76
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-static {v2, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 89
    .line 90
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 94
    .line 95
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    if-eqz v7, :cond_3

    .line 100
    .line 101
    invoke-interface {v1}, Lz0/n;->G()V

    .line 102
    .line 103
    .line 104
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-eqz v7, :cond_2

    .line 109
    .line 110
    invoke-interface {v1, v6}, Lz0/n;->H(Loi/a;)V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    invoke-interface {v1}, Lz0/n;->r()V

    .line 115
    .line 116
    .line 117
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 118
    .line 119
    invoke-static {v3, v6, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 123
    .line 124
    invoke-static {v5, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 132
    .line 133
    invoke-static {v1, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 134
    .line 135
    .line 136
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 137
    .line 138
    invoke-static {v1, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 139
    .line 140
    .line 141
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 142
    .line 143
    invoke-static {v2, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 144
    .line 145
    .line 146
    const v2, 0x7f140622

    .line 147
    .line 148
    .line 149
    invoke-static {v1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 154
    .line 155
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    check-cast v4, Lbc/g;

    .line 160
    .line 161
    iget-object v4, v4, Lbc/g;->E:Lg8/a;

    .line 162
    .line 163
    invoke-virtual {v4, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 164
    .line 165
    .line 166
    move-result-object v21

    .line 167
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 168
    .line 169
    invoke-interface {v1, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    check-cast v5, Lbc/a;

    .line 174
    .line 175
    iget-wide v5, v5, Lbc/a;->z:J

    .line 176
    .line 177
    const/16 v24, 0x0

    .line 178
    .line 179
    const v25, 0x1fffa

    .line 180
    .line 181
    .line 182
    move-object/from16 v22, v1

    .line 183
    .line 184
    move-object v1, v2

    .line 185
    const/4 v2, 0x0

    .line 186
    move-object v7, v3

    .line 187
    move-object v8, v4

    .line 188
    move-wide v3, v5

    .line 189
    const-wide/16 v5, 0x0

    .line 190
    .line 191
    move-object v9, v7

    .line 192
    const/4 v7, 0x0

    .line 193
    move-object v10, v8

    .line 194
    const/4 v8, 0x0

    .line 195
    move-object v11, v9

    .line 196
    const/4 v9, 0x0

    .line 197
    move-object v13, v10

    .line 198
    move-object v12, v11

    .line 199
    const-wide/16 v10, 0x0

    .line 200
    .line 201
    move-object v14, v12

    .line 202
    const/4 v12, 0x0

    .line 203
    move-object v15, v13

    .line 204
    const/4 v13, 0x0

    .line 205
    move-object/from16 v16, v14

    .line 206
    .line 207
    move-object/from16 v17, v15

    .line 208
    .line 209
    const-wide/16 v14, 0x0

    .line 210
    .line 211
    move-object/from16 v18, v16

    .line 212
    .line 213
    const/16 v16, 0x0

    .line 214
    .line 215
    move-object/from16 v19, v17

    .line 216
    .line 217
    const/16 v17, 0x0

    .line 218
    .line 219
    move-object/from16 v20, v18

    .line 220
    .line 221
    const/16 v18, 0x0

    .line 222
    .line 223
    move-object/from16 v23, v19

    .line 224
    .line 225
    const/16 v19, 0x0

    .line 226
    .line 227
    move-object/from16 v26, v20

    .line 228
    .line 229
    const/16 v20, 0x0

    .line 230
    .line 231
    move-object/from16 v27, v23

    .line 232
    .line 233
    const/16 v23, 0x0

    .line 234
    .line 235
    move-object/from16 v28, v26

    .line 236
    .line 237
    move-object/from16 v29, v27

    .line 238
    .line 239
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 240
    .line 241
    .line 242
    move-object/from16 v1, v22

    .line 243
    .line 244
    const/4 v2, 0x6

    .line 245
    int-to-float v2, v2

    .line 246
    invoke-static {v0, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-static {v0, v1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 251
    .line 252
    .line 253
    move-object/from16 v12, v28

    .line 254
    .line 255
    invoke-interface {v1, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    check-cast v0, Lbc/g;

    .line 260
    .line 261
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 262
    .line 263
    invoke-virtual {v0, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 264
    .line 265
    .line 266
    move-result-object v21

    .line 267
    move-object/from16 v13, v29

    .line 268
    .line 269
    invoke-interface {v1, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Lbc/a;

    .line 274
    .line 275
    iget-wide v3, v0, Lbc/a;->z:J

    .line 276
    .line 277
    const/16 v24, 0x0

    .line 278
    .line 279
    const v25, 0x1fffa

    .line 280
    .line 281
    .line 282
    move-object/from16 v0, p0

    .line 283
    .line 284
    iget-object v0, v0, Lcom/apple/android/music/library3/g1;->a:Ljava/lang/String;

    .line 285
    .line 286
    const/4 v2, 0x0

    .line 287
    const-wide/16 v5, 0x0

    .line 288
    .line 289
    const/4 v7, 0x0

    .line 290
    const/4 v8, 0x0

    .line 291
    const/4 v9, 0x0

    .line 292
    const-wide/16 v10, 0x0

    .line 293
    .line 294
    const/4 v12, 0x0

    .line 295
    const/4 v13, 0x0

    .line 296
    const-wide/16 v14, 0x0

    .line 297
    .line 298
    const/16 v16, 0x0

    .line 299
    .line 300
    const/16 v17, 0x0

    .line 301
    .line 302
    const/16 v18, 0x0

    .line 303
    .line 304
    const/16 v19, 0x0

    .line 305
    .line 306
    const/16 v20, 0x0

    .line 307
    .line 308
    const/16 v23, 0x0

    .line 309
    .line 310
    move-object/from16 v22, v1

    .line 311
    .line 312
    move-object v1, v0

    .line 313
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 314
    .line 315
    .line 316
    invoke-interface/range {v22 .. v22}, Lz0/n;->u()V

    .line 317
    .line 318
    .line 319
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 320
    .line 321
    return-object v0

    .line 322
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 323
    .line 324
    .line 325
    const/4 v0, 0x0

    .line 326
    throw v0
.end method
