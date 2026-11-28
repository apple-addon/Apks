.class public final Lv5/c;
.super Lv5/p;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv5/c$h;,
        Lv5/c$g;
    }
.end annotation


# static fields
.field public static final e0:[Ljava/lang/String;

.field public static final f0:Lv5/c$a;

.field public static final g0:Lv5/c$b;

.field public static final h0:Lv5/c$c;

.field public static final i0:Lv5/c$d;

.field public static final j0:Lv5/c$e;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-string v0, "android:changeBounds:clip"

    .line 2
    .line 3
    const-string v1, "android:changeBounds:parent"

    .line 4
    .line 5
    const-string v2, "android:changeBounds:bounds"

    .line 6
    .line 7
    const-string v3, "android:changeBounds:windowX"

    .line 8
    .line 9
    const-string v4, "android:changeBounds:windowY"

    .line 10
    .line 11
    filled-new-array {v2, v0, v1, v3, v4}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lv5/c;->e0:[Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, Lv5/c$a;

    .line 18
    .line 19
    const-class v1, Landroid/graphics/PointF;

    .line 20
    .line 21
    const-string v2, "topLeft"

    .line 22
    .line 23
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lv5/c;->f0:Lv5/c$a;

    .line 27
    .line 28
    new-instance v0, Lv5/c$b;

    .line 29
    .line 30
    const-string v3, "bottomRight"

    .line 31
    .line 32
    invoke-direct {v0, v1, v3}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lv5/c;->g0:Lv5/c$b;

    .line 36
    .line 37
    new-instance v0, Lv5/c$c;

    .line 38
    .line 39
    invoke-direct {v0, v1, v3}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lv5/c;->h0:Lv5/c$c;

    .line 43
    .line 44
    new-instance v0, Lv5/c$d;

    .line 45
    .line 46
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lv5/c;->i0:Lv5/c$d;

    .line 50
    .line 51
    new-instance v0, Lv5/c$e;

    .line 52
    .line 53
    const-string v2, "position"

    .line 54
    .line 55
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    sput-object v0, Lv5/c;->j0:Lv5/c$e;

    .line 59
    .line 60
    return-void
.end method

.method public static K(Lv5/v;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lv5/v;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void

    .line 23
    :cond_1
    :goto_0
    iget-object v1, p0, Lv5/v;->a:Ljava/util/HashMap;

    .line 24
    .line 25
    new-instance v2, Landroid/graphics/Rect;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-direct {v2, v3, v4, v5, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 44
    .line 45
    .line 46
    const-string v0, "android:changeBounds:bounds"

    .line 47
    .line 48
    invoke-virtual {v1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Lv5/v;->b:Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string v0, "android:changeBounds:parent"

    .line 58
    .line 59
    invoke-virtual {v1, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    return-void
.end method


# virtual methods
.method public final e(Lv5/v;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lv5/c;->K(Lv5/v;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final h(Lv5/v;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lv5/c;->K(Lv5/v;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final l(Landroid/view/ViewGroup;Lv5/v;Lv5/v;)Landroid/animation/Animator;
    .locals 19

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    move-object/from16 v2, p3

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    if-nez v2, :cond_1

    .line 8
    .line 9
    :cond_0
    :goto_0
    const/16 v17, 0x0

    .line 10
    .line 11
    goto/16 :goto_6

    .line 12
    .line 13
    :cond_1
    iget-object v1, v1, Lv5/v;->a:Ljava/util/HashMap;

    .line 14
    .line 15
    iget-object v7, v2, Lv5/v;->a:Ljava/util/HashMap;

    .line 16
    .line 17
    const-string v8, "android:changeBounds:parent"

    .line 18
    .line 19
    invoke-virtual {v1, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v9

    .line 23
    check-cast v9, Landroid/view/ViewGroup;

    .line 24
    .line 25
    invoke-virtual {v7, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    check-cast v8, Landroid/view/ViewGroup;

    .line 30
    .line 31
    if-eqz v9, :cond_0

    .line 32
    .line 33
    if-nez v8, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const-string v8, "android:changeBounds:bounds"

    .line 37
    .line 38
    invoke-virtual {v1, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v9

    .line 42
    check-cast v9, Landroid/graphics/Rect;

    .line 43
    .line 44
    invoke-virtual {v7, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    check-cast v8, Landroid/graphics/Rect;

    .line 49
    .line 50
    iget v10, v9, Landroid/graphics/Rect;->left:I

    .line 51
    .line 52
    iget v11, v8, Landroid/graphics/Rect;->left:I

    .line 53
    .line 54
    iget v12, v9, Landroid/graphics/Rect;->top:I

    .line 55
    .line 56
    iget v13, v8, Landroid/graphics/Rect;->top:I

    .line 57
    .line 58
    iget v14, v9, Landroid/graphics/Rect;->right:I

    .line 59
    .line 60
    iget v15, v8, Landroid/graphics/Rect;->right:I

    .line 61
    .line 62
    iget v9, v9, Landroid/graphics/Rect;->bottom:I

    .line 63
    .line 64
    iget v8, v8, Landroid/graphics/Rect;->bottom:I

    .line 65
    .line 66
    const/16 p1, 0x0

    .line 67
    .line 68
    sub-int v4, v14, v10

    .line 69
    .line 70
    const/16 v16, 0x1

    .line 71
    .line 72
    sub-int v5, v9, v12

    .line 73
    .line 74
    sub-int v6, v15, v11

    .line 75
    .line 76
    sub-int v3, v8, v13

    .line 77
    .line 78
    const-string v0, "android:changeBounds:clip"

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Landroid/graphics/Rect;

    .line 85
    .line 86
    invoke-virtual {v7, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Landroid/graphics/Rect;

    .line 91
    .line 92
    if-eqz v4, :cond_3

    .line 93
    .line 94
    if-nez v5, :cond_4

    .line 95
    .line 96
    :cond_3
    if-eqz v6, :cond_8

    .line 97
    .line 98
    if-eqz v3, :cond_8

    .line 99
    .line 100
    :cond_4
    if-ne v10, v11, :cond_6

    .line 101
    .line 102
    if-eq v12, v13, :cond_5

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_5
    move/from16 v7, p1

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    :goto_1
    move/from16 v7, v16

    .line 109
    .line 110
    :goto_2
    if-ne v14, v15, :cond_7

    .line 111
    .line 112
    if-eq v9, v8, :cond_9

    .line 113
    .line 114
    :cond_7
    add-int/lit8 v7, v7, 0x1

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_8
    move/from16 v7, p1

    .line 118
    .line 119
    :cond_9
    :goto_3
    if-eqz v1, :cond_a

    .line 120
    .line 121
    invoke-virtual {v1, v0}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v18

    .line 125
    if-eqz v18, :cond_b

    .line 126
    .line 127
    :cond_a
    if-nez v1, :cond_c

    .line 128
    .line 129
    if-eqz v0, :cond_c

    .line 130
    .line 131
    :cond_b
    add-int/lit8 v7, v7, 0x1

    .line 132
    .line 133
    :cond_c
    if-lez v7, :cond_0

    .line 134
    .line 135
    sget-object v0, Lv5/x;->a:Lv5/x$a;

    .line 136
    .line 137
    iget-object v0, v2, Lv5/v;->b:Landroid/view/View;

    .line 138
    .line 139
    invoke-virtual {v0, v10, v12, v14, v9}, Landroid/view/View;->setLeftTopRightBottom(IIII)V

    .line 140
    .line 141
    .line 142
    const/4 v1, 0x2

    .line 143
    if-ne v7, v1, :cond_e

    .line 144
    .line 145
    if-ne v4, v6, :cond_d

    .line 146
    .line 147
    if-ne v5, v3, :cond_d

    .line 148
    .line 149
    move-object/from16 v1, p0

    .line 150
    .line 151
    iget-object v2, v1, Lv5/p;->Z:Lv5/p$a;

    .line 152
    .line 153
    int-to-float v3, v10

    .line 154
    int-to-float v4, v12

    .line 155
    int-to-float v5, v11

    .line 156
    int-to-float v6, v13

    .line 157
    invoke-virtual {v2, v3, v4, v5, v6}, Lv5/p$a;->d(FFFF)Landroid/graphics/Path;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    sget-object v3, Lv5/c;->j0:Lv5/c$e;

    .line 162
    .line 163
    const/4 v4, 0x0

    .line 164
    invoke-static {v0, v3, v4, v2}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    goto :goto_5

    .line 169
    :cond_d
    move-object/from16 v1, p0

    .line 170
    .line 171
    new-instance v2, Lv5/c$h;

    .line 172
    .line 173
    invoke-direct {v2, v0}, Lv5/c$h;-><init>(Landroid/view/View;)V

    .line 174
    .line 175
    .line 176
    iget-object v3, v1, Lv5/p;->Z:Lv5/p$a;

    .line 177
    .line 178
    int-to-float v4, v10

    .line 179
    int-to-float v5, v12

    .line 180
    int-to-float v6, v11

    .line 181
    int-to-float v7, v13

    .line 182
    invoke-virtual {v3, v4, v5, v6, v7}, Lv5/p$a;->d(FFFF)Landroid/graphics/Path;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    sget-object v4, Lv5/c;->f0:Lv5/c$a;

    .line 187
    .line 188
    const/4 v5, 0x0

    .line 189
    invoke-static {v2, v4, v5, v3}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    iget-object v4, v1, Lv5/p;->Z:Lv5/p$a;

    .line 194
    .line 195
    int-to-float v6, v14

    .line 196
    int-to-float v7, v9

    .line 197
    int-to-float v9, v15

    .line 198
    int-to-float v8, v8

    .line 199
    invoke-virtual {v4, v6, v7, v9, v8}, Lv5/p$a;->d(FFFF)Landroid/graphics/Path;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    sget-object v6, Lv5/c;->g0:Lv5/c$b;

    .line 204
    .line 205
    invoke-static {v2, v6, v5, v4}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    new-instance v5, Landroid/animation/AnimatorSet;

    .line 210
    .line 211
    invoke-direct {v5}, Landroid/animation/AnimatorSet;-><init>()V

    .line 212
    .line 213
    .line 214
    const/4 v6, 0x2

    .line 215
    new-array v6, v6, [Landroid/animation/Animator;

    .line 216
    .line 217
    aput-object v3, v6, p1

    .line 218
    .line 219
    aput-object v4, v6, v16

    .line 220
    .line 221
    invoke-virtual {v5, v6}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 222
    .line 223
    .line 224
    new-instance v3, Lv5/c$f;

    .line 225
    .line 226
    invoke-direct {v3, v2}, Lv5/c$f;-><init>(Lv5/c$h;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v5, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 230
    .line 231
    .line 232
    move-object v2, v5

    .line 233
    goto :goto_5

    .line 234
    :cond_e
    move-object/from16 v1, p0

    .line 235
    .line 236
    if-ne v10, v11, :cond_10

    .line 237
    .line 238
    if-eq v12, v13, :cond_f

    .line 239
    .line 240
    goto :goto_4

    .line 241
    :cond_f
    iget-object v2, v1, Lv5/p;->Z:Lv5/p$a;

    .line 242
    .line 243
    int-to-float v3, v14

    .line 244
    int-to-float v4, v9

    .line 245
    int-to-float v5, v15

    .line 246
    int-to-float v6, v8

    .line 247
    invoke-virtual {v2, v3, v4, v5, v6}, Lv5/p$a;->d(FFFF)Landroid/graphics/Path;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    sget-object v3, Lv5/c;->h0:Lv5/c$c;

    .line 252
    .line 253
    const/4 v4, 0x0

    .line 254
    invoke-static {v0, v3, v4, v2}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    goto :goto_5

    .line 259
    :cond_10
    :goto_4
    iget-object v2, v1, Lv5/p;->Z:Lv5/p$a;

    .line 260
    .line 261
    int-to-float v3, v10

    .line 262
    int-to-float v4, v12

    .line 263
    int-to-float v5, v11

    .line 264
    int-to-float v6, v13

    .line 265
    invoke-virtual {v2, v3, v4, v5, v6}, Lv5/p$a;->d(FFFF)Landroid/graphics/Path;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    sget-object v3, Lv5/c;->i0:Lv5/c$d;

    .line 270
    .line 271
    const/4 v4, 0x0

    .line 272
    invoke-static {v0, v3, v4, v2}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    :goto_5
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    instance-of v3, v3, Landroid/view/ViewGroup;

    .line 281
    .line 282
    if-eqz v3, :cond_11

    .line 283
    .line 284
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    check-cast v0, Landroid/view/ViewGroup;

    .line 289
    .line 290
    move/from16 v3, v16

    .line 291
    .line 292
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->suppressLayout(Z)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v1}, Lv5/p;->p()Lv5/p;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    new-instance v3, Lv5/c$g;

    .line 300
    .line 301
    invoke-direct {v3, v0}, Lv5/c$g;-><init>(Landroid/view/ViewGroup;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v1, v3}, Lv5/p;->a(Lv5/p$d;)V

    .line 305
    .line 306
    .line 307
    :cond_11
    return-object v2

    .line 308
    :goto_6
    return-object v17
.end method

.method public final r()[Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lv5/c;->e0:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
