.class public final LH/j0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LI/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/E<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Object;"
        }
    .end annotation
.end field

.field public final synthetic d:LH0/h;


# direct methods
.method public constructor <init>(LI/C0;LI/E;Ljava/lang/Object;LH0/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/j0;->a:LI/C0;

    .line 2
    .line 3
    iput-object p2, p0, LH/j0;->b:LI/E;

    .line 4
    .line 5
    iput-object p3, p0, LH/j0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, LH/j0;->d:LH0/h;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p2, p1, 0x3

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v8

    .line 17
    const/4 v0, 0x2

    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq p2, v0, :cond_0

    .line 20
    .line 21
    move p2, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move p2, v7

    .line 24
    :goto_0
    and-int/2addr p1, v1

    .line 25
    invoke-interface {v5, p1, p2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_f

    .line 30
    .line 31
    new-instance p1, LH/g0;

    .line 32
    .line 33
    iget-object p2, p0, LH/j0;->b:LI/E;

    .line 34
    .line 35
    invoke-direct {p1, p2}, LH/g0;-><init>(LI/E;)V

    .line 36
    .line 37
    .line 38
    sget-object v4, LI/i1;->a:LI/T0;

    .line 39
    .line 40
    iget-object v0, p0, LH/j0;->a:LI/C0;

    .line 41
    .line 42
    invoke-virtual {v0}, LI/C0;->f()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 47
    .line 48
    const/4 v10, 0x0

    .line 49
    iget-object v1, v0, LI/C0;->a:LI/b0;

    .line 50
    .line 51
    if-nez p2, :cond_4

    .line 52
    .line 53
    const p2, 0x6355e4b0

    .line 54
    .line 55
    .line 56
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v5, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    if-nez p2, :cond_1

    .line 68
    .line 69
    if-ne v2, v9, :cond_3

    .line 70
    .line 71
    :cond_1
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    if-eqz p2, :cond_2

    .line 76
    .line 77
    invoke-virtual {p2}, LM0/g;->e()Loi/l;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    move-object v2, v10

    .line 83
    :goto_1
    invoke-static {p2}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    :try_start_0
    iget-object v1, v1, LI/b0;->b:Lz0/C0;

    .line 88
    .line 89
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    invoke-static {p2, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v5, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    move-object v2, v1

    .line 100
    :cond_3
    invoke-interface {v5}, Lz0/n;->J()V

    .line 101
    .line 102
    .line 103
    goto :goto_2

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    move-object p0, v0

    .line 106
    invoke-static {p2, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 107
    .line 108
    .line 109
    throw p0

    .line 110
    :cond_4
    const p2, 0x6359c50d

    .line 111
    .line 112
    .line 113
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v5}, Lz0/n;->J()V

    .line 117
    .line 118
    .line 119
    iget-object p2, v1, LI/b0;->b:Lz0/C0;

    .line 120
    .line 121
    invoke-virtual {p2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    :goto_2
    const p2, 0x522f0047

    .line 126
    .line 127
    .line 128
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 129
    .line 130
    .line 131
    iget-object v11, p0, LH/j0;->c:Ljava/lang/Object;

    .line 132
    .line 133
    invoke-static {v2, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    const/4 v2, 0x0

    .line 138
    const/high16 v3, 0x3f800000    # 1.0f

    .line 139
    .line 140
    if-eqz v1, :cond_5

    .line 141
    .line 142
    move v1, v3

    .line 143
    goto :goto_3

    .line 144
    :cond_5
    move v1, v2

    .line 145
    :goto_3
    invoke-interface {v5}, Lz0/n;->J()V

    .line 146
    .line 147
    .line 148
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-interface {v5, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v12

    .line 160
    if-nez v6, :cond_6

    .line 161
    .line 162
    if-ne v12, v9, :cond_7

    .line 163
    .line 164
    :cond_6
    new-instance v6, LH/h0;

    .line 165
    .line 166
    const/4 v12, 0x0

    .line 167
    invoke-direct {v6, v0, v12}, LH/h0;-><init>(Ljava/lang/Object;I)V

    .line 168
    .line 169
    .line 170
    invoke-static {v6}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 171
    .line 172
    .line 173
    move-result-object v12

    .line 174
    invoke-interface {v5, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    :cond_7
    check-cast v12, Lz0/D1;

    .line 178
    .line 179
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 184
    .line 185
    .line 186
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p2

    .line 190
    if-eqz p2, :cond_8

    .line 191
    .line 192
    move v2, v3

    .line 193
    :cond_8
    invoke-interface {v5}, Lz0/n;->J()V

    .line 194
    .line 195
    .line 196
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-interface {v5, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result p2

    .line 204
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    if-nez p2, :cond_9

    .line 209
    .line 210
    if-ne v3, v9, :cond_a

    .line 211
    .line 212
    :cond_9
    new-instance p2, LH/i0;

    .line 213
    .line 214
    invoke-direct {p2, v0}, LH/i0;-><init>(LI/C0;)V

    .line 215
    .line 216
    .line 217
    invoke-static {p2}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-interface {v5, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    :cond_a
    check-cast v3, Lz0/D1;

    .line 225
    .line 226
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    invoke-virtual {p1, p2, v5, v8}, LH/g0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    move-object v3, p1

    .line 235
    check-cast v3, LI/E;

    .line 236
    .line 237
    const/4 v6, 0x0

    .line 238
    invoke-static/range {v0 .. v6}, LI/P0;->c(LI/C0;Ljava/lang/Object;Ljava/lang/Object;LI/E;LI/S0;Lz0/n;I)LI/C0$d;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 243
    .line 244
    invoke-interface {v5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    if-nez v0, :cond_b

    .line 253
    .line 254
    if-ne v1, v9, :cond_c

    .line 255
    .line 256
    :cond_b
    new-instance v1, LH/f0;

    .line 257
    .line 258
    const/4 v0, 0x0

    .line 259
    invoke-direct {v1, p1, v0}, LH/f0;-><init>(Ljava/lang/Object;I)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v5, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    :cond_c
    check-cast v1, Loi/l;

    .line 266
    .line 267
    invoke-static {p2, v1}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    sget-object p2, LO0/c$a;->a:LO0/e;

    .line 272
    .line 273
    invoke-static {p2, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 274
    .line 275
    .line 276
    move-result-object p2

    .line 277
    invoke-interface {v5}, Lz0/n;->m()J

    .line 278
    .line 279
    .line 280
    move-result-wide v0

    .line 281
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-static {p1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 294
    .line 295
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 299
    .line 300
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    if-eqz v3, :cond_e

    .line 305
    .line 306
    invoke-interface {v5}, Lz0/n;->G()V

    .line 307
    .line 308
    .line 309
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 310
    .line 311
    .line 312
    move-result v3

    .line 313
    if-eqz v3, :cond_d

    .line 314
    .line 315
    invoke-interface {v5, v2}, Lz0/n;->H(Loi/a;)V

    .line 316
    .line 317
    .line 318
    goto :goto_4

    .line 319
    :cond_d
    invoke-interface {v5}, Lz0/n;->r()V

    .line 320
    .line 321
    .line 322
    :goto_4
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 323
    .line 324
    invoke-static {p2, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 325
    .line 326
    .line 327
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 328
    .line 329
    invoke-static {v1, p2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 330
    .line 331
    .line 332
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    .line 334
    .line 335
    move-result-object p2

    .line 336
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 337
    .line 338
    invoke-static {v5, p2, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 339
    .line 340
    .line 341
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 342
    .line 343
    invoke-static {v5, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 344
    .line 345
    .line 346
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 347
    .line 348
    invoke-static {p1, p2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 349
    .line 350
    .line 351
    iget-object p0, p0, LH/j0;->d:LH0/h;

    .line 352
    .line 353
    invoke-virtual {p0, v11, v5, v8}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    invoke-interface {v5}, Lz0/n;->u()V

    .line 357
    .line 358
    .line 359
    goto :goto_5

    .line 360
    :cond_e
    invoke-static {}, LNj/K;->g()V

    .line 361
    .line 362
    .line 363
    throw v10

    .line 364
    :cond_f
    invoke-interface {v5}, Lz0/n;->I()V

    .line 365
    .line 366
    .line 367
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 368
    .line 369
    return-object p0
.end method
