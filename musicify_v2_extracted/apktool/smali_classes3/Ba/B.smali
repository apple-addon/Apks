.class public final LBa/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/b1;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LBa/C$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lz0/t0;


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/a;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/B;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LBa/B;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, LBa/B;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, LS/b1;

    .line 7
    .line 8
    move-object/from16 v7, p2

    .line 9
    .line 10
    check-cast v7, Lz0/n;

    .line 11
    .line 12
    move-object/from16 v3, p3

    .line 13
    .line 14
    check-cast v3, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const-string v4, "$this$remember"

    .line 21
    .line 22
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    and-int/lit8 v2, v3, 0x11

    .line 26
    .line 27
    const/16 v3, 0x10

    .line 28
    .line 29
    if-ne v2, v3, :cond_1

    .line 30
    .line 31
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :cond_1
    :goto_0
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    sget-object v3, LS/e;->c:LS/e$l;

    .line 46
    .line 47
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 48
    .line 49
    invoke-static {v3, v4, v7, v1}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-interface {v7}, Lz0/n;->m()J

    .line 54
    .line 55
    .line 56
    move-result-wide v4

    .line 57
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-static {v2, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 70
    .line 71
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 75
    .line 76
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    if-eqz v9, :cond_a

    .line 81
    .line 82
    invoke-interface {v7}, Lz0/n;->G()V

    .line 83
    .line 84
    .line 85
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_2

    .line 90
    .line 91
    invoke-interface {v7, v8}, Lz0/n;->H(Loi/a;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    invoke-interface {v7}, Lz0/n;->r()V

    .line 96
    .line 97
    .line 98
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 99
    .line 100
    invoke-static {v3, v8, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 104
    .line 105
    invoke-static {v5, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 113
    .line 114
    invoke-static {v7, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 115
    .line 116
    .line 117
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 118
    .line 119
    invoke-static {v7, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 120
    .line 121
    .line 122
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 123
    .line 124
    invoke-static {v6, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    const v3, 0x716cbbfd

    .line 128
    .line 129
    .line 130
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 131
    .line 132
    .line 133
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 138
    .line 139
    if-ne v3, v9, :cond_3

    .line 140
    .line 141
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 142
    .line 143
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-interface {v7, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    :cond_3
    move-object v10, v3

    .line 151
    check-cast v10, Lz0/t0;

    .line 152
    .line 153
    invoke-interface {v7}, Lz0/n;->J()V

    .line 154
    .line 155
    .line 156
    sget-object v3, LBa/C;->a:LBa/C;

    .line 157
    .line 158
    sget-object v4, LBa/j0;->a:LBa/j0;

    .line 159
    .line 160
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 161
    .line 162
    invoke-interface {v7, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    check-cast v5, Lbc/l;

    .line 167
    .line 168
    iget v5, v5, Lbc/l;->t:F

    .line 169
    .line 170
    invoke-static {v2, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    iget-object v11, v0, LBa/B;->c:Lz0/t0;

    .line 175
    .line 176
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    check-cast v5, LBa/l0;

    .line 181
    .line 182
    invoke-static {v2, v5}, LBa/j0;->d(LO0/i;LBa/l0;)LO0/i;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-interface {v7, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    check-cast v4, Lbc/l;

    .line 191
    .line 192
    iget v4, v4, Lbc/l;->u:F

    .line 193
    .line 194
    new-instance v5, LS/T0;

    .line 195
    .line 196
    invoke-direct {v5, v4, v4, v4, v4}, LS/T0;-><init>(FFFF)V

    .line 197
    .line 198
    .line 199
    const v4, 0x716cf943

    .line 200
    .line 201
    .line 202
    invoke-interface {v7, v4}, Lz0/n;->P(I)V

    .line 203
    .line 204
    .line 205
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    if-ne v4, v9, :cond_4

    .line 210
    .line 211
    new-instance v4, LBa/z;

    .line 212
    .line 213
    invoke-direct {v4, v10, v1}, LBa/z;-><init>(Lz0/t0;I)V

    .line 214
    .line 215
    .line 216
    invoke-interface {v7, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_4
    move-object v6, v4

    .line 220
    check-cast v6, Loi/a;

    .line 221
    .line 222
    invoke-interface {v7}, Lz0/n;->J()V

    .line 223
    .line 224
    .line 225
    const/16 v8, 0xd80

    .line 226
    .line 227
    move-object v4, v2

    .line 228
    invoke-virtual/range {v3 .. v8}, LBa/C;->g(LO0/i;LS/R0;Loi/a;Lz0/n;I)V

    .line 229
    .line 230
    .line 231
    new-instance v6, Ljava/util/ArrayList;

    .line 232
    .line 233
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 234
    .line 235
    .line 236
    const v2, 0x716d1657    # 1.1739993E30f

    .line 237
    .line 238
    .line 239
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 240
    .line 241
    .line 242
    iget-object v2, v0, LBa/B;->a:Ljava/util/List;

    .line 243
    .line 244
    if-nez v2, :cond_5

    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_5
    check-cast v2, Ljava/lang/Iterable;

    .line 248
    .line 249
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    if-eqz v3, :cond_8

    .line 258
    .line 259
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    check-cast v3, LBa/C$d;

    .line 264
    .line 265
    const v4, 0x25059999

    .line 266
    .line 267
    .line 268
    invoke-interface {v7, v4}, Lz0/n;->P(I)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v5

    .line 279
    if-nez v4, :cond_6

    .line 280
    .line 281
    if-ne v5, v9, :cond_7

    .line 282
    .line 283
    :cond_6
    new-instance v5, LBa/A;

    .line 284
    .line 285
    invoke-direct {v5, v3, v1}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 286
    .line 287
    .line 288
    invoke-interface {v7, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    :cond_7
    check-cast v5, Loi/a;

    .line 292
    .line 293
    invoke-interface {v7}, Lz0/n;->J()V

    .line 294
    .line 295
    .line 296
    sget-object v4, Lz0/V;->a:Lz0/S;

    .line 297
    .line 298
    invoke-interface {v7, v5}, Lz0/n;->D(Loi/a;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    goto :goto_2

    .line 305
    :cond_8
    :goto_3
    invoke-interface {v7}, Lz0/n;->J()V

    .line 306
    .line 307
    .line 308
    const v1, 0x716d3dd6

    .line 309
    .line 310
    .line 311
    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    .line 312
    .line 313
    .line 314
    iget-object v0, v0, LBa/B;->b:Loi/a;

    .line 315
    .line 316
    if-eqz v0, :cond_9

    .line 317
    .line 318
    new-instance v12, LBa/C$d;

    .line 319
    .line 320
    const v1, 0x7f1406fa

    .line 321
    .line 322
    .line 323
    invoke-static {v7, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v13

    .line 327
    const v14, 0x7f0805eb

    .line 328
    .line 329
    .line 330
    const/16 v18, 0xc

    .line 331
    .line 332
    const/4 v15, 0x0

    .line 333
    const/16 v16, 0x0

    .line 334
    .line 335
    move-object/from16 v17, v0

    .line 336
    .line 337
    invoke-direct/range {v12 .. v18}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    :cond_9
    invoke-interface {v7}, Lz0/n;->J()V

    .line 344
    .line 345
    .line 346
    sget-object v3, LBa/C;->a:LBa/C;

    .line 347
    .line 348
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    move-object v5, v0

    .line 353
    check-cast v5, LBa/l0;

    .line 354
    .line 355
    const/16 v8, 0xc06

    .line 356
    .line 357
    move-object v4, v10

    .line 358
    invoke-virtual/range {v3 .. v8}, LBa/C;->h(Lz0/t0;LBa/l0;Ljava/util/ArrayList;Lz0/n;I)V

    .line 359
    .line 360
    .line 361
    invoke-interface {v7}, Lz0/n;->u()V

    .line 362
    .line 363
    .line 364
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 365
    .line 366
    return-object v0

    .line 367
    :cond_a
    invoke-static {}, LNj/K;->g()V

    .line 368
    .line 369
    .line 370
    const/4 v0, 0x0

    .line 371
    throw v0
.end method
