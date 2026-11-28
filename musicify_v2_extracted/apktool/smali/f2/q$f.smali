.class public final Lf2/q$f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public a:Lc2/f;

.field public b:Lc2/f;

.field public c:Landroidx/constraintlayout/widget/c;

.field public d:Landroidx/constraintlayout/widget/c;

.field public e:I

.field public f:I

.field public final synthetic g:Lf2/q;


# direct methods
.method public constructor <init>(Lf2/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf2/q$f;->g:Lf2/q;

    .line 5
    .line 6
    new-instance p1, Lc2/f;

    .line 7
    .line 8
    invoke-direct {p1}, Lc2/f;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lf2/q$f;->a:Lc2/f;

    .line 12
    .line 13
    new-instance p1, Lc2/f;

    .line 14
    .line 15
    invoke-direct {p1}, Lc2/f;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lf2/q$f;->b:Lc2/f;

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, Lf2/q$f;->c:Landroidx/constraintlayout/widget/c;

    .line 22
    .line 23
    iput-object p1, p0, Lf2/q$f;->d:Landroidx/constraintlayout/widget/c;

    .line 24
    .line 25
    return-void
.end method

.method public static c(Lc2/f;Lc2/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object v2, p1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0, v1}, Lc2/e;->k(Lc2/e;Ljava/util/HashMap;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_5

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lc2/e;

    .line 34
    .line 35
    instance-of v3, v2, Lc2/a;

    .line 36
    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    new-instance v3, Lc2/a;

    .line 40
    .line 41
    invoke-direct {v3}, Lc2/a;-><init>()V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_0
    instance-of v3, v2, Lc2/h;

    .line 46
    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    new-instance v3, Lc2/h;

    .line 50
    .line 51
    invoke-direct {v3}, Lc2/h;-><init>()V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    instance-of v3, v2, Lc2/g;

    .line 56
    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    new-instance v3, Lc2/g;

    .line 60
    .line 61
    invoke-direct {v3}, Lc2/g;-><init>()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    instance-of v3, v2, Lc2/l;

    .line 66
    .line 67
    if-eqz v3, :cond_3

    .line 68
    .line 69
    new-instance v3, Lc2/l;

    .line 70
    .line 71
    invoke-direct {v3}, Lc2/m;-><init>()V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    instance-of v3, v2, Lc2/i;

    .line 76
    .line 77
    if-eqz v3, :cond_4

    .line 78
    .line 79
    new-instance v3, Lc2/j;

    .line 80
    .line 81
    invoke-direct {v3}, Lc2/j;-><init>()V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    new-instance v3, Lc2/e;

    .line 86
    .line 87
    invoke-direct {v3}, Lc2/e;-><init>()V

    .line 88
    .line 89
    .line 90
    :goto_1
    invoke-virtual {p1, v3}, Lc2/n;->a(Lc2/e;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_6

    .line 106
    .line 107
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Lc2/e;

    .line 112
    .line 113
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Lc2/e;

    .line 118
    .line 119
    invoke-virtual {v0, p1, v1}, Lc2/e;->k(Lc2/e;Ljava/util/HashMap;)V

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_6
    return-void
.end method

.method public static d(Lc2/f;Landroid/view/View;)Lc2/e;
    .locals 4

    .line 1
    iget-object v0, p0, Lc2/e;->i0:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    iget-object p0, p0, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lc2/e;

    .line 20
    .line 21
    iget-object v3, v2, Lc2/e;->i0:Ljava/lang/Object;

    .line 22
    .line 23
    if-ne v3, p1, :cond_1

    .line 24
    .line 25
    return-object v2

    .line 26
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method


# virtual methods
.method public final a()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lf2/q$f;->g:Lf2/q;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    iget-object v3, v1, Lf2/q;->h0:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    .line 12
    .line 13
    .line 14
    new-instance v3, Landroid/util/SparseArray;

    .line 15
    .line 16
    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    .line 17
    .line 18
    .line 19
    new-array v4, v2, [I

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    :goto_0
    if-ge v6, v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    new-instance v8, Lf2/n;

    .line 29
    .line 30
    invoke-direct {v8, v7}, Lf2/n;-><init>(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v7}, Landroid/view/View;->getId()I

    .line 34
    .line 35
    .line 36
    move-result v9

    .line 37
    aput v9, v4, v6

    .line 38
    .line 39
    invoke-virtual {v3, v9, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v9, v1, Lf2/q;->h0:Ljava/util/HashMap;

    .line 43
    .line 44
    invoke-virtual {v9, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    add-int/lit8 v6, v6, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 v6, 0x0

    .line 51
    :goto_1
    if-ge v6, v2, :cond_10

    .line 52
    .line 53
    invoke-virtual {v1, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    iget-object v9, v1, Lf2/q;->h0:Ljava/util/HashMap;

    .line 58
    .line 59
    invoke-virtual {v9, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    check-cast v9, Lf2/n;

    .line 64
    .line 65
    if-nez v9, :cond_1

    .line 66
    .line 67
    move-object/from16 v16, v4

    .line 68
    .line 69
    goto/16 :goto_4

    .line 70
    .line 71
    :cond_1
    iget-object v10, v0, Lf2/q$f;->c:Landroidx/constraintlayout/widget/c;

    .line 72
    .line 73
    iget-object v11, v9, Lf2/n;->h:Lf2/l;

    .line 74
    .line 75
    iget-object v12, v9, Lf2/n;->f:Lf2/r;

    .line 76
    .line 77
    if-eqz v10, :cond_b

    .line 78
    .line 79
    iget-object v10, v0, Lf2/q$f;->a:Lc2/f;

    .line 80
    .line 81
    invoke-static {v10, v8}, Lf2/q$f;->d(Lc2/f;Landroid/view/View;)Lc2/e;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    if-eqz v10, :cond_a

    .line 86
    .line 87
    invoke-static {v1, v10}, Lf2/q;->q(Lf2/q;Lc2/e;)Landroid/graphics/Rect;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    iget-object v13, v0, Lf2/q$f;->c:Landroidx/constraintlayout/widget/c;

    .line 92
    .line 93
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 94
    .line 95
    .line 96
    move-result v14

    .line 97
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 98
    .line 99
    .line 100
    move-result v15

    .line 101
    iget v5, v13, Landroidx/constraintlayout/widget/c;->c:I

    .line 102
    .line 103
    if-eqz v5, :cond_2

    .line 104
    .line 105
    iget-object v7, v9, Lf2/n;->a:Landroid/graphics/Rect;

    .line 106
    .line 107
    invoke-static {v10, v7, v5, v14, v15}, Lf2/n;->f(Landroid/graphics/Rect;Landroid/graphics/Rect;III)V

    .line 108
    .line 109
    .line 110
    :cond_2
    const/4 v7, 0x0

    .line 111
    iput v7, v12, Lf2/r;->c:F

    .line 112
    .line 113
    iput v7, v12, Lf2/r;->d:F

    .line 114
    .line 115
    invoke-virtual {v9, v12}, Lf2/n;->e(Lf2/r;)V

    .line 116
    .line 117
    .line 118
    iget v7, v10, Landroid/graphics/Rect;->left:I

    .line 119
    .line 120
    int-to-float v7, v7

    .line 121
    iget v14, v10, Landroid/graphics/Rect;->top:I

    .line 122
    .line 123
    int-to-float v14, v14

    .line 124
    invoke-virtual {v10}, Landroid/graphics/Rect;->width()I

    .line 125
    .line 126
    .line 127
    move-result v15

    .line 128
    int-to-float v15, v15

    .line 129
    move-object/from16 v16, v4

    .line 130
    .line 131
    invoke-virtual {v10}, Landroid/graphics/Rect;->height()I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    int-to-float v4, v4

    .line 136
    invoke-virtual {v12, v7, v14, v15, v4}, Lf2/r;->n(FFFF)V

    .line 137
    .line 138
    .line 139
    iget v4, v9, Lf2/n;->c:I

    .line 140
    .line 141
    invoke-virtual {v13, v4}, Landroidx/constraintlayout/widget/c;->i(I)Landroidx/constraintlayout/widget/c$a;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-virtual {v12, v4}, Lf2/r;->a(Landroidx/constraintlayout/widget/c$a;)V

    .line 146
    .line 147
    .line 148
    iget-object v7, v4, Landroidx/constraintlayout/widget/c$a;->d:Landroidx/constraintlayout/widget/c$c;

    .line 149
    .line 150
    iget v12, v7, Landroidx/constraintlayout/widget/c$c;->g:F

    .line 151
    .line 152
    iput v12, v9, Lf2/n;->l:F

    .line 153
    .line 154
    iget v12, v9, Lf2/n;->c:I

    .line 155
    .line 156
    invoke-virtual {v11, v10, v13, v5, v12}, Lf2/l;->n(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/c;II)V

    .line 157
    .line 158
    .line 159
    iget-object v4, v4, Landroidx/constraintlayout/widget/c$a;->f:Landroidx/constraintlayout/widget/c$e;

    .line 160
    .line 161
    iget v4, v4, Landroidx/constraintlayout/widget/c$e;->i:I

    .line 162
    .line 163
    iput v4, v9, Lf2/n;->C:I

    .line 164
    .line 165
    iget v4, v7, Landroidx/constraintlayout/widget/c$c;->j:I

    .line 166
    .line 167
    iput v4, v9, Lf2/n;->E:I

    .line 168
    .line 169
    iget v4, v7, Landroidx/constraintlayout/widget/c$c;->i:F

    .line 170
    .line 171
    iput v4, v9, Lf2/n;->F:F

    .line 172
    .line 173
    iget-object v4, v9, Lf2/n;->b:Landroid/view/View;

    .line 174
    .line 175
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    iget v5, v7, Landroidx/constraintlayout/widget/c$c;->l:I

    .line 180
    .line 181
    iget-object v10, v7, Landroidx/constraintlayout/widget/c$c;->k:Ljava/lang/String;

    .line 182
    .line 183
    iget v7, v7, Landroidx/constraintlayout/widget/c$c;->m:I

    .line 184
    .line 185
    const/4 v11, -0x2

    .line 186
    if-eq v5, v11, :cond_9

    .line 187
    .line 188
    const/4 v11, -0x1

    .line 189
    if-eq v5, v11, :cond_8

    .line 190
    .line 191
    if-eqz v5, :cond_7

    .line 192
    .line 193
    const/4 v4, 0x1

    .line 194
    if-eq v5, v4, :cond_6

    .line 195
    .line 196
    const/4 v4, 0x2

    .line 197
    if-eq v5, v4, :cond_5

    .line 198
    .line 199
    const/4 v4, 0x4

    .line 200
    if-eq v5, v4, :cond_4

    .line 201
    .line 202
    const/4 v4, 0x5

    .line 203
    if-eq v5, v4, :cond_3

    .line 204
    .line 205
    const/4 v4, 0x0

    .line 206
    goto :goto_2

    .line 207
    :cond_3
    new-instance v4, Landroid/view/animation/OvershootInterpolator;

    .line 208
    .line 209
    invoke-direct {v4}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    .line 210
    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_4
    new-instance v4, Landroid/view/animation/BounceInterpolator;

    .line 214
    .line 215
    invoke-direct {v4}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 216
    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_5
    new-instance v4, Landroid/view/animation/DecelerateInterpolator;

    .line 220
    .line 221
    invoke-direct {v4}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_6
    new-instance v4, Landroid/view/animation/AccelerateInterpolator;

    .line 226
    .line 227
    invoke-direct {v4}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 228
    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_7
    new-instance v4, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 232
    .line 233
    invoke-direct {v4}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 234
    .line 235
    .line 236
    goto :goto_2

    .line 237
    :cond_8
    invoke-static {v10}, LX1/c;->c(Ljava/lang/String;)LX1/c;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    new-instance v5, Lf2/m;

    .line 242
    .line 243
    invoke-direct {v5, v4}, Lf2/m;-><init>(LX1/c;)V

    .line 244
    .line 245
    .line 246
    move-object v4, v5

    .line 247
    goto :goto_2

    .line 248
    :cond_9
    invoke-static {v4, v7}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 249
    .line 250
    .line 251
    move-result-object v4

    .line 252
    :goto_2
    iput-object v4, v9, Lf2/n;->G:Landroid/view/animation/Interpolator;

    .line 253
    .line 254
    goto :goto_3

    .line 255
    :cond_a
    move-object/from16 v16, v4

    .line 256
    .line 257
    iget v4, v1, Lf2/q;->r0:I

    .line 258
    .line 259
    if-eqz v4, :cond_c

    .line 260
    .line 261
    invoke-static {}, Lf2/a;->a()V

    .line 262
    .line 263
    .line 264
    invoke-static {v8}, Lf2/a;->c(Landroid/view/View;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 268
    .line 269
    .line 270
    goto :goto_3

    .line 271
    :cond_b
    move-object/from16 v16, v4

    .line 272
    .line 273
    :cond_c
    :goto_3
    iget-object v4, v0, Lf2/q$f;->d:Landroidx/constraintlayout/widget/c;

    .line 274
    .line 275
    if-eqz v4, :cond_f

    .line 276
    .line 277
    iget-object v4, v0, Lf2/q$f;->b:Lc2/f;

    .line 278
    .line 279
    invoke-static {v4, v8}, Lf2/q$f;->d(Lc2/f;Landroid/view/View;)Lc2/e;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    if-eqz v4, :cond_e

    .line 284
    .line 285
    invoke-static {v1, v4}, Lf2/q;->q(Lf2/q;Lc2/e;)Landroid/graphics/Rect;

    .line 286
    .line 287
    .line 288
    move-result-object v4

    .line 289
    iget-object v5, v0, Lf2/q$f;->d:Landroidx/constraintlayout/widget/c;

    .line 290
    .line 291
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 292
    .line 293
    .line 294
    move-result v7

    .line 295
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 296
    .line 297
    .line 298
    move-result v8

    .line 299
    iget v10, v5, Landroidx/constraintlayout/widget/c;->c:I

    .line 300
    .line 301
    if-eqz v10, :cond_d

    .line 302
    .line 303
    iget-object v11, v9, Lf2/n;->a:Landroid/graphics/Rect;

    .line 304
    .line 305
    invoke-static {v4, v11, v10, v7, v8}, Lf2/n;->f(Landroid/graphics/Rect;Landroid/graphics/Rect;III)V

    .line 306
    .line 307
    .line 308
    iget-object v4, v9, Lf2/n;->a:Landroid/graphics/Rect;

    .line 309
    .line 310
    :cond_d
    iget-object v7, v9, Lf2/n;->g:Lf2/r;

    .line 311
    .line 312
    const/high16 v8, 0x3f800000    # 1.0f

    .line 313
    .line 314
    iput v8, v7, Lf2/r;->c:F

    .line 315
    .line 316
    iput v8, v7, Lf2/r;->d:F

    .line 317
    .line 318
    invoke-virtual {v9, v7}, Lf2/n;->e(Lf2/r;)V

    .line 319
    .line 320
    .line 321
    iget v8, v4, Landroid/graphics/Rect;->left:I

    .line 322
    .line 323
    int-to-float v8, v8

    .line 324
    iget v11, v4, Landroid/graphics/Rect;->top:I

    .line 325
    .line 326
    int-to-float v11, v11

    .line 327
    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    .line 328
    .line 329
    .line 330
    move-result v12

    .line 331
    int-to-float v12, v12

    .line 332
    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    .line 333
    .line 334
    .line 335
    move-result v13

    .line 336
    int-to-float v13, v13

    .line 337
    invoke-virtual {v7, v8, v11, v12, v13}, Lf2/r;->n(FFFF)V

    .line 338
    .line 339
    .line 340
    iget v8, v9, Lf2/n;->c:I

    .line 341
    .line 342
    invoke-virtual {v5, v8}, Landroidx/constraintlayout/widget/c;->i(I)Landroidx/constraintlayout/widget/c$a;

    .line 343
    .line 344
    .line 345
    move-result-object v8

    .line 346
    invoke-virtual {v7, v8}, Lf2/r;->a(Landroidx/constraintlayout/widget/c$a;)V

    .line 347
    .line 348
    .line 349
    iget-object v7, v9, Lf2/n;->i:Lf2/l;

    .line 350
    .line 351
    iget v8, v9, Lf2/n;->c:I

    .line 352
    .line 353
    invoke-virtual {v7, v4, v5, v10, v8}, Lf2/l;->n(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/c;II)V

    .line 354
    .line 355
    .line 356
    goto :goto_4

    .line 357
    :cond_e
    iget v4, v1, Lf2/q;->r0:I

    .line 358
    .line 359
    if-eqz v4, :cond_f

    .line 360
    .line 361
    invoke-static {}, Lf2/a;->a()V

    .line 362
    .line 363
    .line 364
    invoke-static {v8}, Lf2/a;->c(Landroid/view/View;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 368
    .line 369
    .line 370
    :cond_f
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 371
    .line 372
    move-object/from16 v4, v16

    .line 373
    .line 374
    goto/16 :goto_1

    .line 375
    .line 376
    :cond_10
    move-object/from16 v16, v4

    .line 377
    .line 378
    const/4 v5, 0x0

    .line 379
    :goto_5
    if-ge v5, v2, :cond_12

    .line 380
    .line 381
    aget v0, v16, v5

    .line 382
    .line 383
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    check-cast v0, Lf2/n;

    .line 388
    .line 389
    iget-object v1, v0, Lf2/n;->f:Lf2/r;

    .line 390
    .line 391
    iget v1, v1, Lf2/r;->l:I

    .line 392
    .line 393
    const/4 v11, -0x1

    .line 394
    if-eq v1, v11, :cond_11

    .line 395
    .line 396
    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    check-cast v1, Lf2/n;

    .line 401
    .line 402
    iget-object v4, v1, Lf2/n;->f:Lf2/r;

    .line 403
    .line 404
    iget-object v6, v0, Lf2/n;->f:Lf2/r;

    .line 405
    .line 406
    invoke-virtual {v6, v1, v4}, Lf2/r;->p(Lf2/n;Lf2/r;)V

    .line 407
    .line 408
    .line 409
    iget-object v0, v0, Lf2/n;->g:Lf2/r;

    .line 410
    .line 411
    iget-object v4, v1, Lf2/n;->g:Lf2/r;

    .line 412
    .line 413
    invoke-virtual {v0, v1, v4}, Lf2/r;->p(Lf2/n;Lf2/r;)V

    .line 414
    .line 415
    .line 416
    :cond_11
    add-int/lit8 v5, v5, 0x1

    .line 417
    .line 418
    goto :goto_5

    .line 419
    :cond_12
    return-void
.end method

.method public final b(II)V
    .locals 5

    .line 1
    iget-object v0, p0, Lf2/q$f;->g:Lf2/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->getOptimizationLevel()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget v2, v0, Lf2/q;->c0:I

    .line 8
    .line 9
    invoke-virtual {v0}, Lf2/q;->getStartState()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-ne v2, v3, :cond_7

    .line 14
    .line 15
    iget-object v2, p0, Lf2/q$f;->b:Lc2/f;

    .line 16
    .line 17
    iget-object v3, p0, Lf2/q$f;->d:Landroidx/constraintlayout/widget/c;

    .line 18
    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    iget v4, v3, Landroidx/constraintlayout/widget/c;->c:I

    .line 22
    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v4, p2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    move v4, p1

    .line 29
    :goto_1
    if-eqz v3, :cond_3

    .line 30
    .line 31
    iget v3, v3, Landroidx/constraintlayout/widget/c;->c:I

    .line 32
    .line 33
    if-nez v3, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    move v3, p1

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    :goto_2
    move v3, p2

    .line 39
    :goto_3
    invoke-virtual {v0, v2, v1, v4, v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(Lc2/f;III)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lf2/q$f;->c:Landroidx/constraintlayout/widget/c;

    .line 43
    .line 44
    if-eqz v2, :cond_6

    .line 45
    .line 46
    iget-object p0, p0, Lf2/q$f;->a:Lc2/f;

    .line 47
    .line 48
    iget v2, v2, Landroidx/constraintlayout/widget/c;->c:I

    .line 49
    .line 50
    if-nez v2, :cond_4

    .line 51
    .line 52
    move v3, p1

    .line 53
    goto :goto_4

    .line 54
    :cond_4
    move v3, p2

    .line 55
    :goto_4
    if-nez v2, :cond_5

    .line 56
    .line 57
    move p1, p2

    .line 58
    :cond_5
    invoke-virtual {v0, p0, v1, v3, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(Lc2/f;III)V

    .line 59
    .line 60
    .line 61
    :cond_6
    return-void

    .line 62
    :cond_7
    iget-object v2, p0, Lf2/q$f;->c:Landroidx/constraintlayout/widget/c;

    .line 63
    .line 64
    if-eqz v2, :cond_a

    .line 65
    .line 66
    iget-object v3, p0, Lf2/q$f;->a:Lc2/f;

    .line 67
    .line 68
    iget v2, v2, Landroidx/constraintlayout/widget/c;->c:I

    .line 69
    .line 70
    if-nez v2, :cond_8

    .line 71
    .line 72
    move v4, p1

    .line 73
    goto :goto_5

    .line 74
    :cond_8
    move v4, p2

    .line 75
    :goto_5
    if-nez v2, :cond_9

    .line 76
    .line 77
    move v2, p2

    .line 78
    goto :goto_6

    .line 79
    :cond_9
    move v2, p1

    .line 80
    :goto_6
    invoke-virtual {v0, v3, v1, v4, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(Lc2/f;III)V

    .line 81
    .line 82
    .line 83
    :cond_a
    iget-object v2, p0, Lf2/q$f;->b:Lc2/f;

    .line 84
    .line 85
    iget-object p0, p0, Lf2/q$f;->d:Landroidx/constraintlayout/widget/c;

    .line 86
    .line 87
    if-eqz p0, :cond_c

    .line 88
    .line 89
    iget v3, p0, Landroidx/constraintlayout/widget/c;->c:I

    .line 90
    .line 91
    if-nez v3, :cond_b

    .line 92
    .line 93
    goto :goto_7

    .line 94
    :cond_b
    move v3, p2

    .line 95
    goto :goto_8

    .line 96
    :cond_c
    :goto_7
    move v3, p1

    .line 97
    :goto_8
    if-eqz p0, :cond_d

    .line 98
    .line 99
    iget p0, p0, Landroidx/constraintlayout/widget/c;->c:I

    .line 100
    .line 101
    if-nez p0, :cond_e

    .line 102
    .line 103
    :cond_d
    move p1, p2

    .line 104
    :cond_e
    invoke-virtual {v0, v2, v1, v3, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(Lc2/f;III)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public final e(Landroidx/constraintlayout/widget/c;Landroidx/constraintlayout/widget/c;)V
    .locals 6

    .line 1
    iput-object p1, p0, Lf2/q$f;->c:Landroidx/constraintlayout/widget/c;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/q$f;->d:Landroidx/constraintlayout/widget/c;

    .line 4
    .line 5
    new-instance v0, Lc2/f;

    .line 6
    .line 7
    invoke-direct {v0}, Lc2/f;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lf2/q$f;->a:Lc2/f;

    .line 11
    .line 12
    new-instance v0, Lc2/f;

    .line 13
    .line 14
    invoke-direct {v0}, Lc2/f;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lf2/q$f;->b:Lc2/f;

    .line 18
    .line 19
    iget-object v1, p0, Lf2/q$f;->a:Lc2/f;

    .line 20
    .line 21
    sget-boolean v2, Lf2/q;->i1:Z

    .line 22
    .line 23
    iget-object v2, p0, Lf2/q$f;->g:Lf2/q;

    .line 24
    .line 25
    iget-object v3, v2, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 26
    .line 27
    iget-object v4, v3, Lc2/f;->z0:Ld2/b$b;

    .line 28
    .line 29
    iput-object v4, v1, Lc2/f;->z0:Ld2/b$b;

    .line 30
    .line 31
    iget-object v5, v1, Lc2/f;->x0:Ld2/e;

    .line 32
    .line 33
    iput-object v4, v5, Ld2/e;->f:Ld2/b$b;

    .line 34
    .line 35
    iget-object v3, v3, Lc2/f;->z0:Ld2/b$b;

    .line 36
    .line 37
    iput-object v3, v0, Lc2/f;->z0:Ld2/b$b;

    .line 38
    .line 39
    iget-object v0, v0, Lc2/f;->x0:Ld2/e;

    .line 40
    .line 41
    iput-object v3, v0, Ld2/e;->f:Ld2/b$b;

    .line 42
    .line 43
    iget-object v0, v1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lf2/q$f;->b:Lc2/f;

    .line 49
    .line 50
    iget-object v0, v0, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 53
    .line 54
    .line 55
    iget-object v0, v2, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 56
    .line 57
    iget-object v1, p0, Lf2/q$f;->a:Lc2/f;

    .line 58
    .line 59
    invoke-static {v0, v1}, Lf2/q$f;->c(Lc2/f;Lc2/f;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, v2, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 63
    .line 64
    iget-object v1, p0, Lf2/q$f;->b:Lc2/f;

    .line 65
    .line 66
    invoke-static {v0, v1}, Lf2/q$f;->c(Lc2/f;Lc2/f;)V

    .line 67
    .line 68
    .line 69
    iget v0, v2, Lf2/q;->l0:F

    .line 70
    .line 71
    float-to-double v0, v0

    .line 72
    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    .line 73
    .line 74
    cmpl-double v0, v0, v3

    .line 75
    .line 76
    if-lez v0, :cond_1

    .line 77
    .line 78
    if-eqz p1, :cond_0

    .line 79
    .line 80
    iget-object v0, p0, Lf2/q$f;->a:Lc2/f;

    .line 81
    .line 82
    invoke-virtual {p0, v0, p1}, Lf2/q$f;->g(Lc2/f;Landroidx/constraintlayout/widget/c;)V

    .line 83
    .line 84
    .line 85
    :cond_0
    iget-object p1, p0, Lf2/q$f;->b:Lc2/f;

    .line 86
    .line 87
    invoke-virtual {p0, p1, p2}, Lf2/q$f;->g(Lc2/f;Landroidx/constraintlayout/widget/c;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    iget-object v0, p0, Lf2/q$f;->b:Lc2/f;

    .line 92
    .line 93
    invoke-virtual {p0, v0, p2}, Lf2/q$f;->g(Lc2/f;Landroidx/constraintlayout/widget/c;)V

    .line 94
    .line 95
    .line 96
    if-eqz p1, :cond_2

    .line 97
    .line 98
    iget-object p2, p0, Lf2/q$f;->a:Lc2/f;

    .line 99
    .line 100
    invoke-virtual {p0, p2, p1}, Lf2/q$f;->g(Lc2/f;Landroidx/constraintlayout/widget/c;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    :goto_0
    iget-object p1, p0, Lf2/q$f;->a:Lc2/f;

    .line 104
    .line 105
    invoke-virtual {v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->f()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    iput-boolean p2, p1, Lc2/f;->A0:Z

    .line 110
    .line 111
    iget-object p1, p0, Lf2/q$f;->a:Lc2/f;

    .line 112
    .line 113
    iget-object p2, p1, Lc2/f;->w0:Ld2/b;

    .line 114
    .line 115
    invoke-virtual {p2, p1}, Ld2/b;->c(Lc2/f;)V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, Lf2/q$f;->b:Lc2/f;

    .line 119
    .line 120
    invoke-virtual {v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->f()Z

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    iput-boolean p2, p1, Lc2/f;->A0:Z

    .line 125
    .line 126
    iget-object p1, p0, Lf2/q$f;->b:Lc2/f;

    .line 127
    .line 128
    iget-object p2, p1, Lc2/f;->w0:Ld2/b;

    .line 129
    .line 130
    invoke-virtual {p2, p1}, Ld2/b;->c(Lc2/f;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    if-eqz p1, :cond_4

    .line 138
    .line 139
    iget p2, p1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 140
    .line 141
    const/4 v0, -0x2

    .line 142
    if-ne p2, v0, :cond_3

    .line 143
    .line 144
    iget-object p2, p0, Lf2/q$f;->a:Lc2/f;

    .line 145
    .line 146
    sget-object v1, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 147
    .line 148
    invoke-virtual {p2, v1}, Lc2/e;->S(Lc2/e$b;)V

    .line 149
    .line 150
    .line 151
    iget-object p2, p0, Lf2/q$f;->b:Lc2/f;

    .line 152
    .line 153
    invoke-virtual {p2, v1}, Lc2/e;->S(Lc2/e$b;)V

    .line 154
    .line 155
    .line 156
    :cond_3
    iget p1, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 157
    .line 158
    if-ne p1, v0, :cond_4

    .line 159
    .line 160
    iget-object p1, p0, Lf2/q$f;->a:Lc2/f;

    .line 161
    .line 162
    sget-object p2, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 163
    .line 164
    invoke-virtual {p1, p2}, Lc2/e;->U(Lc2/e$b;)V

    .line 165
    .line 166
    .line 167
    iget-object p0, p0, Lf2/q$f;->b:Lc2/f;

    .line 168
    .line 169
    invoke-virtual {p0, p2}, Lc2/e;->U(Lc2/e$b;)V

    .line 170
    .line 171
    .line 172
    :cond_4
    return-void
.end method

.method public final f()V
    .locals 13

    .line 1
    iget-object v0, p0, Lf2/q$f;->g:Lf2/q;

    .line 2
    .line 3
    iget v1, v0, Lf2/q;->e0:I

    .line 4
    .line 5
    iget v2, v0, Lf2/q;->f0:I

    .line 6
    .line 7
    invoke-static {v1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    invoke-static {v2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    iput v3, v0, Lf2/q;->S0:I

    .line 16
    .line 17
    iput v4, v0, Lf2/q;->T0:I

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->getOptimizationLevel()I

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v1, v2}, Lf2/q$f;->b(II)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    instance-of v5, v5, Lf2/q;

    .line 30
    .line 31
    const/4 v7, 0x1

    .line 32
    const/4 v8, 0x0

    .line 33
    if-eqz v5, :cond_0

    .line 34
    .line 35
    const/high16 v5, 0x40000000    # 2.0f

    .line 36
    .line 37
    if-ne v3, v5, :cond_0

    .line 38
    .line 39
    if-ne v4, v5, :cond_0

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_0
    invoke-virtual {p0, v1, v2}, Lf2/q$f;->b(II)V

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Lf2/q$f;->a:Lc2/f;

    .line 46
    .line 47
    invoke-virtual {v3}, Lc2/e;->v()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    iput v3, v0, Lf2/q;->O0:I

    .line 52
    .line 53
    iget-object v3, p0, Lf2/q$f;->a:Lc2/f;

    .line 54
    .line 55
    invoke-virtual {v3}, Lc2/e;->p()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    iput v3, v0, Lf2/q;->P0:I

    .line 60
    .line 61
    iget-object v3, p0, Lf2/q$f;->b:Lc2/f;

    .line 62
    .line 63
    invoke-virtual {v3}, Lc2/e;->v()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    iput v3, v0, Lf2/q;->Q0:I

    .line 68
    .line 69
    iget-object v3, p0, Lf2/q$f;->b:Lc2/f;

    .line 70
    .line 71
    invoke-virtual {v3}, Lc2/e;->p()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    iput v3, v0, Lf2/q;->R0:I

    .line 76
    .line 77
    iget v4, v0, Lf2/q;->O0:I

    .line 78
    .line 79
    iget v5, v0, Lf2/q;->Q0:I

    .line 80
    .line 81
    if-ne v4, v5, :cond_2

    .line 82
    .line 83
    iget v4, v0, Lf2/q;->P0:I

    .line 84
    .line 85
    if-eq v4, v3, :cond_1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    move v3, v8

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    :goto_0
    move v3, v7

    .line 91
    :goto_1
    iput-boolean v3, v0, Lf2/q;->N0:Z

    .line 92
    .line 93
    :goto_2
    iget v3, v0, Lf2/q;->O0:I

    .line 94
    .line 95
    iget v4, v0, Lf2/q;->P0:I

    .line 96
    .line 97
    iget v5, v0, Lf2/q;->S0:I

    .line 98
    .line 99
    const/high16 v6, -0x80000000

    .line 100
    .line 101
    if-eq v5, v6, :cond_3

    .line 102
    .line 103
    if-nez v5, :cond_4

    .line 104
    .line 105
    :cond_3
    int-to-float v5, v3

    .line 106
    iget v9, v0, Lf2/q;->U0:F

    .line 107
    .line 108
    iget v10, v0, Lf2/q;->Q0:I

    .line 109
    .line 110
    sub-int/2addr v10, v3

    .line 111
    int-to-float v3, v10

    .line 112
    mul-float/2addr v9, v3

    .line 113
    add-float/2addr v9, v5

    .line 114
    float-to-int v3, v9

    .line 115
    :cond_4
    iget v5, v0, Lf2/q;->T0:I

    .line 116
    .line 117
    if-eq v5, v6, :cond_5

    .line 118
    .line 119
    if-nez v5, :cond_6

    .line 120
    .line 121
    :cond_5
    int-to-float v5, v4

    .line 122
    iget v6, v0, Lf2/q;->U0:F

    .line 123
    .line 124
    iget v9, v0, Lf2/q;->R0:I

    .line 125
    .line 126
    sub-int/2addr v9, v4

    .line 127
    int-to-float v4, v9

    .line 128
    mul-float/2addr v6, v4

    .line 129
    add-float/2addr v6, v5

    .line 130
    float-to-int v4, v6

    .line 131
    :cond_6
    iget-object v5, p0, Lf2/q$f;->a:Lc2/f;

    .line 132
    .line 133
    iget-boolean v6, v5, Lc2/f;->J0:Z

    .line 134
    .line 135
    if-nez v6, :cond_8

    .line 136
    .line 137
    iget-object v6, p0, Lf2/q$f;->b:Lc2/f;

    .line 138
    .line 139
    iget-boolean v6, v6, Lc2/f;->J0:Z

    .line 140
    .line 141
    if-eqz v6, :cond_7

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_7
    move-object v6, v5

    .line 145
    move v5, v8

    .line 146
    goto :goto_4

    .line 147
    :cond_8
    :goto_3
    move-object v6, v5

    .line 148
    move v5, v7

    .line 149
    :goto_4
    iget-boolean v6, v6, Lc2/f;->K0:Z

    .line 150
    .line 151
    if-nez v6, :cond_a

    .line 152
    .line 153
    iget-object p0, p0, Lf2/q$f;->b:Lc2/f;

    .line 154
    .line 155
    iget-boolean p0, p0, Lc2/f;->K0:Z

    .line 156
    .line 157
    if-eqz p0, :cond_9

    .line 158
    .line 159
    goto :goto_5

    .line 160
    :cond_9
    move v6, v8

    .line 161
    goto :goto_6

    .line 162
    :cond_a
    :goto_5
    move v6, v7

    .line 163
    :goto_6
    invoke-virtual/range {v0 .. v6}, Landroidx/constraintlayout/widget/ConstraintLayout;->h(IIIIZZ)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    iget-object v1, v0, Lf2/q;->c1:Lf2/q$f;

    .line 171
    .line 172
    invoke-virtual {v1}, Lf2/q$f;->a()V

    .line 173
    .line 174
    .line 175
    iput-boolean v7, v0, Lf2/q;->p0:Z

    .line 176
    .line 177
    new-instance v1, Landroid/util/SparseArray;

    .line 178
    .line 179
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 180
    .line 181
    .line 182
    move v2, v8

    .line 183
    :goto_7
    iget-object v3, v0, Lf2/q;->h0:Ljava/util/HashMap;

    .line 184
    .line 185
    if-ge v2, p0, :cond_b

    .line 186
    .line 187
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    invoke-virtual {v4}, Landroid/view/View;->getId()I

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    check-cast v3, Lf2/n;

    .line 200
    .line 201
    invoke-virtual {v1, v5, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    add-int/lit8 v2, v2, 0x1

    .line 205
    .line 206
    goto :goto_7

    .line 207
    :cond_b
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    iget-object v4, v0, Lf2/q;->U:Lf2/s;

    .line 216
    .line 217
    iget-object v4, v4, Lf2/s;->c:Lf2/s$b;

    .line 218
    .line 219
    const/4 v5, -0x1

    .line 220
    if-eqz v4, :cond_c

    .line 221
    .line 222
    iget v4, v4, Lf2/s$b;->p:I

    .line 223
    .line 224
    goto :goto_8

    .line 225
    :cond_c
    move v4, v5

    .line 226
    :goto_8
    if-eq v4, v5, :cond_e

    .line 227
    .line 228
    move v6, v8

    .line 229
    :goto_9
    if-ge v6, p0, :cond_e

    .line 230
    .line 231
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 232
    .line 233
    .line 234
    move-result-object v9

    .line 235
    invoke-virtual {v3, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    check-cast v9, Lf2/n;

    .line 240
    .line 241
    if-eqz v9, :cond_d

    .line 242
    .line 243
    iput v4, v9, Lf2/n;->B:I

    .line 244
    .line 245
    :cond_d
    add-int/lit8 v6, v6, 0x1

    .line 246
    .line 247
    goto :goto_9

    .line 248
    :cond_e
    new-instance v4, Landroid/util/SparseBooleanArray;

    .line 249
    .line 250
    invoke-direct {v4}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v3}, Ljava/util/HashMap;->size()I

    .line 254
    .line 255
    .line 256
    move-result v6

    .line 257
    new-array v6, v6, [I

    .line 258
    .line 259
    move v9, v8

    .line 260
    move v10, v9

    .line 261
    :goto_a
    if-ge v9, p0, :cond_10

    .line 262
    .line 263
    invoke-virtual {v0, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 264
    .line 265
    .line 266
    move-result-object v11

    .line 267
    invoke-virtual {v3, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v11

    .line 271
    check-cast v11, Lf2/n;

    .line 272
    .line 273
    iget-object v12, v11, Lf2/n;->f:Lf2/r;

    .line 274
    .line 275
    iget v12, v12, Lf2/r;->l:I

    .line 276
    .line 277
    if-eq v12, v5, :cond_f

    .line 278
    .line 279
    invoke-virtual {v4, v12, v7}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 280
    .line 281
    .line 282
    add-int/lit8 v12, v10, 0x1

    .line 283
    .line 284
    iget-object v11, v11, Lf2/n;->f:Lf2/r;

    .line 285
    .line 286
    iget v11, v11, Lf2/r;->l:I

    .line 287
    .line 288
    aput v11, v6, v10

    .line 289
    .line 290
    move v10, v12

    .line 291
    :cond_f
    add-int/lit8 v9, v9, 0x1

    .line 292
    .line 293
    goto :goto_a

    .line 294
    :cond_10
    move v5, v8

    .line 295
    :goto_b
    if-ge v5, v10, :cond_12

    .line 296
    .line 297
    aget v9, v6, v5

    .line 298
    .line 299
    invoke-virtual {v0, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 300
    .line 301
    .line 302
    move-result-object v9

    .line 303
    invoke-virtual {v3, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v9

    .line 307
    check-cast v9, Lf2/n;

    .line 308
    .line 309
    if-nez v9, :cond_11

    .line 310
    .line 311
    goto :goto_c

    .line 312
    :cond_11
    iget-object v11, v0, Lf2/q;->U:Lf2/s;

    .line 313
    .line 314
    invoke-virtual {v11, v9}, Lf2/s;->e(Lf2/n;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 318
    .line 319
    .line 320
    invoke-virtual {v9, v1, v2}, Lf2/n;->g(II)V

    .line 321
    .line 322
    .line 323
    :goto_c
    add-int/lit8 v5, v5, 0x1

    .line 324
    .line 325
    goto :goto_b

    .line 326
    :cond_12
    move v5, v8

    .line 327
    :goto_d
    if-ge v5, p0, :cond_15

    .line 328
    .line 329
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 330
    .line 331
    .line 332
    move-result-object v6

    .line 333
    invoke-virtual {v3, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v9

    .line 337
    check-cast v9, Lf2/n;

    .line 338
    .line 339
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    .line 340
    .line 341
    .line 342
    move-result v6

    .line 343
    invoke-virtual {v4, v6}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 344
    .line 345
    .line 346
    move-result v6

    .line 347
    if-eqz v6, :cond_13

    .line 348
    .line 349
    goto :goto_e

    .line 350
    :cond_13
    if-eqz v9, :cond_14

    .line 351
    .line 352
    iget-object v6, v0, Lf2/q;->U:Lf2/s;

    .line 353
    .line 354
    invoke-virtual {v6, v9}, Lf2/s;->e(Lf2/n;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 358
    .line 359
    .line 360
    invoke-virtual {v9, v1, v2}, Lf2/n;->g(II)V

    .line 361
    .line 362
    .line 363
    :cond_14
    :goto_e
    add-int/lit8 v5, v5, 0x1

    .line 364
    .line 365
    goto :goto_d

    .line 366
    :cond_15
    iget-object v1, v0, Lf2/q;->U:Lf2/s;

    .line 367
    .line 368
    iget-object v1, v1, Lf2/s;->c:Lf2/s$b;

    .line 369
    .line 370
    const/4 v2, 0x0

    .line 371
    if-eqz v1, :cond_16

    .line 372
    .line 373
    iget v1, v1, Lf2/s$b;->i:F

    .line 374
    .line 375
    goto :goto_f

    .line 376
    :cond_16
    move v1, v2

    .line 377
    :goto_f
    cmpl-float v2, v1, v2

    .line 378
    .line 379
    if-eqz v2, :cond_20

    .line 380
    .line 381
    float-to-double v4, v1

    .line 382
    const-wide/16 v9, 0x0

    .line 383
    .line 384
    cmpg-double v2, v4, v9

    .line 385
    .line 386
    if-gez v2, :cond_17

    .line 387
    .line 388
    goto :goto_10

    .line 389
    :cond_17
    move v7, v8

    .line 390
    :goto_10
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 391
    .line 392
    .line 393
    move-result v1

    .line 394
    const v2, -0x800001

    .line 395
    .line 396
    .line 397
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    .line 398
    .line 399
    .line 400
    move v9, v2

    .line 401
    move v6, v4

    .line 402
    move v5, v8

    .line 403
    :goto_11
    const/high16 v10, 0x3f800000    # 1.0f

    .line 404
    .line 405
    if-ge v5, p0, :cond_1e

    .line 406
    .line 407
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 408
    .line 409
    .line 410
    move-result-object v11

    .line 411
    invoke-virtual {v3, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v11

    .line 415
    check-cast v11, Lf2/n;

    .line 416
    .line 417
    iget v12, v11, Lf2/n;->l:F

    .line 418
    .line 419
    invoke-static {v12}, Ljava/lang/Float;->isNaN(F)Z

    .line 420
    .line 421
    .line 422
    move-result v12

    .line 423
    if-nez v12, :cond_1c

    .line 424
    .line 425
    move v5, v8

    .line 426
    :goto_12
    if-ge v5, p0, :cond_19

    .line 427
    .line 428
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 429
    .line 430
    .line 431
    move-result-object v6

    .line 432
    invoke-virtual {v3, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v6

    .line 436
    check-cast v6, Lf2/n;

    .line 437
    .line 438
    iget v9, v6, Lf2/n;->l:F

    .line 439
    .line 440
    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    .line 441
    .line 442
    .line 443
    move-result v9

    .line 444
    if-nez v9, :cond_18

    .line 445
    .line 446
    iget v9, v6, Lf2/n;->l:F

    .line 447
    .line 448
    invoke-static {v4, v9}, Ljava/lang/Math;->min(FF)F

    .line 449
    .line 450
    .line 451
    move-result v4

    .line 452
    iget v6, v6, Lf2/n;->l:F

    .line 453
    .line 454
    invoke-static {v2, v6}, Ljava/lang/Math;->max(FF)F

    .line 455
    .line 456
    .line 457
    move-result v2

    .line 458
    :cond_18
    add-int/lit8 v5, v5, 0x1

    .line 459
    .line 460
    goto :goto_12

    .line 461
    :cond_19
    :goto_13
    if-ge v8, p0, :cond_20

    .line 462
    .line 463
    invoke-virtual {v0, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 464
    .line 465
    .line 466
    move-result-object v5

    .line 467
    invoke-virtual {v3, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    check-cast v5, Lf2/n;

    .line 472
    .line 473
    iget v6, v5, Lf2/n;->l:F

    .line 474
    .line 475
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 476
    .line 477
    .line 478
    move-result v6

    .line 479
    if-nez v6, :cond_1b

    .line 480
    .line 481
    sub-float v6, v10, v1

    .line 482
    .line 483
    div-float v6, v10, v6

    .line 484
    .line 485
    iput v6, v5, Lf2/n;->n:F

    .line 486
    .line 487
    if-eqz v7, :cond_1a

    .line 488
    .line 489
    iget v6, v5, Lf2/n;->l:F

    .line 490
    .line 491
    sub-float v6, v2, v6

    .line 492
    .line 493
    sub-float v9, v2, v4

    .line 494
    .line 495
    div-float/2addr v6, v9

    .line 496
    mul-float/2addr v6, v1

    .line 497
    sub-float v6, v1, v6

    .line 498
    .line 499
    iput v6, v5, Lf2/n;->m:F

    .line 500
    .line 501
    goto :goto_14

    .line 502
    :cond_1a
    iget v6, v5, Lf2/n;->l:F

    .line 503
    .line 504
    sub-float/2addr v6, v4

    .line 505
    mul-float/2addr v6, v1

    .line 506
    sub-float v9, v2, v4

    .line 507
    .line 508
    div-float/2addr v6, v9

    .line 509
    sub-float v6, v1, v6

    .line 510
    .line 511
    iput v6, v5, Lf2/n;->m:F

    .line 512
    .line 513
    :cond_1b
    :goto_14
    add-int/lit8 v8, v8, 0x1

    .line 514
    .line 515
    goto :goto_13

    .line 516
    :cond_1c
    iget-object v10, v11, Lf2/n;->g:Lf2/r;

    .line 517
    .line 518
    iget v11, v10, Lf2/r;->e:F

    .line 519
    .line 520
    iget v10, v10, Lf2/r;->f:F

    .line 521
    .line 522
    if-eqz v7, :cond_1d

    .line 523
    .line 524
    sub-float/2addr v10, v11

    .line 525
    goto :goto_15

    .line 526
    :cond_1d
    add-float/2addr v10, v11

    .line 527
    :goto_15
    invoke-static {v6, v10}, Ljava/lang/Math;->min(FF)F

    .line 528
    .line 529
    .line 530
    move-result v6

    .line 531
    invoke-static {v9, v10}, Ljava/lang/Math;->max(FF)F

    .line 532
    .line 533
    .line 534
    move-result v9

    .line 535
    add-int/lit8 v5, v5, 0x1

    .line 536
    .line 537
    goto/16 :goto_11

    .line 538
    .line 539
    :cond_1e
    :goto_16
    if-ge v8, p0, :cond_20

    .line 540
    .line 541
    invoke-virtual {v0, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 542
    .line 543
    .line 544
    move-result-object v2

    .line 545
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v2

    .line 549
    check-cast v2, Lf2/n;

    .line 550
    .line 551
    iget-object v4, v2, Lf2/n;->g:Lf2/r;

    .line 552
    .line 553
    iget v5, v4, Lf2/r;->e:F

    .line 554
    .line 555
    iget v4, v4, Lf2/r;->f:F

    .line 556
    .line 557
    if-eqz v7, :cond_1f

    .line 558
    .line 559
    sub-float/2addr v4, v5

    .line 560
    goto :goto_17

    .line 561
    :cond_1f
    add-float/2addr v4, v5

    .line 562
    :goto_17
    sub-float v5, v10, v1

    .line 563
    .line 564
    div-float v5, v10, v5

    .line 565
    .line 566
    iput v5, v2, Lf2/n;->n:F

    .line 567
    .line 568
    sub-float/2addr v4, v6

    .line 569
    mul-float/2addr v4, v1

    .line 570
    sub-float v5, v9, v6

    .line 571
    .line 572
    div-float/2addr v4, v5

    .line 573
    sub-float v4, v1, v4

    .line 574
    .line 575
    iput v4, v2, Lf2/n;->m:F

    .line 576
    .line 577
    add-int/lit8 v8, v8, 0x1

    .line 578
    .line 579
    goto :goto_16

    .line 580
    :cond_20
    return-void
.end method

.method public final g(Lc2/f;Landroidx/constraintlayout/widget/c;)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v6, Landroid/util/SparseArray;

    .line 3
    .line 4
    invoke-direct {v6}, Landroid/util/SparseArray;-><init>()V

    .line 5
    .line 6
    .line 7
    new-instance v5, Landroidx/constraintlayout/widget/d$a;

    .line 8
    .line 9
    invoke-direct {v5}, Landroidx/constraintlayout/widget/d$a;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v6}, Landroid/util/SparseArray;->clear()V

    .line 13
    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    invoke-virtual {v6, v7, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lf2/q$f;->g:Lf2/q;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {v6, v2, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    iget v2, p2, Landroidx/constraintlayout/widget/c;->c:I

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    iget-object p0, p0, Lf2/q$f;->b:Lc2/f;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroidx/constraintlayout/widget/ConstraintLayout;->getOptimizationLevel()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    const/high16 v4, 0x40000000    # 2.0f

    .line 45
    .line 46
    invoke-static {v3, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    invoke-static {v8, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    sget-boolean v8, Lf2/q;->i1:Z

    .line 59
    .line 60
    invoke-virtual {v1, p0, v2, v3, v4}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(Lc2/f;III)V

    .line 61
    .line 62
    .line 63
    :cond_0
    iget-object p0, p1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_1

    .line 74
    .line 75
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Lc2/e;

    .line 80
    .line 81
    iput-boolean v0, v2, Lc2/e;->k0:Z

    .line 82
    .line 83
    iget-object v3, v2, Lc2/e;->i0:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v3, Landroid/view/View;

    .line 86
    .line 87
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    invoke-virtual {v6, v3, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_1
    iget-object p0, p1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_6

    .line 106
    .line 107
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    move-object v4, v2

    .line 112
    check-cast v4, Lc2/e;

    .line 113
    .line 114
    iget-object v2, v4, Lc2/e;->i0:Ljava/lang/Object;

    .line 115
    .line 116
    move-object v3, v2

    .line 117
    check-cast v3, Landroid/view/View;

    .line 118
    .line 119
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    iget-object v8, p2, Landroidx/constraintlayout/widget/c;->f:Ljava/util/HashMap;

    .line 124
    .line 125
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    if-eqz v9, :cond_2

    .line 134
    .line 135
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v8, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    check-cast v2, Landroidx/constraintlayout/widget/c$a;

    .line 144
    .line 145
    if-eqz v2, :cond_2

    .line 146
    .line 147
    invoke-virtual {v2, v5}, Landroidx/constraintlayout/widget/c$a;->a(Landroidx/constraintlayout/widget/ConstraintLayout$b;)V

    .line 148
    .line 149
    .line 150
    :cond_2
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    invoke-virtual {p2, v2}, Landroidx/constraintlayout/widget/c;->i(I)Landroidx/constraintlayout/widget/c$a;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    iget-object v2, v2, Landroidx/constraintlayout/widget/c$a;->e:Landroidx/constraintlayout/widget/c$b;

    .line 159
    .line 160
    iget v2, v2, Landroidx/constraintlayout/widget/c$b;->c:I

    .line 161
    .line 162
    invoke-virtual {v4, v2}, Lc2/e;->W(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    invoke-virtual {p2, v2}, Landroidx/constraintlayout/widget/c;->i(I)Landroidx/constraintlayout/widget/c$a;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    iget-object v2, v2, Landroidx/constraintlayout/widget/c$a;->e:Landroidx/constraintlayout/widget/c$b;

    .line 174
    .line 175
    iget v2, v2, Landroidx/constraintlayout/widget/c$b;->d:I

    .line 176
    .line 177
    invoke-virtual {v4, v2}, Lc2/e;->R(I)V

    .line 178
    .line 179
    .line 180
    instance-of v2, v3, Landroidx/constraintlayout/widget/b;

    .line 181
    .line 182
    if-eqz v2, :cond_4

    .line 183
    .line 184
    move-object v2, v3

    .line 185
    check-cast v2, Landroidx/constraintlayout/widget/b;

    .line 186
    .line 187
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    iget-object v9, p2, Landroidx/constraintlayout/widget/c;->f:Ljava/util/HashMap;

    .line 192
    .line 193
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v10

    .line 197
    invoke-virtual {v9, v10}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v10

    .line 201
    if-eqz v10, :cond_3

    .line 202
    .line 203
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    invoke-virtual {v9, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v8

    .line 211
    check-cast v8, Landroidx/constraintlayout/widget/c$a;

    .line 212
    .line 213
    if-eqz v8, :cond_3

    .line 214
    .line 215
    instance-of v9, v4, Lc2/j;

    .line 216
    .line 217
    if-eqz v9, :cond_3

    .line 218
    .line 219
    move-object v9, v4

    .line 220
    check-cast v9, Lc2/j;

    .line 221
    .line 222
    invoke-virtual {v2, v8, v9, v5, v6}, Landroidx/constraintlayout/widget/b;->i(Landroidx/constraintlayout/widget/c$a;Lc2/j;Landroidx/constraintlayout/widget/d$a;Landroid/util/SparseArray;)V

    .line 223
    .line 224
    .line 225
    :cond_3
    instance-of v2, v3, Landroidx/constraintlayout/widget/Barrier;

    .line 226
    .line 227
    if-eqz v2, :cond_4

    .line 228
    .line 229
    move-object v2, v3

    .line 230
    check-cast v2, Landroidx/constraintlayout/widget/Barrier;

    .line 231
    .line 232
    invoke-virtual {v2}, Landroidx/constraintlayout/widget/b;->k()V

    .line 233
    .line 234
    .line 235
    :cond_4
    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    invoke-virtual {v5, v2}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->resolveLayoutDirection(I)V

    .line 240
    .line 241
    .line 242
    sget-boolean v2, Lf2/q;->i1:Z

    .line 243
    .line 244
    const/4 v2, 0x0

    .line 245
    invoke-virtual/range {v1 .. v6}, Landroidx/constraintlayout/widget/ConstraintLayout;->b(ZLandroid/view/View;Lc2/e;Landroidx/constraintlayout/widget/ConstraintLayout$b;Landroid/util/SparseArray;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    invoke-virtual {p2, v2}, Landroidx/constraintlayout/widget/c;->i(I)Landroidx/constraintlayout/widget/c$a;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    iget-object v2, v2, Landroidx/constraintlayout/widget/c$a;->c:Landroidx/constraintlayout/widget/c$d;

    .line 257
    .line 258
    iget v2, v2, Landroidx/constraintlayout/widget/c$d;->c:I

    .line 259
    .line 260
    if-ne v2, v0, :cond_5

    .line 261
    .line 262
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    iput v2, v4, Lc2/e;->j0:I

    .line 267
    .line 268
    goto/16 :goto_1

    .line 269
    .line 270
    :cond_5
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    invoke-virtual {p2, v2}, Landroidx/constraintlayout/widget/c;->i(I)Landroidx/constraintlayout/widget/c$a;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    iget-object v2, v2, Landroidx/constraintlayout/widget/c$a;->c:Landroidx/constraintlayout/widget/c$d;

    .line 279
    .line 280
    iget v2, v2, Landroidx/constraintlayout/widget/c$d;->b:I

    .line 281
    .line 282
    iput v2, v4, Lc2/e;->j0:I

    .line 283
    .line 284
    goto/16 :goto_1

    .line 285
    .line 286
    :cond_6
    iget-object p0, p1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 287
    .line 288
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 289
    .line 290
    .line 291
    move-result-object p0

    .line 292
    :cond_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 293
    .line 294
    .line 295
    move-result p1

    .line 296
    if-eqz p1, :cond_a

    .line 297
    .line 298
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    check-cast p1, Lc2/e;

    .line 303
    .line 304
    instance-of p2, p1, Lc2/m;

    .line 305
    .line 306
    if-eqz p2, :cond_7

    .line 307
    .line 308
    iget-object p2, p1, Lc2/e;->i0:Ljava/lang/Object;

    .line 309
    .line 310
    check-cast p2, Landroidx/constraintlayout/widget/b;

    .line 311
    .line 312
    check-cast p1, Lc2/i;

    .line 313
    .line 314
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 315
    .line 316
    .line 317
    invoke-interface {p1}, Lc2/i;->b()V

    .line 318
    .line 319
    .line 320
    move v1, v7

    .line 321
    :goto_2
    iget v2, p2, Landroidx/constraintlayout/widget/b;->b:I

    .line 322
    .line 323
    if-ge v1, v2, :cond_8

    .line 324
    .line 325
    iget-object v2, p2, Landroidx/constraintlayout/widget/b;->a:[I

    .line 326
    .line 327
    aget v2, v2, v1

    .line 328
    .line 329
    invoke-virtual {v6, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    check-cast v2, Lc2/e;

    .line 334
    .line 335
    invoke-interface {p1, v2}, Lc2/i;->a(Lc2/e;)V

    .line 336
    .line 337
    .line 338
    add-int/2addr v1, v0

    .line 339
    goto :goto_2

    .line 340
    :cond_8
    check-cast p1, Lc2/m;

    .line 341
    .line 342
    move p2, v7

    .line 343
    :goto_3
    iget v1, p1, Lc2/j;->w0:I

    .line 344
    .line 345
    if-ge p2, v1, :cond_7

    .line 346
    .line 347
    iget-object v1, p1, Lc2/j;->v0:[Lc2/e;

    .line 348
    .line 349
    aget-object v1, v1, p2

    .line 350
    .line 351
    if-eqz v1, :cond_9

    .line 352
    .line 353
    iput-boolean v0, v1, Lc2/e;->H:Z

    .line 354
    .line 355
    :cond_9
    add-int/2addr p2, v0

    .line 356
    goto :goto_3

    .line 357
    :cond_a
    return-void
.end method
