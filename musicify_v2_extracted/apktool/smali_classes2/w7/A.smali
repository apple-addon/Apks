.class public final Lw7/A;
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
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

.field public final synthetic c:Lq7/k;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Lq7/j;

.field public final synthetic f:LCk/r0;

.field public final synthetic g:Loi/a;

.field public final synthetic h:Loi/a;

.field public final synthetic j:Ld1/a;

.field public final synthetic k:Lz0/t0;

.field public final synthetic l:Loi/l;

.field public final synthetic x:Lz0/q0;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lq7/k;Lz0/t0;Lq7/j;LCk/r0;Loi/a;Loi/a;Ld1/a;Lz0/t0;Loi/l;Lz0/q0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/A;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/A;->c:Lq7/k;

    .line 9
    .line 10
    iput-object p4, p0, Lw7/A;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lw7/A;->e:Lq7/j;

    .line 13
    .line 14
    iput-object p6, p0, Lw7/A;->f:LCk/r0;

    .line 15
    .line 16
    iput-object p7, p0, Lw7/A;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, Lw7/A;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lw7/A;->j:Ld1/a;

    .line 21
    .line 22
    iput-object p10, p0, Lw7/A;->k:Lz0/t0;

    .line 23
    .line 24
    iput-object p11, p0, Lw7/A;->l:Loi/l;

    .line 25
    .line 26
    iput-object p12, p0, Lw7/A;->x:Lz0/q0;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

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
    move-result v6

    .line 15
    move-object/from16 v15, p3

    .line 16
    .line 17
    check-cast v15, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v2, p4

    .line 20
    .line 21
    check-cast v2, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    and-int/lit8 v3, v2, 0x6

    .line 28
    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    invoke-interface {v15, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    const/4 v3, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v3, 0x2

    .line 40
    :goto_0
    or-int/2addr v3, v2

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v3, v2

    .line 43
    :goto_1
    and-int/lit8 v2, v2, 0x30

    .line 44
    .line 45
    if-nez v2, :cond_3

    .line 46
    .line 47
    invoke-interface {v15, v6}, Lz0/n;->e(I)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    const/16 v2, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v2, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v3, v2

    .line 59
    :cond_3
    and-int/lit16 v2, v3, 0x93

    .line 60
    .line 61
    const/16 v5, 0x92

    .line 62
    .line 63
    const/4 v7, 0x0

    .line 64
    if-eq v2, v5, :cond_4

    .line 65
    .line 66
    const/4 v2, 0x1

    .line 67
    goto :goto_3

    .line 68
    :cond_4
    move v2, v7

    .line 69
    :goto_3
    and-int/lit8 v5, v3, 0x1

    .line 70
    .line 71
    invoke-interface {v15, v5, v2}, Lz0/n;->s(IZ)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_11

    .line 76
    .line 77
    iget-object v2, v0, Lw7/A;->a:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    and-int/lit8 v5, v3, 0x7e

    .line 84
    .line 85
    check-cast v2, Ljava/lang/Number;

    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    const v8, -0x4f1e3333

    .line 92
    .line 93
    .line 94
    invoke-interface {v15, v8}, Lz0/n;->P(I)V

    .line 95
    .line 96
    .line 97
    iget-object v8, v0, Lw7/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 98
    .line 99
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    if-eqz v8, :cond_5

    .line 104
    .line 105
    invoke-interface {v8, v2}, LJ9/a;->k(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    goto :goto_4

    .line 110
    :cond_5
    const/4 v8, 0x0

    .line 111
    :goto_4
    const v9, -0x1b537d35

    .line 112
    .line 113
    .line 114
    invoke-interface {v15, v9}, Lz0/n;->P(I)V

    .line 115
    .line 116
    .line 117
    if-eqz v8, :cond_10

    .line 118
    .line 119
    const v9, -0x1b53753d

    .line 120
    .line 121
    .line 122
    invoke-interface {v15, v9}, Lz0/n;->P(I)V

    .line 123
    .line 124
    .line 125
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 126
    .line 127
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 128
    .line 129
    if-nez v6, :cond_7

    .line 130
    .line 131
    const v11, -0x1b536c69

    .line 132
    .line 133
    .line 134
    invoke-interface {v15, v11}, Lz0/n;->P(I)V

    .line 135
    .line 136
    .line 137
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    if-ne v11, v9, :cond_6

    .line 142
    .line 143
    new-instance v11, LKi/n;

    .line 144
    .line 145
    iget-object v12, v0, Lw7/A;->x:Lz0/q0;

    .line 146
    .line 147
    const/4 v13, 0x4

    .line 148
    invoke-direct {v11, v12, v13}, LKi/n;-><init>(Ljava/lang/Object;I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v15, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_6
    check-cast v11, Loi/l;

    .line 155
    .line 156
    invoke-interface {v15}, Lz0/n;->J()V

    .line 157
    .line 158
    .line 159
    invoke-static {v10, v11}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 160
    .line 161
    .line 162
    move-result-object v10

    .line 163
    :cond_7
    invoke-interface {v15}, Lz0/n;->J()V

    .line 164
    .line 165
    .line 166
    move v11, v3

    .line 167
    iget-object v3, v0, Lw7/A;->c:Lq7/k;

    .line 168
    .line 169
    iget-object v12, v0, Lw7/A;->d:Lz0/t0;

    .line 170
    .line 171
    iget-boolean v13, v3, Lq7/k;->a:Z

    .line 172
    .line 173
    if-nez v13, :cond_9

    .line 174
    .line 175
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 180
    .line 181
    if-ne v14, v4, :cond_8

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_8
    move-object v4, v12

    .line 185
    move v12, v7

    .line 186
    goto :goto_6

    .line 187
    :cond_9
    :goto_5
    move-object v4, v12

    .line 188
    const/4 v12, 0x1

    .line 189
    :goto_6
    if-nez v13, :cond_b

    .line 190
    .line 191
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    sget-object v13, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 196
    .line 197
    if-ne v4, v13, :cond_a

    .line 198
    .line 199
    goto :goto_7

    .line 200
    :cond_a
    move v13, v7

    .line 201
    goto :goto_8

    .line 202
    :cond_b
    :goto_7
    const/4 v13, 0x1

    .line 203
    :goto_8
    const v4, -0x1b53163c

    .line 204
    .line 205
    .line 206
    invoke-interface {v15, v4}, Lz0/n;->P(I)V

    .line 207
    .line 208
    .line 209
    iget-object v4, v0, Lw7/A;->h:Loi/a;

    .line 210
    .line 211
    invoke-interface {v15, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v7

    .line 215
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v14

    .line 219
    if-nez v7, :cond_c

    .line 220
    .line 221
    if-ne v14, v9, :cond_d

    .line 222
    .line 223
    :cond_c
    new-instance v14, LRi/h;

    .line 224
    .line 225
    const/4 v7, 0x1

    .line 226
    invoke-direct {v14, v4, v7}, LRi/h;-><init>(Ljava/lang/Object;I)V

    .line 227
    .line 228
    .line 229
    invoke-interface {v15, v14}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    :cond_d
    check-cast v14, Loi/a;

    .line 233
    .line 234
    invoke-interface {v15}, Lz0/n;->J()V

    .line 235
    .line 236
    .line 237
    const v4, -0x1b52ffd7

    .line 238
    .line 239
    .line 240
    invoke-interface {v15, v4}, Lz0/n;->P(I)V

    .line 241
    .line 242
    .line 243
    iget-object v4, v0, Lw7/A;->k:Lz0/t0;

    .line 244
    .line 245
    invoke-interface {v15, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v7

    .line 249
    move-object/from16 p1, v1

    .line 250
    .line 251
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    if-nez v7, :cond_e

    .line 256
    .line 257
    if-ne v1, v9, :cond_f

    .line 258
    .line 259
    :cond_e
    new-instance v1, LRi/j;

    .line 260
    .line 261
    const/4 v7, 0x2

    .line 262
    invoke-direct {v1, v4, v7}, LRi/j;-><init>(Ljava/lang/Object;I)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v15, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    :cond_f
    check-cast v1, Loi/a;

    .line 269
    .line 270
    invoke-interface {v15}, Lz0/n;->J()V

    .line 271
    .line 272
    .line 273
    and-int/lit8 v4, v11, 0xe

    .line 274
    .line 275
    shl-int/lit8 v5, v5, 0xf

    .line 276
    .line 277
    const/high16 v7, 0x380000

    .line 278
    .line 279
    and-int/2addr v5, v7

    .line 280
    or-int v16, v4, v5

    .line 281
    .line 282
    iget-object v4, v0, Lw7/A;->f:LCk/r0;

    .line 283
    .line 284
    move-object v7, v8

    .line 285
    iget-object v8, v0, Lw7/A;->g:Loi/a;

    .line 286
    .line 287
    move v5, v2

    .line 288
    iget-object v2, v0, Lw7/A;->e:Lq7/j;

    .line 289
    .line 290
    move-object v11, v1

    .line 291
    move-object v1, v10

    .line 292
    iget-object v10, v0, Lw7/A;->j:Ld1/a;

    .line 293
    .line 294
    iget-object v0, v0, Lw7/A;->l:Loi/l;

    .line 295
    .line 296
    move-object v9, v14

    .line 297
    move-object v14, v0

    .line 298
    move-object/from16 v0, p1

    .line 299
    .line 300
    invoke-static/range {v0 .. v16}, Lw7/W;->c(LU/d;LO0/i;Lq7/j;Lq7/k;LCk/r0;IILcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Ld1/a;Loi/a;ZZLoi/l;Lz0/n;I)V

    .line 301
    .line 302
    .line 303
    :cond_10
    invoke-interface {v15}, Lz0/n;->J()V

    .line 304
    .line 305
    .line 306
    invoke-interface {v15}, Lz0/n;->J()V

    .line 307
    .line 308
    .line 309
    goto :goto_9

    .line 310
    :cond_11
    invoke-interface {v15}, Lz0/n;->I()V

    .line 311
    .line 312
    .line 313
    :goto_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 314
    .line 315
    return-object v0
.end method
