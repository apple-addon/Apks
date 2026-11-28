.class public final LBa/T;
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LBa/C$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Ljava/util/List;Landroid/content/Context;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LBa/C$d;",
            ">;",
            "Landroid/content/Context;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/T;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LBa/T;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-boolean p3, p0, LBa/T;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    check-cast p1, LS/A;

    .line 3
    .line 4
    move-object v8, p2

    .line 5
    check-cast v8, Lz0/n;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    const-string p3, "$this$AppleMaterialDropdownMenu"

    .line 14
    .line 15
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    and-int/lit8 p1, p2, 0x11

    .line 19
    .line 20
    const/16 p2, 0x10

    .line 21
    .line 22
    if-ne p1, p2, :cond_1

    .line 23
    .line 24
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-interface {v8}, Lz0/n;->I()V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_4

    .line 35
    .line 36
    :cond_1
    :goto_0
    const p1, 0x2da7fa8f

    .line 37
    .line 38
    .line 39
    invoke-interface {v8, p1}, Lz0/n;->P(I)V

    .line 40
    .line 41
    .line 42
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 43
    .line 44
    iget-object p2, p0, LBa/T;->a:Ljava/util/List;

    .line 45
    .line 46
    if-nez p2, :cond_2

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    move-object p3, p2

    .line 50
    check-cast p3, Ljava/lang/Iterable;

    .line 51
    .line 52
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, LBa/C$d;

    .line 67
    .line 68
    new-instance v2, LBa/Q;

    .line 69
    .line 70
    invoke-direct {v2, v1}, LBa/Q;-><init>(LBa/C$d;)V

    .line 71
    .line 72
    .line 73
    const v3, 0x1adb389e

    .line 74
    .line 75
    .line 76
    const/4 v4, 0x1

    .line 77
    invoke-static {v3, v4, v2, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    const v3, -0x7687d684    # -2.987142E-33f

    .line 82
    .line 83
    .line 84
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v8, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    if-nez v3, :cond_3

    .line 96
    .line 97
    if-ne v5, p1, :cond_4

    .line 98
    .line 99
    :cond_3
    new-instance v5, LBa/M;

    .line 100
    .line 101
    invoke-direct {v5, v1, v0}, LBa/M;-><init>(Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v8, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_4
    check-cast v5, Loi/a;

    .line 108
    .line 109
    invoke-interface {v8}, Lz0/n;->J()V

    .line 110
    .line 111
    .line 112
    new-instance v3, LBa/S;

    .line 113
    .line 114
    invoke-direct {v3, v1}, LBa/S;-><init>(LBa/C$d;)V

    .line 115
    .line 116
    .line 117
    const v1, 0x61f1a461

    .line 118
    .line 119
    .line 120
    invoke-static {v1, v4, v3, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    const/16 v9, 0xc06

    .line 125
    .line 126
    const/16 v10, 0x1f4

    .line 127
    .line 128
    const/4 v3, 0x0

    .line 129
    move-object v1, v2

    .line 130
    move-object v2, v5

    .line 131
    const/4 v5, 0x0

    .line 132
    const/4 v6, 0x0

    .line 133
    const/4 v7, 0x0

    .line 134
    invoke-static/range {v1 .. v10}, Lw0/r;->b(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;Lz0/n;II)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_5
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    :goto_2
    invoke-interface {v8}, Lz0/n;->J()V

    .line 141
    .line 142
    .line 143
    const p3, 0x2da85bac

    .line 144
    .line 145
    .line 146
    invoke-interface {v8, p3}, Lz0/n;->P(I)V

    .line 147
    .line 148
    .line 149
    check-cast p2, Ljava/util/Collection;

    .line 150
    .line 151
    if-eqz p2, :cond_7

    .line 152
    .line 153
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 154
    .line 155
    .line 156
    move-result p2

    .line 157
    if-eqz p2, :cond_6

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_6
    const-wide/high16 p2, 0x3fe0000000000000L    # 0.5

    .line 161
    .line 162
    double-to-float v2, p2

    .line 163
    const/16 v6, 0x30

    .line 164
    .line 165
    const/4 v7, 0x5

    .line 166
    const/4 v1, 0x0

    .line 167
    const-wide/16 v3, 0x0

    .line 168
    .line 169
    move-object v5, v8

    .line 170
    invoke-static/range {v1 .. v7}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 171
    .line 172
    .line 173
    :cond_7
    :goto_3
    invoke-interface {v8}, Lz0/n;->J()V

    .line 174
    .line 175
    .line 176
    sget-object v1, LBa/V;->a:LH0/h;

    .line 177
    .line 178
    const p2, 0x2da8975a

    .line 179
    .line 180
    .line 181
    invoke-interface {v8, p2}, Lz0/n;->P(I)V

    .line 182
    .line 183
    .line 184
    iget-object p2, p0, LBa/T;->b:Landroid/content/Context;

    .line 185
    .line 186
    invoke-interface {v8, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p3

    .line 190
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    if-nez p3, :cond_8

    .line 195
    .line 196
    if-ne v2, p1, :cond_9

    .line 197
    .line 198
    :cond_8
    new-instance v2, LBa/N;

    .line 199
    .line 200
    invoke-direct {v2, p2, v0}, LBa/N;-><init>(Ljava/lang/Object;I)V

    .line 201
    .line 202
    .line 203
    invoke-interface {v8, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    :cond_9
    check-cast v2, Loi/a;

    .line 207
    .line 208
    invoke-interface {v8}, Lz0/n;->J()V

    .line 209
    .line 210
    .line 211
    const/4 v9, 0x6

    .line 212
    const/16 v10, 0x1fc

    .line 213
    .line 214
    const/4 v3, 0x0

    .line 215
    const/4 v4, 0x0

    .line 216
    const/4 v5, 0x0

    .line 217
    const/4 v6, 0x0

    .line 218
    const/4 v7, 0x0

    .line 219
    invoke-static/range {v1 .. v10}, Lw0/r;->b(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;Lz0/n;II)V

    .line 220
    .line 221
    .line 222
    const p3, 0x2da8b817

    .line 223
    .line 224
    .line 225
    invoke-interface {v8, p3}, Lz0/n;->P(I)V

    .line 226
    .line 227
    .line 228
    iget-boolean p0, p0, LBa/T;->c:Z

    .line 229
    .line 230
    if-eqz p0, :cond_c

    .line 231
    .line 232
    sget-object v1, LBa/V;->b:LH0/h;

    .line 233
    .line 234
    const p0, 0x2da8ebea

    .line 235
    .line 236
    .line 237
    invoke-interface {v8, p0}, Lz0/n;->P(I)V

    .line 238
    .line 239
    .line 240
    invoke-interface {v8, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object p3

    .line 248
    if-nez p0, :cond_a

    .line 249
    .line 250
    if-ne p3, p1, :cond_b

    .line 251
    .line 252
    :cond_a
    new-instance p3, LBa/O;

    .line 253
    .line 254
    invoke-direct {p3, p2, v0}, LBa/O;-><init>(Ljava/lang/Object;I)V

    .line 255
    .line 256
    .line 257
    invoke-interface {v8, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    :cond_b
    move-object v2, p3

    .line 261
    check-cast v2, Loi/a;

    .line 262
    .line 263
    invoke-interface {v8}, Lz0/n;->J()V

    .line 264
    .line 265
    .line 266
    const/4 v9, 0x6

    .line 267
    const/16 v10, 0x1fc

    .line 268
    .line 269
    const/4 v3, 0x0

    .line 270
    const/4 v4, 0x0

    .line 271
    const/4 v5, 0x0

    .line 272
    const/4 v6, 0x0

    .line 273
    const/4 v7, 0x0

    .line 274
    invoke-static/range {v1 .. v10}, Lw0/r;->b(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;Lz0/n;II)V

    .line 275
    .line 276
    .line 277
    :cond_c
    invoke-interface {v8}, Lz0/n;->J()V

    .line 278
    .line 279
    .line 280
    const p0, 0x7f050006

    .line 281
    .line 282
    .line 283
    invoke-static {v8, p0}, LE1/M;->e(Lz0/n;I)Z

    .line 284
    .line 285
    .line 286
    move-result p0

    .line 287
    if-eqz p0, :cond_f

    .line 288
    .line 289
    sget-object v1, LBa/V;->c:LH0/h;

    .line 290
    .line 291
    const p0, 0x2da93991

    .line 292
    .line 293
    .line 294
    invoke-interface {v8, p0}, Lz0/n;->P(I)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v8, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    move-result p0

    .line 301
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object p3

    .line 305
    if-nez p0, :cond_d

    .line 306
    .line 307
    if-ne p3, p1, :cond_e

    .line 308
    .line 309
    :cond_d
    new-instance p3, LBa/P;

    .line 310
    .line 311
    invoke-direct {p3, p2, v0}, LBa/P;-><init>(Ljava/lang/Object;I)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v8, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    :cond_e
    move-object v2, p3

    .line 318
    check-cast v2, Loi/a;

    .line 319
    .line 320
    invoke-interface {v8}, Lz0/n;->J()V

    .line 321
    .line 322
    .line 323
    const/4 v9, 0x6

    .line 324
    const/16 v10, 0x1fc

    .line 325
    .line 326
    const/4 v3, 0x0

    .line 327
    const/4 v4, 0x0

    .line 328
    const/4 v5, 0x0

    .line 329
    const/4 v6, 0x0

    .line 330
    const/4 v7, 0x0

    .line 331
    invoke-static/range {v1 .. v10}, Lw0/r;->b(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;Lz0/n;II)V

    .line 332
    .line 333
    .line 334
    :cond_f
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 335
    .line 336
    return-object p0
.end method
