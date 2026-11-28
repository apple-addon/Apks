.class public final Lv5/e;
.super Lv5/p;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv5/e$f;,
        Lv5/e$e;,
        Lv5/e$d;,
        Lv5/e$c;
    }
.end annotation


# static fields
.field public static final h0:[Ljava/lang/String;

.field public static final i0:Lv5/e$a;

.field public static final j0:Lv5/e$b;

.field public static final k0:Z


# instance fields
.field public final e0:Z

.field public final f0:Z

.field public final g0:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "android:changeTransform:parentMatrix"

    .line 2
    .line 3
    const-string v1, "android:changeTransform:matrix"

    .line 4
    .line 5
    const-string v2, "android:changeTransform:transforms"

    .line 6
    .line 7
    filled-new-array {v1, v2, v0}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lv5/e;->h0:[Ljava/lang/String;

    .line 12
    .line 13
    new-instance v0, Lv5/e$a;

    .line 14
    .line 15
    const-class v1, [F

    .line 16
    .line 17
    const-string v2, "nonTranslations"

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lv5/e;->i0:Lv5/e$a;

    .line 23
    .line 24
    new-instance v0, Lv5/e$b;

    .line 25
    .line 26
    const-class v1, Landroid/graphics/PointF;

    .line 27
    .line 28
    const-string v2, "translations"

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lv5/e;->j0:Lv5/e$b;

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    sput-boolean v0, Lv5/e;->k0:Z

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lv5/p;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lv5/e;->e0:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lv5/e;->f0:Z

    .line 8
    .line 9
    new-instance v0, Landroid/graphics/Matrix;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lv5/e;->g0:Landroid/graphics/Matrix;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final K(Lv5/v;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lv5/v;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x8

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    iget-object p1, p1, Lv5/v;->a:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "android:changeTransform:parent"

    .line 19
    .line 20
    invoke-virtual {p1, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    new-instance v1, Lv5/e$f;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lv5/e$f;-><init>(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    const-string v2, "android:changeTransform:transforms"

    .line 29
    .line 30
    invoke-virtual {p1, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/graphics/Matrix;->isIdentity()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance v2, Landroid/graphics/Matrix;

    .line 47
    .line 48
    invoke-direct {v2, v1}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    :goto_0
    const/4 v2, 0x0

    .line 53
    :goto_1
    const-string v1, "android:changeTransform:matrix"

    .line 54
    .line 55
    invoke-virtual {p1, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    iget-boolean p0, p0, Lv5/e;->f0:Z

    .line 59
    .line 60
    if-eqz p0, :cond_3

    .line 61
    .line 62
    new-instance p0, Landroid/graphics/Matrix;

    .line 63
    .line 64
    invoke-direct {p0}, Landroid/graphics/Matrix;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Landroid/view/ViewGroup;

    .line 72
    .line 73
    sget-object v2, Lv5/x;->a:Lv5/x$a;

    .line 74
    .line 75
    invoke-virtual {v1, p0}, Landroid/view/View;->transformMatrixToGlobal(Landroid/graphics/Matrix;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Landroid/view/View;->getScrollX()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    neg-int v2, v2

    .line 83
    int-to-float v2, v2

    .line 84
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    neg-int v1, v1

    .line 89
    int-to-float v1, v1

    .line 90
    invoke-virtual {p0, v2, v1}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 91
    .line 92
    .line 93
    const-string v1, "android:changeTransform:parentMatrix"

    .line 94
    .line 95
    invoke-virtual {p1, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    const p0, 0x7f0a0b20

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    const-string v1, "android:changeTransform:intermediateMatrix"

    .line 106
    .line 107
    invoke-virtual {p1, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    const p0, 0x7f0a08a3

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    const-string v0, "android:changeTransform:intermediateParentMatrix"

    .line 118
    .line 119
    invoke-virtual {p1, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    :cond_3
    :goto_2
    return-void
.end method

.method public final e(Lv5/v;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv5/e;->K(Lv5/v;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final h(Lv5/v;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv5/e;->K(Lv5/v;)V

    .line 2
    .line 3
    .line 4
    sget-boolean p0, Lv5/e;->k0:Z

    .line 5
    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p1, Lv5/v;->b:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroid/view/ViewGroup;

    .line 15
    .line 16
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final l(Landroid/view/ViewGroup;Lv5/v;Lv5/v;)Landroid/animation/Animator;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    iget-object v6, v2, Lv5/v;->a:Ljava/util/HashMap;

    .line 15
    .line 16
    const-string v7, "android:changeTransform:parent"

    .line 17
    .line 18
    invoke-virtual {v6, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v8

    .line 22
    if-eqz v8, :cond_0

    .line 23
    .line 24
    iget-object v8, v3, Lv5/v;->a:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {v8, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v9

    .line 30
    if-nez v9, :cond_1

    .line 31
    .line 32
    :cond_0
    const/16 v22, 0x0

    .line 33
    .line 34
    goto/16 :goto_11

    .line 35
    .line 36
    :cond_1
    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v9

    .line 40
    check-cast v9, Landroid/view/ViewGroup;

    .line 41
    .line 42
    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v10

    .line 46
    check-cast v10, Landroid/view/ViewGroup;

    .line 47
    .line 48
    iget-boolean v11, v0, Lv5/e;->f0:Z

    .line 49
    .line 50
    if-eqz v11, :cond_5

    .line 51
    .line 52
    invoke-virtual {v0, v9}, Lv5/p;->v(Landroid/view/View;)Z

    .line 53
    .line 54
    .line 55
    move-result v11

    .line 56
    if-eqz v11, :cond_3

    .line 57
    .line 58
    invoke-virtual {v0, v10}, Lv5/p;->v(Landroid/view/View;)Z

    .line 59
    .line 60
    .line 61
    move-result v11

    .line 62
    if-nez v11, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-virtual {v0, v9, v4}, Lv5/p;->o(Landroid/view/View;Z)Lv5/v;

    .line 66
    .line 67
    .line 68
    move-result-object v11

    .line 69
    if-eqz v11, :cond_4

    .line 70
    .line 71
    iget-object v11, v11, Lv5/v;->b:Landroid/view/View;

    .line 72
    .line 73
    if-ne v10, v11, :cond_4

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    :goto_0
    if-ne v9, v10, :cond_4

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    move/from16 v18, v4

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    :goto_1
    const/16 v18, 0x0

    .line 83
    .line 84
    :goto_2
    const-string v10, "android:changeTransform:intermediateMatrix"

    .line 85
    .line 86
    invoke-virtual {v6, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    check-cast v10, Landroid/graphics/Matrix;

    .line 91
    .line 92
    const-string v11, "android:changeTransform:matrix"

    .line 93
    .line 94
    if-eqz v10, :cond_6

    .line 95
    .line 96
    invoke-virtual {v6, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    :cond_6
    const-string v10, "android:changeTransform:intermediateParentMatrix"

    .line 100
    .line 101
    invoke-virtual {v6, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    check-cast v10, Landroid/graphics/Matrix;

    .line 106
    .line 107
    const-string v13, "android:changeTransform:parentMatrix"

    .line 108
    .line 109
    if-eqz v10, :cond_7

    .line 110
    .line 111
    invoke-virtual {v6, v13, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    :cond_7
    iget-object v14, v3, Lv5/v;->b:Landroid/view/View;

    .line 115
    .line 116
    if-eqz v18, :cond_9

    .line 117
    .line 118
    invoke-virtual {v8, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    check-cast v3, Landroid/graphics/Matrix;

    .line 123
    .line 124
    const v10, 0x7f0a08a3

    .line 125
    .line 126
    .line 127
    invoke-virtual {v14, v10, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object v10, v0, Lv5/e;->g0:Landroid/graphics/Matrix;

    .line 131
    .line 132
    invoke-virtual {v10}, Landroid/graphics/Matrix;->reset()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3, v10}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 136
    .line 137
    .line 138
    invoke-virtual {v6, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    check-cast v3, Landroid/graphics/Matrix;

    .line 143
    .line 144
    if-nez v3, :cond_8

    .line 145
    .line 146
    new-instance v3, Landroid/graphics/Matrix;

    .line 147
    .line 148
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v6, v11, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    :cond_8
    invoke-virtual {v6, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v15

    .line 158
    check-cast v15, Landroid/graphics/Matrix;

    .line 159
    .line 160
    invoke-virtual {v3, v15}, Landroid/graphics/Matrix;->postConcat(Landroid/graphics/Matrix;)Z

    .line 161
    .line 162
    .line 163
    invoke-virtual {v3, v10}, Landroid/graphics/Matrix;->postConcat(Landroid/graphics/Matrix;)Z

    .line 164
    .line 165
    .line 166
    :cond_9
    invoke-virtual {v6, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    check-cast v3, Landroid/graphics/Matrix;

    .line 171
    .line 172
    invoke-virtual {v8, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v10

    .line 176
    check-cast v10, Landroid/graphics/Matrix;

    .line 177
    .line 178
    if-nez v3, :cond_a

    .line 179
    .line 180
    sget-object v3, Lv5/m;->a:Lv5/m$a;

    .line 181
    .line 182
    :cond_a
    if-nez v10, :cond_b

    .line 183
    .line 184
    sget-object v10, Lv5/m;->a:Lv5/m$a;

    .line 185
    .line 186
    :cond_b
    invoke-virtual {v3, v10}, Landroid/graphics/Matrix;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v11

    .line 190
    const/high16 v15, 0x3f800000    # 1.0f

    .line 191
    .line 192
    const/4 v4, 0x0

    .line 193
    const/16 v21, 0x2

    .line 194
    .line 195
    if-eqz v11, :cond_c

    .line 196
    .line 197
    move-object v3, v13

    .line 198
    move v4, v15

    .line 199
    const/4 v10, 0x0

    .line 200
    goto/16 :goto_3

    .line 201
    .line 202
    :cond_c
    const-string v11, "android:changeTransform:transforms"

    .line 203
    .line 204
    invoke-virtual {v8, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v11

    .line 208
    check-cast v11, Lv5/e$f;

    .line 209
    .line 210
    invoke-virtual {v14, v4}, Landroid/view/View;->setTranslationX(F)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v14, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 214
    .line 215
    .line 216
    sget-object v16, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 217
    .line 218
    invoke-static {v14, v4}, Lx2/E$d;->o(Landroid/view/View;F)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v14, v15}, Landroid/view/View;->setScaleX(F)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v14, v15}, Landroid/view/View;->setScaleY(F)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v14, v4}, Landroid/view/View;->setRotationX(F)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v14, v4}, Landroid/view/View;->setRotationY(F)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v14, v4}, Landroid/view/View;->setRotation(F)V

    .line 234
    .line 235
    .line 236
    const/16 v15, 0x9

    .line 237
    .line 238
    new-array v4, v15, [F

    .line 239
    .line 240
    invoke-virtual {v3, v4}, Landroid/graphics/Matrix;->getValues([F)V

    .line 241
    .line 242
    .line 243
    new-array v3, v15, [F

    .line 244
    .line 245
    invoke-virtual {v10, v3}, Landroid/graphics/Matrix;->getValues([F)V

    .line 246
    .line 247
    .line 248
    new-instance v12, Lv5/e$e;

    .line 249
    .line 250
    invoke-direct {v12, v14, v4}, Lv5/e$e;-><init>(Landroid/view/View;[F)V

    .line 251
    .line 252
    .line 253
    new-instance v5, Lv5/g;

    .line 254
    .line 255
    new-array v15, v15, [F

    .line 256
    .line 257
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 258
    .line 259
    .line 260
    iput-object v15, v5, Lv5/g;->a:[F

    .line 261
    .line 262
    filled-new-array {v4, v3}, [[F

    .line 263
    .line 264
    .line 265
    move-result-object v15

    .line 266
    move-object/from16 v16, v3

    .line 267
    .line 268
    sget-object v3, Lv5/e;->i0:Lv5/e$a;

    .line 269
    .line 270
    invoke-static {v3, v5, v15}, Landroid/animation/PropertyValuesHolder;->ofObject(Landroid/util/Property;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/PropertyValuesHolder;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    iget-object v5, v0, Lv5/p;->Z:Lv5/p$a;

    .line 275
    .line 276
    aget v15, v4, v21

    .line 277
    .line 278
    const/16 v17, 0x5

    .line 279
    .line 280
    aget v4, v4, v17

    .line 281
    .line 282
    move-object/from16 v19, v10

    .line 283
    .line 284
    aget v10, v16, v21

    .line 285
    .line 286
    move-object/from16 v23, v11

    .line 287
    .line 288
    aget v11, v16, v17

    .line 289
    .line 290
    invoke-virtual {v5, v15, v4, v10, v11}, Lv5/p$a;->d(FFFF)Landroid/graphics/Path;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    sget-object v5, Lv5/e;->j0:Lv5/e$b;

    .line 295
    .line 296
    const/4 v10, 0x0

    .line 297
    invoke-static {v5, v10, v4}, Landroid/animation/PropertyValuesHolder;->ofObject(Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/PropertyValuesHolder;

    .line 298
    .line 299
    .line 300
    move-result-object v4

    .line 301
    filled-new-array {v3, v4}, [Landroid/animation/PropertyValuesHolder;

    .line 302
    .line 303
    .line 304
    move-result-object v3

    .line 305
    invoke-static {v12, v3}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 306
    .line 307
    .line 308
    move-result-object v10

    .line 309
    move-object v3, v13

    .line 310
    new-instance v13, Lv5/e$d;

    .line 311
    .line 312
    iget-boolean v4, v0, Lv5/e;->e0:Z

    .line 313
    .line 314
    move-object/from16 v16, v12

    .line 315
    .line 316
    move-object/from16 v17, v19

    .line 317
    .line 318
    move-object/from16 v15, v23

    .line 319
    .line 320
    move/from16 v19, v4

    .line 321
    .line 322
    const/high16 v4, 0x3f800000    # 1.0f

    .line 323
    .line 324
    invoke-direct/range {v13 .. v19}, Lv5/e$d;-><init>(Landroid/view/View;Lv5/e$f;Lv5/e$e;Landroid/graphics/Matrix;ZZ)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v10, v13}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v10, v13}, Landroid/animation/Animator;->addPauseListener(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 331
    .line 332
    .line 333
    :goto_3
    iget-object v2, v2, Lv5/v;->b:Landroid/view/View;

    .line 334
    .line 335
    sget-boolean v5, Lv5/e;->k0:Z

    .line 336
    .line 337
    if-eqz v18, :cond_21

    .line 338
    .line 339
    if-eqz v10, :cond_21

    .line 340
    .line 341
    iget-boolean v11, v0, Lv5/e;->e0:Z

    .line 342
    .line 343
    if-eqz v11, :cond_21

    .line 344
    .line 345
    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v3

    .line 349
    check-cast v3, Landroid/graphics/Matrix;

    .line 350
    .line 351
    new-instance v8, Landroid/graphics/Matrix;

    .line 352
    .line 353
    invoke-direct {v8, v3}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 354
    .line 355
    .line 356
    sget-object v3, Lv5/x;->a:Lv5/x$a;

    .line 357
    .line 358
    invoke-virtual {v1, v8}, Landroid/view/View;->transformMatrixToLocal(Landroid/graphics/Matrix;)V

    .line 359
    .line 360
    .line 361
    sget v3, Lv5/l;->g:I

    .line 362
    .line 363
    invoke-virtual {v14}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    instance-of v3, v3, Landroid/view/ViewGroup;

    .line 368
    .line 369
    if-eqz v3, :cond_20

    .line 370
    .line 371
    sget v3, Lv5/k;->c:I

    .line 372
    .line 373
    const v3, 0x7f0a0411

    .line 374
    .line 375
    .line 376
    invoke-virtual {v1, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v9

    .line 380
    check-cast v9, Lv5/k;

    .line 381
    .line 382
    const v11, 0x7f0a0410

    .line 383
    .line 384
    .line 385
    invoke-virtual {v14, v11}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v11

    .line 389
    check-cast v11, Lv5/l;

    .line 390
    .line 391
    if-eqz v11, :cond_d

    .line 392
    .line 393
    invoke-virtual {v11}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 394
    .line 395
    .line 396
    move-result-object v12

    .line 397
    check-cast v12, Lv5/k;

    .line 398
    .line 399
    if-eq v12, v9, :cond_d

    .line 400
    .line 401
    iget v13, v11, Lv5/l;->d:I

    .line 402
    .line 403
    invoke-virtual {v12, v11}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 404
    .line 405
    .line 406
    const/4 v11, 0x0

    .line 407
    goto :goto_4

    .line 408
    :cond_d
    const/4 v13, 0x0

    .line 409
    :goto_4
    if-nez v11, :cond_1d

    .line 410
    .line 411
    new-instance v11, Lv5/l;

    .line 412
    .line 413
    invoke-direct {v11, v14}, Lv5/l;-><init>(Landroid/view/View;)V

    .line 414
    .line 415
    .line 416
    iput-object v8, v11, Lv5/l;->e:Landroid/graphics/Matrix;

    .line 417
    .line 418
    if-nez v9, :cond_e

    .line 419
    .line 420
    new-instance v9, Lv5/k;

    .line 421
    .line 422
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 423
    .line 424
    .line 425
    move-result-object v8

    .line 426
    invoke-direct {v9, v8}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 427
    .line 428
    .line 429
    const/4 v8, 0x0

    .line 430
    invoke-virtual {v9, v8}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 431
    .line 432
    .line 433
    iput-object v1, v9, Lv5/k;->a:Landroid/view/ViewGroup;

    .line 434
    .line 435
    invoke-virtual {v1, v3, v9}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    invoke-static {v1, v9}, Lx2/E;->a(Landroid/view/ViewGroup;Landroid/view/View;)V

    .line 439
    .line 440
    .line 441
    const/4 v3, 0x1

    .line 442
    iput-boolean v3, v9, Lv5/k;->b:Z

    .line 443
    .line 444
    goto :goto_5

    .line 445
    :cond_e
    iget-boolean v3, v9, Lv5/k;->b:Z

    .line 446
    .line 447
    if-eqz v3, :cond_1c

    .line 448
    .line 449
    iget-object v3, v9, Lv5/k;->a:Landroid/view/ViewGroup;

    .line 450
    .line 451
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 452
    .line 453
    .line 454
    move-result-object v8

    .line 455
    invoke-virtual {v8, v9}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 459
    .line 460
    .line 461
    move-result-object v3

    .line 462
    invoke-virtual {v3, v9}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    .line 463
    .line 464
    .line 465
    :goto_5
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 466
    .line 467
    .line 468
    move-result v3

    .line 469
    invoke-virtual {v9}, Landroid/view/View;->getTop()I

    .line 470
    .line 471
    .line 472
    move-result v8

    .line 473
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 474
    .line 475
    .line 476
    move-result v12

    .line 477
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 478
    .line 479
    .line 480
    move-result v15

    .line 481
    add-int/2addr v15, v12

    .line 482
    invoke-virtual {v9}, Landroid/view/View;->getTop()I

    .line 483
    .line 484
    .line 485
    move-result v12

    .line 486
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 487
    .line 488
    .line 489
    move-result v16

    .line 490
    add-int v12, v16, v12

    .line 491
    .line 492
    invoke-virtual {v9, v3, v8, v15, v12}, Landroid/view/View;->setLeftTopRightBottom(IIII)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v11}, Landroid/view/View;->getLeft()I

    .line 496
    .line 497
    .line 498
    move-result v3

    .line 499
    invoke-virtual {v11}, Landroid/view/View;->getTop()I

    .line 500
    .line 501
    .line 502
    move-result v8

    .line 503
    invoke-virtual {v11}, Landroid/view/View;->getLeft()I

    .line 504
    .line 505
    .line 506
    move-result v12

    .line 507
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 508
    .line 509
    .line 510
    move-result v15

    .line 511
    add-int/2addr v15, v12

    .line 512
    invoke-virtual {v11}, Landroid/view/View;->getTop()I

    .line 513
    .line 514
    .line 515
    move-result v12

    .line 516
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    add-int/2addr v1, v12

    .line 521
    invoke-virtual {v11, v3, v8, v15, v1}, Landroid/view/View;->setLeftTopRightBottom(IIII)V

    .line 522
    .line 523
    .line 524
    new-instance v1, Ljava/util/ArrayList;

    .line 525
    .line 526
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 527
    .line 528
    .line 529
    iget-object v3, v11, Lv5/l;->c:Landroid/view/View;

    .line 530
    .line 531
    invoke-static {v3, v1}, Lv5/k;->a(Landroid/view/View;Ljava/util/ArrayList;)V

    .line 532
    .line 533
    .line 534
    new-instance v3, Ljava/util/ArrayList;

    .line 535
    .line 536
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 537
    .line 538
    .line 539
    invoke-virtual {v9}, Landroid/view/ViewGroup;->getChildCount()I

    .line 540
    .line 541
    .line 542
    move-result v8

    .line 543
    const/16 v20, 0x1

    .line 544
    .line 545
    add-int/lit8 v8, v8, -0x1

    .line 546
    .line 547
    move v12, v8

    .line 548
    const/4 v8, 0x0

    .line 549
    :goto_6
    if-gt v8, v12, :cond_19

    .line 550
    .line 551
    add-int v15, v8, v12

    .line 552
    .line 553
    div-int/lit8 v15, v15, 0x2

    .line 554
    .line 555
    invoke-virtual {v9, v15}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 556
    .line 557
    .line 558
    move-result-object v16

    .line 559
    move-object/from16 v4, v16

    .line 560
    .line 561
    check-cast v4, Lv5/l;

    .line 562
    .line 563
    iget-object v4, v4, Lv5/l;->c:Landroid/view/View;

    .line 564
    .line 565
    invoke-static {v4, v3}, Lv5/k;->a(Landroid/view/View;Ljava/util/ArrayList;)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 569
    .line 570
    .line 571
    move-result v4

    .line 572
    if-nez v4, :cond_18

    .line 573
    .line 574
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 575
    .line 576
    .line 577
    move-result v4

    .line 578
    if-nez v4, :cond_18

    .line 579
    .line 580
    const/4 v4, 0x0

    .line 581
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v0

    .line 585
    move/from16 p2, v5

    .line 586
    .line 587
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 588
    .line 589
    .line 590
    move-result-object v5

    .line 591
    if-eq v0, v5, :cond_f

    .line 592
    .line 593
    move-object/from16 p1, v1

    .line 594
    .line 595
    move-object/from16 v16, v3

    .line 596
    .line 597
    goto :goto_8

    .line 598
    :cond_f
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 599
    .line 600
    .line 601
    move-result v0

    .line 602
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 603
    .line 604
    .line 605
    move-result v5

    .line 606
    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    .line 607
    .line 608
    .line 609
    move-result v0

    .line 610
    const/4 v5, 0x1

    .line 611
    :goto_7
    if-ge v5, v0, :cond_16

    .line 612
    .line 613
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    move-result-object v16

    .line 617
    move-object/from16 v4, v16

    .line 618
    .line 619
    check-cast v4, Landroid/view/View;

    .line 620
    .line 621
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v16

    .line 625
    move-object/from16 p1, v1

    .line 626
    .line 627
    move-object/from16 v1, v16

    .line 628
    .line 629
    check-cast v1, Landroid/view/View;

    .line 630
    .line 631
    if-eq v4, v1, :cond_15

    .line 632
    .line 633
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    check-cast v0, Landroid/view/ViewGroup;

    .line 638
    .line 639
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 640
    .line 641
    .line 642
    move-result v5

    .line 643
    invoke-virtual {v4}, Landroid/view/View;->getZ()F

    .line 644
    .line 645
    .line 646
    move-result v16

    .line 647
    invoke-virtual {v1}, Landroid/view/View;->getZ()F

    .line 648
    .line 649
    .line 650
    move-result v17

    .line 651
    cmpl-float v16, v16, v17

    .line 652
    .line 653
    if-eqz v16, :cond_11

    .line 654
    .line 655
    invoke-virtual {v4}, Landroid/view/View;->getZ()F

    .line 656
    .line 657
    .line 658
    move-result v0

    .line 659
    invoke-virtual {v1}, Landroid/view/View;->getZ()F

    .line 660
    .line 661
    .line 662
    move-result v1

    .line 663
    cmpl-float v0, v0, v1

    .line 664
    .line 665
    move-object/from16 v16, v3

    .line 666
    .line 667
    if-lez v0, :cond_12

    .line 668
    .line 669
    :cond_10
    :goto_8
    const/16 v20, 0x1

    .line 670
    .line 671
    goto :goto_b

    .line 672
    :cond_11
    move-object/from16 v16, v3

    .line 673
    .line 674
    const/4 v3, 0x0

    .line 675
    :goto_9
    if-ge v3, v5, :cond_10

    .line 676
    .line 677
    move/from16 v17, v5

    .line 678
    .line 679
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildDrawingOrder(I)I

    .line 680
    .line 681
    .line 682
    move-result v5

    .line 683
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 684
    .line 685
    .line 686
    move-result-object v5

    .line 687
    if-ne v5, v4, :cond_13

    .line 688
    .line 689
    :cond_12
    const/16 v20, 0x1

    .line 690
    .line 691
    goto :goto_a

    .line 692
    :cond_13
    if-ne v5, v1, :cond_14

    .line 693
    .line 694
    goto :goto_8

    .line 695
    :cond_14
    const/16 v20, 0x1

    .line 696
    .line 697
    add-int/lit8 v3, v3, 0x1

    .line 698
    .line 699
    move/from16 v5, v17

    .line 700
    .line 701
    goto :goto_9

    .line 702
    :cond_15
    move-object/from16 v16, v3

    .line 703
    .line 704
    const/16 v20, 0x1

    .line 705
    .line 706
    add-int/lit8 v5, v5, 0x1

    .line 707
    .line 708
    move-object/from16 v1, p1

    .line 709
    .line 710
    const/4 v4, 0x0

    .line 711
    goto :goto_7

    .line 712
    :cond_16
    move-object/from16 p1, v1

    .line 713
    .line 714
    move-object/from16 v16, v3

    .line 715
    .line 716
    const/16 v20, 0x1

    .line 717
    .line 718
    invoke-virtual/range {v16 .. v16}, Ljava/util/ArrayList;->size()I

    .line 719
    .line 720
    .line 721
    move-result v1

    .line 722
    if-ne v1, v0, :cond_17

    .line 723
    .line 724
    goto :goto_b

    .line 725
    :cond_17
    :goto_a
    add-int/lit8 v15, v15, -0x1

    .line 726
    .line 727
    move v12, v15

    .line 728
    goto :goto_c

    .line 729
    :cond_18
    move-object/from16 p1, v1

    .line 730
    .line 731
    move-object/from16 v16, v3

    .line 732
    .line 733
    move/from16 p2, v5

    .line 734
    .line 735
    goto :goto_8

    .line 736
    :goto_b
    add-int/lit8 v15, v15, 0x1

    .line 737
    .line 738
    move v8, v15

    .line 739
    :goto_c
    invoke-virtual/range {v16 .. v16}, Ljava/util/ArrayList;->clear()V

    .line 740
    .line 741
    .line 742
    move-object/from16 v0, p0

    .line 743
    .line 744
    move-object/from16 v1, p1

    .line 745
    .line 746
    move/from16 v5, p2

    .line 747
    .line 748
    move-object/from16 v3, v16

    .line 749
    .line 750
    const/high16 v4, 0x3f800000    # 1.0f

    .line 751
    .line 752
    goto/16 :goto_6

    .line 753
    .line 754
    :cond_19
    move/from16 p2, v5

    .line 755
    .line 756
    if-ltz v8, :cond_1b

    .line 757
    .line 758
    invoke-virtual {v9}, Landroid/view/ViewGroup;->getChildCount()I

    .line 759
    .line 760
    .line 761
    move-result v0

    .line 762
    if-lt v8, v0, :cond_1a

    .line 763
    .line 764
    goto :goto_d

    .line 765
    :cond_1a
    invoke-virtual {v9, v11, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 766
    .line 767
    .line 768
    goto :goto_e

    .line 769
    :cond_1b
    :goto_d
    invoke-virtual {v9, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 770
    .line 771
    .line 772
    :goto_e
    iput v13, v11, Lv5/l;->d:I

    .line 773
    .line 774
    goto :goto_f

    .line 775
    :cond_1c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 776
    .line 777
    const-string v1, "This GhostViewHolder is detached!"

    .line 778
    .line 779
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 780
    .line 781
    .line 782
    throw v0

    .line 783
    :cond_1d
    move/from16 p2, v5

    .line 784
    .line 785
    iput-object v8, v11, Lv5/l;->e:Landroid/graphics/Matrix;

    .line 786
    .line 787
    :goto_f
    iget v0, v11, Lv5/l;->d:I

    .line 788
    .line 789
    const/16 v20, 0x1

    .line 790
    .line 791
    add-int/lit8 v0, v0, 0x1

    .line 792
    .line 793
    iput v0, v11, Lv5/l;->d:I

    .line 794
    .line 795
    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 796
    .line 797
    .line 798
    move-result-object v0

    .line 799
    check-cast v0, Landroid/view/ViewGroup;

    .line 800
    .line 801
    iput-object v0, v11, Lv5/l;->a:Landroid/view/ViewGroup;

    .line 802
    .line 803
    iput-object v2, v11, Lv5/l;->b:Landroid/view/View;

    .line 804
    .line 805
    move-object/from16 v0, p0

    .line 806
    .line 807
    :goto_10
    iget-object v1, v0, Lv5/p;->k:Lv5/u;

    .line 808
    .line 809
    if-eqz v1, :cond_1e

    .line 810
    .line 811
    move-object v0, v1

    .line 812
    goto :goto_10

    .line 813
    :cond_1e
    new-instance v1, Lv5/e$c;

    .line 814
    .line 815
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 816
    .line 817
    .line 818
    iput-object v14, v1, Lv5/e$c;->a:Landroid/view/View;

    .line 819
    .line 820
    iput-object v11, v1, Lv5/e$c;->b:Lv5/l;

    .line 821
    .line 822
    invoke-virtual {v0, v1}, Lv5/p;->a(Lv5/p$d;)V

    .line 823
    .line 824
    .line 825
    if-eqz p2, :cond_22

    .line 826
    .line 827
    if-eq v2, v14, :cond_1f

    .line 828
    .line 829
    const/4 v0, 0x0

    .line 830
    invoke-virtual {v2, v0}, Landroid/view/View;->setTransitionAlpha(F)V

    .line 831
    .line 832
    .line 833
    :cond_1f
    const/high16 v4, 0x3f800000    # 1.0f

    .line 834
    .line 835
    invoke-virtual {v14, v4}, Landroid/view/View;->setTransitionAlpha(F)V

    .line 836
    .line 837
    .line 838
    return-object v10

    .line 839
    :cond_20
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 840
    .line 841
    const-string v1, "Ghosted views must be parented by a ViewGroup"

    .line 842
    .line 843
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    throw v0

    .line 847
    :cond_21
    move/from16 p2, v5

    .line 848
    .line 849
    if-nez p2, :cond_22

    .line 850
    .line 851
    invoke-virtual {v9, v2}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 852
    .line 853
    .line 854
    :cond_22
    return-object v10

    .line 855
    :goto_11
    return-object v22
.end method

.method public final r()[Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lv5/e;->h0:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
