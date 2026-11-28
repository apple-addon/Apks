.class public final Lcom/apple/android/music/ui/modal/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/r0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/r0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/r0;->c:Loi/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v9, p2

    .line 8
    .line 9
    check-cast v9, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$Card"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v9}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    sget v2, Lcom/apple/android/music/ui/modal/t0;->b:F

    .line 45
    .line 46
    invoke-static {v1, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const/high16 v3, 0x3f800000    # 1.0f

    .line 51
    .line 52
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    sget-object v3, LS/e;->c:LS/e$l;

    .line 57
    .line 58
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    invoke-static {v3, v4, v9, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-interface {v9}, Lz0/n;->m()J

    .line 66
    .line 67
    .line 68
    move-result-wide v4

    .line 69
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-static {v2, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 82
    .line 83
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 87
    .line 88
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    if-eqz v7, :cond_5

    .line 93
    .line 94
    invoke-interface {v9}, Lz0/n;->G()V

    .line 95
    .line 96
    .line 97
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-eqz v7, :cond_2

    .line 102
    .line 103
    invoke-interface {v9, v6}, Lz0/n;->H(Loi/a;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_2
    invoke-interface {v9}, Lz0/n;->r()V

    .line 108
    .line 109
    .line 110
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 111
    .line 112
    invoke-static {v3, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 116
    .line 117
    invoke-static {v5, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 125
    .line 126
    invoke-static {v9, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 127
    .line 128
    .line 129
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 130
    .line 131
    invoke-static {v9, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 132
    .line 133
    .line 134
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 135
    .line 136
    invoke-static {v2, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    const v2, 0x2fbbeac3

    .line 140
    .line 141
    .line 142
    invoke-interface {v9, v2}, Lz0/n;->P(I)V

    .line 143
    .line 144
    .line 145
    const/4 v2, 0x5

    .line 146
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/r0;->a:Ljava/lang/String;

    .line 147
    .line 148
    if-eqz v3, :cond_3

    .line 149
    .line 150
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 151
    .line 152
    invoke-interface {v9, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    check-cast v4, Lbc/g;

    .line 157
    .line 158
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 159
    .line 160
    invoke-virtual {v4, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 161
    .line 162
    .line 163
    move-result-object v22

    .line 164
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 165
    .line 166
    invoke-interface {v9, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    check-cast v4, Lbc/a;

    .line 171
    .line 172
    iget-wide v4, v4, Lbc/a;->z:J

    .line 173
    .line 174
    new-instance v14, LK1/h;

    .line 175
    .line 176
    invoke-direct {v14, v2}, LK1/h;-><init>(I)V

    .line 177
    .line 178
    .line 179
    const/16 v25, 0x0

    .line 180
    .line 181
    const v26, 0x1fbfa

    .line 182
    .line 183
    .line 184
    move v6, v2

    .line 185
    move-object v2, v3

    .line 186
    const/4 v3, 0x0

    .line 187
    move v8, v6

    .line 188
    const-wide/16 v6, 0x0

    .line 189
    .line 190
    move v10, v8

    .line 191
    const/4 v8, 0x0

    .line 192
    move-object/from16 v23, v9

    .line 193
    .line 194
    const/4 v9, 0x0

    .line 195
    move v11, v10

    .line 196
    const/4 v10, 0x0

    .line 197
    move v13, v11

    .line 198
    const-wide/16 v11, 0x0

    .line 199
    .line 200
    move v15, v13

    .line 201
    const/4 v13, 0x0

    .line 202
    move/from16 v17, v15

    .line 203
    .line 204
    const-wide/16 v15, 0x0

    .line 205
    .line 206
    move/from16 v18, v17

    .line 207
    .line 208
    const/16 v17, 0x0

    .line 209
    .line 210
    move/from16 v19, v18

    .line 211
    .line 212
    const/16 v18, 0x0

    .line 213
    .line 214
    move/from16 v20, v19

    .line 215
    .line 216
    const/16 v19, 0x0

    .line 217
    .line 218
    move/from16 v21, v20

    .line 219
    .line 220
    const/16 v20, 0x0

    .line 221
    .line 222
    move/from16 v24, v21

    .line 223
    .line 224
    const/16 v21, 0x0

    .line 225
    .line 226
    move/from16 v27, v24

    .line 227
    .line 228
    const/16 v24, 0x0

    .line 229
    .line 230
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 231
    .line 232
    .line 233
    move-object/from16 v9, v23

    .line 234
    .line 235
    :cond_3
    invoke-interface {v9}, Lz0/n;->J()V

    .line 236
    .line 237
    .line 238
    const v2, 0x2fbc1685

    .line 239
    .line 240
    .line 241
    invoke-interface {v9, v2}, Lz0/n;->P(I)V

    .line 242
    .line 243
    .line 244
    iget-object v2, v0, Lcom/apple/android/music/ui/modal/r0;->b:Ljava/lang/String;

    .line 245
    .line 246
    if-eqz v2, :cond_4

    .line 247
    .line 248
    sget v3, Lcom/apple/android/music/ui/modal/t0;->a:F

    .line 249
    .line 250
    const/4 v4, 0x0

    .line 251
    const/4 v5, 0x1

    .line 252
    invoke-static {v1, v4, v3, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 257
    .line 258
    invoke-interface {v9, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    check-cast v1, Lbc/g;

    .line 263
    .line 264
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 265
    .line 266
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 267
    .line 268
    .line 269
    move-result-object v22

    .line 270
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 271
    .line 272
    invoke-interface {v9, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    check-cast v1, Lbc/a;

    .line 277
    .line 278
    iget-wide v4, v1, Lbc/a;->z:J

    .line 279
    .line 280
    new-instance v14, LK1/h;

    .line 281
    .line 282
    const/4 v6, 0x5

    .line 283
    invoke-direct {v14, v6}, LK1/h;-><init>(I)V

    .line 284
    .line 285
    .line 286
    const/16 v25, 0x0

    .line 287
    .line 288
    const v26, 0x1fbf8

    .line 289
    .line 290
    .line 291
    const-wide/16 v6, 0x0

    .line 292
    .line 293
    const/4 v8, 0x0

    .line 294
    move-object/from16 v23, v9

    .line 295
    .line 296
    const/4 v9, 0x0

    .line 297
    const/4 v10, 0x0

    .line 298
    const-wide/16 v11, 0x0

    .line 299
    .line 300
    const/4 v13, 0x0

    .line 301
    const-wide/16 v15, 0x0

    .line 302
    .line 303
    const/16 v17, 0x0

    .line 304
    .line 305
    const/16 v18, 0x0

    .line 306
    .line 307
    const/16 v19, 0x0

    .line 308
    .line 309
    const/16 v20, 0x0

    .line 310
    .line 311
    const/16 v21, 0x0

    .line 312
    .line 313
    const/16 v24, 0x30

    .line 314
    .line 315
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 316
    .line 317
    .line 318
    goto :goto_2

    .line 319
    :cond_4
    move-object/from16 v23, v9

    .line 320
    .line 321
    :goto_2
    invoke-interface/range {v23 .. v23}, Lz0/n;->J()V

    .line 322
    .line 323
    .line 324
    sget-object v1, LO0/c$a;->o:LO0/e$a;

    .line 325
    .line 326
    new-instance v3, LS/e0;

    .line 327
    .line 328
    invoke-direct {v3, v1}, LS/e0;-><init>(LO0/e$a;)V

    .line 329
    .line 330
    .line 331
    sget-object v8, Lcom/apple/android/music/ui/modal/P;->a:LH0/h;

    .line 332
    .line 333
    const/high16 v10, 0x30000000

    .line 334
    .line 335
    const/16 v11, 0x1fc

    .line 336
    .line 337
    iget-object v2, v0, Lcom/apple/android/music/ui/modal/r0;->c:Loi/a;

    .line 338
    .line 339
    const/4 v4, 0x0

    .line 340
    const/4 v5, 0x0

    .line 341
    const/4 v6, 0x0

    .line 342
    const/4 v7, 0x0

    .line 343
    move-object/from16 v9, v23

    .line 344
    .line 345
    invoke-static/range {v2 .. v11}, Lw0/L;->c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V

    .line 346
    .line 347
    .line 348
    invoke-interface/range {v23 .. v23}, Lz0/n;->u()V

    .line 349
    .line 350
    .line 351
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 352
    .line 353
    return-object v0

    .line 354
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 355
    .line 356
    .line 357
    const/4 v0, 0x0

    .line 358
    throw v0
.end method
