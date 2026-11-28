.class public final Lcom/apple/android/music/common/views/r0;
.super Landroid/widget/LinearLayout;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/views/r0$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Landroid/graphics/Paint;

.field public final c:I

.field public final d:Landroid/graphics/Paint;

.field public final e:Landroid/graphics/Paint;

.field public final f:F

.field public g:I

.field public h:F

.field public j:Lcom/apple/android/music/common/views/q0$c;

.field public final k:Lcom/apple/android/music/common/views/r0$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 17
    .line 18
    new-instance v2, Landroid/util/TypedValue;

    .line 19
    .line 20
    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const v4, 0x1010030

    .line 28
    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    invoke-virtual {v3, v4, v2, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 32
    .line 33
    .line 34
    iget v2, v2, Landroid/util/TypedValue;->data:I

    .line 35
    .line 36
    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const/16 v6, 0x26

    .line 49
    .line 50
    invoke-static {v6, v3, v4, v5}, Landroid/graphics/Color;->argb(IIII)I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    new-instance v4, Lcom/apple/android/music/common/views/r0$a;

    .line 55
    .line 56
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v4, p0, Lcom/apple/android/music/common/views/r0;->k:Lcom/apple/android/music/common/views/r0$a;

    .line 60
    .line 61
    const v5, -0xcc4a1b

    .line 62
    .line 63
    .line 64
    filled-new-array {v5}, [I

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    iput-object v5, v4, Lcom/apple/android/music/common/views/r0$a;->a:[I

    .line 69
    .line 70
    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    const/16 v7, 0x20

    .line 83
    .line 84
    invoke-static {v7, v5, v6, v2}, Landroid/graphics/Color;->argb(IIII)I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    filled-new-array {v2}, [I

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    iput-object v2, v4, Lcom/apple/android/music/common/views/r0$a;->b:[I

    .line 93
    .line 94
    const/high16 v2, 0x3f800000    # 1.0f

    .line 95
    .line 96
    mul-float/2addr v2, v1

    .line 97
    float-to-int v2, v2

    .line 98
    iput v2, p0, Lcom/apple/android/music/common/views/r0;->a:I

    .line 99
    .line 100
    new-instance v4, Landroid/graphics/Paint;

    .line 101
    .line 102
    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    .line 103
    .line 104
    .line 105
    iput-object v4, p0, Lcom/apple/android/music/common/views/r0;->b:Landroid/graphics/Paint;

    .line 106
    .line 107
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 108
    .line 109
    .line 110
    const/high16 v3, 0x40000000    # 2.0f

    .line 111
    .line 112
    mul-float/2addr v1, v3

    .line 113
    float-to-int v1, v1

    .line 114
    iput v1, p0, Lcom/apple/android/music/common/views/r0;->c:I

    .line 115
    .line 116
    if-eqz p2, :cond_0

    .line 117
    .line 118
    sget-object v1, Lcom/apple/android/music/P0;->t:[I

    .line 119
    .line 120
    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1, v0, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    float-to-int p2, p2

    .line 129
    iput p2, p0, Lcom/apple/android/music/common/views/r0;->c:I

    .line 130
    .line 131
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 132
    .line 133
    .line 134
    :cond_0
    new-instance p1, Landroid/graphics/Paint;

    .line 135
    .line 136
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 137
    .line 138
    .line 139
    iput-object p1, p0, Lcom/apple/android/music/common/views/r0;->d:Landroid/graphics/Paint;

    .line 140
    .line 141
    iget p2, p0, Lcom/apple/android/music/common/views/r0;->c:I

    .line 142
    .line 143
    int-to-float p2, p2

    .line 144
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 145
    .line 146
    .line 147
    const/high16 p1, 0x3f000000    # 0.5f

    .line 148
    .line 149
    iput p1, p0, Lcom/apple/android/music/common/views/r0;->f:F

    .line 150
    .line 151
    new-instance p1, Landroid/graphics/Paint;

    .line 152
    .line 153
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 154
    .line 155
    .line 156
    iput-object p1, p0, Lcom/apple/android/music/common/views/r0;->e:Landroid/graphics/Paint;

    .line 157
    .line 158
    int-to-float p0, v2

    .line 159
    invoke-virtual {p1, p0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 160
    .line 161
    .line 162
    return-void
.end method


# virtual methods
.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    iget v4, v0, Lcom/apple/android/music/common/views/r0;->f:F

    .line 13
    .line 14
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    const/high16 v5, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-static {v4, v5}, Ljava/lang/Math;->min(FF)F

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    int-to-float v10, v1

    .line 25
    mul-float/2addr v4, v10

    .line 26
    float-to-int v4, v4

    .line 27
    iget-object v6, v0, Lcom/apple/android/music/common/views/r0;->j:Lcom/apple/android/music/common/views/q0$c;

    .line 28
    .line 29
    if-eqz v6, :cond_0

    .line 30
    .line 31
    :goto_0
    move-object v12, v6

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object v6, v0, Lcom/apple/android/music/common/views/r0;->k:Lcom/apple/android/music/common/views/r0$a;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :goto_1
    if-lez v2, :cond_3

    .line 37
    .line 38
    iget v6, v0, Lcom/apple/android/music/common/views/r0;->g:I

    .line 39
    .line 40
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    iget v8, v0, Lcom/apple/android/music/common/views/r0;->g:I

    .line 53
    .line 54
    invoke-interface {v12, v8}, Lcom/apple/android/music/common/views/q0$c;->a(I)I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    iget v9, v0, Lcom/apple/android/music/common/views/r0;->h:F

    .line 59
    .line 60
    cmpl-float v3, v9, v3

    .line 61
    .line 62
    if-lez v3, :cond_2

    .line 63
    .line 64
    iget v3, v0, Lcom/apple/android/music/common/views/r0;->g:I

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    add-int/lit8 v9, v9, -0x1

    .line 71
    .line 72
    if-ge v3, v9, :cond_2

    .line 73
    .line 74
    iget v3, v0, Lcom/apple/android/music/common/views/r0;->g:I

    .line 75
    .line 76
    add-int/lit8 v3, v3, 0x1

    .line 77
    .line 78
    invoke-interface {v12, v3}, Lcom/apple/android/music/common/views/q0$c;->a(I)I

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-eq v8, v3, :cond_1

    .line 83
    .line 84
    iget v9, v0, Lcom/apple/android/music/common/views/r0;->h:F

    .line 85
    .line 86
    sub-float v11, v5, v9

    .line 87
    .line 88
    invoke-static {v3}, Landroid/graphics/Color;->red(I)I

    .line 89
    .line 90
    .line 91
    move-result v13

    .line 92
    int-to-float v13, v13

    .line 93
    mul-float/2addr v13, v9

    .line 94
    invoke-static {v8}, Landroid/graphics/Color;->red(I)I

    .line 95
    .line 96
    .line 97
    move-result v14

    .line 98
    int-to-float v14, v14

    .line 99
    mul-float/2addr v14, v11

    .line 100
    add-float/2addr v14, v13

    .line 101
    invoke-static {v3}, Landroid/graphics/Color;->green(I)I

    .line 102
    .line 103
    .line 104
    move-result v13

    .line 105
    int-to-float v13, v13

    .line 106
    mul-float/2addr v13, v9

    .line 107
    invoke-static {v8}, Landroid/graphics/Color;->green(I)I

    .line 108
    .line 109
    .line 110
    move-result v15

    .line 111
    int-to-float v15, v15

    .line 112
    mul-float/2addr v15, v11

    .line 113
    add-float/2addr v15, v13

    .line 114
    invoke-static {v3}, Landroid/graphics/Color;->blue(I)I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    int-to-float v3, v3

    .line 119
    mul-float/2addr v3, v9

    .line 120
    invoke-static {v8}, Landroid/graphics/Color;->blue(I)I

    .line 121
    .line 122
    .line 123
    move-result v8

    .line 124
    int-to-float v8, v8

    .line 125
    mul-float/2addr v8, v11

    .line 126
    add-float/2addr v8, v3

    .line 127
    float-to-int v3, v14

    .line 128
    float-to-int v9, v15

    .line 129
    float-to-int v8, v8

    .line 130
    invoke-static {v3, v9, v8}, Landroid/graphics/Color;->rgb(III)I

    .line 131
    .line 132
    .line 133
    move-result v8

    .line 134
    :cond_1
    iget v3, v0, Lcom/apple/android/music/common/views/r0;->g:I

    .line 135
    .line 136
    add-int/lit8 v3, v3, 0x1

    .line 137
    .line 138
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    iget v9, v0, Lcom/apple/android/music/common/views/r0;->h:F

    .line 143
    .line 144
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 145
    .line 146
    .line 147
    move-result v11

    .line 148
    int-to-float v11, v11

    .line 149
    mul-float/2addr v9, v11

    .line 150
    iget v11, v0, Lcom/apple/android/music/common/views/r0;->h:F

    .line 151
    .line 152
    sub-float v13, v5, v11

    .line 153
    .line 154
    int-to-float v7, v7

    .line 155
    mul-float/2addr v13, v7

    .line 156
    add-float/2addr v13, v9

    .line 157
    float-to-int v7, v13

    .line 158
    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    int-to-float v3, v3

    .line 163
    mul-float/2addr v11, v3

    .line 164
    iget v3, v0, Lcom/apple/android/music/common/views/r0;->h:F

    .line 165
    .line 166
    sub-float/2addr v5, v3

    .line 167
    int-to-float v3, v6

    .line 168
    mul-float/2addr v5, v3

    .line 169
    add-float/2addr v5, v11

    .line 170
    float-to-int v6, v5

    .line 171
    :cond_2
    iget-object v11, v0, Lcom/apple/android/music/common/views/r0;->d:Landroid/graphics/Paint;

    .line 172
    .line 173
    invoke-virtual {v11, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 174
    .line 175
    .line 176
    int-to-float v7, v7

    .line 177
    iget v3, v0, Lcom/apple/android/music/common/views/r0;->c:I

    .line 178
    .line 179
    sub-int v3, v1, v3

    .line 180
    .line 181
    int-to-float v8, v3

    .line 182
    int-to-float v9, v6

    .line 183
    move-object/from16 v6, p1

    .line 184
    .line 185
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 186
    .line 187
    .line 188
    :cond_3
    iget v3, v0, Lcom/apple/android/music/common/views/r0;->a:I

    .line 189
    .line 190
    sub-int v3, v1, v3

    .line 191
    .line 192
    int-to-float v8, v3

    .line 193
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    int-to-float v9, v3

    .line 198
    iget-object v11, v0, Lcom/apple/android/music/common/views/r0;->b:Landroid/graphics/Paint;

    .line 199
    .line 200
    const/4 v7, 0x0

    .line 201
    move-object/from16 v6, p1

    .line 202
    .line 203
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 204
    .line 205
    .line 206
    sub-int/2addr v1, v4

    .line 207
    div-int/lit8 v1, v1, 0x2

    .line 208
    .line 209
    const/4 v3, 0x0

    .line 210
    :goto_2
    add-int/lit8 v5, v2, -0x1

    .line 211
    .line 212
    if-ge v3, v5, :cond_4

    .line 213
    .line 214
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    iget-object v6, v0, Lcom/apple/android/music/common/views/r0;->e:Landroid/graphics/Paint;

    .line 219
    .line 220
    invoke-interface {v12, v3}, Lcom/apple/android/music/common/views/q0$c;->b(I)I

    .line 221
    .line 222
    .line 223
    move-result v7

    .line 224
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v5}, Landroid/view/View;->getRight()I

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    int-to-float v14, v7

    .line 232
    int-to-float v15, v1

    .line 233
    invoke-virtual {v5}, Landroid/view/View;->getRight()I

    .line 234
    .line 235
    .line 236
    move-result v5

    .line 237
    int-to-float v5, v5

    .line 238
    add-int v7, v1, v4

    .line 239
    .line 240
    int-to-float v7, v7

    .line 241
    move-object/from16 v13, p1

    .line 242
    .line 243
    move/from16 v16, v5

    .line 244
    .line 245
    move-object/from16 v18, v6

    .line 246
    .line 247
    move/from16 v17, v7

    .line 248
    .line 249
    invoke-virtual/range {v13 .. v18}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 250
    .line 251
    .line 252
    add-int/lit8 v3, v3, 0x1

    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_4
    return-void
.end method
