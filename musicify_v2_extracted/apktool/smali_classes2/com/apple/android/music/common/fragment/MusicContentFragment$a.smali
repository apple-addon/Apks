.class public final Lcom/apple/android/music/common/fragment/MusicContentFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/MusicContentFragment;->g1(Lcom/apple/android/music/common/y;JLoi/l;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$a;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v5, p1

    .line 2
    .line 3
    check-cast v5, Lz0/n;

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    and-int/lit8 v0, v0, 0x3

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_4

    .line 29
    .line 30
    :cond_1
    :goto_0
    sget-object v0, Ls0/f;->a:Lb1/d;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    goto/16 :goto_1

    .line 35
    .line 36
    :cond_2
    new-instance v6, Lb1/d$a;

    .line 37
    .line 38
    const/4 v14, 0x0

    .line 39
    const/4 v15, 0x0

    .line 40
    const-string v7, "Filled.Search"

    .line 41
    .line 42
    const/high16 v8, 0x41c00000    # 24.0f

    .line 43
    .line 44
    const/high16 v9, 0x41c00000    # 24.0f

    .line 45
    .line 46
    const/high16 v10, 0x41c00000    # 24.0f

    .line 47
    .line 48
    const/high16 v11, 0x41c00000    # 24.0f

    .line 49
    .line 50
    const-wide/16 v12, 0x0

    .line 51
    .line 52
    const/16 v16, 0x60

    .line 53
    .line 54
    invoke-direct/range {v6 .. v16}, Lb1/d$a;-><init>(Ljava/lang/String;FFFFJIZI)V

    .line 55
    .line 56
    .line 57
    sget v0, Lb1/l;->a:I

    .line 58
    .line 59
    new-instance v0, LV0/i0;

    .line 60
    .line 61
    sget-wide v1, LV0/y;->b:J

    .line 62
    .line 63
    invoke-direct {v0, v1, v2}, LV0/i0;-><init>(J)V

    .line 64
    .line 65
    .line 66
    new-instance v7, Lb1/e;

    .line 67
    .line 68
    invoke-direct {v7}, Lb1/e;-><init>()V

    .line 69
    .line 70
    .line 71
    const/high16 v1, 0x41780000    # 15.5f

    .line 72
    .line 73
    const/high16 v2, 0x41600000    # 14.0f

    .line 74
    .line 75
    invoke-virtual {v7, v1, v2}, Lb1/e;->f(FF)V

    .line 76
    .line 77
    .line 78
    const v1, -0x40b5c28f    # -0.79f

    .line 79
    .line 80
    .line 81
    invoke-virtual {v7, v1}, Lb1/e;->c(F)V

    .line 82
    .line 83
    .line 84
    const v1, -0x4170a3d7    # -0.28f

    .line 85
    .line 86
    .line 87
    const v3, -0x4175c28f    # -0.27f

    .line 88
    .line 89
    .line 90
    invoke-virtual {v7, v1, v3}, Lb1/e;->e(FF)V

    .line 91
    .line 92
    .line 93
    iget-object v1, v7, Lb1/e;->a:Ljava/util/ArrayList;

    .line 94
    .line 95
    new-instance v8, Lb1/g$c;

    .line 96
    .line 97
    const v9, 0x41768f5c    # 15.41f

    .line 98
    .line 99
    .line 100
    const v10, 0x414970a4    # 12.59f

    .line 101
    .line 102
    .line 103
    const/high16 v11, 0x41800000    # 16.0f

    .line 104
    .line 105
    const v12, 0x4131c28f    # 11.11f

    .line 106
    .line 107
    .line 108
    const/high16 v13, 0x41800000    # 16.0f

    .line 109
    .line 110
    const/high16 v14, 0x41180000    # 9.5f

    .line 111
    .line 112
    invoke-direct/range {v8 .. v14}, Lb1/g$c;-><init>(FFFFFF)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    new-instance v9, Lb1/g$c;

    .line 119
    .line 120
    const/high16 v10, 0x41800000    # 16.0f

    .line 121
    .line 122
    const v11, 0x40bd1eb8    # 5.91f

    .line 123
    .line 124
    .line 125
    const v12, 0x415170a4    # 13.09f

    .line 126
    .line 127
    .line 128
    const/high16 v13, 0x40400000    # 3.0f

    .line 129
    .line 130
    const/high16 v14, 0x41180000    # 9.5f

    .line 131
    .line 132
    const/high16 v15, 0x40400000    # 3.0f

    .line 133
    .line 134
    invoke-direct/range {v9 .. v15}, Lb1/g$c;-><init>(FFFFFF)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    const/high16 v3, 0x40400000    # 3.0f

    .line 141
    .line 142
    const v4, 0x40bd1eb8    # 5.91f

    .line 143
    .line 144
    .line 145
    const/high16 v14, 0x41180000    # 9.5f

    .line 146
    .line 147
    invoke-virtual {v7, v3, v4, v3, v14}, Lb1/e;->g(FFFF)V

    .line 148
    .line 149
    .line 150
    const/high16 v3, 0x41800000    # 16.0f

    .line 151
    .line 152
    invoke-virtual {v7, v4, v3, v14, v3}, Lb1/e;->g(FFFF)V

    .line 153
    .line 154
    .line 155
    const v10, 0x4045c28f    # 3.09f

    .line 156
    .line 157
    .line 158
    const v11, -0x40e8f5c3    # -0.59f

    .line 159
    .line 160
    .line 161
    const v8, 0x3fce147b    # 1.61f

    .line 162
    .line 163
    .line 164
    const/4 v9, 0x0

    .line 165
    const v12, 0x40875c29    # 4.23f

    .line 166
    .line 167
    .line 168
    const v13, -0x40370a3d    # -1.57f

    .line 169
    .line 170
    .line 171
    invoke-virtual/range {v7 .. v13}, Lb1/e;->b(FFFFFF)V

    .line 172
    .line 173
    .line 174
    const v3, 0x3e8a3d71    # 0.27f

    .line 175
    .line 176
    .line 177
    const v4, 0x3e8f5c29    # 0.28f

    .line 178
    .line 179
    .line 180
    invoke-virtual {v7, v3, v4}, Lb1/e;->e(FF)V

    .line 181
    .line 182
    .line 183
    const v3, 0x3f4a3d71    # 0.79f

    .line 184
    .line 185
    .line 186
    invoke-virtual {v7, v3}, Lb1/e;->i(F)V

    .line 187
    .line 188
    .line 189
    const/high16 v3, 0x40a00000    # 5.0f

    .line 190
    .line 191
    const v4, 0x409fae14    # 4.99f

    .line 192
    .line 193
    .line 194
    invoke-virtual {v7, v3, v4}, Lb1/e;->e(FF)V

    .line 195
    .line 196
    .line 197
    const v4, 0x41a3eb85    # 20.49f

    .line 198
    .line 199
    .line 200
    const/high16 v8, 0x41980000    # 19.0f

    .line 201
    .line 202
    invoke-virtual {v7, v4, v8}, Lb1/e;->d(FF)V

    .line 203
    .line 204
    .line 205
    const v4, -0x3f6051ec    # -4.99f

    .line 206
    .line 207
    .line 208
    const/high16 v8, -0x3f600000    # -5.0f

    .line 209
    .line 210
    invoke-virtual {v7, v4, v8}, Lb1/e;->e(FF)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v7}, Lb1/e;->a()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v7, v14, v2}, Lb1/e;->f(FF)V

    .line 217
    .line 218
    .line 219
    new-instance v15, Lb1/g$c;

    .line 220
    .line 221
    const v16, 0x40e051ec    # 7.01f

    .line 222
    .line 223
    .line 224
    const/high16 v17, 0x41600000    # 14.0f

    .line 225
    .line 226
    const/high16 v18, 0x40a00000    # 5.0f

    .line 227
    .line 228
    const v19, 0x413fd70a    # 11.99f

    .line 229
    .line 230
    .line 231
    const/high16 v20, 0x40a00000    # 5.0f

    .line 232
    .line 233
    const/high16 v21, 0x41180000    # 9.5f

    .line 234
    .line 235
    invoke-direct/range {v15 .. v21}, Lb1/g$c;-><init>(FFFFFF)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    const v4, 0x40e051ec    # 7.01f

    .line 242
    .line 243
    .line 244
    invoke-virtual {v7, v4, v3, v14, v3}, Lb1/e;->g(FFFF)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v7, v2, v4, v2, v14}, Lb1/e;->g(FFFF)V

    .line 248
    .line 249
    .line 250
    const v3, 0x413fd70a    # 11.99f

    .line 251
    .line 252
    .line 253
    invoke-virtual {v7, v3, v2, v14, v2}, Lb1/e;->g(FFFF)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v7}, Lb1/e;->a()V

    .line 257
    .line 258
    .line 259
    invoke-static {v6, v1, v0}, Lb1/d$a;->a(Lb1/d$a;Ljava/util/ArrayList;LV0/i0;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v6}, Lb1/d$a;->b()Lb1/d;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    sput-object v0, Ls0/f;->a:Lb1/d;

    .line 267
    .line 268
    :goto_1
    const v1, 0x7f1409f7

    .line 269
    .line 270
    .line 271
    invoke-static {v5, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    move-object/from16 v2, p0

    .line 276
    .line 277
    iget-boolean v2, v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$a;->a:Z

    .line 278
    .line 279
    if-eqz v2, :cond_3

    .line 280
    .line 281
    const v2, 0x80a2ae2

    .line 282
    .line 283
    .line 284
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 285
    .line 286
    .line 287
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 288
    .line 289
    invoke-interface {v5, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    check-cast v2, Lbc/a;

    .line 294
    .line 295
    iget-wide v2, v2, Lbc/a;->J:J

    .line 296
    .line 297
    invoke-interface {v5}, Lz0/n;->J()V

    .line 298
    .line 299
    .line 300
    :goto_2
    move-wide v3, v2

    .line 301
    goto :goto_3

    .line 302
    :cond_3
    const v2, 0x80b8745

    .line 303
    .line 304
    .line 305
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 306
    .line 307
    .line 308
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 309
    .line 310
    invoke-interface {v5, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    check-cast v2, Lbc/a;

    .line 315
    .line 316
    iget-wide v2, v2, Lbc/a;->z:J

    .line 317
    .line 318
    invoke-interface {v5}, Lz0/n;->J()V

    .line 319
    .line 320
    .line 321
    goto :goto_2

    .line 322
    :goto_3
    const/4 v2, 0x0

    .line 323
    const/4 v6, 0x0

    .line 324
    const/4 v7, 0x4

    .line 325
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 326
    .line 327
    .line 328
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 329
    .line 330
    return-object v0
.end method
