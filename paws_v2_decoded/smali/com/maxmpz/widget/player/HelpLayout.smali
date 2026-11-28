.class public final Lcom/maxmpz/widget/player/HelpLayout;
.super Lcom/maxmpz/widget/base/SceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/cm1;


# instance fields
.field public final D:I

.field public final E:[I

.field public final F:[I

.field public final v:I

.field public final w:I

.field public final z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x2

    .line 5
    new-array p2, p1, [I

    .line 6
    .line 7
    iput-object p2, p0, Lcom/maxmpz/widget/player/HelpLayout;->E:[I

    .line 8
    .line 9
    new-array p1, p1, [I

    .line 10
    .line 11
    iput-object p1, p0, Lcom/maxmpz/widget/player/HelpLayout;->F:[I

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lcom/maxmpz/widget/player/HelpLayout;->v:I

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput p1, p0, Lcom/maxmpz/widget/player/HelpLayout;->w:I

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, p0, Lcom/maxmpz/widget/player/HelpLayout;->z:I

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput p1, p0, Lcom/maxmpz/widget/player/HelpLayout;->D:I

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/fa0;

    .line 2
    .line 3
    return p1
.end method

.method public final bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/HelpLayout;->u1(Landroid/util/AttributeSet;)Lׅ/fa0;

    move-result-object p1

    return-object p1
.end method

.method public final generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 2
    new-instance v0, Lׅ/fa0;

    .line 3
    invoke-direct {v0, p1}, Lׅ/f30;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public final bridge synthetic m1(Landroid/util/AttributeSet;)Lׅ/f30;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/HelpLayout;->u1(Landroid/util/AttributeSet;)Lׅ/fa0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastLayout;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastLayout;->f1()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget v0, p0, Lcom/maxmpz/widget/player/HelpLayout;->v:I

    .line 12
    .line 13
    iget v1, p0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    iget v1, p0, Lcom/maxmpz/widget/player/HelpLayout;->z:I

    .line 17
    .line 18
    iget v2, p0, Lcom/maxmpz/widget/base/FastLayout;->k:I

    .line 19
    .line 20
    add-int/2addr v1, v2

    .line 21
    iget v2, p0, Lcom/maxmpz/widget/player/HelpLayout;->w:I

    .line 22
    .line 23
    iget v3, p0, Lcom/maxmpz/widget/base/FastLayout;->l:I

    .line 24
    .line 25
    add-int/2addr v2, v3

    .line 26
    iget v3, p0, Lcom/maxmpz/widget/player/HelpLayout;->D:I

    .line 27
    .line 28
    iget v4, p0, Lcom/maxmpz/widget/base/FastLayout;->m:I

    .line 29
    .line 30
    add-int/2addr v3, v4

    .line 31
    invoke-virtual {p0, v0, v1, v2, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/SceneFastLayout;->requestLayout()V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastLayout;->T()Landroid/view/WindowInsets;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 13

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    invoke-static {v8, p1}, Landroid/view/View;->getDefaultSize(II)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 42
    .line 43
    .line 44
    move-result v9

    .line 45
    invoke-static {v9, p2}, Landroid/view/View;->getDefaultSize(II)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 50
    .line 51
    .line 52
    sub-int/2addr p1, v4

    .line 53
    sub-int/2addr p1, v5

    .line 54
    const/4 v10, 0x0

    .line 55
    if-gez p1, :cond_0

    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    :cond_0
    sub-int/2addr p2, v6

    .line 59
    sub-int/2addr p2, v7

    .line 60
    if-gez p2, :cond_1

    .line 61
    .line 62
    const/4 p2, 0x0

    .line 63
    :cond_1
    const/high16 v11, 0x40000000    # 2.0f

    .line 64
    .line 65
    const/high16 v12, -0x80000000

    .line 66
    .line 67
    if-eq v2, v12, :cond_2

    .line 68
    .line 69
    if-eq v2, v11, :cond_2

    .line 70
    .line 71
    const/high16 v0, -0x80000000

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    sub-int/2addr v0, v5

    .line 75
    if-ge v0, v4, :cond_3

    .line 76
    .line 77
    move v0, v4

    .line 78
    :cond_3
    :goto_0
    if-eq v3, v12, :cond_4

    .line 79
    .line 80
    if-eq v3, v11, :cond_4

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    sub-int v12, v1, v7

    .line 84
    .line 85
    if-ge v12, v6, :cond_5

    .line 86
    .line 87
    move v12, v6

    .line 88
    :cond_5
    :goto_1
    sub-int/2addr v8, v5

    .line 89
    iput v8, p0, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 90
    .line 91
    if-gez v8, :cond_6

    .line 92
    .line 93
    iput v10, p0, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 94
    .line 95
    :cond_6
    sub-int/2addr v9, v7

    .line 96
    iput v9, p0, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 97
    .line 98
    if-gez v9, :cond_7

    .line 99
    .line 100
    iput v10, p0, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 101
    .line 102
    :cond_7
    iput v4, p0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 103
    .line 104
    iput v6, p0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 105
    .line 106
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 107
    .line 108
    iput v12, p0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 109
    .line 110
    iput v4, p0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 111
    .line 112
    iput v6, p0, Lcom/maxmpz/widget/base/FastLayout;->с:I

    .line 113
    .line 114
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 115
    .line 116
    iput v12, p0, Lcom/maxmpz/widget/base/FastLayout;->b:I

    .line 117
    .line 118
    iput p1, p0, Lcom/maxmpz/widget/base/FastLayout;->d:I

    .line 119
    .line 120
    iput p2, p0, Lcom/maxmpz/widget/base/FastLayout;->e:I

    .line 121
    .line 122
    iget-object p1, p0, Lcom/maxmpz/widget/player/HelpLayout;->F:[I

    .line 123
    .line 124
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->f(Landroid/view/View;[I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    iget v6, p0, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 132
    .line 133
    const/4 p2, 0x0

    .line 134
    :goto_2
    const-string v8, " me="

    .line 135
    .line 136
    const-string v9, "failed child="

    .line 137
    .line 138
    const-string v11, "HelpLayout"

    .line 139
    .line 140
    const-string v12, "null cannot be cast to non-null type com.maxmpz.widget.player.HelpLayout.HelpFastLayoutParams"

    .line 141
    .line 142
    const/high16 v4, -0x80000000

    .line 143
    .line 144
    const/high16 v5, -0x80000000

    .line 145
    .line 146
    if-ge p2, p1, :cond_9

    .line 147
    .line 148
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-static {v0, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    move-object v3, v0

    .line 160
    check-cast v3, Lׅ/fa0;

    .line 161
    .line 162
    iget v0, v3, Lׅ/fa0;->s:I

    .line 163
    .line 164
    if-eqz v0, :cond_8

    .line 165
    .line 166
    const/4 v7, 0x0

    .line 167
    move-object v1, p0

    .line 168
    :try_start_0
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->q1(Landroid/view/View;Lׅ/f30;IIII)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v2, v3, p2}, Lcom/maxmpz/widget/player/HelpLayout;->v1(Landroid/view/View;Lׅ/fa0;I)V
    :try_end_0
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_0

    .line 172
    .line 173
    .line 174
    goto :goto_3

    .line 175
    :catch_0
    move-exception v0

    .line 176
    new-instance v3, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-static {v11, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 195
    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_8
    move-object v1, p0

    .line 199
    :goto_3
    add-int/lit8 p2, p2, 0x1

    .line 200
    .line 201
    goto :goto_2

    .line 202
    :cond_9
    move-object v1, p0

    .line 203
    :goto_4
    if-ge v10, p1, :cond_b

    .line 204
    .line 205
    invoke-virtual {p0, v10}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    invoke-static {p2, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    move-object v3, p2

    .line 217
    check-cast v3, Lׅ/fa0;

    .line 218
    .line 219
    iget p2, v3, Lׅ/fa0;->s:I

    .line 220
    .line 221
    if-nez p2, :cond_a

    .line 222
    .line 223
    const/4 v7, 0x0

    .line 224
    :try_start_1
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->q1(Landroid/view/View;Lׅ/f30;IIII)V
    :try_end_1
    .catch Ljava/lang/StackOverflowError; {:try_start_1 .. :try_end_1} :catch_1

    .line 225
    .line 226
    .line 227
    goto :goto_5

    .line 228
    :catch_1
    move-exception v0

    .line 229
    move-object p2, v0

    .line 230
    new-instance v0, Ljava/lang/StringBuilder;

    .line 231
    .line 232
    invoke-direct {v0, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-static {v11, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 249
    .line 250
    .line 251
    :cond_a
    :goto_5
    add-int/lit8 v10, v10, 0x1

    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_b
    return-void
.end method

.method public final u1(Landroid/util/AttributeSet;)Lׅ/fa0;
    .locals 4

    .line 1
    new-instance v0, Lׅ/fa0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, p1, v2, v2}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 9
    .line 10
    .line 11
    sget-object v3, Lׅ/m91;->D:[I

    .line 12
    .line 13
    invoke-virtual {v1, p1, v3, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v1, -0x1

    .line 18
    invoke-virtual {p1, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iput v1, v0, Lׅ/fa0;->s:I

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iput v1, v0, Lׅ/fa0;->t:I

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iput-boolean v1, v0, Lׅ/fa0;->u:Z

    .line 37
    .line 38
    const/4 v1, 0x3

    .line 39
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iput-boolean v1, v0, Lׅ/fa0;->v:Z

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 46
    .line 47
    .line 48
    return-object v0
.end method

.method public final v1(Landroid/view/View;Lׅ/fa0;I)V
    .locals 10

    .line 1
    iget-object v0, p2, Lׅ/fa0;->w:Landroid/view/View;

    .line 2
    .line 3
    iget v1, p2, Lׅ/fa0;->s:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    if-eq v1, v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p2, v2, v2, v2, v2}, Lׅ/fa0;->A(IIII)V

    .line 22
    .line 23
    .line 24
    iput-object p0, p2, Lׅ/fa0;->w:Landroid/view/View;

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iput-object v0, p2, Lׅ/fa0;->w:Landroid/view/View;

    .line 28
    .line 29
    :cond_1
    move-object v9, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iput-object p0, p2, Lׅ/fa0;->w:Landroid/view/View;

    .line 32
    .line 33
    return-void

    .line 34
    :cond_3
    if-ne v0, p0, :cond_1

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :goto_0
    invoke-virtual {v9}, Landroid/view/View;->isShown()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    invoke-virtual {v9}, Landroid/view/View;->getAlpha()F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/4 v1, 0x0

    .line 48
    cmpg-float v0, v0, v1

    .line 49
    .line 50
    if-nez v0, :cond_5

    .line 51
    .line 52
    :cond_4
    :goto_1
    move-object v4, p2

    .line 53
    goto :goto_5

    .line 54
    :cond_5
    instance-of v0, v9, Lׅ/ql;

    .line 55
    .line 56
    if-eqz v0, :cond_6

    .line 57
    .line 58
    move-object v0, v9

    .line 59
    check-cast v0, Lׅ/ql;

    .line 60
    .line 61
    check-cast v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->W1()F

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    cmpg-float v0, v0, v1

    .line 68
    .line 69
    if-nez v0, :cond_6

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_6
    iget-object v0, p0, Lcom/maxmpz/widget/player/HelpLayout;->E:[I

    .line 73
    .line 74
    invoke-static {v9, v0}, Lcom/maxmpz/utils/AUtils;->f(Landroid/view/View;[I)V

    .line 75
    .line 76
    .line 77
    aget v1, v0, v2

    .line 78
    .line 79
    iget-object v3, p0, Lcom/maxmpz/widget/player/HelpLayout;->F:[I

    .line 80
    .line 81
    aget v4, v3, v2

    .line 82
    .line 83
    sub-int v7, v1, v4

    .line 84
    .line 85
    const/4 v1, 0x1

    .line 86
    aget v0, v0, v1

    .line 87
    .line 88
    aget v1, v3, v1

    .line 89
    .line 90
    sub-int v8, v0, v1

    .line 91
    .line 92
    iget v5, p2, Lׅ/fa0;->t:I

    .line 93
    .line 94
    move-object v3, p0

    .line 95
    move-object v4, p2

    .line 96
    move v6, p3

    .line 97
    invoke-virtual/range {v3 .. v9}, Lcom/maxmpz/widget/player/HelpLayout;->w1(Lׅ/fa0;IIIILandroid/view/View;)Z

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-eqz p2, :cond_7

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_7
    const/4 v5, 0x0

    .line 105
    :goto_2
    const/4 p2, 0x4

    .line 106
    if-ge v5, p2, :cond_a

    .line 107
    .line 108
    iget p2, v4, Lׅ/fa0;->t:I

    .line 109
    .line 110
    if-ne p2, v5, :cond_8

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_8
    move-object v3, p0

    .line 114
    invoke-virtual/range {v3 .. v9}, Lcom/maxmpz/widget/player/HelpLayout;->w1(Lׅ/fa0;IIIILandroid/view/View;)Z

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    if-eqz p2, :cond_9

    .line 119
    .line 120
    :goto_3
    return-void

    .line 121
    :cond_9
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_a
    invoke-virtual {v4, v2, v2, v2, v2}, Lׅ/fa0;->A(IIII)V

    .line 125
    .line 126
    .line 127
    const/16 p2, 0x8

    .line 128
    .line 129
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :goto_5
    invoke-virtual {v4, v2, v2, v2, v2}, Lׅ/fa0;->A(IIII)V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public final w1(Lׅ/fa0;IIIILandroid/view/View;)Z
    .locals 5

    .line 1
    iget-boolean v0, p1, Lׅ/fa0;->u:Z

    .line 2
    .line 3
    iget-boolean v1, p1, Lׅ/fa0;->v:Z

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    if-eqz p2, :cond_c

    .line 8
    .line 9
    if-eq p2, v2, :cond_9

    .line 10
    .line 11
    if-eq p2, v3, :cond_6

    .line 12
    .line 13
    const/4 v4, 0x3

    .line 14
    if-eq p2, v4, :cond_3

    .line 15
    .line 16
    const/4 v4, 0x4

    .line 17
    if-eq p2, v4, :cond_2

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget p2, p1, Lׅ/f30;->j:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    invoke-virtual {p1}, Lׅ/fa0;->А()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    sub-int/2addr p2, v4

    .line 33
    div-int/2addr p2, v3

    .line 34
    add-int/2addr p2, p4

    .line 35
    :goto_0
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 38
    .line 39
    .line 40
    move-result p4

    .line 41
    div-int/2addr p4, v3

    .line 42
    add-int/2addr p4, p5

    .line 43
    invoke-virtual {p1}, Lׅ/fa0;->B()I

    .line 44
    .line 45
    .line 46
    move-result p5

    .line 47
    sub-int/2addr p4, p5

    .line 48
    iget p5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 49
    .line 50
    :goto_1
    sub-int/2addr p4, p5

    .line 51
    goto/16 :goto_7

    .line 52
    .line 53
    :cond_1
    invoke-virtual {p1}, Lׅ/fa0;->B()I

    .line 54
    .line 55
    .line 56
    move-result p4

    .line 57
    sub-int/2addr p5, p4

    .line 58
    iget p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 59
    .line 60
    sub-int p4, p5, p4

    .line 61
    .line 62
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 63
    .line 64
    .line 65
    goto/16 :goto_7

    .line 66
    .line 67
    :cond_2
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    invoke-virtual {p1}, Lׅ/fa0;->А()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    sub-int/2addr p2, v0

    .line 76
    div-int/2addr p2, v3

    .line 77
    add-int/2addr p2, p4

    .line 78
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 79
    .line 80
    .line 81
    move-result p4

    .line 82
    invoke-virtual {p1}, Lׅ/fa0;->B()I

    .line 83
    .line 84
    .line 85
    move-result p6

    .line 86
    sub-int/2addr p4, p6

    .line 87
    div-int/2addr p4, v3

    .line 88
    :goto_2
    add-int/2addr p4, p5

    .line 89
    goto/16 :goto_7

    .line 90
    .line 91
    :cond_3
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    div-int/2addr p2, v3

    .line 98
    add-int/2addr p2, p4

    .line 99
    invoke-virtual {p1}, Lׅ/fa0;->А()I

    .line 100
    .line 101
    .line 102
    move-result p4

    .line 103
    sub-int/2addr p2, p4

    .line 104
    iget p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 105
    .line 106
    sub-int/2addr p2, p4

    .line 107
    goto :goto_3

    .line 108
    :cond_4
    invoke-virtual {p1}, Lׅ/fa0;->А()I

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    sub-int/2addr p4, p2

    .line 113
    iget p2, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 114
    .line 115
    sub-int/2addr p4, p2

    .line 116
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 117
    .line 118
    .line 119
    move p2, p4

    .line 120
    :goto_3
    if-eqz v1, :cond_5

    .line 121
    .line 122
    iget p4, p1, Lׅ/f30;->k:I

    .line 123
    .line 124
    goto/16 :goto_7

    .line 125
    .line 126
    :cond_5
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 127
    .line 128
    .line 129
    move-result p4

    .line 130
    invoke-virtual {p1}, Lׅ/fa0;->B()I

    .line 131
    .line 132
    .line 133
    move-result p6

    .line 134
    sub-int/2addr p4, p6

    .line 135
    div-int/2addr p4, v3

    .line 136
    goto :goto_2

    .line 137
    :cond_6
    if-eqz v1, :cond_7

    .line 138
    .line 139
    iget p2, p1, Lׅ/f30;->j:I

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_7
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    invoke-virtual {p1}, Lׅ/fa0;->А()I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    sub-int/2addr p2, v4

    .line 151
    div-int/2addr p2, v3

    .line 152
    add-int/2addr p2, p4

    .line 153
    :goto_4
    if-eqz v0, :cond_8

    .line 154
    .line 155
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 156
    .line 157
    .line 158
    move-result p4

    .line 159
    div-int/2addr p4, v3

    .line 160
    add-int/2addr p4, p5

    .line 161
    iget p5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_8
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 165
    .line 166
    .line 167
    move-result p4

    .line 168
    add-int/2addr p4, p5

    .line 169
    iget p5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 170
    .line 171
    add-int/2addr p4, p5

    .line 172
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 173
    .line 174
    .line 175
    goto :goto_7

    .line 176
    :cond_9
    if-eqz v0, :cond_a

    .line 177
    .line 178
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    div-int/2addr p2, v3

    .line 183
    add-int/2addr p2, p4

    .line 184
    iget p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 185
    .line 186
    add-int/2addr p2, p4

    .line 187
    goto :goto_5

    .line 188
    :cond_a
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 189
    .line 190
    .line 191
    move-result p2

    .line 192
    add-int/2addr p2, p4

    .line 193
    iget p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 194
    .line 195
    add-int/2addr p2, p4

    .line 196
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 197
    .line 198
    .line 199
    :goto_5
    if-eqz v1, :cond_b

    .line 200
    .line 201
    iget p4, p1, Lׅ/f30;->k:I

    .line 202
    .line 203
    goto :goto_7

    .line 204
    :cond_b
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 205
    .line 206
    .line 207
    move-result p4

    .line 208
    invoke-virtual {p1}, Lׅ/fa0;->B()I

    .line 209
    .line 210
    .line 211
    move-result p6

    .line 212
    sub-int/2addr p4, p6

    .line 213
    div-int/2addr p4, v3

    .line 214
    goto :goto_2

    .line 215
    :cond_c
    if-eqz v1, :cond_d

    .line 216
    .line 217
    iget p2, p1, Lׅ/f30;->j:I

    .line 218
    .line 219
    goto :goto_6

    .line 220
    :cond_d
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 221
    .line 222
    .line 223
    move-result p2

    .line 224
    invoke-virtual {p1}, Lׅ/fa0;->А()I

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    sub-int/2addr p2, v4

    .line 229
    div-int/2addr p2, v3

    .line 230
    add-int/2addr p2, p4

    .line 231
    :goto_6
    if-eqz v0, :cond_e

    .line 232
    .line 233
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 234
    .line 235
    .line 236
    move-result p4

    .line 237
    div-int/2addr p4, v3

    .line 238
    add-int/2addr p4, p5

    .line 239
    invoke-virtual {p1}, Lׅ/fa0;->B()I

    .line 240
    .line 241
    .line 242
    move-result p5

    .line 243
    sub-int/2addr p4, p5

    .line 244
    iget p5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 245
    .line 246
    goto/16 :goto_1

    .line 247
    .line 248
    :cond_e
    invoke-virtual {p1}, Lׅ/fa0;->B()I

    .line 249
    .line 250
    .line 251
    move-result p4

    .line 252
    sub-int/2addr p5, p4

    .line 253
    iget p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 254
    .line 255
    sub-int/2addr p5, p4

    .line 256
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 257
    .line 258
    .line 259
    move p4, p5

    .line 260
    :goto_7
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 261
    .line 262
    .line 263
    move-result p5

    .line 264
    if-ge p4, p5, :cond_f

    .line 265
    .line 266
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 267
    .line 268
    .line 269
    move-result p4

    .line 270
    iget p5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 271
    .line 272
    add-int/2addr p4, p5

    .line 273
    :cond_f
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 274
    .line 275
    .line 276
    move-result p5

    .line 277
    if-ge p2, p5, :cond_10

    .line 278
    .line 279
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 280
    .line 281
    .line 282
    move-result p2

    .line 283
    iget p5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 284
    .line 285
    add-int/2addr p2, p5

    .line 286
    :cond_10
    invoke-virtual {p1}, Lׅ/fa0;->А()I

    .line 287
    .line 288
    .line 289
    move-result p5

    .line 290
    add-int/2addr p5, p2

    .line 291
    invoke-virtual {p1}, Lׅ/fa0;->B()I

    .line 292
    .line 293
    .line 294
    move-result p6

    .line 295
    add-int/2addr p6, p4

    .line 296
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    sub-int/2addr v0, v3

    .line 305
    const/4 v3, 0x0

    .line 306
    if-le p5, v0, :cond_11

    .line 307
    .line 308
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 309
    .line 310
    .line 311
    move-result p2

    .line 312
    iget p5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 313
    .line 314
    sub-int/2addr p2, p5

    .line 315
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 316
    .line 317
    .line 318
    move-result p5

    .line 319
    sub-int p5, p2, p5

    .line 320
    .line 321
    invoke-virtual {p1}, Lׅ/fa0;->А()I

    .line 322
    .line 323
    .line 324
    move-result p2

    .line 325
    sub-int p2, p5, p2

    .line 326
    .line 327
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-ge p2, v0, :cond_11

    .line 332
    .line 333
    goto :goto_9

    .line 334
    :cond_11
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 339
    .line 340
    .line 341
    move-result v4

    .line 342
    sub-int/2addr v0, v4

    .line 343
    if-le p6, v0, :cond_12

    .line 344
    .line 345
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 346
    .line 347
    .line 348
    move-result p4

    .line 349
    iget p6, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 350
    .line 351
    sub-int/2addr p4, p6

    .line 352
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 353
    .line 354
    .line 355
    move-result p6

    .line 356
    sub-int p6, p4, p6

    .line 357
    .line 358
    invoke-virtual {p1}, Lׅ/fa0;->B()I

    .line 359
    .line 360
    .line 361
    move-result p4

    .line 362
    sub-int p4, p6, p4

    .line 363
    .line 364
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    if-ge p4, v0, :cond_12

    .line 369
    .line 370
    goto :goto_9

    .line 371
    :cond_12
    if-nez v1, :cond_14

    .line 372
    .line 373
    const/4 v0, 0x0

    .line 374
    :goto_8
    if-ge v0, p3, :cond_14

    .line 375
    .line 376
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    invoke-virtual {v1}, Landroid/view/View;->isShown()Z

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    if-eqz v4, :cond_13

    .line 385
    .line 386
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    const-string v4, "null cannot be cast to non-null type com.maxmpz.widget.player.HelpLayout.HelpFastLayoutParams"

    .line 391
    .line 392
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    check-cast v1, Lׅ/fa0;

    .line 396
    .line 397
    iget v4, v1, Lׅ/f30;->j:I

    .line 398
    .line 399
    if-ge v4, p5, :cond_13

    .line 400
    .line 401
    iget v4, v1, Lׅ/f30;->l:I

    .line 402
    .line 403
    if-ge p2, v4, :cond_13

    .line 404
    .line 405
    iget v4, v1, Lׅ/f30;->k:I

    .line 406
    .line 407
    if-ge v4, p6, :cond_13

    .line 408
    .line 409
    iget v1, v1, Lׅ/f30;->m:I

    .line 410
    .line 411
    if-ge p4, v1, :cond_13

    .line 412
    .line 413
    :goto_9
    return v3

    .line 414
    :cond_13
    add-int/lit8 v0, v0, 0x1

    .line 415
    .line 416
    goto :goto_8

    .line 417
    :cond_14
    invoke-virtual {p1, p2, p4, p5, p6}, Lׅ/fa0;->A(IIII)V

    .line 418
    .line 419
    .line 420
    return v2
.end method
