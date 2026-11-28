.class public final Lrc/b;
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
    iput-object p2, p0, Lrc/b;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p1, p0, Lrc/b;->b:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method

.method public static final a(Lz0/t0;Lmc/F;)Z
    .locals 3

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lmc/O$d;

    .line 6
    .line 7
    iget-object v0, v0, Lmc/O$d;->c:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lmc/O$d;

    .line 14
    .line 15
    iget-object p0, p0, Lmc/O$d;->d:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v1, p1, Lmc/F;->g:Ljava/lang/String;

    .line 18
    .line 19
    iget-object p1, p1, Lmc/F;->a:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 p0, 0x0

    .line 49
    return p0

    .line 50
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 51
    return p0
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
    goto/16 :goto_8

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, Lrc/k;->c:Lrc/k;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget-object v2, Lrc/k;->e:LO2/e$a;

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
    if-eqz v3, :cond_b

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
    if-eqz v2, :cond_3

    .line 78
    .line 79
    move-object v3, v2

    .line 80
    check-cast v3, Ljava/util/Collection;

    .line 81
    .line 82
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-nez v3, :cond_2

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    const/4 v2, 0x0

    .line 90
    :goto_1
    if-eqz v2, :cond_3

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    iget-object v2, v0, Lrc/b;->a:Ljava/util/List;

    .line 94
    .line 95
    :goto_2
    invoke-virtual {v1, v2}, Lrc/k;->j(Ljava/util/List;)Ljava/util/ArrayList;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 100
    .line 101
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    sget-object v2, Lmc/O;->k:LQj/l0;

    .line 105
    .line 106
    invoke-static {v2, v4}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    sget-object v3, LX2/j;->b:Lz0/E1;

    .line 111
    .line 112
    invoke-interface {v4, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    check-cast v3, Landroid/content/Context;

    .line 117
    .line 118
    const v5, 0x7f1401f3

    .line 119
    .line 120
    .line 121
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    const-string v5, "getString(...)"

    .line 126
    .line 127
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    const/4 v5, 0x0

    .line 131
    if-eqz v1, :cond_6

    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    if-eqz v6, :cond_4

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    :cond_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    if-eqz v7, :cond_6

    .line 149
    .line 150
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    check-cast v7, Lmc/F;

    .line 155
    .line 156
    invoke-static {v2, v7}, Lrc/b;->a(Lz0/t0;Lmc/F;)Z

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    if-eqz v7, :cond_5

    .line 161
    .line 162
    const/4 v5, 0x1

    .line 163
    :cond_6
    :goto_3
    if-eqz v1, :cond_7

    .line 164
    .line 165
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-eqz v6, :cond_8

    .line 170
    .line 171
    :cond_7
    move-object v1, v3

    .line 172
    goto :goto_5

    .line 173
    :cond_8
    const v0, 0x4750c40c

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
    const/16 v6, 0xa

    .line 182
    .line 183
    invoke-static {v1, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 184
    .line 185
    .line 186
    move-result v6

    .line 187
    invoke-direct {v0, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    if-eqz v6, :cond_9

    .line 199
    .line 200
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    check-cast v6, Lmc/F;

    .line 205
    .line 206
    invoke-static {v2, v6}, Lrc/b;->a(Lz0/t0;Lmc/F;)Z

    .line 207
    .line 208
    .line 209
    move-result v12

    .line 210
    iget-object v8, v6, Lmc/F;->a:Ljava/lang/String;

    .line 211
    .line 212
    iget-object v11, v6, Lmc/F;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 213
    .line 214
    new-instance v7, Lmc/F;

    .line 215
    .line 216
    iget-object v15, v6, Lmc/F;->h:Ljava/lang/Integer;

    .line 217
    .line 218
    iget-object v9, v6, Lmc/F;->i:Ljava/lang/String;

    .line 219
    .line 220
    move-object/from16 v16, v9

    .line 221
    .line 222
    iget-object v9, v6, Lmc/F;->b:Ljava/lang/String;

    .line 223
    .line 224
    iget-object v10, v6, Lmc/F;->c:Ljava/lang/String;

    .line 225
    .line 226
    iget-boolean v13, v6, Lmc/F;->f:Z

    .line 227
    .line 228
    iget-object v14, v6, Lmc/F;->g:Ljava/lang/String;

    .line 229
    .line 230
    invoke-direct/range {v7 .. v16}, Lmc/F;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_9
    const/4 v1, 0x0

    .line 238
    move-object v2, v0

    .line 239
    move v0, v5

    .line 240
    const/4 v5, 0x0

    .line 241
    const/16 v6, 0x8

    .line 242
    .line 243
    move-object/from16 v17, v3

    .line 244
    .line 245
    move-object v3, v1

    .line 246
    move-object/from16 v1, v17

    .line 247
    .line 248
    invoke-static/range {v0 .. v6}, Lpc/E;->a(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v4}, Lz0/n;->J()V

    .line 252
    .line 253
    .line 254
    goto :goto_8

    .line 255
    :goto_5
    const v2, 0x4755ce2e

    .line 256
    .line 257
    .line 258
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 259
    .line 260
    .line 261
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 262
    .line 263
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 264
    .line 265
    .line 266
    sget-object v2, LQb/a;->a:LQb/a;

    .line 267
    .line 268
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    invoke-static {}, LQb/a;->h()Z

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    iget-object v0, v0, Lrc/b;->b:Landroid/content/Context;

    .line 276
    .line 277
    if-nez v2, :cond_a

    .line 278
    .line 279
    const v2, 0x7f140207

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    :goto_6
    move-object v3, v0

    .line 290
    goto :goto_7

    .line 291
    :cond_a
    const v2, 0x7f140205

    .line 292
    .line 293
    .line 294
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    goto :goto_6

    .line 302
    :goto_7
    const/4 v2, 0x0

    .line 303
    move v0, v5

    .line 304
    const/16 v5, 0x180

    .line 305
    .line 306
    const/4 v6, 0x0

    .line 307
    invoke-static/range {v0 .. v6}, Lpc/E;->a(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 308
    .line 309
    .line 310
    invoke-interface {v4}, Lz0/n;->J()V

    .line 311
    .line 312
    .line 313
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 314
    .line 315
    return-object v0

    .line 316
    :cond_b
    new-instance v0, Ljava/lang/NullPointerException;

    .line 317
    .line 318
    const-string v1, "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"

    .line 319
    .line 320
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    throw v0
.end method
