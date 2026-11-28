.class public final Lcom/apple/android/music/player2/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:[Lcom/apple/android/music/player2/m;

.field public final synthetic b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lcom/apple/android/music/player2/l0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>([Lcom/apple/android/music/player2/m;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/apple/android/music/player2/m;",
            "Loi/p<",
            "-",
            "Lcom/apple/android/music/player2/l0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/w;->a:[Lcom/apple/android/music/player2/m;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/w;->b:Loi/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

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
    move-object/from16 v8, p3

    .line 16
    .line 17
    check-cast v8, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v3, p4

    .line 20
    .line 21
    check-cast v3, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const-string v4, "$this$items"

    .line 28
    .line 29
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    and-int/lit8 v1, v3, 0x30

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    invoke-interface {v8, v2}, Lz0/n;->e(I)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    const/16 v1, 0x20

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/16 v1, 0x10

    .line 46
    .line 47
    :goto_0
    or-int/2addr v3, v1

    .line 48
    :cond_1
    and-int/lit16 v1, v3, 0x91

    .line 49
    .line 50
    const/16 v3, 0x90

    .line 51
    .line 52
    if-ne v1, v3, :cond_3

    .line 53
    .line 54
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-interface {v8}, Lz0/n;->I()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_3
    :goto_1
    iget-object v1, v0, Lcom/apple/android/music/player2/w;->a:[Lcom/apple/android/music/player2/m;

    .line 67
    .line 68
    aget-object v1, v1, v2

    .line 69
    .line 70
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 71
    .line 72
    const/high16 v3, 0x3f800000    # 1.0f

    .line 73
    .line 74
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    const v2, 0x63c53660

    .line 79
    .line 80
    .line 81
    invoke-interface {v8, v2}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, v0, Lcom/apple/android/music/player2/w;->b:Loi/p;

    .line 85
    .line 86
    invoke-interface {v8, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-interface {v8, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    or-int/2addr v2, v3

    .line 95
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    if-nez v2, :cond_4

    .line 100
    .line 101
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 102
    .line 103
    if-ne v3, v2, :cond_5

    .line 104
    .line 105
    :cond_4
    new-instance v3, LL1/i;

    .line 106
    .line 107
    const/4 v2, 0x3

    .line 108
    invoke-direct {v3, v0, v2, v1}, LL1/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v8, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_5
    move-object v13, v3

    .line 115
    check-cast v13, Loi/a;

    .line 116
    .line 117
    invoke-interface {v8}, Lz0/n;->J()V

    .line 118
    .line 119
    .line 120
    const/4 v11, 0x0

    .line 121
    const/16 v14, 0xf

    .line 122
    .line 123
    const/4 v10, 0x0

    .line 124
    const/4 v12, 0x0

    .line 125
    invoke-static/range {v9 .. v14}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    sget-object v2, LS/e;->g:LS/e$h;

    .line 130
    .line 131
    sget-object v3, LO0/c$a;->k:LO0/e$b;

    .line 132
    .line 133
    const/16 v4, 0x36

    .line 134
    .line 135
    invoke-static {v2, v3, v8, v4}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-interface {v8}, Lz0/n;->m()J

    .line 140
    .line 141
    .line 142
    move-result-wide v3

    .line 143
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    invoke-static {v0, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 156
    .line 157
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 161
    .line 162
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    if-eqz v6, :cond_7

    .line 167
    .line 168
    invoke-interface {v8}, Lz0/n;->G()V

    .line 169
    .line 170
    .line 171
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-eqz v6, :cond_6

    .line 176
    .line 177
    invoke-interface {v8, v5}, Lz0/n;->H(Loi/a;)V

    .line 178
    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_6
    invoke-interface {v8}, Lz0/n;->r()V

    .line 182
    .line 183
    .line 184
    :goto_2
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 185
    .line 186
    invoke-static {v2, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 187
    .line 188
    .line 189
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 190
    .line 191
    invoke-static {v4, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 192
    .line 193
    .line 194
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 199
    .line 200
    invoke-static {v8, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 201
    .line 202
    .line 203
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 204
    .line 205
    invoke-static {v8, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 206
    .line 207
    .line 208
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 209
    .line 210
    invoke-static {v0, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1}, Lcom/apple/android/music/player2/m;->getTitle()I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    invoke-static {v8, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 222
    .line 223
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    check-cast v0, Lbc/g;

    .line 228
    .line 229
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 230
    .line 231
    invoke-virtual {v0, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 232
    .line 233
    .line 234
    move-result-object v23

    .line 235
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 236
    .line 237
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    check-cast v2, Lbc/a;

    .line 242
    .line 243
    iget-wide v5, v2, Lbc/a;->z:J

    .line 244
    .line 245
    const/16 v26, 0x0

    .line 246
    .line 247
    const v27, 0x1fffa

    .line 248
    .line 249
    .line 250
    const/4 v4, 0x0

    .line 251
    move-object/from16 v24, v8

    .line 252
    .line 253
    const-wide/16 v7, 0x0

    .line 254
    .line 255
    const/4 v9, 0x0

    .line 256
    const/4 v10, 0x0

    .line 257
    const/4 v11, 0x0

    .line 258
    const-wide/16 v12, 0x0

    .line 259
    .line 260
    const/4 v14, 0x0

    .line 261
    const/4 v15, 0x0

    .line 262
    const-wide/16 v16, 0x0

    .line 263
    .line 264
    const/16 v18, 0x0

    .line 265
    .line 266
    const/16 v19, 0x0

    .line 267
    .line 268
    const/16 v20, 0x0

    .line 269
    .line 270
    const/16 v21, 0x0

    .line 271
    .line 272
    const/16 v22, 0x0

    .line 273
    .line 274
    const/16 v25, 0x0

    .line 275
    .line 276
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 277
    .line 278
    .line 279
    move-object/from16 v8, v24

    .line 280
    .line 281
    invoke-virtual {v1}, Lcom/apple/android/music/player2/m;->e()I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    const/4 v3, 0x6

    .line 286
    invoke-static {v2, v8, v3}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-virtual {v1}, Lcom/apple/android/music/player2/m;->getTitle()I

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    invoke-static {v8, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    check-cast v0, Lbc/a;

    .line 303
    .line 304
    iget-wide v6, v0, Lbc/a;->z:J

    .line 305
    .line 306
    const/4 v5, 0x0

    .line 307
    const/4 v9, 0x0

    .line 308
    const/4 v10, 0x4

    .line 309
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 310
    .line 311
    .line 312
    move-object/from16 v24, v8

    .line 313
    .line 314
    invoke-interface/range {v24 .. v24}, Lz0/n;->u()V

    .line 315
    .line 316
    .line 317
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 318
    .line 319
    return-object v0

    .line 320
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 321
    .line 322
    .line 323
    const/4 v0, 0x0

    .line 324
    throw v0
.end method
