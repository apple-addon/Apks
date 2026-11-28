.class public final Lcom/apple/android/music/common/coil/ImageUtilKt;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/content/Context;IILjava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    instance-of v2, v0, Lcom/apple/android/music/common/coil/i;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    move-object v2, v0

    .line 9
    check-cast v2, Lcom/apple/android/music/common/coil/i;

    .line 10
    .line 11
    iget v3, v2, Lcom/apple/android/music/common/coil/i;->e:I

    .line 12
    .line 13
    const/high16 v4, -0x80000000

    .line 14
    .line 15
    and-int v5, v3, v4

    .line 16
    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    sub-int/2addr v3, v4

    .line 20
    iput v3, v2, Lcom/apple/android/music/common/coil/i;->e:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v2, Lcom/apple/android/music/common/coil/i;

    .line 24
    .line 25
    invoke-direct {v2, v0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object v0, v2, Lcom/apple/android/music/common/coil/i;->d:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v4, v2, Lcom/apple/android/music/common/coil/i;->e:I

    .line 33
    .line 34
    const/4 v5, 0x1

    .line 35
    if-eqz v4, :cond_3

    .line 36
    .line 37
    if-eq v4, v5, :cond_2

    .line 38
    .line 39
    if-ne v4, v1, :cond_1

    .line 40
    .line 41
    iget v3, v2, Lcom/apple/android/music/common/coil/i;->c:I

    .line 42
    .line 43
    iget v2, v2, Lcom/apple/android/music/common/coil/i;->b:I

    .line 44
    .line 45
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move v13, v2

    .line 49
    move v14, v3

    .line 50
    goto :goto_3

    .line 51
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v0

    .line 59
    :cond_2
    iget-object v1, v2, Lcom/apple/android/music/common/coil/i;->a:Landroid/content/Context;

    .line 60
    .line 61
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    move-object v15, v1

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    const/4 v4, 0x4

    .line 74
    if-ge v0, v4, :cond_5

    .line 75
    .line 76
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 77
    .line 78
    sget-object v0, LXj/b;->b:LXj/b;

    .line 79
    .line 80
    new-instance v6, Lcom/apple/android/music/common/coil/j;

    .line 81
    .line 82
    const/4 v11, 0x0

    .line 83
    move-object/from16 v9, p0

    .line 84
    .line 85
    move/from16 v7, p1

    .line 86
    .line 87
    move/from16 v8, p2

    .line 88
    .line 89
    move-object/from16 v10, p3

    .line 90
    .line 91
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/common/coil/j;-><init>(IILandroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 92
    .line 93
    .line 94
    move-object v15, v9

    .line 95
    iput-object v15, v2, Lcom/apple/android/music/common/coil/i;->a:Landroid/content/Context;

    .line 96
    .line 97
    iput v5, v2, Lcom/apple/android/music/common/coil/i;->e:I

    .line 98
    .line 99
    invoke-static {v0, v6, v2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-ne v0, v3, :cond_4

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    :goto_1
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 107
    .line 108
    invoke-static {v15, v0}, Lcom/apple/android/music/common/coil/ImageUtilKt;->c(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    return-object v0

    .line 113
    :cond_5
    move-object/from16 v15, p0

    .line 114
    .line 115
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 116
    .line 117
    sget-object v0, LXj/b;->b:LXj/b;

    .line 118
    .line 119
    new-instance v12, Lcom/apple/android/music/common/coil/k;

    .line 120
    .line 121
    const/16 v17, 0x0

    .line 122
    .line 123
    move/from16 v13, p1

    .line 124
    .line 125
    move/from16 v14, p2

    .line 126
    .line 127
    move-object/from16 v16, p3

    .line 128
    .line 129
    invoke-direct/range {v12 .. v17}, Lcom/apple/android/music/common/coil/k;-><init>(IILandroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 130
    .line 131
    .line 132
    iput v13, v2, Lcom/apple/android/music/common/coil/i;->b:I

    .line 133
    .line 134
    iput v14, v2, Lcom/apple/android/music/common/coil/i;->c:I

    .line 135
    .line 136
    iput v1, v2, Lcom/apple/android/music/common/coil/i;->e:I

    .line 137
    .line 138
    invoke-static {v0, v12, v2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-ne v0, v3, :cond_6

    .line 143
    .line 144
    :goto_2
    return-object v3

    .line 145
    :cond_6
    :goto_3
    check-cast v0, Ljava/util/List;

    .line 146
    .line 147
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 148
    .line 149
    invoke-static {v13, v14, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    new-instance v4, Landroid/graphics/Canvas;

    .line 154
    .line 155
    invoke-direct {v4, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 156
    .line 157
    .line 158
    const/4 v6, 0x0

    .line 159
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    check-cast v7, Landroid/graphics/drawable/Drawable;

    .line 164
    .line 165
    const/4 v8, 0x0

    .line 166
    if-eqz v7, :cond_7

    .line 167
    .line 168
    div-int/lit8 v9, v13, 0x2

    .line 169
    .line 170
    div-int/lit8 v10, v14, 0x2

    .line 171
    .line 172
    invoke-static {v7, v9, v10, v2}, Lo2/b;->a(Landroid/graphics/drawable/Drawable;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 173
    .line 174
    .line 175
    move-result-object v7

    .line 176
    new-instance v11, Landroid/graphics/Rect;

    .line 177
    .line 178
    invoke-direct {v11, v6, v6, v9, v10}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v4, v7, v8, v11, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 182
    .line 183
    .line 184
    :cond_7
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    check-cast v5, Landroid/graphics/drawable/Drawable;

    .line 189
    .line 190
    if-eqz v5, :cond_8

    .line 191
    .line 192
    div-int/lit8 v7, v13, 0x2

    .line 193
    .line 194
    div-int/lit8 v9, v14, 0x2

    .line 195
    .line 196
    invoke-static {v5, v7, v9, v2}, Lo2/b;->a(Landroid/graphics/drawable/Drawable;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    new-instance v10, Landroid/graphics/Rect;

    .line 201
    .line 202
    invoke-direct {v10, v7, v6, v13, v9}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v4, v5, v8, v10, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 206
    .line 207
    .line 208
    :cond_8
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    check-cast v5, Landroid/graphics/drawable/Drawable;

    .line 213
    .line 214
    if-eqz v5, :cond_9

    .line 215
    .line 216
    div-int/lit8 v7, v13, 0x2

    .line 217
    .line 218
    div-int/lit8 v9, v14, 0x2

    .line 219
    .line 220
    invoke-static {v5, v7, v9, v2}, Lo2/b;->a(Landroid/graphics/drawable/Drawable;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    new-instance v10, Landroid/graphics/Rect;

    .line 225
    .line 226
    invoke-direct {v10, v6, v9, v7, v14}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v4, v5, v8, v10, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 230
    .line 231
    .line 232
    :cond_9
    const/4 v5, 0x3

    .line 233
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 238
    .line 239
    if-eqz v0, :cond_a

    .line 240
    .line 241
    div-int/lit8 v5, v13, 0x2

    .line 242
    .line 243
    div-int/lit8 v1, v14, 0x2

    .line 244
    .line 245
    invoke-static {v0, v5, v1, v2}, Lo2/b;->a(Landroid/graphics/drawable/Drawable;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    new-instance v2, Landroid/graphics/Rect;

    .line 250
    .line 251
    invoke-direct {v2, v5, v1, v13, v14}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v4, v0, v8, v2, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 255
    .line 256
    .line 257
    :cond_a
    return-object v3
.end method

.method public static final b(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Lz0/n;I)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x4

    .line 3
    const-string v2, "context"

    .line 4
    .line 5
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "bitmap"

    .line 9
    .line 10
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const v2, -0x4d67c0c7

    .line 14
    .line 15
    .line 16
    invoke-interface {p3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    move v2, v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x2

    .line 29
    :goto_0
    or-int/2addr v2, p4

    .line 30
    invoke-virtual {p3, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    const/16 v3, 0x20

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v3, 0x10

    .line 40
    .line 41
    :goto_1
    or-int/2addr v2, v3

    .line 42
    invoke-virtual {p3, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/16 v4, 0x100

    .line 47
    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    move v3, v4

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v3, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v2, v3

    .line 55
    and-int/lit16 v3, v2, 0x2493

    .line 56
    .line 57
    const/16 v5, 0x2492

    .line 58
    .line 59
    if-ne v3, v5, :cond_4

    .line 60
    .line 61
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_3

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_6

    .line 72
    .line 73
    :cond_4
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    const v5, 0xbfbc6ee    # 9.6981E-32f

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3, v5}, Lz0/q;->P(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 92
    .line 93
    if-ne v5, v6, :cond_5

    .line 94
    .line 95
    new-instance v5, LSa/A;

    .line 96
    .line 97
    invoke-direct {v5, v0}, LSa/A;-><init>(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p3, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_5
    check-cast v5, Loi/a;

    .line 104
    .line 105
    const/4 v7, 0x0

    .line 106
    invoke-virtual {p3, v7}, Lz0/q;->Y(Z)V

    .line 107
    .line 108
    .line 109
    const/16 v8, 0x30

    .line 110
    .line 111
    invoke-static {v3, v5, p3, v8}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    check-cast v3, Lz0/t0;

    .line 116
    .line 117
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Ljava/util/List;

    .line 122
    .line 123
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    const/4 v8, 0x0

    .line 128
    if-eqz v5, :cond_9

    .line 129
    .line 130
    const v0, 0x737e9294

    .line 131
    .line 132
    .line 133
    invoke-virtual {p3, v0}, Lz0/q;->P(I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v8, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    if-nez v0, :cond_6

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_6
    new-instance v2, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 144
    .line 145
    invoke-direct {v2, v0}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 146
    .line 147
    .line 148
    sget-object v0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 149
    .line 150
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    sget-object v4, Lq3/c;->a:Lz0/O0;

    .line 158
    .line 159
    invoke-virtual {p3, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    check-cast v4, Landroidx/lifecycle/C;

    .line 164
    .line 165
    const v5, 0x5ff72712

    .line 166
    .line 167
    .line 168
    invoke-virtual {p3, v5}, Lz0/q;->P(I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p3, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    if-nez v5, :cond_7

    .line 180
    .line 181
    if-ne v8, v6, :cond_8

    .line 182
    .line 183
    :cond_7
    new-instance v5, LI/t0;

    .line 184
    .line 185
    invoke-direct {v5, v3, v1}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 186
    .line 187
    .line 188
    new-instance v8, Lcom/apple/android/music/common/coil/ImageUtilKt$sam$androidx_lifecycle_Observer$0;

    .line 189
    .line 190
    invoke-direct {v8, v5}, Lcom/apple/android/music/common/coil/ImageUtilKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p3, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :cond_8
    check-cast v8, Landroidx/lifecycle/K;

    .line 197
    .line 198
    invoke-virtual {p3, v7}, Lz0/q;->Y(Z)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v4, v8}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 205
    .line 206
    .line 207
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    :goto_4
    invoke-virtual {p3, v7}, Lz0/q;->Y(Z)V

    .line 210
    .line 211
    .line 212
    goto :goto_6

    .line 213
    :cond_9
    const v1, 0x73868c57

    .line 214
    .line 215
    .line 216
    invoke-virtual {p3, v1}, Lz0/q;->P(I)V

    .line 217
    .line 218
    .line 219
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    .line 221
    const v5, 0xbfc18c6

    .line 222
    .line 223
    .line 224
    invoke-virtual {p3, v5}, Lz0/q;->P(I)V

    .line 225
    .line 226
    .line 227
    and-int/lit16 v2, v2, 0x380

    .line 228
    .line 229
    if-ne v2, v4, :cond_a

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_a
    move v0, v7

    .line 233
    :goto_5
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    or-int/2addr v0, v2

    .line 238
    invoke-virtual {p3, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    or-int/2addr v0, v2

    .line 243
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    if-nez v0, :cond_b

    .line 248
    .line 249
    if-ne v2, v6, :cond_c

    .line 250
    .line 251
    :cond_b
    new-instance v2, Lcom/apple/android/music/common/coil/h;

    .line 252
    .line 253
    invoke-direct {v2, p0, v8, p2, v3}, Lcom/apple/android/music/common/coil/h;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;Lz0/t0;Lz0/t0;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p3, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    :cond_c
    check-cast v2, Loi/p;

    .line 260
    .line 261
    invoke-virtual {p3, v7}, Lz0/q;->Y(Z)V

    .line 262
    .line 263
    .line 264
    invoke-static {v1, v2, p3}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {p3, v7}, Lz0/q;->Y(Z)V

    .line 268
    .line 269
    .line 270
    :goto_6
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 271
    .line 272
    .line 273
    move-result-object p3

    .line 274
    if-eqz p3, :cond_d

    .line 275
    .line 276
    new-instance v0, Lcom/apple/android/music/common/coil/g;

    .line 277
    .line 278
    invoke-direct {v0, p0, p1, p2, p4}, Lcom/apple/android/music/common/coil/g;-><init>(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;I)V

    .line 279
    .line 280
    .line 281
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 282
    .line 283
    :cond_d
    return-void
.end method

.method public static final c(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 19
    .line 20
    invoke-static {p0, v0, v1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    new-instance v0, Landroid/graphics/Canvas;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getWidth()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-virtual {p1, v3, v3, v1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method
