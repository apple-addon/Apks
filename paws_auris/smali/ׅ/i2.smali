.class public final Lׅ/i2;
.super Lׅ/zk0;
.source "_"

# interfaces
.implements Lׅ/ju0;


# instance fields
.field public a:Lׅ/w12;

.field public b:Z

.field public c:Landroid/content/Context;

.field public d:I

.field public e:I

.field public f:Lׅ/w12;

.field public С:Lׅ/ot0;

.field public с:Lׅ/f2;


# direct methods
.method public static x()Lׅ/h2;
    .locals 2

    .line 1
    new-instance v0, Lׅ/h2;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, v0, Lׅ/h2;->В:Z

    .line 9
    .line 10
    const/16 v1, 0x10

    .line 11
    .line 12
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 13
    .line 14
    return-object v0
.end method

.method public static y(Landroid/view/ViewGroup$LayoutParams;)Lׅ/h2;
    .locals 1

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    instance-of v0, p0, Lׅ/h2;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lׅ/h2;

    .line 8
    .line 9
    check-cast p0, Lׅ/h2;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 12
    .line 13
    .line 14
    iget-boolean p0, p0, Lׅ/h2;->В:Z

    .line 15
    .line 16
    iput-boolean p0, v0, Lׅ/h2;->В:Z

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, Lׅ/h2;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    iget p0, v0, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 25
    .line 26
    if-gtz p0, :cond_1

    .line 27
    .line 28
    const/16 p0, 0x10

    .line 29
    .line 30
    iput p0, v0, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 31
    .line 32
    :cond_1
    return-object v0

    .line 33
    :cond_2
    invoke-static {}, Lׅ/i2;->x()Lׅ/h2;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method


# virtual methods
.method public final bridge synthetic A()Lׅ/yk0;
    .locals 1

    .line 1
    invoke-static {}, Lׅ/i2;->x()Lׅ/h2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/h2;

    .line 2
    .line 3
    return p1
.end method

.method public final dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    invoke-static {}, Lׅ/i2;->x()Lׅ/h2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    .line 2
    new-instance v0, Lׅ/h2;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 3
    invoke-direct {v0, v1, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public final bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-static {p1}, Lׅ/i2;->y(Landroid/view/ViewGroup$LayoutParams;)Lׅ/h2;

    move-result-object p1

    return-object p1
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/i2;->с:Lׅ/f2;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/f2;->A()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lׅ/i2;->с:Lׅ/f2;

    .line 12
    .line 13
    iget-object p1, p1, Lׅ/f2;->С:Lׅ/c2;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lׅ/au0;->B()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lׅ/i2;->с:Lׅ/f2;

    .line 24
    .line 25
    invoke-virtual {p1}, Lׅ/f2;->у()Z

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lׅ/i2;->с:Lׅ/f2;

    .line 29
    .line 30
    invoke-virtual {p1}, Lׅ/f2;->К()Z

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/i2;->с:Lׅ/f2;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/f2;->у()Z

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, Lׅ/f2;->c:Lׅ/c2;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/au0;->B()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/au0;->y:Lׅ/yt0;

    .line 22
    .line 23
    invoke-interface {v0}, Lׅ/iv1;->dismiss()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/i2;->b:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-super/range {p0 .. p5}, Lׅ/zk0;->onLayout(ZIIII)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sub-int v2, p5, p3

    .line 16
    .line 17
    div-int/lit8 v2, v2, 0x2

    .line 18
    .line 19
    sub-int v3, p4, p2

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    sub-int v4, v3, v4

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    sub-int/2addr v4, v5

    .line 32
    sget-boolean v5, Lׅ/s82;->В:Z

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    const/4 v6, 0x1

    .line 39
    const/4 v7, 0x0

    .line 40
    if-ne v5, v6, :cond_1

    .line 41
    .line 42
    const/4 v5, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v5, 0x0

    .line 45
    :goto_0
    const/4 v8, 0x0

    .line 46
    const/4 v9, 0x0

    .line 47
    const/4 v10, 0x0

    .line 48
    :goto_1
    const/16 v11, 0x8

    .line 49
    .line 50
    if-ge v8, v1, :cond_5

    .line 51
    .line 52
    invoke-virtual {v0, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v12

    .line 56
    invoke-virtual {v12}, Landroid/view/View;->getVisibility()I

    .line 57
    .line 58
    .line 59
    move-result v13

    .line 60
    if-ne v13, v11, :cond_2

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_2
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    check-cast v11, Lׅ/h2;

    .line 68
    .line 69
    iget-boolean v13, v11, Lׅ/h2;->В:Z

    .line 70
    .line 71
    if-eqz v13, :cond_4

    .line 72
    .line 73
    invoke-virtual {v12}, Landroid/view/View;->getMeasuredWidth()I

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    invoke-virtual {v0, v8}, Lׅ/i2;->К(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v12}, Landroid/view/View;->getMeasuredHeight()I

    .line 81
    .line 82
    .line 83
    move-result v13

    .line 84
    if-eqz v5, :cond_3

    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 87
    .line 88
    .line 89
    move-result v14

    .line 90
    iget v11, v11, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 91
    .line 92
    add-int/2addr v14, v11

    .line 93
    add-int v11, v14, v9

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 97
    .line 98
    .line 99
    move-result v14

    .line 100
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 101
    .line 102
    .line 103
    move-result v15

    .line 104
    sub-int/2addr v14, v15

    .line 105
    iget v11, v11, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 106
    .line 107
    sub-int v11, v14, v11

    .line 108
    .line 109
    sub-int v14, v11, v9

    .line 110
    .line 111
    :goto_2
    div-int/lit8 v15, v13, 0x2

    .line 112
    .line 113
    sub-int v15, v2, v15

    .line 114
    .line 115
    add-int/2addr v13, v15

    .line 116
    invoke-virtual {v12, v14, v15, v11, v13}, Landroid/view/View;->layout(IIII)V

    .line 117
    .line 118
    .line 119
    sub-int/2addr v4, v9

    .line 120
    const/4 v9, 0x1

    .line 121
    goto :goto_3

    .line 122
    :cond_4
    invoke-virtual {v12}, Landroid/view/View;->getMeasuredWidth()I

    .line 123
    .line 124
    .line 125
    move-result v12

    .line 126
    iget v13, v11, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 127
    .line 128
    add-int/2addr v12, v13

    .line 129
    iget v11, v11, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 130
    .line 131
    add-int/2addr v12, v11

    .line 132
    sub-int/2addr v4, v12

    .line 133
    invoke-virtual {v0, v8}, Lׅ/i2;->К(I)V

    .line 134
    .line 135
    .line 136
    add-int/lit8 v10, v10, 0x1

    .line 137
    .line 138
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_5
    if-ne v1, v6, :cond_6

    .line 142
    .line 143
    if-nez v9, :cond_6

    .line 144
    .line 145
    invoke-virtual {v0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    div-int/lit8 v3, v3, 0x2

    .line 158
    .line 159
    div-int/lit8 v6, v4, 0x2

    .line 160
    .line 161
    sub-int/2addr v3, v6

    .line 162
    div-int/lit8 v6, v5, 0x2

    .line 163
    .line 164
    sub-int/2addr v2, v6

    .line 165
    add-int/2addr v4, v3

    .line 166
    add-int/2addr v5, v2

    .line 167
    invoke-virtual {v1, v3, v2, v4, v5}, Landroid/view/View;->layout(IIII)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_6
    xor-int/lit8 v3, v9, 0x1

    .line 172
    .line 173
    sub-int/2addr v10, v3

    .line 174
    if-lez v10, :cond_7

    .line 175
    .line 176
    div-int/2addr v4, v10

    .line 177
    goto :goto_4

    .line 178
    :cond_7
    const/4 v4, 0x0

    .line 179
    :goto_4
    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    if-eqz v5, :cond_a

    .line 184
    .line 185
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 190
    .line 191
    .line 192
    move-result v5

    .line 193
    sub-int/2addr v4, v5

    .line 194
    :goto_5
    if-ge v7, v1, :cond_d

    .line 195
    .line 196
    invoke-virtual {v0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    check-cast v6, Lׅ/h2;

    .line 205
    .line 206
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 207
    .line 208
    .line 209
    move-result v8

    .line 210
    if-eq v8, v11, :cond_9

    .line 211
    .line 212
    iget-boolean v8, v6, Lׅ/h2;->В:Z

    .line 213
    .line 214
    if-eqz v8, :cond_8

    .line 215
    .line 216
    goto :goto_6

    .line 217
    :cond_8
    iget v8, v6, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 218
    .line 219
    sub-int/2addr v4, v8

    .line 220
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredWidth()I

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 225
    .line 226
    .line 227
    move-result v9

    .line 228
    div-int/lit8 v10, v9, 0x2

    .line 229
    .line 230
    sub-int v10, v2, v10

    .line 231
    .line 232
    sub-int v12, v4, v8

    .line 233
    .line 234
    add-int/2addr v9, v10

    .line 235
    invoke-virtual {v5, v12, v10, v4, v9}, Landroid/view/View;->layout(IIII)V

    .line 236
    .line 237
    .line 238
    iget v5, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 239
    .line 240
    add-int/2addr v8, v5

    .line 241
    add-int/2addr v8, v3

    .line 242
    sub-int/2addr v4, v8

    .line 243
    :cond_9
    :goto_6
    add-int/lit8 v7, v7, 0x1

    .line 244
    .line 245
    goto :goto_5

    .line 246
    :cond_a
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 247
    .line 248
    .line 249
    move-result v4

    .line 250
    :goto_7
    if-ge v7, v1, :cond_d

    .line 251
    .line 252
    invoke-virtual {v0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    check-cast v6, Lׅ/h2;

    .line 261
    .line 262
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    if-eq v8, v11, :cond_c

    .line 267
    .line 268
    iget-boolean v8, v6, Lׅ/h2;->В:Z

    .line 269
    .line 270
    if-eqz v8, :cond_b

    .line 271
    .line 272
    goto :goto_8

    .line 273
    :cond_b
    iget v8, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 274
    .line 275
    add-int/2addr v4, v8

    .line 276
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredWidth()I

    .line 277
    .line 278
    .line 279
    move-result v8

    .line 280
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 281
    .line 282
    .line 283
    move-result v9

    .line 284
    div-int/lit8 v10, v9, 0x2

    .line 285
    .line 286
    sub-int v10, v2, v10

    .line 287
    .line 288
    add-int v12, v4, v8

    .line 289
    .line 290
    add-int/2addr v9, v10

    .line 291
    invoke-virtual {v5, v4, v10, v12, v9}, Landroid/view/View;->layout(IIII)V

    .line 292
    .line 293
    .line 294
    iget v5, v6, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 295
    .line 296
    add-int/2addr v8, v5

    .line 297
    add-int/2addr v8, v3

    .line 298
    add-int/2addr v8, v4

    .line 299
    move v4, v8

    .line 300
    :cond_c
    :goto_8
    add-int/lit8 v7, v7, 0x1

    .line 301
    .line 302
    goto :goto_7

    .line 303
    :cond_d
    return-void
.end method

.method public final onMeasure(II)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/i2;->b:Z

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    const/high16 v5, 0x40000000    # 2.0f

    .line 12
    .line 13
    if-ne v2, v5, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    iput-boolean v2, v0, Lׅ/i2;->b:Z

    .line 19
    .line 20
    if-eq v1, v2, :cond_1

    .line 21
    .line 22
    iput v4, v0, Lׅ/i2;->d:I

    .line 23
    .line 24
    :cond_1
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget-boolean v2, v0, Lׅ/i2;->b:Z

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget-object v2, v0, Lׅ/i2;->С:Lׅ/ot0;

    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    iget v6, v0, Lׅ/i2;->d:I

    .line 37
    .line 38
    if-eq v1, v6, :cond_2

    .line 39
    .line 40
    iput v1, v0, Lׅ/i2;->d:I

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Lׅ/ot0;->Р(Z)V

    .line 43
    .line 44
    .line 45
    :cond_2
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    iget-boolean v2, v0, Lׅ/i2;->b:Z

    .line 50
    .line 51
    if-eqz v2, :cond_19

    .line 52
    .line 53
    if-lez v1, :cond_19

    .line 54
    .line 55
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    add-int/2addr v8, v7

    .line 76
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    add-int/2addr v9, v7

    .line 85
    const/4 v7, -0x2

    .line 86
    move/from16 v10, p2

    .line 87
    .line 88
    invoke-static {v10, v9, v7}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    sub-int/2addr v2, v8

    .line 93
    iget v8, v0, Lׅ/i2;->e:I

    .line 94
    .line 95
    div-int v10, v2, v8

    .line 96
    .line 97
    rem-int v11, v2, v8

    .line 98
    .line 99
    if-nez v10, :cond_3

    .line 100
    .line 101
    invoke-virtual {v0, v2, v4}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    div-int/2addr v11, v10

    .line 106
    add-int/2addr v11, v8

    .line 107
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    const-wide/16 p1, 0x0

    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    const/4 v12, 0x0

    .line 115
    const/4 v13, 0x0

    .line 116
    const/4 v14, 0x0

    .line 117
    const/4 v15, 0x0

    .line 118
    const-wide/16 v17, 0x0

    .line 119
    .line 120
    :goto_1
    if-ge v14, v8, :cond_a

    .line 121
    .line 122
    invoke-virtual {v0, v14}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    move/from16 v19, v6

    .line 131
    .line 132
    const/16 v6, 0x8

    .line 133
    .line 134
    if-ne v4, v6, :cond_4

    .line 135
    .line 136
    move/from16 v22, v9

    .line 137
    .line 138
    move/from16 v20, v11

    .line 139
    .line 140
    goto/16 :goto_4

    .line 141
    .line 142
    :cond_4
    add-int/lit8 v12, v12, 0x1

    .line 143
    .line 144
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    check-cast v4, Lׅ/h2;

    .line 149
    .line 150
    const/4 v6, 0x0

    .line 151
    iput-boolean v6, v4, Lׅ/h2;->A:Z

    .line 152
    .line 153
    iput v6, v4, Lׅ/h2;->А:I

    .line 154
    .line 155
    iput v6, v4, Lׅ/h2;->B:I

    .line 156
    .line 157
    iput v6, v4, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 158
    .line 159
    iput v6, v4, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 160
    .line 161
    iget-boolean v6, v4, Lׅ/h2;->В:Z

    .line 162
    .line 163
    if-eqz v6, :cond_5

    .line 164
    .line 165
    const/4 v6, 0x1

    .line 166
    goto :goto_2

    .line 167
    :cond_5
    move v6, v10

    .line 168
    :goto_2
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 169
    .line 170
    .line 171
    move-result-object v20

    .line 172
    move/from16 v21, v6

    .line 173
    .line 174
    move-object/from16 v6, v20

    .line 175
    .line 176
    check-cast v6, Lׅ/h2;

    .line 177
    .line 178
    invoke-static {v7}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 179
    .line 180
    .line 181
    move-result v20

    .line 182
    move/from16 v22, v9

    .line 183
    .line 184
    sub-int v9, v20, v22

    .line 185
    .line 186
    move/from16 v20, v11

    .line 187
    .line 188
    invoke-static {v7}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 189
    .line 190
    .line 191
    move-result v11

    .line 192
    invoke-static {v9, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 193
    .line 194
    .line 195
    move-result v9

    .line 196
    if-lez v21, :cond_6

    .line 197
    .line 198
    mul-int v11, v20, v21

    .line 199
    .line 200
    move/from16 v21, v12

    .line 201
    .line 202
    const/high16 v12, -0x80000000

    .line 203
    .line 204
    invoke-static {v11, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 205
    .line 206
    .line 207
    move-result v11

    .line 208
    invoke-virtual {v5, v11, v9}, Landroid/view/View;->measure(II)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredWidth()I

    .line 212
    .line 213
    .line 214
    move-result v11

    .line 215
    div-int v12, v11, v20

    .line 216
    .line 217
    rem-int v11, v11, v20

    .line 218
    .line 219
    if-eqz v11, :cond_7

    .line 220
    .line 221
    add-int/lit8 v12, v12, 0x1

    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_6
    move/from16 v21, v12

    .line 225
    .line 226
    const/4 v12, 0x0

    .line 227
    :cond_7
    :goto_3
    iget-boolean v11, v6, Lׅ/h2;->В:Z

    .line 228
    .line 229
    iput v12, v6, Lׅ/h2;->B:I

    .line 230
    .line 231
    mul-int v11, v12, v20

    .line 232
    .line 233
    const/high16 v6, 0x40000000    # 2.0f

    .line 234
    .line 235
    invoke-static {v11, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 236
    .line 237
    .line 238
    move-result v11

    .line 239
    invoke-virtual {v5, v11, v9}, Landroid/view/View;->measure(II)V

    .line 240
    .line 241
    .line 242
    invoke-static {v13, v12}, Ljava/lang/Math;->max(II)I

    .line 243
    .line 244
    .line 245
    move-result v13

    .line 246
    iget-boolean v4, v4, Lׅ/h2;->В:Z

    .line 247
    .line 248
    if-eqz v4, :cond_8

    .line 249
    .line 250
    const/4 v15, 0x1

    .line 251
    :cond_8
    sub-int/2addr v10, v12

    .line 252
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    const/4 v4, 0x1

    .line 261
    if-ne v12, v4, :cond_9

    .line 262
    .line 263
    shl-int v5, v4, v14

    .line 264
    .line 265
    int-to-long v4, v5

    .line 266
    or-long v17, v17, v4

    .line 267
    .line 268
    :cond_9
    move/from16 v12, v21

    .line 269
    .line 270
    :goto_4
    add-int/lit8 v14, v14, 0x1

    .line 271
    .line 272
    move/from16 v6, v19

    .line 273
    .line 274
    move/from16 v11, v20

    .line 275
    .line 276
    move/from16 v9, v22

    .line 277
    .line 278
    const/4 v4, 0x0

    .line 279
    const/high16 v5, 0x40000000    # 2.0f

    .line 280
    .line 281
    goto/16 :goto_1

    .line 282
    .line 283
    :cond_a
    move/from16 v19, v6

    .line 284
    .line 285
    move/from16 v20, v11

    .line 286
    .line 287
    const/4 v4, 0x2

    .line 288
    const/4 v5, 0x1

    .line 289
    if-nez v15, :cond_b

    .line 290
    .line 291
    if-ne v12, v5, :cond_b

    .line 292
    .line 293
    const/4 v6, 0x1

    .line 294
    goto :goto_5

    .line 295
    :cond_b
    const/4 v6, 0x0

    .line 296
    :goto_5
    if-lez v10, :cond_15

    .line 297
    .line 298
    cmp-long v9, v17, p1

    .line 299
    .line 300
    if-eqz v9, :cond_15

    .line 301
    .line 302
    sub-int/2addr v12, v5

    .line 303
    if-lt v10, v12, :cond_c

    .line 304
    .line 305
    if-nez v6, :cond_c

    .line 306
    .line 307
    if-le v13, v5, :cond_15

    .line 308
    .line 309
    :cond_c
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->bitCount(J)I

    .line 310
    .line 311
    .line 312
    move-result v5

    .line 313
    int-to-float v5, v5

    .line 314
    if-nez v6, :cond_e

    .line 315
    .line 316
    const-wide/16 v11, 0x1

    .line 317
    .line 318
    and-long v11, v17, v11

    .line 319
    .line 320
    const/high16 v6, 0x3f000000    # 0.5f

    .line 321
    .line 322
    cmp-long v9, v11, p1

    .line 323
    .line 324
    if-eqz v9, :cond_d

    .line 325
    .line 326
    const/4 v9, 0x0

    .line 327
    invoke-virtual {v0, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 328
    .line 329
    .line 330
    move-result-object v11

    .line 331
    invoke-virtual {v11}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    check-cast v9, Lׅ/h2;

    .line 336
    .line 337
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    sub-float/2addr v5, v6

    .line 341
    :cond_d
    add-int/lit8 v9, v8, -0x1

    .line 342
    .line 343
    const/16 v16, 0x1

    .line 344
    .line 345
    shl-int v11, v16, v9

    .line 346
    .line 347
    int-to-long v11, v11

    .line 348
    and-long v11, v17, v11

    .line 349
    .line 350
    cmp-long v13, v11, p1

    .line 351
    .line 352
    if-eqz v13, :cond_e

    .line 353
    .line 354
    invoke-virtual {v0, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 355
    .line 356
    .line 357
    move-result-object v9

    .line 358
    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 359
    .line 360
    .line 361
    move-result-object v9

    .line 362
    check-cast v9, Lׅ/h2;

    .line 363
    .line 364
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 365
    .line 366
    .line 367
    sub-float/2addr v5, v6

    .line 368
    :cond_e
    const/4 v6, 0x0

    .line 369
    cmpl-float v6, v5, v6

    .line 370
    .line 371
    if-lez v6, :cond_f

    .line 372
    .line 373
    mul-int v10, v10, v20

    .line 374
    .line 375
    int-to-float v6, v10

    .line 376
    div-float/2addr v6, v5

    .line 377
    float-to-int v6, v6

    .line 378
    goto :goto_6

    .line 379
    :cond_f
    const/4 v6, 0x0

    .line 380
    :goto_6
    const/4 v5, 0x0

    .line 381
    const/4 v9, 0x0

    .line 382
    :goto_7
    if-ge v5, v8, :cond_14

    .line 383
    .line 384
    const/16 v16, 0x1

    .line 385
    .line 386
    shl-int v10, v16, v5

    .line 387
    .line 388
    int-to-long v10, v10

    .line 389
    and-long v10, v17, v10

    .line 390
    .line 391
    cmp-long v12, v10, p1

    .line 392
    .line 393
    if-nez v12, :cond_10

    .line 394
    .line 395
    const/4 v11, 0x1

    .line 396
    goto :goto_8

    .line 397
    :cond_10
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 398
    .line 399
    .line 400
    move-result-object v10

    .line 401
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 402
    .line 403
    .line 404
    move-result-object v10

    .line 405
    check-cast v10, Lׅ/h2;

    .line 406
    .line 407
    iget-boolean v11, v10, Lׅ/h2;->В:Z

    .line 408
    .line 409
    if-eqz v11, :cond_11

    .line 410
    .line 411
    iput v6, v10, Lׅ/h2;->А:I

    .line 412
    .line 413
    const/4 v11, 0x1

    .line 414
    iput-boolean v11, v10, Lׅ/h2;->A:Z

    .line 415
    .line 416
    neg-int v9, v6

    .line 417
    div-int/2addr v9, v4

    .line 418
    iput v9, v10, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 419
    .line 420
    const/4 v9, 0x1

    .line 421
    goto :goto_8

    .line 422
    :cond_11
    const/4 v11, 0x1

    .line 423
    if-eqz v5, :cond_12

    .line 424
    .line 425
    div-int/lit8 v12, v6, 0x2

    .line 426
    .line 427
    iput v12, v10, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 428
    .line 429
    :cond_12
    add-int/lit8 v12, v8, -0x1

    .line 430
    .line 431
    if-eq v5, v12, :cond_13

    .line 432
    .line 433
    div-int/lit8 v12, v6, 0x2

    .line 434
    .line 435
    iput v12, v10, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 436
    .line 437
    :cond_13
    :goto_8
    add-int/lit8 v5, v5, 0x1

    .line 438
    .line 439
    goto :goto_7

    .line 440
    :cond_14
    move v6, v9

    .line 441
    goto :goto_9

    .line 442
    :cond_15
    const/4 v6, 0x0

    .line 443
    :goto_9
    if-eqz v6, :cond_17

    .line 444
    .line 445
    const/4 v4, 0x0

    .line 446
    :goto_a
    if-ge v4, v8, :cond_17

    .line 447
    .line 448
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 449
    .line 450
    .line 451
    move-result-object v5

    .line 452
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    check-cast v6, Lׅ/h2;

    .line 457
    .line 458
    iget-boolean v9, v6, Lׅ/h2;->A:Z

    .line 459
    .line 460
    if-nez v9, :cond_16

    .line 461
    .line 462
    const/high16 v6, 0x40000000    # 2.0f

    .line 463
    .line 464
    goto :goto_b

    .line 465
    :cond_16
    iget v9, v6, Lׅ/h2;->B:I

    .line 466
    .line 467
    mul-int v9, v9, v20

    .line 468
    .line 469
    iget v6, v6, Lׅ/h2;->А:I

    .line 470
    .line 471
    add-int/2addr v9, v6

    .line 472
    const/high16 v6, 0x40000000    # 2.0f

    .line 473
    .line 474
    invoke-static {v9, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 475
    .line 476
    .line 477
    move-result v9

    .line 478
    invoke-virtual {v5, v9, v7}, Landroid/view/View;->measure(II)V

    .line 479
    .line 480
    .line 481
    :goto_b
    add-int/lit8 v4, v4, 0x1

    .line 482
    .line 483
    goto :goto_a

    .line 484
    :cond_17
    const/high16 v6, 0x40000000    # 2.0f

    .line 485
    .line 486
    if-eq v1, v6, :cond_18

    .line 487
    .line 488
    move v6, v3

    .line 489
    goto :goto_c

    .line 490
    :cond_18
    move/from16 v6, v19

    .line 491
    .line 492
    :goto_c
    invoke-virtual {v0, v2, v6}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 493
    .line 494
    .line 495
    return-void

    .line 496
    :cond_19
    move/from16 v10, p2

    .line 497
    .line 498
    const/4 v6, 0x0

    .line 499
    :goto_d
    if-ge v6, v1, :cond_1a

    .line 500
    .line 501
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 502
    .line 503
    .line 504
    move-result-object v2

    .line 505
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 506
    .line 507
    .line 508
    move-result-object v2

    .line 509
    check-cast v2, Lׅ/h2;

    .line 510
    .line 511
    const/4 v9, 0x0

    .line 512
    iput v9, v2, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 513
    .line 514
    iput v9, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 515
    .line 516
    add-int/lit8 v6, v6, 0x1

    .line 517
    .line 518
    goto :goto_d

    .line 519
    :cond_1a
    invoke-super/range {p0 .. p2}, Lׅ/zk0;->onMeasure(II)V

    .line 520
    .line 521
    .line 522
    return-void
.end method

.method public final В(Lׅ/ot0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/i2;->С:Lׅ/ot0;

    .line 2
    .line 3
    return-void
.end method

.method public final К(I)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    add-int/lit8 v0, p1, -0x1

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-ge p1, v2, :cond_1

    .line 19
    .line 20
    instance-of v2, v0, Lׅ/g2;

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    check-cast v0, Lׅ/g2;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    :cond_1
    if-lez p1, :cond_2

    .line 30
    .line 31
    instance-of p1, v1, Lׅ/g2;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    check-cast v1, Lׅ/g2;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    :cond_2
    :goto_0
    return-void
.end method

.method public final bridge synthetic Х(Landroid/view/ViewGroup$LayoutParams;)Lׅ/yk0;
    .locals 0

    .line 1
    invoke-static {p1}, Lׅ/i2;->y(Landroid/view/ViewGroup$LayoutParams;)Lׅ/h2;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final у()Lׅ/ot0;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/i2;->С:Lׅ/ot0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lׅ/ot0;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lׅ/ot0;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lׅ/i2;->С:Lׅ/ot0;

    .line 15
    .line 16
    new-instance v2, Lׅ/c5;

    .line 17
    .line 18
    const/4 v3, 0x6

    .line 19
    invoke-direct {v2, v3, p0}, Lׅ/c5;-><init>(ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object v2, v1, Lׅ/ot0;->x:Lׅ/nt0;

    .line 23
    .line 24
    new-instance v1, Lׅ/f2;

    .line 25
    .line 26
    invoke-direct {v1, v0}, Lׅ/f2;-><init>(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lׅ/i2;->с:Lׅ/f2;

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    iput-boolean v0, v1, Lׅ/f2;->р:Z

    .line 33
    .line 34
    iput-boolean v0, v1, Lׅ/f2;->p:Z

    .line 35
    .line 36
    new-instance v0, Lׅ/rc0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v0, v1, Lׅ/f2;->y:Lׅ/fu0;

    .line 42
    .line 43
    iget-object v0, p0, Lׅ/i2;->С:Lׅ/ot0;

    .line 44
    .line 45
    iget-object v2, p0, Lׅ/i2;->c:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, Lׅ/ot0;->B(Lׅ/gu0;Landroid/content/Context;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lׅ/i2;->с:Lׅ/f2;

    .line 51
    .line 52
    iput-object p0, v0, Lׅ/f2;->Р:Lׅ/ju0;

    .line 53
    .line 54
    iget-object v0, v0, Lׅ/f2;->X:Lׅ/ot0;

    .line 55
    .line 56
    iput-object v0, p0, Lׅ/i2;->С:Lׅ/ot0;

    .line 57
    .line 58
    :cond_0
    iget-object v0, p0, Lׅ/i2;->С:Lׅ/ot0;

    .line 59
    .line 60
    return-object v0
.end method

.method public final х(Landroid/util/AttributeSet;)Lׅ/yk0;
    .locals 2

    .line 1
    new-instance v0, Lׅ/h2;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
