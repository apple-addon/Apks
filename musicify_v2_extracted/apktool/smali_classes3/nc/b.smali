.class public final Lnc/b;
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
    iput-object p2, p0, Lnc/b;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p1, p0, Lnc/b;->b:Landroid/content/Context;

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
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, Lnc/m;->c:Lnc/m;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget-object v1, Lnc/m;->d:LO2/e$a;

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
    if-eqz v2, :cond_d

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
    iget-object v1, v0, Lnc/b;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    :cond_2
    if-eqz v1, :cond_3

    .line 82
    .line 83
    invoke-static {v1}, Lnc/m;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-nez v2, :cond_4

    .line 88
    .line 89
    :cond_3
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 90
    .line 91
    :cond_4
    sget-object v3, Lmc/O;->a:Lmc/O;

    .line 92
    .line 93
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    sget-object v3, Lmc/O;->k:LQj/l0;

    .line 97
    .line 98
    invoke-static {v3, v4}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    move-object v5, v2

    .line 103
    check-cast v5, Ljava/lang/Iterable;

    .line 104
    .line 105
    instance-of v6, v5, Ljava/util/Collection;

    .line 106
    .line 107
    const/4 v7, 0x0

    .line 108
    if-eqz v6, :cond_5

    .line 109
    .line 110
    move-object v6, v5

    .line 111
    check-cast v6, Ljava/util/Collection;

    .line 112
    .line 113
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    if-eqz v6, :cond_5

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_5
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    :cond_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_7

    .line 129
    .line 130
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    check-cast v8, Lmc/o;

    .line 135
    .line 136
    iget-object v8, v8, Lmc/o;->a:Ljava/lang/String;

    .line 137
    .line 138
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v9

    .line 142
    check-cast v9, Lmc/O$d;

    .line 143
    .line 144
    iget-object v9, v9, Lmc/O$d;->d:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v8

    .line 150
    if-eqz v8, :cond_6

    .line 151
    .line 152
    const/4 v7, 0x1

    .line 153
    :cond_7
    :goto_1
    if-eqz v1, :cond_8

    .line 154
    .line 155
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    if-nez v6, :cond_9

    .line 160
    .line 161
    :cond_8
    const-string v6, ""

    .line 162
    .line 163
    :cond_9
    if-eqz v1, :cond_b

    .line 164
    .line 165
    const v0, -0x6e7cbf78

    .line 166
    .line 167
    .line 168
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 169
    .line 170
    .line 171
    sget-object v0, Lnc/d;->c:Lnc/d;

    .line 172
    .line 173
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 174
    .line 175
    .line 176
    new-instance v2, Ljava/util/ArrayList;

    .line 177
    .line 178
    const/16 v0, 0xa

    .line 179
    .line 180
    invoke-static {v5, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_a

    .line 196
    .line 197
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    check-cast v1, Lmc/o;

    .line 202
    .line 203
    iget-object v5, v1, Lmc/o;->a:Ljava/lang/String;

    .line 204
    .line 205
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    check-cast v8, Lmc/O$d;

    .line 210
    .line 211
    iget-object v8, v8, Lmc/O$d;->d:Ljava/lang/String;

    .line 212
    .line 213
    invoke-virtual {v5, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v14

    .line 217
    iget-object v10, v1, Lmc/o;->a:Ljava/lang/String;

    .line 218
    .line 219
    iget-object v13, v1, Lmc/o;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 220
    .line 221
    new-instance v9, Lmc/o;

    .line 222
    .line 223
    iget-object v5, v1, Lmc/o;->g:Ljava/lang/String;

    .line 224
    .line 225
    iget-object v8, v1, Lmc/o;->h:Ljava/lang/Integer;

    .line 226
    .line 227
    iget-object v11, v1, Lmc/o;->b:Ljava/lang/String;

    .line 228
    .line 229
    iget-object v12, v1, Lmc/o;->c:Ljava/lang/String;

    .line 230
    .line 231
    iget-boolean v15, v1, Lmc/o;->f:Z

    .line 232
    .line 233
    move-object/from16 v16, v5

    .line 234
    .line 235
    move-object/from16 v17, v8

    .line 236
    .line 237
    invoke-direct/range {v9 .. v17}, Lmc/o;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;Ljava/lang/Integer;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_a
    const/4 v3, 0x0

    .line 245
    const/4 v5, 0x0

    .line 246
    move-object v1, v6

    .line 247
    const/16 v6, 0x8

    .line 248
    .line 249
    move v0, v7

    .line 250
    invoke-static/range {v0 .. v6}, Lnc/j;->a(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 251
    .line 252
    .line 253
    invoke-interface {v4}, Lz0/n;->J()V

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_b
    const v1, -0x6e76bc20    # -2.165662E-28f

    .line 258
    .line 259
    .line 260
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 261
    .line 262
    .line 263
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 268
    .line 269
    .line 270
    iget-object v0, v0, Lnc/b;->b:Landroid/content/Context;

    .line 271
    .line 272
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-nez v1, :cond_c

    .line 277
    .line 278
    const v1, 0x7f140208

    .line 279
    .line 280
    .line 281
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    :goto_3
    move-object v3, v1

    .line 286
    goto :goto_4

    .line 287
    :cond_c
    const/4 v1, 0x0

    .line 288
    goto :goto_3

    .line 289
    :goto_4
    const v1, 0x7f1401f1

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    const-string v0, "getString(...)"

    .line 297
    .line 298
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    const/4 v2, 0x0

    .line 302
    const/16 v5, 0x180

    .line 303
    .line 304
    const/4 v6, 0x0

    .line 305
    move v0, v7

    .line 306
    invoke-static/range {v0 .. v6}, Lnc/j;->a(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 307
    .line 308
    .line 309
    invoke-interface {v4}, Lz0/n;->J()V

    .line 310
    .line 311
    .line 312
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 313
    .line 314
    return-object v0

    .line 315
    :cond_d
    new-instance v0, Ljava/lang/NullPointerException;

    .line 316
    .line 317
    const-string v1, "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"

    .line 318
    .line 319
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    throw v0
.end method
