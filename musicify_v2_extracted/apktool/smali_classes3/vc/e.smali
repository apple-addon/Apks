.class public final Lvc/e;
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
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lvc/e;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p1, p0, Lvc/e;->b:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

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
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, Lvc/q;->c:Lvc/q;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget-object v1, Lvc/q;->d:LO2/e$a;

    .line 38
    .line 39
    const v2, 0x4f828278    # 4.379177E9f

    .line 40
    .line 41
    .line 42
    invoke-interface {v4, v2}, Lz0/n;->z(I)V

    .line 43
    .line 44
    .line 45
    const v2, -0x1fdef903

    .line 46
    .line 47
    .line 48
    invoke-interface {v4, v2}, Lz0/n;->z(I)V

    .line 49
    .line 50
    .line 51
    sget-object v2, LX2/j;->c:Lz0/T;

    .line 52
    .line 53
    invoke-interface {v4, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-eqz v2, :cond_f

    .line 58
    .line 59
    check-cast v2, LO2/e;

    .line 60
    .line 61
    invoke-interface {v4}, Lz0/n;->N()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-interface {v4}, Lz0/n;->N()V

    .line 69
    .line 70
    .line 71
    check-cast v1, Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v1}, Lx9/a2;->a(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-nez v1, :cond_2

    .line 78
    .line 79
    iget-object v1, v0, Lvc/e;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    :cond_2
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 82
    .line 83
    const/4 v3, 0x0

    .line 84
    if-eqz v2, :cond_3

    .line 85
    .line 86
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    move-object v1, v3

    .line 90
    :goto_1
    if-eqz v1, :cond_4

    .line 91
    .line 92
    invoke-static {v1}, Lvc/q;->j(Lcom/apple/android/music/mediaapi/models/Recommendation;)Ljava/util/ArrayList;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    if-nez v2, :cond_5

    .line 97
    .line 98
    :cond_4
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 99
    .line 100
    :cond_5
    sget-object v5, Lmc/O;->a:Lmc/O;

    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object v5, Lmc/O;->k:LQj/l0;

    .line 106
    .line 107
    invoke-static {v5, v4}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    check-cast v2, Ljava/lang/Iterable;

    .line 112
    .line 113
    instance-of v6, v2, Ljava/util/Collection;

    .line 114
    .line 115
    const/4 v7, 0x0

    .line 116
    if-eqz v6, :cond_6

    .line 117
    .line 118
    move-object v6, v2

    .line 119
    check-cast v6, Ljava/util/Collection;

    .line 120
    .line 121
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-eqz v6, :cond_6

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_6
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    :cond_7
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result v8

    .line 136
    if-eqz v8, :cond_8

    .line 137
    .line 138
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    check-cast v8, Lmc/I;

    .line 143
    .line 144
    iget-object v8, v8, Lmc/I;->a:Ljava/lang/String;

    .line 145
    .line 146
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    check-cast v9, Lmc/O$d;

    .line 151
    .line 152
    iget-object v9, v9, Lmc/O$d;->c:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v8

    .line 158
    if-eqz v8, :cond_7

    .line 159
    .line 160
    const/4 v7, 0x1

    .line 161
    :cond_8
    :goto_2
    if-eqz v1, :cond_9

    .line 162
    .line 163
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    if-nez v6, :cond_a

    .line 168
    .line 169
    :cond_9
    const-string v6, ""

    .line 170
    .line 171
    :cond_a
    if-eqz v1, :cond_c

    .line 172
    .line 173
    const v0, -0x70f94035

    .line 174
    .line 175
    .line 176
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 177
    .line 178
    .line 179
    new-instance v0, Ljava/util/ArrayList;

    .line 180
    .line 181
    const/16 v1, 0xa

    .line 182
    .line 183
    invoke-static {v2, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 188
    .line 189
    .line 190
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    if-eqz v2, :cond_b

    .line 199
    .line 200
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    check-cast v2, Lmc/I;

    .line 205
    .line 206
    iget-object v3, v2, Lmc/I;->a:Ljava/lang/String;

    .line 207
    .line 208
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v8

    .line 212
    check-cast v8, Lmc/O$d;

    .line 213
    .line 214
    iget-object v8, v8, Lmc/O$d;->c:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v14

    .line 220
    iget-object v10, v2, Lmc/I;->a:Ljava/lang/String;

    .line 221
    .line 222
    iget-object v13, v2, Lmc/I;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 223
    .line 224
    new-instance v9, Lmc/I;

    .line 225
    .line 226
    iget-object v3, v2, Lmc/I;->h:Ljava/lang/String;

    .line 227
    .line 228
    iget-object v8, v2, Lmc/I;->i:Ljava/lang/String;

    .line 229
    .line 230
    iget-object v11, v2, Lmc/I;->b:Ljava/lang/String;

    .line 231
    .line 232
    iget-object v12, v2, Lmc/I;->c:Ljava/lang/String;

    .line 233
    .line 234
    iget-boolean v15, v2, Lmc/I;->f:Z

    .line 235
    .line 236
    iget-object v2, v2, Lmc/I;->g:Ljava/lang/String;

    .line 237
    .line 238
    move-object/from16 v16, v2

    .line 239
    .line 240
    move-object/from16 v17, v3

    .line 241
    .line 242
    move-object/from16 v18, v8

    .line 243
    .line 244
    invoke-direct/range {v9 .. v18}, Lmc/I;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_b
    const/4 v3, 0x0

    .line 252
    const/4 v5, 0x0

    .line 253
    move-object v1, v6

    .line 254
    const/16 v6, 0x8

    .line 255
    .line 256
    move-object v2, v0

    .line 257
    move v0, v7

    .line 258
    invoke-static/range {v0 .. v6}, Lvc/k;->b(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 259
    .line 260
    .line 261
    invoke-interface {v4}, Lz0/n;->J()V

    .line 262
    .line 263
    .line 264
    goto :goto_5

    .line 265
    :cond_c
    const v1, -0x70f3ed4c

    .line 266
    .line 267
    .line 268
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 269
    .line 270
    .line 271
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    iget-object v0, v0, Lvc/e;->b:Landroid/content/Context;

    .line 279
    .line 280
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 285
    .line 286
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    sget-object v2, LQb/a;->a:LQb/a;

    .line 290
    .line 291
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    invoke-static {}, LQb/a;->h()Z

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    if-nez v1, :cond_d

    .line 299
    .line 300
    const v1, 0x7f140208

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    goto :goto_4

    .line 308
    :cond_d
    if-nez v2, :cond_e

    .line 309
    .line 310
    const v1, 0x7f140207

    .line 311
    .line 312
    .line 313
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    :cond_e
    :goto_4
    const v1, 0x7f1401f6

    .line 318
    .line 319
    .line 320
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    const-string v0, "getString(...)"

    .line 325
    .line 326
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    const/4 v2, 0x0

    .line 330
    const/16 v5, 0x180

    .line 331
    .line 332
    const/4 v6, 0x0

    .line 333
    move v0, v7

    .line 334
    invoke-static/range {v0 .. v6}, Lvc/k;->b(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 335
    .line 336
    .line 337
    invoke-interface {v4}, Lz0/n;->J()V

    .line 338
    .line 339
    .line 340
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 341
    .line 342
    return-object v0

    .line 343
    :cond_f
    new-instance v0, Ljava/lang/NullPointerException;

    .line 344
    .line 345
    const-string v1, "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"

    .line 346
    .line 347
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    throw v0
.end method
