.class public final LSb/H2$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/H2;->a(Ljava/util/List;JLoi/l;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/c0;",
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
            "LA7/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LA7/b;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:J


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/l;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LA7/b;",
            ">;",
            "Loi/l<",
            "-",
            "LA7/b;",
            "Lkotlin/Unit;",
            ">;J)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/H2$a;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LSb/H2$a;->b:Loi/l;

    .line 7
    .line 8
    iput-wide p3, p0, LSb/H2$a;->c:J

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
    const/4 v1, 0x1

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, LS/c0;

    .line 7
    .line 8
    move-object/from16 v8, p2

    .line 9
    .line 10
    check-cast v8, Lz0/n;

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
    const-string v4, "$this$FlowRow"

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
    invoke-interface {v8}, Lz0/n;->j()Z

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
    invoke-interface {v8}, Lz0/n;->I()V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_3

    .line 42
    .line 43
    :cond_1
    :goto_0
    iget-object v2, v0, LSb/H2$a;->a:Ljava/util/List;

    .line 44
    .line 45
    check-cast v2, Ljava/lang/Iterable;

    .line 46
    .line 47
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_7

    .line 56
    .line 57
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, LA7/b;

    .line 62
    .line 63
    iget-object v4, v3, LA7/b;->a:Ljava/lang/String;

    .line 64
    .line 65
    const v5, -0x5f40b3e1

    .line 66
    .line 67
    .line 68
    invoke-interface {v8, v5, v4}, Lz0/n;->F(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 72
    .line 73
    const v5, -0x5f40a66e

    .line 74
    .line 75
    .line 76
    invoke-interface {v8, v5}, Lz0/n;->P(I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 84
    .line 85
    if-ne v5, v6, :cond_2

    .line 86
    .line 87
    new-instance v5, LK/D;

    .line 88
    .line 89
    invoke-direct {v5, v1}, LK/D;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v8, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    check-cast v5, Loi/l;

    .line 96
    .line 97
    invoke-interface {v8}, Lz0/n;->J()V

    .line 98
    .line 99
    .line 100
    invoke-static {v4, v1, v5}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 101
    .line 102
    .line 103
    move-result-object v9

    .line 104
    const v4, -0x5f40a191

    .line 105
    .line 106
    .line 107
    invoke-interface {v8, v4}, Lz0/n;->P(I)V

    .line 108
    .line 109
    .line 110
    iget-object v4, v0, LSb/H2$a;->b:Loi/l;

    .line 111
    .line 112
    invoke-interface {v8, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    invoke-interface {v8, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    or-int/2addr v5, v7

    .line 121
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    if-nez v5, :cond_3

    .line 126
    .line 127
    if-ne v7, v6, :cond_4

    .line 128
    .line 129
    :cond_3
    new-instance v7, LSb/G2;

    .line 130
    .line 131
    const/4 v5, 0x0

    .line 132
    invoke-direct {v7, v4, v5, v3}, LSb/G2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v8, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_4
    move-object v13, v7

    .line 139
    check-cast v13, Loi/a;

    .line 140
    .line 141
    invoke-interface {v8}, Lz0/n;->J()V

    .line 142
    .line 143
    .line 144
    const/4 v11, 0x0

    .line 145
    const/16 v14, 0xf

    .line 146
    .line 147
    const/4 v10, 0x0

    .line 148
    const/4 v12, 0x0

    .line 149
    invoke-static/range {v9 .. v14}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 150
    .line 151
    .line 152
    move-result-object v15

    .line 153
    sget v18, LSb/D2;->b:F

    .line 154
    .line 155
    const/16 v16, 0x0

    .line 156
    .line 157
    const/16 v20, 0xb

    .line 158
    .line 159
    const/16 v17, 0x0

    .line 160
    .line 161
    const/16 v19, 0x0

    .line 162
    .line 163
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 168
    .line 169
    sget-object v6, LS/e;->a:LS/e$k;

    .line 170
    .line 171
    sget v6, LSb/D2;->c:F

    .line 172
    .line 173
    invoke-static {v6}, LS/e;->g(F)LS/e$j;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    const/16 v7, 0x36

    .line 178
    .line 179
    invoke-static {v6, v5, v8, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    invoke-interface {v8}, Lz0/n;->m()J

    .line 184
    .line 185
    .line 186
    move-result-wide v6

    .line 187
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 188
    .line 189
    .line 190
    move-result v6

    .line 191
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    invoke-static {v4, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 200
    .line 201
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    .line 203
    .line 204
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 205
    .line 206
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 207
    .line 208
    .line 209
    move-result-object v10

    .line 210
    if-eqz v10, :cond_6

    .line 211
    .line 212
    invoke-interface {v8}, Lz0/n;->G()V

    .line 213
    .line 214
    .line 215
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 216
    .line 217
    .line 218
    move-result v10

    .line 219
    if-eqz v10, :cond_5

    .line 220
    .line 221
    invoke-interface {v8, v9}, Lz0/n;->H(Loi/a;)V

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_5
    invoke-interface {v8}, Lz0/n;->r()V

    .line 226
    .line 227
    .line 228
    :goto_2
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 229
    .line 230
    invoke-static {v5, v9, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 231
    .line 232
    .line 233
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 234
    .line 235
    invoke-static {v7, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 243
    .line 244
    invoke-static {v8, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 245
    .line 246
    .line 247
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 248
    .line 249
    invoke-static {v8, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 250
    .line 251
    .line 252
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 253
    .line 254
    invoke-static {v4, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 255
    .line 256
    .line 257
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 258
    .line 259
    invoke-interface {v8, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    check-cast v4, Lbc/g;

    .line 264
    .line 265
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 266
    .line 267
    invoke-virtual {v4, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 268
    .line 269
    .line 270
    move-result-object v23

    .line 271
    iget-object v3, v3, LA7/b;->b:Ljava/lang/String;

    .line 272
    .line 273
    const/16 v26, 0x0

    .line 274
    .line 275
    const v27, 0x1fffa

    .line 276
    .line 277
    .line 278
    const/4 v4, 0x0

    .line 279
    iget-wide v5, v0, LSb/H2$a;->c:J

    .line 280
    .line 281
    move-object/from16 v24, v8

    .line 282
    .line 283
    const-wide/16 v7, 0x0

    .line 284
    .line 285
    const/4 v9, 0x0

    .line 286
    const/4 v10, 0x0

    .line 287
    const/4 v11, 0x0

    .line 288
    const-wide/16 v12, 0x0

    .line 289
    .line 290
    const/4 v14, 0x0

    .line 291
    const/4 v15, 0x0

    .line 292
    const-wide/16 v16, 0x0

    .line 293
    .line 294
    const/16 v18, 0x0

    .line 295
    .line 296
    const/16 v19, 0x0

    .line 297
    .line 298
    const/16 v20, 0x0

    .line 299
    .line 300
    const/16 v21, 0x0

    .line 301
    .line 302
    const/16 v22, 0x0

    .line 303
    .line 304
    const/16 v25, 0x0

    .line 305
    .line 306
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 307
    .line 308
    .line 309
    move-object/from16 v8, v24

    .line 310
    .line 311
    const v3, 0x7f0804e0

    .line 312
    .line 313
    .line 314
    const/4 v4, 0x6

    .line 315
    invoke-static {v3, v8, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    const/16 v9, 0x38

    .line 320
    .line 321
    const/4 v10, 0x4

    .line 322
    const/4 v4, 0x0

    .line 323
    move-wide v6, v5

    .line 324
    const/4 v5, 0x0

    .line 325
    invoke-static/range {v3 .. v10}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 326
    .line 327
    .line 328
    invoke-interface/range {v24 .. v24}, Lz0/n;->u()V

    .line 329
    .line 330
    .line 331
    invoke-interface/range {v24 .. v24}, Lz0/n;->M()V

    .line 332
    .line 333
    .line 334
    goto/16 :goto_1

    .line 335
    .line 336
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 337
    .line 338
    .line 339
    const/4 v0, 0x0

    .line 340
    throw v0

    .line 341
    :cond_7
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 342
    .line 343
    return-object v0
.end method
