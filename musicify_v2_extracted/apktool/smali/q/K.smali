.class public Lq/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq/K$g;,
        Lq/K$f;,
        Lq/K$e;,
        Lq/K$c;,
        Lq/K$d;,
        Lq/K$b;,
        Lq/K$a;
    }
.end annotation


# instance fields
.field public H:Lq/K$d;

.field public L:Landroid/view/View;

.field public M:Landroid/widget/AdapterView$OnItemClickListener;

.field public Q:Landroid/widget/AdapterView$OnItemSelectedListener;

.field public final T:Lq/K$g;

.field public final U:Lq/K$f;

.field public final V:Lq/K$e;

.field public final W:Lq/K$c;

.field public final X:Landroid/os/Handler;

.field public final Y:Landroid/graphics/Rect;

.field public Z:Landroid/graphics/Rect;

.field public final a:Landroid/content/Context;

.field public a0:Z

.field public b:Landroid/widget/ListAdapter;

.field public final b0:Lq/q;

.field public c:Lq/G;

.field public final d:I

.field public e:I

.field public f:I

.field public g:I

.field public final h:I

.field public j:Z

.field public k:Z

.field public l:Z

.field public x:I

.field public final y:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x2

    .line 5
    iput v0, p0, Lq/K;->d:I

    .line 6
    .line 7
    iput v0, p0, Lq/K;->e:I

    .line 8
    .line 9
    const/16 v0, 0x3ea

    .line 10
    .line 11
    iput v0, p0, Lq/K;->h:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput v0, p0, Lq/K;->x:I

    .line 15
    .line 16
    const v1, 0x7fffffff

    .line 17
    .line 18
    .line 19
    iput v1, p0, Lq/K;->y:I

    .line 20
    .line 21
    new-instance v1, Lq/K$g;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lq/K$g;-><init>(Lq/K;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lq/K;->T:Lq/K$g;

    .line 27
    .line 28
    new-instance v1, Lq/K$f;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lq/K$f;-><init>(Lq/K;)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lq/K;->U:Lq/K$f;

    .line 34
    .line 35
    new-instance v1, Lq/K$e;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lq/K$e;-><init>(Lq/K;)V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lq/K;->V:Lq/K$e;

    .line 41
    .line 42
    new-instance v1, Lq/K$c;

    .line 43
    .line 44
    invoke-direct {v1, p0}, Lq/K$c;-><init>(Lq/K;)V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lq/K;->W:Lq/K$c;

    .line 48
    .line 49
    new-instance v1, Landroid/graphics/Rect;

    .line 50
    .line 51
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v1, p0, Lq/K;->Y:Landroid/graphics/Rect;

    .line 55
    .line 56
    iput-object p1, p0, Lq/K;->a:Landroid/content/Context;

    .line 57
    .line 58
    new-instance v1, Landroid/os/Handler;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 65
    .line 66
    .line 67
    iput-object v1, p0, Lq/K;->X:Landroid/os/Handler;

    .line 68
    .line 69
    sget-object v1, Lj/a;->p:[I

    .line 70
    .line 71
    invoke-virtual {p1, p2, v1, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1, v0, v0}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    iput v2, p0, Lq/K;->f:I

    .line 80
    .line 81
    const/4 v2, 0x1

    .line 82
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    iput v3, p0, Lq/K;->g:I

    .line 87
    .line 88
    if-eqz v3, :cond_0

    .line 89
    .line 90
    iput-boolean v2, p0, Lq/K;->j:Z

    .line 91
    .line 92
    :cond_0
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 93
    .line 94
    .line 95
    new-instance v1, Lq/q;

    .line 96
    .line 97
    invoke-direct {v1, p1, p2, p3, v0}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 98
    .line 99
    .line 100
    sget-object v3, Lj/a;->t:[I

    .line 101
    .line 102
    invoke-virtual {p1, p2, v3, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    const/4 p3, 0x2

    .line 107
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_1

    .line 112
    .line 113
    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    invoke-virtual {v1, p3}, Landroid/widget/PopupWindow;->setOverlapAnchor(Z)V

    .line 118
    .line 119
    .line 120
    :cond_1
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 121
    .line 122
    .line 123
    move-result p3

    .line 124
    if-eqz p3, :cond_2

    .line 125
    .line 126
    invoke-virtual {p2, v0, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 127
    .line 128
    .line 129
    move-result p3

    .line 130
    if-eqz p3, :cond_2

    .line 131
    .line 132
    invoke-static {p1, p3}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    goto :goto_0

    .line 137
    :cond_2
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    :goto_0
    invoke-virtual {v1, p1}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 145
    .line 146
    .line 147
    iput-object v1, p0, Lq/K;->b0:Lq/q;

    .line 148
    .line 149
    invoke-virtual {v1, v2}, Landroid/widget/PopupWindow;->setInputMethodMode(I)V

    .line 150
    .line 151
    .line 152
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 13

    .line 1
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 2
    .line 3
    iget-object v1, p0, Lq/K;->b0:Lq/q;

    .line 4
    .line 5
    iget-object v2, p0, Lq/K;->a:Landroid/content/Context;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget-boolean v0, p0, Lq/K;->a0:Z

    .line 11
    .line 12
    xor-int/2addr v0, v3

    .line 13
    invoke-virtual {p0, v2, v0}, Lq/K;->q(Landroid/content/Context;Z)Lq/G;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lq/K;->c:Lq/G;

    .line 18
    .line 19
    iget-object v4, p0, Lq/K;->b:Landroid/widget/ListAdapter;

    .line 20
    .line 21
    invoke-virtual {v0, v4}, Landroid/widget/AbsListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 25
    .line 26
    iget-object v4, p0, Lq/K;->M:Landroid/widget/AdapterView$OnItemClickListener;

    .line 27
    .line 28
    invoke-virtual {v0, v4}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Landroid/view/View;->setFocusable(Z)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 42
    .line 43
    new-instance v4, Lq/J;

    .line 44
    .line 45
    invoke-direct {v4, p0}, Lq/J;-><init>(Lq/K;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v4}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 52
    .line 53
    iget-object v4, p0, Lq/K;->V:Lq/K$e;

    .line 54
    .line 55
    invoke-virtual {v0, v4}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lq/K;->Q:Landroid/widget/AdapterView$OnItemSelectedListener;

    .line 59
    .line 60
    if-eqz v0, :cond_0

    .line 61
    .line 62
    iget-object v4, p0, Lq/K;->c:Lq/G;

    .line 63
    .line 64
    invoke-virtual {v4, v0}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 65
    .line 66
    .line 67
    :cond_0
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 68
    .line 69
    invoke-virtual {v1, v0}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->getContentView()Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/view/ViewGroup;

    .line 78
    .line 79
    :goto_0
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const/4 v4, 0x0

    .line 84
    iget-object v5, p0, Lq/K;->Y:Landroid/graphics/Rect;

    .line 85
    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    invoke-virtual {v0, v5}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 89
    .line 90
    .line 91
    iget v0, v5, Landroid/graphics/Rect;->top:I

    .line 92
    .line 93
    iget v6, v5, Landroid/graphics/Rect;->bottom:I

    .line 94
    .line 95
    add-int/2addr v6, v0

    .line 96
    iget-boolean v7, p0, Lq/K;->j:Z

    .line 97
    .line 98
    if-nez v7, :cond_3

    .line 99
    .line 100
    neg-int v0, v0

    .line 101
    iput v0, p0, Lq/K;->g:I

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    invoke-virtual {v5}, Landroid/graphics/Rect;->setEmpty()V

    .line 105
    .line 106
    .line 107
    move v6, v4

    .line 108
    :cond_3
    :goto_1
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->getInputMethodMode()I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    const/4 v7, 0x2

    .line 113
    if-ne v0, v7, :cond_4

    .line 114
    .line 115
    move v0, v3

    .line 116
    goto :goto_2

    .line 117
    :cond_4
    move v0, v4

    .line 118
    :goto_2
    iget-object v8, p0, Lq/K;->L:Landroid/view/View;

    .line 119
    .line 120
    iget v9, p0, Lq/K;->g:I

    .line 121
    .line 122
    invoke-static {v1, v8, v9, v0}, Lq/K$a;->a(Landroid/widget/PopupWindow;Landroid/view/View;IZ)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    iget v8, p0, Lq/K;->d:I

    .line 127
    .line 128
    const/4 v9, -0x2

    .line 129
    const/4 v10, -0x1

    .line 130
    if-ne v8, v10, :cond_5

    .line 131
    .line 132
    add-int/2addr v0, v6

    .line 133
    goto :goto_5

    .line 134
    :cond_5
    iget v11, p0, Lq/K;->e:I

    .line 135
    .line 136
    if-eq v11, v9, :cond_7

    .line 137
    .line 138
    const/high16 v12, 0x40000000    # 2.0f

    .line 139
    .line 140
    if-eq v11, v10, :cond_6

    .line 141
    .line 142
    invoke-static {v11, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    goto :goto_3

    .line 147
    :cond_6
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 156
    .line 157
    iget v11, v5, Landroid/graphics/Rect;->left:I

    .line 158
    .line 159
    iget v5, v5, Landroid/graphics/Rect;->right:I

    .line 160
    .line 161
    add-int/2addr v11, v5

    .line 162
    sub-int/2addr v2, v11

    .line 163
    invoke-static {v2, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    goto :goto_3

    .line 168
    :cond_7
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 177
    .line 178
    iget v11, v5, Landroid/graphics/Rect;->left:I

    .line 179
    .line 180
    iget v5, v5, Landroid/graphics/Rect;->right:I

    .line 181
    .line 182
    add-int/2addr v11, v5

    .line 183
    sub-int/2addr v2, v11

    .line 184
    const/high16 v5, -0x80000000

    .line 185
    .line 186
    invoke-static {v2, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    :goto_3
    iget-object v5, p0, Lq/K;->c:Lq/G;

    .line 191
    .line 192
    invoke-virtual {v5, v2, v0}, Lq/G;->a(II)I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-lez v0, :cond_8

    .line 197
    .line 198
    iget-object v2, p0, Lq/K;->c:Lq/G;

    .line 199
    .line 200
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    iget-object v5, p0, Lq/K;->c:Lq/G;

    .line 205
    .line 206
    invoke-virtual {v5}, Landroid/view/View;->getPaddingBottom()I

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    add-int/2addr v5, v2

    .line 211
    add-int/2addr v5, v6

    .line 212
    goto :goto_4

    .line 213
    :cond_8
    move v5, v4

    .line 214
    :goto_4
    add-int/2addr v0, v5

    .line 215
    :goto_5
    iget-object v2, p0, Lq/K;->b0:Lq/q;

    .line 216
    .line 217
    invoke-virtual {v2}, Landroid/widget/PopupWindow;->getInputMethodMode()I

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-ne v2, v7, :cond_9

    .line 222
    .line 223
    move v2, v3

    .line 224
    goto :goto_6

    .line 225
    :cond_9
    move v2, v4

    .line 226
    :goto_6
    iget v5, p0, Lq/K;->h:I

    .line 227
    .line 228
    invoke-virtual {v1, v5}, Landroid/widget/PopupWindow;->setWindowLayoutType(I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    if-eqz v5, :cond_15

    .line 236
    .line 237
    iget-object v5, p0, Lq/K;->L:Landroid/view/View;

    .line 238
    .line 239
    invoke-virtual {v5}, Landroid/view/View;->isAttachedToWindow()Z

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    if-nez v5, :cond_a

    .line 244
    .line 245
    goto/16 :goto_e

    .line 246
    .line 247
    :cond_a
    iget v5, p0, Lq/K;->e:I

    .line 248
    .line 249
    if-ne v5, v10, :cond_b

    .line 250
    .line 251
    move v5, v10

    .line 252
    goto :goto_7

    .line 253
    :cond_b
    if-ne v5, v9, :cond_c

    .line 254
    .line 255
    iget-object v5, p0, Lq/K;->L:Landroid/view/View;

    .line 256
    .line 257
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    :cond_c
    :goto_7
    if-ne v8, v10, :cond_11

    .line 262
    .line 263
    if-eqz v2, :cond_d

    .line 264
    .line 265
    move v8, v0

    .line 266
    goto :goto_8

    .line 267
    :cond_d
    move v8, v10

    .line 268
    :goto_8
    if-eqz v2, :cond_f

    .line 269
    .line 270
    iget v0, p0, Lq/K;->e:I

    .line 271
    .line 272
    if-ne v0, v10, :cond_e

    .line 273
    .line 274
    move v0, v10

    .line 275
    goto :goto_9

    .line 276
    :cond_e
    move v0, v4

    .line 277
    :goto_9
    invoke-virtual {v1, v0}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v1, v4}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 281
    .line 282
    .line 283
    goto :goto_a

    .line 284
    :cond_f
    iget v0, p0, Lq/K;->e:I

    .line 285
    .line 286
    if-ne v0, v10, :cond_10

    .line 287
    .line 288
    move v4, v10

    .line 289
    :cond_10
    invoke-virtual {v1, v4}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v1, v10}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 293
    .line 294
    .line 295
    goto :goto_a

    .line 296
    :cond_11
    if-ne v8, v9, :cond_12

    .line 297
    .line 298
    move v8, v0

    .line 299
    :cond_12
    :goto_a
    invoke-virtual {v1, v3}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    .line 300
    .line 301
    .line 302
    iget-object v2, p0, Lq/K;->L:Landroid/view/View;

    .line 303
    .line 304
    iget v3, p0, Lq/K;->f:I

    .line 305
    .line 306
    iget v4, p0, Lq/K;->g:I

    .line 307
    .line 308
    if-gez v5, :cond_13

    .line 309
    .line 310
    move v5, v10

    .line 311
    :cond_13
    if-gez v8, :cond_14

    .line 312
    .line 313
    move v6, v10

    .line 314
    goto :goto_b

    .line 315
    :cond_14
    move v6, v8

    .line 316
    :goto_b
    invoke-virtual/range {v1 .. v6}, Landroid/widget/PopupWindow;->update(Landroid/view/View;IIII)V

    .line 317
    .line 318
    .line 319
    return-void

    .line 320
    :cond_15
    iget v2, p0, Lq/K;->e:I

    .line 321
    .line 322
    if-ne v2, v10, :cond_16

    .line 323
    .line 324
    move v2, v10

    .line 325
    goto :goto_c

    .line 326
    :cond_16
    if-ne v2, v9, :cond_17

    .line 327
    .line 328
    iget-object v2, p0, Lq/K;->L:Landroid/view/View;

    .line 329
    .line 330
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    :cond_17
    :goto_c
    if-ne v8, v10, :cond_18

    .line 335
    .line 336
    move v8, v10

    .line 337
    goto :goto_d

    .line 338
    :cond_18
    if-ne v8, v9, :cond_19

    .line 339
    .line 340
    move v8, v0

    .line 341
    :cond_19
    :goto_d
    invoke-virtual {v1, v2}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v1, v8}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 345
    .line 346
    .line 347
    invoke-static {v1, v3}, Lq/K$b;->b(Landroid/widget/PopupWindow;Z)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v1, v3}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    .line 351
    .line 352
    .line 353
    iget-object v0, p0, Lq/K;->U:Lq/K$f;

    .line 354
    .line 355
    invoke-virtual {v1, v0}, Landroid/widget/PopupWindow;->setTouchInterceptor(Landroid/view/View$OnTouchListener;)V

    .line 356
    .line 357
    .line 358
    iget-boolean v0, p0, Lq/K;->l:Z

    .line 359
    .line 360
    if-eqz v0, :cond_1a

    .line 361
    .line 362
    iget-boolean v0, p0, Lq/K;->k:Z

    .line 363
    .line 364
    invoke-virtual {v1, v0}, Landroid/widget/PopupWindow;->setOverlapAnchor(Z)V

    .line 365
    .line 366
    .line 367
    :cond_1a
    iget-object v0, p0, Lq/K;->Z:Landroid/graphics/Rect;

    .line 368
    .line 369
    invoke-static {v1, v0}, Lq/K$b;->a(Landroid/widget/PopupWindow;Landroid/graphics/Rect;)V

    .line 370
    .line 371
    .line 372
    iget-object v0, p0, Lq/K;->L:Landroid/view/View;

    .line 373
    .line 374
    iget v2, p0, Lq/K;->f:I

    .line 375
    .line 376
    iget v4, p0, Lq/K;->g:I

    .line 377
    .line 378
    iget v5, p0, Lq/K;->x:I

    .line 379
    .line 380
    invoke-virtual {v1, v0, v2, v4, v5}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;III)V

    .line 381
    .line 382
    .line 383
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 384
    .line 385
    invoke-virtual {v0, v10}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 386
    .line 387
    .line 388
    iget-boolean v0, p0, Lq/K;->a0:Z

    .line 389
    .line 390
    if-eqz v0, :cond_1b

    .line 391
    .line 392
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 393
    .line 394
    invoke-virtual {v0}, Lq/G;->isInTouchMode()Z

    .line 395
    .line 396
    .line 397
    move-result v0

    .line 398
    if-eqz v0, :cond_1c

    .line 399
    .line 400
    :cond_1b
    iget-object v0, p0, Lq/K;->c:Lq/G;

    .line 401
    .line 402
    if-eqz v0, :cond_1c

    .line 403
    .line 404
    invoke-virtual {v0, v3}, Lq/G;->setListSelectionHidden(Z)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 408
    .line 409
    .line 410
    :cond_1c
    iget-boolean v0, p0, Lq/K;->a0:Z

    .line 411
    .line 412
    if-nez v0, :cond_1d

    .line 413
    .line 414
    iget-object v0, p0, Lq/K;->X:Landroid/os/Handler;

    .line 415
    .line 416
    iget-object p0, p0, Lq/K;->W:Lq/K$c;

    .line 417
    .line 418
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 419
    .line 420
    .line 421
    :cond_1d
    :goto_e
    return-void
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lq/K;->b0:Lq/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()I
    .locals 0

    .line 1
    iget p0, p0, Lq/K;->f:I

    .line 2
    .line 3
    return p0
.end method

.method public final dismiss()V
    .locals 2

    .line 1
    iget-object v0, p0, Lq/K;->b0:Lq/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, Lq/K;->c:Lq/G;

    .line 11
    .line 12
    iget-object v0, p0, Lq/K;->X:Landroid/os/Handler;

    .line 13
    .line 14
    iget-object p0, p0, Lq/K;->T:Lq/K$g;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final e(I)V
    .locals 0

    .line 1
    iput p1, p0, Lq/K;->f:I

    .line 2
    .line 3
    return-void
.end method

.method public final g()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/K;->b0:Lq/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final i(I)V
    .locals 0

    .line 1
    iput p1, p0, Lq/K;->g:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lq/K;->j:Z

    .line 5
    .line 6
    return-void
.end method

.method public final l()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lq/K;->j:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    iget p0, p0, Lq/K;->g:I

    .line 8
    .line 9
    return p0
.end method

.method public n(Landroid/widget/ListAdapter;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lq/K;->H:Lq/K$d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lq/K$d;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lq/K$d;-><init>(Lq/K;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lq/K;->H:Lq/K$d;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v1, p0, Lq/K;->b:Landroid/widget/ListAdapter;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v1, v0}, Landroid/widget/Adapter;->unregisterDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    iput-object p1, p0, Lq/K;->b:Landroid/widget/ListAdapter;

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lq/K;->H:Lq/K$d;

    .line 25
    .line 26
    invoke-interface {p1, v0}, Landroid/widget/Adapter;->registerDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    iget-object p1, p0, Lq/K;->c:Lq/G;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    iget-object p0, p0, Lq/K;->b:Landroid/widget/ListAdapter;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Landroid/widget/AbsListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 36
    .line 37
    .line 38
    :cond_3
    return-void
.end method

.method public final o()Lq/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/K;->c:Lq/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq/K;->b0:Lq/q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q(Landroid/content/Context;Z)Lq/G;
    .locals 0

    .line 1
    new-instance p0, Lq/G;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lq/G;-><init>(Landroid/content/Context;Z)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final r(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lq/K;->b0:Lq/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lq/K;->Y:Landroid/graphics/Rect;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 12
    .line 13
    .line 14
    iget v0, v1, Landroid/graphics/Rect;->left:I

    .line 15
    .line 16
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 17
    .line 18
    add-int/2addr v0, v1

    .line 19
    add-int/2addr v0, p1

    .line 20
    iput v0, p0, Lq/K;->e:I

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iput p1, p0, Lq/K;->e:I

    .line 24
    .line 25
    return-void
.end method
