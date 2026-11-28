.class public final Lcom/auris/widget/player/DraggableSourceBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/kg;
.implements Lׅ/a01;
.implements Landroid/view/View$OnTouchListener;
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Lcom/auris/widget/MsgBusSubscriber;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ClickableViewAccessibility"
    }
.end annotation


# instance fields
.field public final A:I

.field public final B:Lcom/auris/widget/base/FastLayout;

.field public final H:Lׅ/py;

.field public K:Lcom/auris/widget/StateBus;

.field public O:Lׅ/ix;

.field public final P:I

.field public X:Lcom/auris/widget/base/FastLayout;

.field public o:Z

.field public p:Z

.field public final x:I

.field public y:Lׅ/jx;

.field public О:Lcom/auris/widget/MsgBus;

.field public final Р:I

.field public final о:Lׅ/og0;

.field public р:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "null cannot be cast to non-null type com.auris.widget.base.FastLayout"

    .line 5
    .line 6
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    check-cast p5, Lcom/auris/widget/base/FastLayout;

    .line 10
    .line 11
    iput-object p5, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->B:Lcom/auris/widget/base/FastLayout;

    .line 12
    .line 13
    new-instance v0, Lׅ/py;

    .line 14
    .line 15
    invoke-direct {v0}, Lׅ/py;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->H:Lׅ/py;

    .line 19
    .line 20
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->О:Lcom/auris/widget/MsgBus;

    .line 23
    .line 24
    new-instance v0, Lׅ/og0;

    .line 25
    .line 26
    invoke-direct {v0}, Lׅ/og0;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->о:Lׅ/og0;

    .line 30
    .line 31
    sget-object v0, Lׅ/wa1;->b:[I

    .line 32
    .line 33
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 p2, 0x3

    .line 38
    const/4 p3, -0x1

    .line 39
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    iput p2, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->A:I

    .line 44
    .line 45
    const/4 p2, 0x4

    .line 46
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iput p2, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->x:I

    .line 51
    .line 52
    const/4 p2, 0x0

    .line 53
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 54
    .line 55
    .line 56
    move-result p4

    .line 57
    iput p4, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->Р:I

    .line 58
    .line 59
    const/4 p4, 0x1

    .line 60
    invoke-virtual {p1, p4, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->P:I

    .line 65
    .line 66
    const/4 v0, 0x2

    .line 67
    invoke-virtual {p1, v0, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_4

    .line 82
    .line 83
    invoke-virtual {p5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object p5

    .line 87
    invoke-virtual {p5}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 88
    .line 89
    .line 90
    move-result-object p5

    .line 91
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->length()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    :goto_0
    if-ge p2, v2, :cond_3

    .line 96
    .line 97
    invoke-virtual {v1, p2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-ne v3, v0, :cond_0

    .line 102
    .line 103
    invoke-virtual {v1, p2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    iget v4, v3, Landroid/util/TypedValue;->data:I

    .line 108
    .line 109
    invoke-virtual {p5, v4, v3, p4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 110
    .line 111
    .line 112
    iget v3, v3, Landroid/util/TypedValue;->resourceId:I

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_0
    if-eqz v3, :cond_1

    .line 116
    .line 117
    invoke-virtual {v1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    goto :goto_1

    .line 122
    :cond_1
    const/4 v3, -0x1

    .line 123
    :goto_1
    if-eq v3, p3, :cond_2

    .line 124
    .line 125
    iget-object v4, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->H:Lׅ/py;

    .line 126
    .line 127
    invoke-virtual {v4, v3}, Lׅ/py;->В(I)V

    .line 128
    .line 129
    .line 130
    :cond_2
    add-int/lit8 p2, p2, 0x1

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_3
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 134
    .line 135
    .line 136
    :cond_4
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->B:Lcom/auris/widget/base/FastLayout;

    .line 140
    .line 141
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method public static B(Lcom/auris/widget/player/DraggableSourceBehavior;)V
    .locals 14

    .line 1
    iget-object v2, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->O:Lׅ/ix;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->B:Lcom/auris/widget/base/FastLayout;

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    iput-object v6, v0, Lcom/auris/widget/base/FastLayout;->О:Lׅ/a01;

    .line 7
    .line 8
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 9
    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    if-eqz v2, :cond_13

    .line 13
    .line 14
    iget-object v8, v2, Lׅ/ix;->А:Lׅ/hx;

    .line 15
    .line 16
    iget v9, v2, Lׅ/ix;->X:I

    .line 17
    .line 18
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v8}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    instance-of v3, v0, Landroid/view/ViewGroup;

    .line 28
    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    check-cast v0, Landroid/view/ViewGroup;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, v6

    .line 35
    :goto_0
    new-instance v3, Lׅ/pk;

    .line 36
    .line 37
    const/4 v4, 0x2

    .line 38
    invoke-direct {v3, v2, v0, p0, v4}, Lׅ/pk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lׅ/fx;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    move-object v4, p0

    .line 45
    invoke-direct/range {v0 .. v5}, Lׅ/fx;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    iput-boolean p0, v4, Lcom/auris/widget/player/DraggableSourceBehavior;->p:Z

    .line 50
    .line 51
    iget-object v3, v2, Lׅ/ix;->К:Lׅ/vm1;

    .line 52
    .line 53
    if-eqz v3, :cond_1

    .line 54
    .line 55
    invoke-virtual {v3}, Lׅ/h5;->B()Lׅ/h5;

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v3, v4, Lcom/auris/widget/player/DraggableSourceBehavior;->y:Lׅ/jx;

    .line 59
    .line 60
    if-eqz v3, :cond_3

    .line 61
    .line 62
    check-cast v3, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 63
    .line 64
    iget-object v5, v3, Lcom/auris/widget/player/SubAAButtonsLayout;->v:Lׅ/jy1;

    .line 65
    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    iget-object v10, v5, Lׅ/jy1;->B:Lׅ/ly1;

    .line 69
    .line 70
    if-nez v10, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    new-instance v11, Landroid/graphics/RectF;

    .line 74
    .line 75
    iget-object v10, v10, Lׅ/ly1;->А:Landroid/graphics/Rect;

    .line 76
    .line 77
    invoke-direct {v11, v10}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    .line 78
    .line 79
    .line 80
    iget-object v5, v5, Lׅ/jy1;->А:Landroid/graphics/PointF;

    .line 81
    .line 82
    iget v10, v5, Landroid/graphics/PointF;->x:F

    .line 83
    .line 84
    iget v5, v5, Landroid/graphics/PointF;->y:F

    .line 85
    .line 86
    invoke-virtual {v11, v10, v5}, Landroid/graphics/RectF;->offset(FF)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3}, Landroid/view/View;->getScrollX()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    int-to-float v5, v5

    .line 94
    neg-float v5, v5

    .line 95
    invoke-virtual {v3}, Landroid/view/View;->getScrollY()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    int-to-float v3, v3

    .line 100
    neg-float v3, v3

    .line 101
    invoke-virtual {v11, v5, v3}, Landroid/graphics/RectF;->offset(FF)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_3
    :goto_1
    move-object v11, v6

    .line 106
    :goto_2
    const/4 v3, 0x0

    .line 107
    const/4 v5, -0x1

    .line 108
    const-wide/16 v12, 0xc8

    .line 109
    .line 110
    if-eqz v11, :cond_e

    .line 111
    .line 112
    invoke-virtual {v11}, Landroid/graphics/RectF;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v10

    .line 116
    if-nez v10, :cond_e

    .line 117
    .line 118
    iget-object v2, v2, Lׅ/ix;->Х:Landroid/graphics/PointF;

    .line 119
    .line 120
    iget v10, v2, Landroid/graphics/PointF;->x:F

    .line 121
    .line 122
    neg-float v10, v10

    .line 123
    iget v2, v2, Landroid/graphics/PointF;->y:F

    .line 124
    .line 125
    neg-float v2, v2

    .line 126
    invoke-virtual {v11, v10, v2}, Landroid/graphics/RectF;->offset(FF)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v11}, Landroid/graphics/RectF;->centerX()F

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    div-int/lit8 v10, v10, 0x2

    .line 138
    .line 139
    int-to-float v10, v10

    .line 140
    sub-float/2addr v2, v10

    .line 141
    invoke-virtual {v11}, Landroid/graphics/RectF;->centerY()F

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    div-int/lit8 v11, v11, 0x2

    .line 150
    .line 151
    int-to-float v11, v11

    .line 152
    sub-float/2addr v10, v11

    .line 153
    new-instance v11, Lׅ/wv0;

    .line 154
    .line 155
    invoke-direct {v11, v8, v2, v10, v0}, Lׅ/wv0;-><init>(Landroid/view/View;FFLׅ/fx;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v11, v12, v13}, Lׅ/h5;->X(J)V

    .line 159
    .line 160
    .line 161
    new-instance v0, Lׅ/vm1;

    .line 162
    .line 163
    const/high16 v2, 0x3f800000    # 1.0f

    .line 164
    .line 165
    invoke-direct {v0, v8, v2}, Lׅ/vm1;-><init>(Landroid/view/View;F)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, v12, v13}, Lׅ/h5;->X(J)V

    .line 169
    .line 170
    .line 171
    iget-object v0, v4, Lcom/auris/widget/player/DraggableSourceBehavior;->y:Lׅ/jx;

    .line 172
    .line 173
    if-eqz v0, :cond_c

    .line 174
    .line 175
    move-object v2, v0

    .line 176
    check-cast v2, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 177
    .line 178
    iget-object v8, v2, Lcom/auris/widget/player/SubAAButtonsLayout;->c0:Ljava/util/ArrayList;

    .line 179
    .line 180
    if-ne v9, v5, :cond_4

    .line 181
    .line 182
    goto/16 :goto_6

    .line 183
    .line 184
    :cond_4
    iget-object v0, v2, Lcom/auris/widget/player/SubAAButtonsLayout;->v:Lׅ/jy1;

    .line 185
    .line 186
    if-eqz v0, :cond_c

    .line 187
    .line 188
    iget-object v0, v0, Lׅ/jy1;->B:Lׅ/ly1;

    .line 189
    .line 190
    if-nez v0, :cond_5

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_5
    iget v10, v0, Lׅ/ly1;->В:I

    .line 194
    .line 195
    invoke-static {v10, v8}, Lkotlin/collections/CollectionsKt;->Р(ILjava/util/List;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    check-cast v0, Lׅ/gz;

    .line 200
    .line 201
    if-eqz v0, :cond_6

    .line 202
    .line 203
    invoke-interface {v0}, Lׅ/gz;->K()I

    .line 204
    .line 205
    .line 206
    move-result v11

    .line 207
    if-eq v11, v9, :cond_6

    .line 208
    .line 209
    check-cast v0, Landroid/view/View;

    .line 210
    .line 211
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 212
    .line 213
    .line 214
    :cond_6
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    const/4 v11, 0x0

    .line 219
    :cond_7
    if-ge v11, v0, :cond_8

    .line 220
    .line 221
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v12

    .line 225
    add-int/lit8 v11, v11, 0x1

    .line 226
    .line 227
    move-object v13, v12

    .line 228
    check-cast v13, Lׅ/gz;

    .line 229
    .line 230
    if-eqz v13, :cond_7

    .line 231
    .line 232
    invoke-interface {v13}, Lׅ/gz;->K()I

    .line 233
    .line 234
    .line 235
    move-result v13

    .line 236
    if-ne v13, v9, :cond_7

    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_8
    move-object v12, v6

    .line 240
    :goto_3
    check-cast v12, Lׅ/gz;

    .line 241
    .line 242
    if-eqz v12, :cond_9

    .line 243
    .line 244
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 245
    .line 246
    .line 247
    move-result p0

    .line 248
    if-eq p0, v5, :cond_a

    .line 249
    .line 250
    invoke-virtual {v8, p0, v6}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_9
    :try_start_0
    invoke-static {v9, v2, v2, p0}, Lׅ/cm2;->Р(ILcom/auris/widget/base/FastLayout;Lׅ/ba1;Z)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    check-cast p0, Lׅ/gz;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 259
    .line 260
    move-object v12, p0

    .line 261
    goto :goto_4

    .line 262
    :catchall_0
    move-exception v0

    .line 263
    move-object p0, v0

    .line 264
    const-string v0, "SubAAButtonsLayout"

    .line 265
    .line 266
    const-string v5, ""

    .line 267
    .line 268
    invoke-static {v0, v5, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 269
    .line 270
    .line 271
    :cond_a
    :goto_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 272
    .line 273
    .line 274
    move-result p0

    .line 275
    if-gt p0, v10, :cond_b

    .line 276
    .line 277
    :goto_5
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    if-eq p0, v10, :cond_b

    .line 281
    .line 282
    add-int/lit8 p0, p0, 0x1

    .line 283
    .line 284
    goto :goto_5

    .line 285
    :cond_b
    invoke-virtual {v8, v10, v12}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2}, Lcom/auris/widget/base/SceneFastLayout;->requestLayout()V

    .line 289
    .line 290
    .line 291
    goto :goto_7

    .line 292
    :cond_c
    :goto_6
    move-object v12, v6

    .line 293
    :goto_7
    instance-of p0, v12, Landroid/view/View;

    .line 294
    .line 295
    if-eqz p0, :cond_d

    .line 296
    .line 297
    check-cast v12, Landroid/view/View;

    .line 298
    .line 299
    goto :goto_8

    .line 300
    :cond_d
    move-object v12, v6

    .line 301
    :goto_8
    iput-object v12, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 302
    .line 303
    if-eqz v12, :cond_12

    .line 304
    .line 305
    invoke-virtual {v12, v3}, Landroid/view/View;->setAlpha(F)V

    .line 306
    .line 307
    .line 308
    iget-object p0, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 309
    .line 310
    check-cast p0, Landroid/view/View;

    .line 311
    .line 312
    invoke-virtual {v4, p0, p0}, Lcom/auris/widget/player/DraggableSourceBehavior;->A(Landroid/view/View;Landroid/view/View;)V

    .line 313
    .line 314
    .line 315
    goto :goto_b

    .line 316
    :cond_e
    iget-boolean p0, v2, Lׅ/ix;->B:Z

    .line 317
    .line 318
    if-eqz p0, :cond_f

    .line 319
    .line 320
    new-instance p0, Lׅ/wv0;

    .line 321
    .line 322
    iget v1, v2, Lׅ/ix;->A:F

    .line 323
    .line 324
    iget v2, v2, Lׅ/ix;->х:F

    .line 325
    .line 326
    invoke-direct {p0, v8, v1, v2, v0}, Lׅ/wv0;-><init>(Landroid/view/View;FFLׅ/fx;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {p0, v12, v13}, Lׅ/h5;->X(J)V

    .line 330
    .line 331
    .line 332
    goto :goto_b

    .line 333
    :cond_f
    new-instance p0, Lׅ/i4;

    .line 334
    .line 335
    invoke-direct {p0, v8, v3, v0}, Lׅ/i4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 336
    .line 337
    .line 338
    const-wide/16 v0, 0x64

    .line 339
    .line 340
    invoke-virtual {p0, v0, v1}, Lׅ/h5;->X(J)V

    .line 341
    .line 342
    .line 343
    iget-object p0, v4, Lcom/auris/widget/player/DraggableSourceBehavior;->y:Lׅ/jx;

    .line 344
    .line 345
    if-eqz p0, :cond_12

    .line 346
    .line 347
    check-cast p0, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 348
    .line 349
    iget-object v0, p0, Lcom/auris/widget/player/SubAAButtonsLayout;->c0:Ljava/util/ArrayList;

    .line 350
    .line 351
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    const/4 v2, 0x0

    .line 356
    const/4 v3, 0x0

    .line 357
    :goto_9
    if-ge v3, v1, :cond_11

    .line 358
    .line 359
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v8

    .line 363
    add-int/lit8 v3, v3, 0x1

    .line 364
    .line 365
    check-cast v8, Lׅ/gz;

    .line 366
    .line 367
    if-eqz v8, :cond_10

    .line 368
    .line 369
    invoke-interface {v8}, Lׅ/gz;->K()I

    .line 370
    .line 371
    .line 372
    move-result v8

    .line 373
    if-ne v8, v9, :cond_10

    .line 374
    .line 375
    goto :goto_a

    .line 376
    :cond_10
    add-int/lit8 v2, v2, 0x1

    .line 377
    .line 378
    goto :goto_9

    .line 379
    :cond_11
    const/4 v2, -0x1

    .line 380
    :goto_a
    if-eq v2, v5, :cond_12

    .line 381
    .line 382
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    check-cast v1, Lׅ/gz;

    .line 387
    .line 388
    invoke-virtual {v0, v2, v6}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    if-eqz v1, :cond_12

    .line 392
    .line 393
    check-cast v1, Landroid/view/View;

    .line 394
    .line 395
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 396
    .line 397
    .line 398
    :cond_12
    :goto_b
    iput-object v6, v4, Lcom/auris/widget/player/DraggableSourceBehavior;->O:Lׅ/ix;

    .line 399
    .line 400
    goto :goto_c

    .line 401
    :cond_13
    move-object v4, p0

    .line 402
    :goto_c
    iget-object p0, v4, Lcom/auris/widget/player/DraggableSourceBehavior;->y:Lׅ/jx;

    .line 403
    .line 404
    if-eqz p0, :cond_14

    .line 405
    .line 406
    check-cast p0, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 407
    .line 408
    invoke-virtual {p0}, Lcom/auris/widget/player/SubAAButtonsLayout;->D1()V

    .line 409
    .line 410
    .line 411
    iget-object v0, p0, Lcom/auris/widget/player/SubAAButtonsLayout;->v:Lׅ/jy1;

    .line 412
    .line 413
    if-eqz v0, :cond_14

    .line 414
    .line 415
    iget-object v0, v0, Lׅ/jy1;->B:Lׅ/ly1;

    .line 416
    .line 417
    if-eqz v0, :cond_14

    .line 418
    .line 419
    iput-boolean v7, v0, Lׅ/ly1;->B:Z

    .line 420
    .line 421
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 422
    .line 423
    .line 424
    iget-object p0, p0, Lcom/auris/widget/player/SubAAButtonsLayout;->v:Lׅ/jy1;

    .line 425
    .line 426
    if-eqz p0, :cond_14

    .line 427
    .line 428
    iput-object v6, p0, Lׅ/jy1;->B:Lׅ/ly1;

    .line 429
    .line 430
    :cond_14
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;Landroid/view/View;)V
    .locals 5

    .line 1
    instance-of v0, p1, Lׅ/gz;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lׅ/gz;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lׅ/gz;->C0(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    const v0, 0x7f0d01d6

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    instance-of v3, v2, Lׅ/gx;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    check-cast v2, Lׅ/gx;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-eqz v2, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    new-instance v2, Lׅ/gx;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->isClickable()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    invoke-virtual {p1}, Landroid/view/View;->isLongClickable()Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    invoke-direct {v2, v3, v4}, Lׅ/gx;-><init>(ZZ)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :goto_1
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_3

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->setLongClickable(Z)V

    .line 57
    .line 58
    .line 59
    :cond_3
    invoke-virtual {p2, v1}, Landroid/view/View;->setLongClickable(Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 7

    .line 1
    const p1, 0x7f0d052a

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auris/widget/player/DraggableSourceBehavior;->А()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const p1, 0x7f0d0709

    .line 11
    .line 12
    .line 13
    if-ne p2, p1, :cond_6

    .line 14
    .line 15
    iget-object p2, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->K:Lcom/auris/widget/StateBus;

    .line 16
    .line 17
    const/4 p3, 0x1

    .line 18
    const/4 v6, 0x0

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    invoke-interface {p2, p1}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-ne p1, p3, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    :goto_0
    iget-object p2, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->B:Lcom/auris/widget/base/FastLayout;

    .line 31
    .line 32
    instance-of p4, p2, Lcom/auris/widget/base/SceneFastLayout;

    .line 33
    .line 34
    const/4 p5, 0x0

    .line 35
    if-eqz p4, :cond_2

    .line 36
    .line 37
    check-cast p2, Lcom/auris/widget/base/SceneFastLayout;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object p2, p5

    .line 41
    :goto_1
    if-nez p2, :cond_3

    .line 42
    .line 43
    goto :goto_4

    .line 44
    :cond_3
    iget-object v0, p2, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 45
    .line 46
    iget p2, v0, Lׅ/do1;->X:I

    .line 47
    .line 48
    const p4, 0x7f0d0293

    .line 49
    .line 50
    .line 51
    if-ne p2, p4, :cond_4

    .line 52
    .line 53
    const/4 p2, 0x1

    .line 54
    goto :goto_2

    .line 55
    :cond_4
    const/4 p2, 0x0

    .line 56
    :goto_2
    if-eq p2, p1, :cond_6

    .line 57
    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    const v1, 0x7f0d0293

    .line 61
    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_5
    const/4 v1, 0x0

    .line 65
    :goto_3
    invoke-virtual {v0, v6, v6}, Lׅ/do1;->b(ZZ)Z

    .line 66
    .line 67
    .line 68
    iput-boolean p3, v0, Lׅ/do1;->i:Z

    .line 69
    .line 70
    const/4 v4, -0x1

    .line 71
    const/4 v5, -0x1

    .line 72
    const/4 v2, 0x0

    .line 73
    const/4 v3, 0x0

    .line 74
    invoke-virtual/range {v0 .. v6}, Lׅ/do1;->p(IZZIIZ)I

    .line 75
    .line 76
    .line 77
    const/high16 p1, 0x3f000000    # 0.5f

    .line 78
    .line 79
    invoke-static {p1, p3}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(FZ)F

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    invoke-virtual {v0, p3, p1, p5}, Lׅ/do1;->Х(ZFLׅ/sn1;)V

    .line 84
    .line 85
    .line 86
    :cond_6
    :goto_4
    return-void
.end method

.method public final onLongClick(Landroid/view/View;)Z
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->o:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iput-boolean v1, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->o:Z

    .line 9
    .line 10
    new-instance v0, Lׅ/ex;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v0, v3}, Lׅ/ex;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iget-object v3, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->B:Lcom/auris/widget/base/FastLayout;

    .line 17
    .line 18
    invoke-static {v3, v0}, Lcom/auris/utils/AUtils;->О(Landroid/view/View;Ljava/util/function/Predicate;)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auris/widget/base/FastLayout;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const v3, 0x7f0d058a

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v3}, Lcom/auris/widget/base/FastLayout;->i1(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    :goto_0
    if-eqz v0, :cond_2

    .line 36
    .line 37
    new-instance v3, Lׅ/zf;

    .line 38
    .line 39
    const/4 v4, 0x1

    .line 40
    invoke-direct {v3, v0, v4}, Lׅ/zf;-><init>(Landroid/view/View;I)V

    .line 41
    .line 42
    .line 43
    int-to-long v4, v2

    .line 44
    invoke-virtual {v0, v3, v4, v5}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_1
    iget-boolean v0, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->p:Z

    .line 48
    .line 49
    if-nez v0, :cond_5

    .line 50
    .line 51
    instance-of v0, p1, Lcom/auris/widget/base/FastLayout;

    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    move-object v0, p1

    .line 56
    check-cast v0, Lcom/auris/widget/base/FastLayout;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    const v3, 0x7f0d01d7

    .line 63
    .line 64
    .line 65
    if-ne v0, v3, :cond_4

    .line 66
    .line 67
    move-object v0, p1

    .line 68
    check-cast v0, Landroid/view/ViewGroup;

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    if-eqz v3, :cond_3

    .line 75
    .line 76
    invoke-virtual {p0, v3, p1, v2, v1}, Lcom/auris/widget/player/DraggableSourceBehavior;->В(Landroid/view/View;Landroid/view/View;ZZ)V

    .line 77
    .line 78
    .line 79
    return v1

    .line 80
    :cond_3
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 81
    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    const-string v2, "Index: 0, Size: "

    .line 85
    .line 86
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-direct {p1, v0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p1

    .line 104
    :cond_4
    instance-of v0, p1, Lׅ/gz;

    .line 105
    .line 106
    if-eqz v0, :cond_5

    .line 107
    .line 108
    invoke-virtual {p0, p1, p1, v1, v2}, Lcom/auris/widget/player/DraggableSourceBehavior;->В(Landroid/view/View;Landroid/view/View;ZZ)V

    .line 109
    .line 110
    .line 111
    return v1

    .line 112
    :cond_5
    return v2
.end method

.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->O:Lׅ/ix;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eq v1, v0, :cond_4

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    if-eq v1, v2, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x3

    .line 17
    if-eq v1, p1, :cond_4

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-boolean v1, p1, Lׅ/ix;->x:Z

    .line 21
    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    iput-boolean v0, p1, Lׅ/ix;->x:Z

    .line 25
    .line 26
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iput v1, p1, Lׅ/ix;->y:F

    .line 31
    .line 32
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    iput p2, p1, Lׅ/ix;->у:F

    .line 37
    .line 38
    return v0

    .line 39
    :cond_2
    iget v1, p1, Lׅ/ix;->y:F

    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    sub-float/2addr v1, v2

    .line 46
    iget v2, p1, Lׅ/ix;->у:F

    .line 47
    .line 48
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    sub-float/2addr v2, p2

    .line 53
    iget p2, p1, Lׅ/ix;->A:F

    .line 54
    .line 55
    sub-float/2addr p2, v1

    .line 56
    iget v1, p1, Lׅ/ix;->х:F

    .line 57
    .line 58
    sub-float/2addr v1, v2

    .line 59
    iget-object v2, p1, Lׅ/ix;->А:Lׅ/hx;

    .line 60
    .line 61
    invoke-virtual {v2, p2}, Landroid/view/View;->setTranslationX(F)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p1, Lׅ/ix;->Х:Landroid/graphics/PointF;

    .line 68
    .line 69
    iget v3, p1, Landroid/graphics/PointF;->x:F

    .line 70
    .line 71
    add-float/2addr p2, v3

    .line 72
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 73
    .line 74
    add-float/2addr v1, p1

    .line 75
    iget-object p1, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->y:Lׅ/jx;

    .line 76
    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    int-to-float v3, v3

    .line 84
    add-float/2addr v3, p2

    .line 85
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    int-to-float v2, v2

    .line 90
    add-float/2addr v2, v1

    .line 91
    check-cast p1, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 92
    .line 93
    invoke-virtual {p1, p2, v1, v3, v2}, Lcom/auris/widget/player/SubAAButtonsLayout;->y1(FFFF)V

    .line 94
    .line 95
    .line 96
    :cond_3
    :goto_0
    return v0

    .line 97
    :cond_4
    invoke-static {p0}, Lcom/auris/widget/player/DraggableSourceBehavior;->B(Lcom/auris/widget/player/DraggableSourceBehavior;)V

    .line 98
    .line 99
    .line 100
    return v0
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->B:Lcom/auris/widget/base/FastLayout;

    .line 4
    .line 5
    iget v0, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->A:I

    .line 6
    .line 7
    const/4 v3, -0x1

    .line 8
    if-eq v0, v3, :cond_0

    .line 9
    .line 10
    new-instance v0, Lׅ/dx;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct {v0, v1, v4}, Lׅ/dx;-><init>(Lcom/auris/widget/MsgBusSubscriber;I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v2, v0}, Lcom/auris/utils/AUtils;->О(Landroid/view/View;Ljava/util/function/Predicate;)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    instance-of v4, v0, Lcom/auris/widget/base/FastLayout;

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    check-cast v0, Lcom/auris/widget/base/FastLayout;

    .line 25
    .line 26
    iput-object v0, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->X:Lcom/auris/widget/base/FastLayout;

    .line 27
    .line 28
    :cond_0
    iget-object v0, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->X:Lcom/auris/widget/base/FastLayout;

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    iput-object v2, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->X:Lcom/auris/widget/base/FastLayout;

    .line 33
    .line 34
    :cond_1
    const-string v4, "<failed> 0x"

    .line 35
    .line 36
    iget v0, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->x:I

    .line 37
    .line 38
    const-string v6, "DraggableSourceBehavior"

    .line 39
    .line 40
    const-string v7, "0x"

    .line 41
    .line 42
    if-eq v0, v3, :cond_6

    .line 43
    .line 44
    iget-object v8, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->X:Lcom/auris/widget/base/FastLayout;

    .line 45
    .line 46
    if-eqz v8, :cond_2

    .line 47
    .line 48
    invoke-virtual {v8, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/4 v8, 0x0

    .line 54
    :goto_0
    instance-of v9, v8, Lׅ/jx;

    .line 55
    .line 56
    if-eqz v9, :cond_3

    .line 57
    .line 58
    check-cast v8, Lׅ/jx;

    .line 59
    .line 60
    iput-object v8, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->y:Lׅ/jx;

    .line 61
    .line 62
    instance-of v0, v8, Lcom/auris/widget/StateBus;

    .line 63
    .line 64
    if-eqz v0, :cond_6

    .line 65
    .line 66
    const-string v0, "null cannot be cast to non-null type com.auris.widget.StateBus"

    .line 67
    .line 68
    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    check-cast v8, Lcom/auris/widget/StateBus;

    .line 72
    .line 73
    invoke-interface {v8}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-interface {v0, v1}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 78
    .line 79
    .line 80
    iput-object v8, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->K:Lcom/auris/widget/StateBus;

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    if-nez v2, :cond_4

    .line 84
    .line 85
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    invoke-static {v0, v8}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const-string v8, "<null view> 0x"

    .line 94
    .line 95
    invoke-static {v8, v0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    goto :goto_1

    .line 100
    :cond_4
    if-eqz v0, :cond_5

    .line 101
    .line 102
    if-eq v0, v3, :cond_5

    .line 103
    .line 104
    :try_start_0
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    invoke-virtual {v8, v0}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    goto :goto_1

    .line 113
    :cond_5
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    invoke-static {v0, v8}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    new-instance v9, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v9, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 133
    goto :goto_1

    .line 134
    :catchall_0
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    invoke-static {v0, v8}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {v4, v0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    :goto_1
    const-string v8, "Bad draggingTarget "

    .line 147
    .line 148
    invoke-static {v8, v0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-static {v6, v0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :cond_6
    :goto_2
    iget-boolean v0, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->р:Z

    .line 156
    .line 157
    if-nez v0, :cond_14

    .line 158
    .line 159
    iget v8, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->P:I

    .line 160
    .line 161
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    iget-object v10, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->о:Lׅ/og0;

    .line 166
    .line 167
    invoke-virtual {v10}, Lׅ/og0;->clear()V

    .line 168
    .line 169
    .line 170
    instance-of v11, v2, Lcom/auris/widget/base/SceneFastLayout;

    .line 171
    .line 172
    if-eqz v11, :cond_7

    .line 173
    .line 174
    move-object v0, v2

    .line 175
    check-cast v0, Lcom/auris/widget/base/SceneFastLayout;

    .line 176
    .line 177
    move-object v12, v0

    .line 178
    goto :goto_3

    .line 179
    :cond_7
    const/4 v12, 0x0

    .line 180
    :goto_3
    iget-object v13, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->H:Lׅ/py;

    .line 181
    .line 182
    iget v14, v13, Lׅ/py;->B:I

    .line 183
    .line 184
    const/4 v15, 0x0

    .line 185
    const/4 v5, 0x0

    .line 186
    :goto_4
    if-ge v5, v14, :cond_f

    .line 187
    .line 188
    iget-object v0, v13, Lׅ/py;->В:[I

    .line 189
    .line 190
    move/from16 v19, v14

    .line 191
    .line 192
    aget v14, v0, v5

    .line 193
    .line 194
    if-eq v14, v3, :cond_e

    .line 195
    .line 196
    if-eqz v14, :cond_e

    .line 197
    .line 198
    new-instance v3, Lcom/auris/widget/base/FastLayout;

    .line 199
    .line 200
    iget v0, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->Р:I

    .line 201
    .line 202
    move/from16 v20, v5

    .line 203
    .line 204
    const/4 v5, 0x0

    .line 205
    invoke-direct {v3, v9, v5, v15, v0}, Lcom/auris/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 206
    .line 207
    .line 208
    move/from16 v21, v11

    .line 209
    .line 210
    new-instance v11, Lׅ/r40;

    .line 211
    .line 212
    invoke-direct {v11, v9, v5, v15, v0}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 216
    .line 217
    .line 218
    const v0, 0x7f0d01d7

    .line 219
    .line 220
    .line 221
    invoke-virtual {v3, v0}, Landroid/view/View;->setId(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 225
    .line 226
    .line 227
    const/4 v0, 0x1

    .line 228
    const/4 v5, 0x0

    .line 229
    :try_start_1
    invoke-static {v14, v3, v12, v0}, Lׅ/cm2;->Р(ILcom/auris/widget/base/FastLayout;Lׅ/ba1;Z)Landroid/view/View;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    invoke-virtual {v15}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    const-string v11, "null cannot be cast to non-null type com.auris.widget.base.FastLayoutParams"

    .line 238
    .line 239
    invoke-static {v0, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    check-cast v0, Lׅ/r40;

    .line 243
    .line 244
    iget v11, v0, Lׅ/r40;->C:I

    .line 245
    .line 246
    const v22, 0x77ffff

    .line 247
    .line 248
    .line 249
    and-int v11, v11, v22

    .line 250
    .line 251
    const/high16 v22, 0x2000000

    .line 252
    .line 253
    or-int v11, v11, v22

    .line 254
    .line 255
    iput v11, v0, Lׅ/r40;->C:I

    .line 256
    .line 257
    const/4 v11, 0x1

    .line 258
    iput v11, v0, Lׅ/r40;->X:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 259
    .line 260
    if-eqz v12, :cond_a

    .line 261
    .line 262
    const v0, 0x7f0d0293

    .line 263
    .line 264
    .line 265
    :try_start_2
    invoke-virtual {v15, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    instance-of v11, v0, Lׅ/zn1;

    .line 270
    .line 271
    if-eqz v11, :cond_8

    .line 272
    .line 273
    check-cast v0, Lׅ/zn1;

    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_8
    const/4 v0, 0x0

    .line 277
    :goto_5
    if-nez v0, :cond_9

    .line 278
    .line 279
    new-instance v0, Lׅ/y9;

    .line 280
    .line 281
    const/4 v11, 0x3

    .line 282
    invoke-direct {v0, v11}, Lׅ/y9;-><init>(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 283
    .line 284
    .line 285
    const/16 v17, 0xb

    .line 286
    .line 287
    move v11, v14

    .line 288
    const/4 v14, 0x0

    .line 289
    move-object/from16 v16, v13

    .line 290
    .line 291
    move-object v13, v12

    .line 292
    move-object/from16 v22, v16

    .line 293
    .line 294
    move-object/from16 v16, v0

    .line 295
    .line 296
    :try_start_3
    invoke-static/range {v12 .. v17}, Lׅ/su0;->h(Lׅ/ba1;Landroid/view/View;ILandroid/view/View;Lkotlin/jvm/functions/Function1;I)Lׅ/zn1;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    goto :goto_6

    .line 301
    :cond_9
    move-object/from16 v22, v13

    .line 302
    .line 303
    move v11, v14

    .line 304
    :goto_6
    const/4 v13, 0x4

    .line 305
    invoke-virtual {v0, v13}, Lׅ/zn1;->В(I)V

    .line 306
    .line 307
    .line 308
    goto :goto_9

    .line 309
    :catchall_1
    move-exception v0

    .line 310
    move-object/from16 v22, v13

    .line 311
    .line 312
    move v11, v14

    .line 313
    :goto_7
    move-object/from16 v18, v12

    .line 314
    .line 315
    :goto_8
    const/4 v14, 0x0

    .line 316
    goto :goto_b

    .line 317
    :cond_a
    move-object/from16 v22, v13

    .line 318
    .line 319
    move v11, v14

    .line 320
    :goto_9
    invoke-virtual {v1, v15, v3}, Lcom/auris/widget/player/DraggableSourceBehavior;->A(Landroid/view/View;Landroid/view/View;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v15}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    if-eqz v0, :cond_b

    .line 328
    .line 329
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 330
    .line 331
    .line 332
    move-result v13

    .line 333
    if-nez v13, :cond_c

    .line 334
    .line 335
    :cond_b
    move-object/from16 v18, v12

    .line 336
    .line 337
    const/4 v14, 0x0

    .line 338
    goto :goto_a

    .line 339
    :cond_c
    new-instance v13, Lcom/auris/widget/base/FastTextView;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 340
    .line 341
    const/4 v14, 0x0

    .line 342
    :try_start_4
    invoke-direct {v13, v9, v14, v5, v8}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 343
    .line 344
    .line 345
    move-object/from16 v18, v12

    .line 346
    .line 347
    :try_start_5
    new-instance v12, Lׅ/r40;

    .line 348
    .line 349
    invoke-direct {v12, v9, v14, v5, v8}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v13, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v13, v0}, Lcom/auris/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v3, v13}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 359
    .line 360
    .line 361
    goto :goto_a

    .line 362
    :catchall_2
    move-exception v0

    .line 363
    goto :goto_b

    .line 364
    :catchall_3
    move-exception v0

    .line 365
    move-object/from16 v18, v12

    .line 366
    .line 367
    goto :goto_b

    .line 368
    :catchall_4
    move-exception v0

    .line 369
    goto :goto_7

    .line 370
    :goto_a
    move-object v0, v15

    .line 371
    check-cast v0, Lׅ/gz;

    .line 372
    .line 373
    invoke-interface {v0}, Lׅ/gz;->K()I

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    invoke-virtual {v10, v0, v15}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 378
    .line 379
    .line 380
    const/4 v3, -0x1

    .line 381
    goto :goto_d

    .line 382
    :catchall_5
    move-exception v0

    .line 383
    move-object/from16 v18, v12

    .line 384
    .line 385
    move-object/from16 v22, v13

    .line 386
    .line 387
    move v11, v14

    .line 388
    goto :goto_8

    .line 389
    :goto_b
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 390
    .line 391
    .line 392
    const/4 v3, -0x1

    .line 393
    if-eqz v11, :cond_d

    .line 394
    .line 395
    if-eq v11, v3, :cond_d

    .line 396
    .line 397
    :try_start_6
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 398
    .line 399
    .line 400
    move-result-object v12

    .line 401
    invoke-virtual {v12, v11}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v11

    .line 405
    goto :goto_c

    .line 406
    :cond_d
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 407
    .line 408
    .line 409
    move-result-object v12

    .line 410
    invoke-static {v11, v12}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v12

    .line 414
    new-instance v13, Ljava/lang/StringBuilder;

    .line 415
    .line 416
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 420
    .line 421
    .line 422
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v11
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 429
    goto :goto_c

    .line 430
    :catchall_6
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 431
    .line 432
    .line 433
    move-result-object v12

    .line 434
    invoke-static {v11, v12}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v11

    .line 438
    invoke-static {v4, v11}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v11

    .line 442
    :goto_c
    new-instance v12, Ljava/lang/StringBuilder;

    .line 443
    .line 444
    const-string v13, "FAIL resId="

    .line 445
    .line 446
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v11

    .line 456
    invoke-static {v6, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 457
    .line 458
    .line 459
    goto :goto_d

    .line 460
    :cond_e
    move/from16 v20, v5

    .line 461
    .line 462
    move/from16 v21, v11

    .line 463
    .line 464
    move-object/from16 v18, v12

    .line 465
    .line 466
    move-object/from16 v22, v13

    .line 467
    .line 468
    const/4 v5, 0x0

    .line 469
    const/4 v14, 0x0

    .line 470
    :goto_d
    add-int/lit8 v0, v20, 0x1

    .line 471
    .line 472
    move v5, v0

    .line 473
    move-object/from16 v12, v18

    .line 474
    .line 475
    move/from16 v14, v19

    .line 476
    .line 477
    move/from16 v11, v21

    .line 478
    .line 479
    move-object/from16 v13, v22

    .line 480
    .line 481
    const/4 v15, 0x0

    .line 482
    goto/16 :goto_4

    .line 483
    .line 484
    :cond_f
    move/from16 v21, v11

    .line 485
    .line 486
    const/4 v5, 0x0

    .line 487
    iget-object v0, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->K:Lcom/auris/widget/StateBus;

    .line 488
    .line 489
    if-eqz v0, :cond_10

    .line 490
    .line 491
    const v3, 0x7f0d0709

    .line 492
    .line 493
    .line 494
    invoke-interface {v0, v3}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 495
    .line 496
    .line 497
    move-result v0

    .line 498
    const/4 v11, 0x1

    .line 499
    if-ne v0, v11, :cond_10

    .line 500
    .line 501
    if-eqz v21, :cond_10

    .line 502
    .line 503
    check-cast v2, Lcom/auris/widget/base/SceneFastLayout;

    .line 504
    .line 505
    iget-object v0, v2, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 506
    .line 507
    const v2, 0x7f0d0293

    .line 508
    .line 509
    .line 510
    invoke-virtual {v0, v2}, Lׅ/do1;->f(I)Z

    .line 511
    .line 512
    .line 513
    :cond_10
    iget-object v0, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->y:Lׅ/jx;

    .line 514
    .line 515
    if-eqz v0, :cond_13

    .line 516
    .line 517
    check-cast v0, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 518
    .line 519
    invoke-virtual {v0}, Lcom/auris/widget/player/SubAAButtonsLayout;->w1()Ljava/util/ArrayList;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 524
    .line 525
    .line 526
    move-result v2

    .line 527
    const/4 v15, 0x0

    .line 528
    :cond_11
    :goto_e
    if-ge v15, v2, :cond_13

    .line 529
    .line 530
    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v3

    .line 534
    add-int/lit8 v15, v15, 0x1

    .line 535
    .line 536
    check-cast v3, Lׅ/gz;

    .line 537
    .line 538
    instance-of v4, v3, Landroid/view/View;

    .line 539
    .line 540
    if-eqz v4, :cond_12

    .line 541
    .line 542
    move-object v4, v3

    .line 543
    check-cast v4, Landroid/view/View;

    .line 544
    .line 545
    invoke-virtual {v1, v4, v4}, Lcom/auris/widget/player/DraggableSourceBehavior;->A(Landroid/view/View;Landroid/view/View;)V

    .line 546
    .line 547
    .line 548
    invoke-interface {v3}, Lׅ/gz;->K()I

    .line 549
    .line 550
    .line 551
    move-result v3

    .line 552
    invoke-virtual {v10, v3}, Lׅ/og0;->get(I)Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object v3

    .line 556
    check-cast v3, Lׅ/gz;

    .line 557
    .line 558
    if-eqz v3, :cond_11

    .line 559
    .line 560
    check-cast v3, Landroid/view/View;

    .line 561
    .line 562
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 563
    .line 564
    .line 565
    move-result-object v3

    .line 566
    const-string v4, "null cannot be cast to non-null type android.view.View"

    .line 567
    .line 568
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 569
    .line 570
    .line 571
    check-cast v3, Landroid/view/View;

    .line 572
    .line 573
    const/high16 v4, 0x3e800000    # 0.25f

    .line 574
    .line 575
    invoke-virtual {v3, v4}, Landroid/view/View;->setAlpha(F)V

    .line 576
    .line 577
    .line 578
    goto :goto_e

    .line 579
    :cond_12
    new-instance v4, Ljava/lang/StringBuilder;

    .line 580
    .line 581
    const-string v5, "!View button="

    .line 582
    .line 583
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 587
    .line 588
    .line 589
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v3

    .line 593
    invoke-static {v6, v3}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    goto :goto_e

    .line 597
    :cond_13
    const/4 v11, 0x1

    .line 598
    iput-boolean v11, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->р:Z

    .line 599
    .line 600
    :cond_14
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    iget-object v2, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->О:Lcom/auris/widget/MsgBus;

    .line 605
    .line 606
    const v3, 0x7f0d015d

    .line 607
    .line 608
    .line 609
    invoke-static {v0, v2, v3, v1}, Lcom/auris/widget/MsgBusHelper;->В(Landroid/content/Context;Lcom/auris/widget/MsgBus;ILcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    iput-object v0, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->О:Lcom/auris/widget/MsgBus;

    .line 614
    .line 615
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auris/widget/player/DraggableSourceBehavior;->А()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->О:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    invoke-static {p1, p0}, Lcom/auris/widget/MsgBusHelper;->А(Lcom/auris/widget/MsgBus;Lcom/auris/widget/MsgBusSubscriber;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->О:Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->K:Lcom/auris/widget/StateBus;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final y(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final А()V
    .locals 9

    .line 1
    invoke-static {p0}, Lcom/auris/widget/player/DraggableSourceBehavior;->B(Lcom/auris/widget/player/DraggableSourceBehavior;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/DraggableSourceBehavior;->y:Lׅ/jx;

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    check-cast v0, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auris/widget/player/SubAAButtonsLayout;->w1()Ljava/util/ArrayList;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_3

    .line 21
    .line 22
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    add-int/lit8 v3, v3, 0x1

    .line 27
    .line 28
    check-cast v4, Lׅ/gz;

    .line 29
    .line 30
    instance-of v5, v4, Landroid/view/View;

    .line 31
    .line 32
    if-eqz v5, :cond_2

    .line 33
    .line 34
    check-cast v4, Landroid/view/View;

    .line 35
    .line 36
    const v5, 0x7f0d01d6

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    instance-of v7, v6, Lׅ/gx;

    .line 44
    .line 45
    const/4 v8, 0x0

    .line 46
    if-eqz v7, :cond_1

    .line 47
    .line 48
    check-cast v6, Lׅ/gx;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move-object v6, v8

    .line 52
    :goto_1
    if-eqz v6, :cond_0

    .line 53
    .line 54
    invoke-virtual {v4, v8}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 55
    .line 56
    .line 57
    iget-boolean v7, v6, Lׅ/gx;->В:Z

    .line 58
    .line 59
    invoke-virtual {v4, v7}, Landroid/view/View;->setClickable(Z)V

    .line 60
    .line 61
    .line 62
    iget-boolean v6, v6, Lׅ/gx;->B:Z

    .line 63
    .line 64
    invoke-virtual {v4, v6}, Landroid/view/View;->setLongClickable(Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4, v5, v8}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    instance-of v5, v4, Lׅ/gz;

    .line 71
    .line 72
    if-eqz v5, :cond_0

    .line 73
    .line 74
    check-cast v4, Lׅ/gz;

    .line 75
    .line 76
    invoke-interface {v4, v2}, Lׅ/gz;->C0(Z)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v6, "!View button="

    .line 83
    .line 84
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    const-string v5, "DraggableSourceBehavior"

    .line 95
    .line 96
    invoke-static {v5, v4}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_3
    return-void
.end method

.method public final В(Landroid/view/View;Landroid/view/View;ZZ)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    iget-object v10, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->X:Lcom/auris/widget/base/FastLayout;

    .line 8
    .line 9
    const-string v2, "DraggableSourceBehavior"

    .line 10
    .line 11
    if-nez v10, :cond_0

    .line 12
    .line 13
    const-string v0, "!draggingContainer"

    .line 14
    .line 15
    invoke-static {v2, v0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    :try_start_0
    invoke-static {v3}, Lׅ/b02;->y(Landroid/view/View;)Landroid/graphics/Bitmap;

    .line 20
    .line 21
    .line 22
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    new-instance v4, Landroid/graphics/PointF;

    .line 24
    .line 25
    invoke-direct {v4}, Landroid/graphics/PointF;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {v3, v4}, Lcom/auris/utils/AUtils;->e(Landroid/view/View;Landroid/graphics/PointF;)V

    .line 29
    .line 30
    .line 31
    new-instance v8, Landroid/graphics/PointF;

    .line 32
    .line 33
    invoke-direct {v8}, Landroid/graphics/PointF;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-static {v10, v8}, Lcom/auris/utils/AUtils;->e(Landroid/view/View;Landroid/graphics/PointF;)V

    .line 37
    .line 38
    .line 39
    iget v5, v4, Landroid/graphics/PointF;->x:F

    .line 40
    .line 41
    iget v6, v8, Landroid/graphics/PointF;->x:F

    .line 42
    .line 43
    sub-float v6, v5, v6

    .line 44
    .line 45
    iget v4, v4, Landroid/graphics/PointF;->y:F

    .line 46
    .line 47
    iget v5, v8, Landroid/graphics/PointF;->y:F

    .line 48
    .line 49
    sub-float v7, v4, v5

    .line 50
    .line 51
    new-instance v5, Lׅ/hx;

    .line 52
    .line 53
    iget-object v4, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->B:Lcom/auris/widget/base/FastLayout;

    .line 54
    .line 55
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    invoke-direct {v5, v9}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    new-instance v9, Lׅ/r40;

    .line 63
    .line 64
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 69
    .line 70
    .line 71
    move-result v12

    .line 72
    invoke-direct {v9, v11, v12}, Lׅ/r40;-><init>(II)V

    .line 73
    .line 74
    .line 75
    const/16 v11, 0x33

    .line 76
    .line 77
    iput v11, v9, Lׅ/r40;->X:I

    .line 78
    .line 79
    invoke-virtual {v5, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v5, v6}, Landroid/view/View;->setTranslationX(F)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5, v7}, Landroid/view/View;->setTranslationY(F)V

    .line 86
    .line 87
    .line 88
    new-instance v9, Landroid/graphics/drawable/BitmapDrawable;

    .line 89
    .line 90
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-direct {v9, v4, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5, v9}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 98
    .line 99
    .line 100
    instance-of v2, v3, Lׅ/gz;

    .line 101
    .line 102
    const/4 v11, 0x0

    .line 103
    if-eqz v2, :cond_1

    .line 104
    .line 105
    move-object v2, v3

    .line 106
    check-cast v2, Lׅ/gz;

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_1
    move-object v2, v11

    .line 110
    :goto_0
    if-eqz v2, :cond_2

    .line 111
    .line 112
    invoke-interface {v2}, Lׅ/gz;->K()I

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    move v9, v2

    .line 117
    goto :goto_1

    .line 118
    :cond_2
    const/4 v2, -0x1

    .line 119
    const/4 v9, -0x1

    .line 120
    :goto_1
    new-instance v2, Lׅ/ix;

    .line 121
    .line 122
    move/from16 v4, p4

    .line 123
    .line 124
    invoke-direct/range {v2 .. v9}, Lׅ/ix;-><init>(Landroid/view/View;ZLׅ/hx;FFLandroid/graphics/PointF;I)V

    .line 125
    .line 126
    .line 127
    iput-object v2, v1, Lcom/auris/widget/player/DraggableSourceBehavior;->O:Lׅ/ix;

    .line 128
    .line 129
    new-instance v12, Lׅ/vm1;

    .line 130
    .line 131
    const v3, 0x3f99999a    # 1.2f

    .line 132
    .line 133
    .line 134
    invoke-direct {v12, v5, v3}, Lׅ/vm1;-><init>(Landroid/view/View;F)V

    .line 135
    .line 136
    .line 137
    const/4 v15, 0x1

    .line 138
    const-wide/16 v16, 0x0

    .line 139
    .line 140
    const-wide/16 v13, 0xc8

    .line 141
    .line 142
    invoke-virtual/range {v12 .. v17}, Lׅ/h5;->y(JZD)V

    .line 143
    .line 144
    .line 145
    iput-object v12, v2, Lׅ/ix;->К:Lׅ/vm1;

    .line 146
    .line 147
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 148
    .line 149
    .line 150
    move-result-wide v13

    .line 151
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 152
    .line 153
    .line 154
    move-result-wide v15

    .line 155
    const/16 v19, 0x0

    .line 156
    .line 157
    const/16 v20, 0x0

    .line 158
    .line 159
    const/16 v17, 0x3

    .line 160
    .line 161
    const/16 v18, 0x0

    .line 162
    .line 163
    invoke-static/range {v13 .. v20}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v10, v2}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 168
    .line 169
    .line 170
    const/4 v2, 0x1

    .line 171
    invoke-virtual {v10, v2}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 172
    .line 173
    .line 174
    iput-object v1, v10, Lcom/auris/widget/base/FastLayout;->О:Lׅ/a01;

    .line 175
    .line 176
    invoke-virtual {v10, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v10, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 180
    .line 181
    .line 182
    if-eqz v0, :cond_4

    .line 183
    .line 184
    if-eqz p3, :cond_3

    .line 185
    .line 186
    const/4 v2, 0x0

    .line 187
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_3
    new-instance v2, Lׅ/i4;

    .line 192
    .line 193
    const/high16 v3, 0x3e800000    # 0.25f

    .line 194
    .line 195
    invoke-direct {v2, v0, v3, v11}, Lׅ/i4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 196
    .line 197
    .line 198
    const-wide/16 v3, 0xfa

    .line 199
    .line 200
    invoke-virtual {v2, v3, v4}, Lׅ/h5;->X(J)V

    .line 201
    .line 202
    .line 203
    :cond_4
    return-void

    .line 204
    :catch_0
    move-exception v0

    .line 205
    const-string v3, ""

    .line 206
    .line 207
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 208
    .line 209
    .line 210
    return-void
.end method
