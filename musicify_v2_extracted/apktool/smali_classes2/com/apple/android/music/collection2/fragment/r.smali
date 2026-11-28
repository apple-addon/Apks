.class public final Lcom/apple/android/music/collection2/fragment/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/s;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/s<",
        "LO0/i;",
        "Ljava/lang/Boolean;",
        "Loi/a<",
        "+",
        "Lt7/b;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LB7/e;

.field public final synthetic b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic c:LB7/d;

.field public final synthetic d:Lmh/w;

.field public final synthetic e:LRb/d;

.field public final synthetic f:Lv7/F;

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(LB7/e;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LB7/d;Lmh/w;LRb/d;Lv7/F;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/r;->a:LB7/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/r;->b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/r;->c:LB7/d;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/r;->d:Lmh/w;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection2/fragment/r;->e:LRb/d;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection2/fragment/r;->f:Lv7/F;

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/apple/android/music/collection2/fragment/r;->g:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LO0/i;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    move-object/from16 v4, p3

    .line 16
    .line 17
    check-cast v4, Loi/a;

    .line 18
    .line 19
    move-object/from16 v10, p4

    .line 20
    .line 21
    check-cast v10, Lz0/n;

    .line 22
    .line 23
    move-object/from16 v3, p5

    .line 24
    .line 25
    check-cast v3, Ljava/lang/Number;

    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const-string v5, "artworkModifier"

    .line 32
    .line 33
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v5, "scrollEffect"

    .line 37
    .line 38
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    and-int/lit8 v5, v3, 0x6

    .line 42
    .line 43
    const/4 v6, 0x2

    .line 44
    if-nez v5, :cond_1

    .line 45
    .line 46
    invoke-interface {v10, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_0

    .line 51
    .line 52
    const/4 v5, 0x4

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move v5, v6

    .line 55
    :goto_0
    or-int/2addr v5, v3

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move v5, v3

    .line 58
    :goto_1
    and-int/lit8 v7, v3, 0x30

    .line 59
    .line 60
    if-nez v7, :cond_3

    .line 61
    .line 62
    invoke-interface {v10, v2}, Lz0/n;->c(Z)Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-eqz v7, :cond_2

    .line 67
    .line 68
    const/16 v7, 0x20

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    const/16 v7, 0x10

    .line 72
    .line 73
    :goto_2
    or-int/2addr v5, v7

    .line 74
    :cond_3
    and-int/lit16 v3, v3, 0x180

    .line 75
    .line 76
    if-nez v3, :cond_5

    .line 77
    .line 78
    invoke-interface {v10, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-eqz v3, :cond_4

    .line 83
    .line 84
    const/16 v3, 0x100

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    const/16 v3, 0x80

    .line 88
    .line 89
    :goto_3
    or-int/2addr v5, v3

    .line 90
    :cond_5
    and-int/lit16 v3, v5, 0x493

    .line 91
    .line 92
    const/16 v7, 0x492

    .line 93
    .line 94
    if-ne v3, v7, :cond_7

    .line 95
    .line 96
    invoke-interface {v10}, Lz0/n;->j()Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-nez v3, :cond_6

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_6
    invoke-interface {v10}, Lz0/n;->I()V

    .line 104
    .line 105
    .line 106
    goto/16 :goto_7

    .line 107
    .line 108
    :cond_7
    :goto_4
    iget-object v3, v0, Lcom/apple/android/music/collection2/fragment/r;->a:LB7/e;

    .line 109
    .line 110
    iget-object v3, v3, LB7/e;->c:Lz0/C0;

    .line 111
    .line 112
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    check-cast v3, LB7/b;

    .line 117
    .line 118
    if-eqz v3, :cond_d

    .line 119
    .line 120
    move v7, v5

    .line 121
    iget-object v5, v0, Lcom/apple/android/music/collection2/fragment/r;->d:Lmh/w;

    .line 122
    .line 123
    iget-object v3, v3, LB7/b;->a:LB7/a;

    .line 124
    .line 125
    iget-object v8, v0, Lcom/apple/android/music/collection2/fragment/r;->c:LB7/d;

    .line 126
    .line 127
    iget-object v9, v0, Lcom/apple/android/music/collection2/fragment/r;->b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 128
    .line 129
    const-string v11, "com.apple.android.music:id/collection_header_image_view"

    .line 130
    .line 131
    const/4 v12, 0x0

    .line 132
    if-eqz v2, :cond_a

    .line 133
    .line 134
    const v0, -0x1d219abb

    .line 135
    .line 136
    .line 137
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 138
    .line 139
    .line 140
    invoke-static {v1, v11, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    sget v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 145
    .line 146
    invoke-virtual {v9}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 155
    .line 156
    if-eqz v0, :cond_8

    .line 157
    .line 158
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    goto :goto_5

    .line 163
    :cond_8
    move-object v0, v12

    .line 164
    :goto_5
    if-eqz v8, :cond_9

    .line 165
    .line 166
    invoke-interface {v8}, LB7/d;->getTitle()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v12

    .line 170
    :cond_9
    move-object v8, v12

    .line 171
    shr-int/lit8 v1, v7, 0x3

    .line 172
    .line 173
    and-int/lit8 v11, v1, 0x70

    .line 174
    .line 175
    const/4 v9, 0x0

    .line 176
    move-object v7, v0

    .line 177
    invoke-static/range {v3 .. v11}, Lv7/p;->g(LB7/a;Loi/a;Lmh/w;LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 178
    .line 179
    .line 180
    invoke-interface {v10}, Lz0/n;->J()V

    .line 181
    .line 182
    .line 183
    goto/16 :goto_7

    .line 184
    .line 185
    :cond_a
    const v2, -0x1d17a023

    .line 186
    .line 187
    .line 188
    invoke-interface {v10, v2}, Lz0/n;->P(I)V

    .line 189
    .line 190
    .line 191
    iget-object v2, v0, Lcom/apple/android/music/collection2/fragment/r;->e:LRb/d;

    .line 192
    .line 193
    iget-wide v13, v2, LRb/b;->b:J

    .line 194
    .line 195
    invoke-static {v13, v14}, LF3/m;->L(J)I

    .line 196
    .line 197
    .line 198
    move-result v13

    .line 199
    iget-boolean v2, v2, LRb/b;->a:Z

    .line 200
    .line 201
    invoke-static {v13, v2}, Lm7/g;->a(IZ)I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    invoke-static {v2}, LF3/m;->c(I)J

    .line 206
    .line 207
    .line 208
    move-result-wide v13

    .line 209
    invoke-static {v1, v11, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    iget-object v2, v0, Lcom/apple/android/music/collection2/fragment/r;->f:Lv7/F;

    .line 214
    .line 215
    iget-object v2, v2, Lv7/F;->k:Lv7/s;

    .line 216
    .line 217
    const/4 v11, 0x0

    .line 218
    iget v15, v2, Lv7/s;->a:F

    .line 219
    .line 220
    invoke-static {v1, v15, v11, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    const/4 v6, 0x0

    .line 225
    const/high16 v11, 0x3f800000    # 1.0f

    .line 226
    .line 227
    invoke-static {v1, v11, v6}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    const/16 v6, 0x19

    .line 232
    .line 233
    int-to-float v6, v6

    .line 234
    iget-boolean v0, v0, Lcom/apple/android/music/collection2/fragment/r;->g:Z

    .line 235
    .line 236
    xor-int/lit8 v11, v0, 0x1

    .line 237
    .line 238
    sget v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 239
    .line 240
    invoke-virtual {v9}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 249
    .line 250
    if-eqz v0, :cond_b

    .line 251
    .line 252
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    goto :goto_6

    .line 257
    :cond_b
    move-object v0, v12

    .line 258
    :goto_6
    if-eqz v8, :cond_c

    .line 259
    .line 260
    invoke-interface {v8}, LB7/d;->getTitle()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v12

    .line 264
    :cond_c
    shl-int/lit8 v7, v7, 0x9

    .line 265
    .line 266
    const/high16 v8, 0x70000

    .line 267
    .line 268
    and-int/2addr v7, v8

    .line 269
    or-int/lit16 v7, v7, 0x180

    .line 270
    .line 271
    move/from16 v16, v7

    .line 272
    .line 273
    move-wide v7, v13

    .line 274
    const/4 v14, 0x0

    .line 275
    iget v2, v2, Lv7/s;->c:F

    .line 276
    .line 277
    move-object v9, v4

    .line 278
    move-object v15, v10

    .line 279
    move-object v13, v12

    .line 280
    move-object v12, v0

    .line 281
    move-object v4, v3

    .line 282
    move-object v10, v5

    .line 283
    move v5, v6

    .line 284
    move-object v3, v1

    .line 285
    move v6, v2

    .line 286
    invoke-static/range {v3 .. v16}, Lv7/p;->f(LO0/i;LB7/a;FFJLoi/a;Lmh/w;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 287
    .line 288
    .line 289
    move-object v10, v15

    .line 290
    invoke-interface {v10}, Lz0/n;->J()V

    .line 291
    .line 292
    .line 293
    :cond_d
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 294
    .line 295
    return-object v0
.end method
