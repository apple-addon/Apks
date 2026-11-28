.class public final LCk/t$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LCk/t;->a(LO0/i;ZLQ/k;Loi/l;Loi/a;LCk/c;)LO0/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "LO0/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LCk/t;

.field public final synthetic b:Z

.field public final synthetic c:LQ/k;

.field public final synthetic d:LCk/c;

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LCk/t;ZLQ/k;LCk/c;Loi/l;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LCk/t;",
            "Z",
            "LQ/k;",
            "LCk/c;",
            "Loi/l<",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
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
    iput-object p1, p0, LCk/t$a;->a:LCk/t;

    .line 5
    .line 6
    iput-boolean p2, p0, LCk/t$a;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LCk/t$a;->c:LQ/k;

    .line 9
    .line 10
    iput-object p4, p0, LCk/t$a;->d:LCk/c;

    .line 11
    .line 12
    iput-object p5, p0, LCk/t$a;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, LCk/t$a;->f:Loi/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    move-object/from16 v3, p1

    .line 6
    .line 7
    check-cast v3, LO0/i;

    .line 8
    .line 9
    move-object/from16 v4, p2

    .line 10
    .line 11
    check-cast v4, Lz0/n;

    .line 12
    .line 13
    move-object/from16 v5, p3

    .line 14
    .line 15
    check-cast v5, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    const-string v5, "$this$composed"

    .line 21
    .line 22
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const v5, 0xdcb1d68

    .line 26
    .line 27
    .line 28
    invoke-interface {v4, v5}, Lz0/n;->P(I)V

    .line 29
    .line 30
    .line 31
    const v5, -0x3ccd5523

    .line 32
    .line 33
    .line 34
    invoke-interface {v4, v5}, Lz0/n;->P(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 42
    .line 43
    const-wide/16 v7, 0x0

    .line 44
    .line 45
    if-ne v5, v6, :cond_0

    .line 46
    .line 47
    new-instance v5, LU0/c;

    .line 48
    .line 49
    invoke-direct {v5, v7, v8}, LU0/c;-><init>(J)V

    .line 50
    .line 51
    .line 52
    invoke-static {v5}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    move-object v13, v5

    .line 60
    check-cast v13, Lz0/t0;

    .line 61
    .line 62
    const v5, -0x3ccd4cc2

    .line 63
    .line 64
    .line 65
    invoke-static {v4, v5}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    if-ne v5, v6, :cond_1

    .line 70
    .line 71
    new-instance v5, LO1/l;

    .line 72
    .line 73
    invoke-direct {v5, v7, v8}, LO1/l;-><init>(J)V

    .line 74
    .line 75
    .line 76
    invoke-static {v5}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_1
    move-object v14, v5

    .line 84
    check-cast v14, Lz0/t0;

    .line 85
    .line 86
    invoke-interface {v4}, Lz0/n;->J()V

    .line 87
    .line 88
    .line 89
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    if-ne v5, v6, :cond_2

    .line 94
    .line 95
    sget-object v5, Lz0/V;->a:Lz0/S;

    .line 96
    .line 97
    invoke-interface {v4}, Lz0/n;->p()Lei/e;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    new-instance v7, Lz0/e1;

    .line 102
    .line 103
    invoke-direct {v7, v5}, Lz0/e1;-><init>(Lei/e;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {v4, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    move-object v5, v7

    .line 110
    :cond_2
    move-object v10, v5

    .line 111
    check-cast v10, LNj/G;

    .line 112
    .line 113
    const v5, -0x3ccd3cb0

    .line 114
    .line 115
    .line 116
    invoke-interface {v4, v5}, Lz0/n;->P(I)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    if-ne v5, v6, :cond_3

    .line 124
    .line 125
    new-instance v5, LAa/h;

    .line 126
    .line 127
    const/4 v7, 0x2

    .line 128
    invoke-direct {v5, v13, v7, v14}, LAa/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :cond_3
    check-cast v5, Loi/l;

    .line 135
    .line 136
    invoke-interface {v4}, Lz0/n;->J()V

    .line 137
    .line 138
    .line 139
    invoke-static {v3, v5}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    iget-object v5, v0, LCk/t$a;->a:LCk/t;

    .line 144
    .line 145
    iget-object v7, v5, LCk/t;->a:LCk/K;

    .line 146
    .line 147
    iget-boolean v8, v0, LCk/t$a;->b:Z

    .line 148
    .line 149
    if-eqz v8, :cond_5

    .line 150
    .line 151
    iget-object v8, v5, LCk/t;->b:Ljava/lang/Object;

    .line 152
    .line 153
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    const-string v9, "key"

    .line 157
    .line 158
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    new-instance v9, LCk/E;

    .line 162
    .line 163
    invoke-direct {v9, v8, v1, v7}, LCk/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v9}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    invoke-virtual {v8}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    check-cast v8, Ljava/lang/Boolean;

    .line 175
    .line 176
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 177
    .line 178
    .line 179
    move-result v8

    .line 180
    if-nez v8, :cond_4

    .line 181
    .line 182
    iget-object v8, v5, LCk/t;->a:LCk/K;

    .line 183
    .line 184
    iget-object v8, v8, LCk/K;->l:Lz0/M;

    .line 185
    .line 186
    invoke-virtual {v8}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    check-cast v8, Ljava/lang/Boolean;

    .line 191
    .line 192
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 193
    .line 194
    .line 195
    move-result v8

    .line 196
    if-nez v8, :cond_5

    .line 197
    .line 198
    :cond_4
    move/from16 v19, v2

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :cond_5
    move/from16 v19, v1

    .line 202
    .line 203
    :goto_0
    const v1, -0x3ccd04d1

    .line 204
    .line 205
    .line 206
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 207
    .line 208
    .line 209
    invoke-interface {v4, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-interface {v4, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    or-int/2addr v1, v8

    .line 218
    iget-object v8, v0, LCk/t$a;->e:Loi/l;

    .line 219
    .line 220
    invoke-interface {v4, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    or-int/2addr v1, v8

    .line 225
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v8

    .line 229
    if-nez v1, :cond_6

    .line 230
    .line 231
    if-ne v8, v6, :cond_7

    .line 232
    .line 233
    :cond_6
    new-instance v9, LCk/r;

    .line 234
    .line 235
    iget-object v11, v0, LCk/t$a;->e:Loi/l;

    .line 236
    .line 237
    iget-object v12, v0, LCk/t$a;->a:LCk/t;

    .line 238
    .line 239
    invoke-direct/range {v9 .. v14}, LCk/r;-><init>(LNj/G;Loi/l;LCk/t;Lz0/t0;Lz0/t0;)V

    .line 240
    .line 241
    .line 242
    invoke-interface {v4, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    move-object v8, v9

    .line 246
    :cond_7
    check-cast v8, Loi/l;

    .line 247
    .line 248
    invoke-interface {v4}, Lz0/n;->J()V

    .line 249
    .line 250
    .line 251
    const v1, -0x3cccc360

    .line 252
    .line 253
    .line 254
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 255
    .line 256
    .line 257
    invoke-interface {v4, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    iget-object v9, v0, LCk/t$a;->f:Loi/a;

    .line 262
    .line 263
    invoke-interface {v4, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v10

    .line 267
    or-int/2addr v1, v10

    .line 268
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v10

    .line 272
    if-nez v1, :cond_8

    .line 273
    .line 274
    if-ne v10, v6, :cond_9

    .line 275
    .line 276
    :cond_8
    new-instance v10, LBa/F;

    .line 277
    .line 278
    invoke-direct {v10, v5, v2, v9}, LBa/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    invoke-interface {v4, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    :cond_9
    check-cast v10, Loi/a;

    .line 285
    .line 286
    invoke-interface {v4}, Lz0/n;->J()V

    .line 287
    .line 288
    .line 289
    const v1, -0x3cccb303

    .line 290
    .line 291
    .line 292
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 293
    .line 294
    .line 295
    invoke-interface {v4, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v9

    .line 303
    if-nez v1, :cond_a

    .line 304
    .line 305
    if-ne v9, v6, :cond_b

    .line 306
    .line 307
    :cond_a
    new-instance v9, LAa/k;

    .line 308
    .line 309
    invoke-direct {v9, v5, v2}, LAa/k;-><init>(Ljava/lang/Object;I)V

    .line 310
    .line 311
    .line 312
    invoke-interface {v4, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :cond_b
    check-cast v9, Loi/p;

    .line 316
    .line 317
    invoke-interface {v4}, Lz0/n;->J()V

    .line 318
    .line 319
    .line 320
    const-string v1, "<this>"

    .line 321
    .line 322
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    iget-object v1, v0, LCk/t$a;->d:LCk/c;

    .line 326
    .line 327
    const-string v2, "onDragStarted"

    .line 328
    .line 329
    invoke-static {v8, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    const-string v2, "onDragStopped"

    .line 333
    .line 334
    invoke-static {v10, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    const-string v2, "onDrag"

    .line 338
    .line 339
    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    new-instance v15, LCk/k;

    .line 343
    .line 344
    iget-object v0, v0, LCk/t$a;->c:LQ/k;

    .line 345
    .line 346
    move-object/from16 v17, v0

    .line 347
    .line 348
    move-object/from16 v20, v1

    .line 349
    .line 350
    move-object/from16 v16, v7

    .line 351
    .line 352
    move-object/from16 v21, v8

    .line 353
    .line 354
    move-object/from16 v22, v9

    .line 355
    .line 356
    move-object/from16 v18, v10

    .line 357
    .line 358
    invoke-direct/range {v15 .. v22}, LCk/k;-><init>(Ljava/lang/Object;LQ/k;Loi/a;ZLCk/c;Loi/l;Loi/p;)V

    .line 359
    .line 360
    .line 361
    sget-object v0, Lp1/G0;->a:Lp1/G0$a;

    .line 362
    .line 363
    invoke-static {v3, v0, v15}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-interface {v4}, Lz0/n;->J()V

    .line 368
    .line 369
    .line 370
    return-object v0
.end method
