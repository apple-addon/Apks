.class public final Ltc/b;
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ltc/b;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p1, p0, Ltc/b;->b:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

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
    goto/16 :goto_7

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, Ltc/g;->c:Ltc/g;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget-object v2, Ltc/g;->e:LO2/e$a;

    .line 38
    .line 39
    const v3, 0x4f828278    # 4.379177E9f

    .line 40
    .line 41
    .line 42
    invoke-interface {v4, v3}, Lz0/n;->z(I)V

    .line 43
    .line 44
    .line 45
    const v3, -0x1fdef903

    .line 46
    .line 47
    .line 48
    invoke-interface {v4, v3}, Lz0/n;->z(I)V

    .line 49
    .line 50
    .line 51
    sget-object v3, LX2/j;->c:Lz0/T;

    .line 52
    .line 53
    invoke-interface {v4, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-eqz v3, :cond_c

    .line 58
    .line 59
    check-cast v3, LO2/e;

    .line 60
    .line 61
    invoke-interface {v4}, Lz0/n;->N()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v2}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-interface {v4}, Lz0/n;->N()V

    .line 69
    .line 70
    .line 71
    check-cast v2, Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v2}, Lx9/a2;->c(Ljava/lang/String;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    const/4 v3, 0x0

    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    move-object v5, v2

    .line 81
    check-cast v5, Ljava/util/Collection;

    .line 82
    .line 83
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-nez v5, :cond_2

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    move-object v2, v3

    .line 91
    :goto_1
    if-eqz v2, :cond_3

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    iget-object v2, v0, Ltc/b;->a:Ljava/util/List;

    .line 95
    .line 96
    :goto_2
    if-eqz v2, :cond_4

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Ltc/g;->i(Ljava/util/List;)Ljava/util/ArrayList;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    goto :goto_3

    .line 103
    :cond_4
    move-object v1, v3

    .line 104
    :goto_3
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    sget-object v2, Lmc/O;->k:LQj/l0;

    .line 110
    .line 111
    invoke-static {v2, v4}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    sget-object v5, LX2/j;->b:Lz0/E1;

    .line 116
    .line 117
    invoke-interface {v4, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Landroid/content/Context;

    .line 122
    .line 123
    const v6, 0x7f1401f4

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    const-string v6, "getString(...)"

    .line 131
    .line 132
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    const/4 v6, 0x0

    .line 136
    if-eqz v1, :cond_7

    .line 137
    .line 138
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 139
    .line 140
    .line 141
    move-result v7

    .line 142
    if-eqz v7, :cond_5

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_5
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    :cond_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    if-eqz v8, :cond_7

    .line 154
    .line 155
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    check-cast v8, Lmc/G;

    .line 160
    .line 161
    iget-object v8, v8, Lmc/G;->a:Ljava/lang/String;

    .line 162
    .line 163
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    check-cast v9, Lmc/O$d;

    .line 168
    .line 169
    iget-object v9, v9, Lmc/O$d;->c:Ljava/lang/String;

    .line 170
    .line 171
    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    if-eqz v8, :cond_6

    .line 176
    .line 177
    const/4 v6, 0x1

    .line 178
    :cond_7
    :goto_4
    if-eqz v1, :cond_8

    .line 179
    .line 180
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 181
    .line 182
    .line 183
    move-result v7

    .line 184
    if-eqz v7, :cond_9

    .line 185
    .line 186
    :cond_8
    move-object v1, v5

    .line 187
    goto :goto_6

    .line 188
    :cond_9
    const v0, -0x8e6bd76

    .line 189
    .line 190
    .line 191
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 192
    .line 193
    .line 194
    move-object v0, v2

    .line 195
    new-instance v2, Ljava/util/ArrayList;

    .line 196
    .line 197
    const/16 v3, 0xa

    .line 198
    .line 199
    invoke-static {v1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 204
    .line 205
    .line 206
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_a

    .line 215
    .line 216
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    check-cast v3, Lmc/G;

    .line 221
    .line 222
    iget-object v7, v3, Lmc/G;->a:Ljava/lang/String;

    .line 223
    .line 224
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    check-cast v8, Lmc/O$d;

    .line 229
    .line 230
    iget-object v8, v8, Lmc/O$d;->c:Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v14

    .line 236
    iget-object v10, v3, Lmc/G;->a:Ljava/lang/String;

    .line 237
    .line 238
    iget-object v13, v3, Lmc/G;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 239
    .line 240
    new-instance v9, Lmc/G;

    .line 241
    .line 242
    iget-object v7, v3, Lmc/G;->g:Ljava/lang/String;

    .line 243
    .line 244
    iget-object v8, v3, Lmc/G;->h:Ljava/lang/String;

    .line 245
    .line 246
    iget-object v11, v3, Lmc/G;->b:Ljava/lang/String;

    .line 247
    .line 248
    iget-object v12, v3, Lmc/G;->c:Ljava/lang/String;

    .line 249
    .line 250
    iget-boolean v15, v3, Lmc/G;->f:Z

    .line 251
    .line 252
    move-object/from16 v16, v7

    .line 253
    .line 254
    move-object/from16 v17, v8

    .line 255
    .line 256
    invoke-direct/range {v9 .. v17}, Lmc/G;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    goto :goto_5

    .line 263
    :cond_a
    const/4 v3, 0x0

    .line 264
    move-object v1, v5

    .line 265
    const/4 v5, 0x0

    .line 266
    move v0, v6

    .line 267
    const/16 v6, 0x8

    .line 268
    .line 269
    invoke-static/range {v0 .. v6}, Lpc/E;->a(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 270
    .line 271
    .line 272
    invoke-interface {v4}, Lz0/n;->J()V

    .line 273
    .line 274
    .line 275
    goto :goto_7

    .line 276
    :goto_6
    const v2, -0x8e1a1c5

    .line 277
    .line 278
    .line 279
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 280
    .line 281
    .line 282
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    iget-object v0, v0, Ltc/b;->b:Landroid/content/Context;

    .line 290
    .line 291
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 292
    .line 293
    .line 294
    move-result v2

    .line 295
    if-nez v2, :cond_b

    .line 296
    .line 297
    const v2, 0x7f140208

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    :cond_b
    const/4 v2, 0x0

    .line 305
    const/16 v5, 0x180

    .line 306
    .line 307
    move v0, v6

    .line 308
    const/4 v6, 0x0

    .line 309
    invoke-static/range {v0 .. v6}, Lpc/E;->a(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 310
    .line 311
    .line 312
    invoke-interface {v4}, Lz0/n;->J()V

    .line 313
    .line 314
    .line 315
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 316
    .line 317
    return-object v0

    .line 318
    :cond_c
    new-instance v0, Ljava/lang/NullPointerException;

    .line 319
    .line 320
    const-string v1, "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"

    .line 321
    .line 322
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    throw v0
.end method
