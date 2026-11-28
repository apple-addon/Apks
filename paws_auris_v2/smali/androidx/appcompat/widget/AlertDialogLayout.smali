.class public Landroidx/appcompat/widget/AlertDialogLayout;
.super Landroid/view/ViewGroup;
.source "_"


# instance fields
.field public final A:I

.field public final B:Z

.field public final C:I

.field public H:I

.field public final K:I

.field public final O:I

.field public final P:Z

.field public final o:I

.field public p:[I

.field public x:I

.field public final y:I

.field public final О:Landroid/graphics/drawable/Drawable;

.field public final Р:F

.field public final о:I

.field public р:[I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, p1, v0, v1}, Landroidx/appcompat/widget/AlertDialogLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroidx/appcompat/widget/AlertDialogLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V
    .locals 9

    const/4 v5, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v5}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x1

    .line 4
    iput-boolean p3, p0, Landroidx/appcompat/widget/AlertDialogLayout;->B:Z

    const/4 v6, -0x1

    .line 5
    iput v6, p0, Landroidx/appcompat/widget/AlertDialogLayout;->A:I

    const/4 v7, 0x0

    .line 6
    iput v7, p0, Landroidx/appcompat/widget/AlertDialogLayout;->x:I

    const v0, 0x800033

    .line 7
    iput v0, p0, Landroidx/appcompat/widget/AlertDialogLayout;->K:I

    .line 8
    sget-object v2, Lׅ/o91;->K:[I

    invoke-static {p1, p2, v2, v5}, Lׅ/ls0;->E(Landroid/content/Context;Landroid/util/AttributeSet;[II)Lׅ/ls0;

    move-result-object v8

    .line 9
    iget-object v0, v8, Lׅ/ls0;->X:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Landroid/content/res/TypedArray;

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    .line 10
    invoke-static/range {v0 .. v5}, Lׅ/j72;->p(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;I)V

    .line 11
    iget-object p1, v8, Lׅ/ls0;->X:Ljava/lang/Object;

    check-cast p1, Landroid/content/res/TypedArray;

    invoke-virtual {p1, p3, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    if-ltz p2, :cond_0

    .line 12
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->y:I

    if-eq v1, p2, :cond_0

    .line 13
    iput p2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->y:I

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 15
    :cond_0
    invoke-virtual {p1, v7, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    if-ltz p2, :cond_3

    .line 16
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->K:I

    if-eq v1, p2, :cond_3

    const v1, 0x800007

    and-int/2addr v1, p2

    if-nez v1, :cond_1

    const v1, 0x800003

    or-int/2addr p2, v1

    :cond_1
    and-int/lit8 v1, p2, 0x70

    if-nez v1, :cond_2

    or-int/lit8 p2, p2, 0x30

    .line 17
    :cond_2
    iput p2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->K:I

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_3
    const/4 p2, 0x2

    .line 19
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    if-nez p2, :cond_4

    .line 20
    iput-boolean p2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->B:Z

    :cond_4
    const/4 p2, 0x4

    const/high16 v1, -0x40800000    # -1.0f

    .line 21
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    .line 22
    iput p2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->Р:F

    const/4 p2, 0x3

    .line 23
    invoke-virtual {p1, p2, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    .line 24
    iput p2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->A:I

    const/4 p2, 0x6

    .line 25
    invoke-virtual {p1, p2, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 26
    iput-boolean p2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->P:Z

    const/4 p2, 0x5

    .line 27
    invoke-virtual {v8, p2}, Lׅ/ls0;->l(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    .line 28
    iget-object v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->О:Landroid/graphics/drawable/Drawable;

    if-ne p2, v1, :cond_5

    goto :goto_2

    .line 29
    :cond_5
    iput-object p2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->О:Landroid/graphics/drawable/Drawable;

    if-eqz p2, :cond_6

    .line 30
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v1

    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->O:I

    .line 31
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v1

    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->о:I

    goto :goto_0

    .line 32
    :cond_6
    iput v7, v0, Landroidx/appcompat/widget/AlertDialogLayout;->O:I

    .line 33
    iput v7, v0, Landroidx/appcompat/widget/AlertDialogLayout;->о:I

    :goto_0
    if-nez p2, :cond_7

    goto :goto_1

    :cond_7
    const/4 p3, 0x0

    .line 34
    :goto_1
    invoke-virtual {p0, p3}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :goto_2
    const/4 p2, 0x7

    .line 36
    invoke-virtual {p1, p2, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    .line 37
    iput p2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->o:I

    const/16 p2, 0x8

    .line 38
    invoke-virtual {p1, p2, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    .line 39
    iput p1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->C:I

    .line 40
    invoke-virtual {v8}, Lׅ/ls0;->I()V

    return-void
.end method

.method public static х(Landroid/view/View;)I
    .locals 3

    .line 1
    sget-object v0, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getMinimumHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p0, Landroid/view/ViewGroup;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x1

    .line 22
    if-ne v0, v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, Landroidx/appcompat/widget/AlertDialogLayout;->х(Landroid/view/View;)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0

    .line 33
    :cond_1
    return v1
.end method


# virtual methods
.method public final A(II)V
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v6, v0, Landroidx/appcompat/widget/AlertDialogLayout;->Р:F

    .line 4
    .line 5
    const/4 v8, -0x2

    .line 6
    iget-boolean v9, v0, Landroidx/appcompat/widget/AlertDialogLayout;->P:Z

    .line 7
    .line 8
    const/4 v11, 0x0

    .line 9
    const/high16 v12, 0x40000000    # 2.0f

    .line 10
    .line 11
    const/16 v13, 0x8

    .line 12
    .line 13
    const/high16 v15, -0x80000000

    .line 14
    .line 15
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->y:I

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    if-ne v1, v2, :cond_29

    .line 19
    .line 20
    iput v11, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v10, 0x0

    .line 37
    const/16 v16, 0x0

    .line 38
    .line 39
    const v17, 0xffffff

    .line 40
    .line 41
    .line 42
    const/16 v18, 0x0

    .line 43
    .line 44
    const/16 v19, 0x0

    .line 45
    .line 46
    const/16 v21, 0x0

    .line 47
    .line 48
    const/16 v22, 0x0

    .line 49
    .line 50
    const/16 v23, 0x0

    .line 51
    .line 52
    const/16 v24, 0x1

    .line 53
    .line 54
    :goto_0
    if-ge v5, v1, :cond_11

    .line 55
    .line 56
    move/from16 v25, v1

    .line 57
    .line 58
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-nez v1, :cond_0

    .line 63
    .line 64
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 65
    .line 66
    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 67
    .line 68
    :goto_1
    move/from16 v2, p1

    .line 69
    .line 70
    move v8, v3

    .line 71
    move/from16 v29, v6

    .line 72
    .line 73
    move/from16 v30, v9

    .line 74
    .line 75
    move/from16 v14, v25

    .line 76
    .line 77
    const/16 v26, 0x1

    .line 78
    .line 79
    move v6, v4

    .line 80
    move v9, v5

    .line 81
    move/from16 v4, p2

    .line 82
    .line 83
    goto/16 :goto_c

    .line 84
    .line 85
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-ne v2, v13, :cond_1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_1
    invoke-virtual {v0, v5}, Landroidx/appcompat/widget/AlertDialogLayout;->А(I)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_2

    .line 97
    .line 98
    iget v2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 99
    .line 100
    iget v13, v0, Landroidx/appcompat/widget/AlertDialogLayout;->о:I

    .line 101
    .line 102
    add-int/2addr v2, v13

    .line 103
    iput v2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 104
    .line 105
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    move-object v13, v2

    .line 110
    check-cast v13, Lׅ/hk0;

    .line 111
    .line 112
    iget v2, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 113
    .line 114
    add-float v16, v16, v2

    .line 115
    .line 116
    if-ne v4, v12, :cond_3

    .line 117
    .line 118
    iget v14, v13, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 119
    .line 120
    if-nez v14, :cond_3

    .line 121
    .line 122
    cmpl-float v14, v2, v18

    .line 123
    .line 124
    if-lez v14, :cond_3

    .line 125
    .line 126
    iget v2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 127
    .line 128
    iget v14, v13, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 129
    .line 130
    add-int/2addr v14, v2

    .line 131
    iget v12, v13, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 132
    .line 133
    add-int/2addr v14, v12

    .line 134
    invoke-static {v2, v14}, Ljava/lang/Math;->max(II)I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    iput v2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 139
    .line 140
    move/from16 v2, p1

    .line 141
    .line 142
    move v8, v3

    .line 143
    move/from16 v29, v6

    .line 144
    .line 145
    move/from16 v30, v9

    .line 146
    .line 147
    move/from16 v14, v25

    .line 148
    .line 149
    const/16 v19, 0x1

    .line 150
    .line 151
    const/16 v26, 0x1

    .line 152
    .line 153
    move v6, v4

    .line 154
    move v9, v5

    .line 155
    move/from16 v4, p2

    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_3
    iget v12, v13, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 159
    .line 160
    if-nez v12, :cond_4

    .line 161
    .line 162
    cmpl-float v2, v2, v18

    .line 163
    .line 164
    if-lez v2, :cond_4

    .line 165
    .line 166
    iput v8, v13, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 167
    .line 168
    const/4 v12, 0x0

    .line 169
    goto :goto_2

    .line 170
    :cond_4
    const/high16 v12, -0x80000000

    .line 171
    .line 172
    :goto_2
    cmpl-float v2, v16, v18

    .line 173
    .line 174
    if-nez v2, :cond_5

    .line 175
    .line 176
    iget v2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 177
    .line 178
    move v14, v5

    .line 179
    move v5, v2

    .line 180
    move v2, v14

    .line 181
    :goto_3
    move v14, v3

    .line 182
    goto :goto_4

    .line 183
    :cond_5
    move v2, v5

    .line 184
    const/4 v5, 0x0

    .line 185
    goto :goto_3

    .line 186
    :goto_4
    const/4 v3, 0x0

    .line 187
    move/from16 v29, v6

    .line 188
    .line 189
    move/from16 v30, v9

    .line 190
    .line 191
    move v8, v14

    .line 192
    move/from16 v14, v25

    .line 193
    .line 194
    const/16 v26, 0x1

    .line 195
    .line 196
    move v9, v2

    .line 197
    move v6, v4

    .line 198
    move/from16 v2, p1

    .line 199
    .line 200
    move/from16 v4, p2

    .line 201
    .line 202
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 203
    .line 204
    .line 205
    if-eq v12, v15, :cond_6

    .line 206
    .line 207
    iput v12, v13, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 208
    .line 209
    :cond_6
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    iget v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 214
    .line 215
    add-int v12, v5, v3

    .line 216
    .line 217
    iget v15, v13, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 218
    .line 219
    add-int/2addr v12, v15

    .line 220
    iget v15, v13, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 221
    .line 222
    add-int/2addr v12, v15

    .line 223
    invoke-static {v5, v12}, Ljava/lang/Math;->max(II)I

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    iput v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 228
    .line 229
    if-eqz v30, :cond_7

    .line 230
    .line 231
    invoke-static {v3, v11}, Ljava/lang/Math;->max(II)I

    .line 232
    .line 233
    .line 234
    move-result v11

    .line 235
    :cond_7
    :goto_5
    iget v3, v0, Landroidx/appcompat/widget/AlertDialogLayout;->A:I

    .line 236
    .line 237
    if-ltz v3, :cond_8

    .line 238
    .line 239
    add-int/lit8 v5, v9, 0x1

    .line 240
    .line 241
    if-ne v3, v5, :cond_8

    .line 242
    .line 243
    iget v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 244
    .line 245
    iput v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->x:I

    .line 246
    .line 247
    :cond_8
    if-ge v9, v3, :cond_9

    .line 248
    .line 249
    iget v3, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 250
    .line 251
    cmpl-float v3, v3, v18

    .line 252
    .line 253
    if-gtz v3, :cond_a

    .line 254
    .line 255
    :cond_9
    const/high16 v3, 0x40000000    # 2.0f

    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_a
    new-instance v1, Ljava/lang/RuntimeException;

    .line 259
    .line 260
    const-string v2, "A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won\'t work.  Either remove the weight, or don\'t set mBaselineAlignedChildIndex."

    .line 261
    .line 262
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw v1

    .line 266
    :goto_6
    if-eq v8, v3, :cond_b

    .line 267
    .line 268
    iget v3, v13, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 269
    .line 270
    const/4 v5, -0x1

    .line 271
    if-ne v3, v5, :cond_b

    .line 272
    .line 273
    const/4 v3, 0x1

    .line 274
    const/16 v23, 0x1

    .line 275
    .line 276
    goto :goto_7

    .line 277
    :cond_b
    const/4 v3, 0x0

    .line 278
    :goto_7
    iget v5, v13, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 279
    .line 280
    iget v12, v13, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 281
    .line 282
    add-int/2addr v5, v12

    .line 283
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 284
    .line 285
    .line 286
    move-result v12

    .line 287
    add-int/2addr v12, v5

    .line 288
    move/from16 v15, v21

    .line 289
    .line 290
    invoke-static {v15, v12}, Ljava/lang/Math;->max(II)I

    .line 291
    .line 292
    .line 293
    move-result v15

    .line 294
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredState()I

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    move/from16 v21, v3

    .line 299
    .line 300
    move/from16 v3, v22

    .line 301
    .line 302
    invoke-static {v3, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-eqz v24, :cond_c

    .line 307
    .line 308
    iget v3, v13, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 309
    .line 310
    move/from16 v22, v1

    .line 311
    .line 312
    const/4 v1, -0x1

    .line 313
    if-ne v3, v1, :cond_d

    .line 314
    .line 315
    const/4 v1, 0x1

    .line 316
    goto :goto_8

    .line 317
    :cond_c
    move/from16 v22, v1

    .line 318
    .line 319
    :cond_d
    const/4 v1, 0x0

    .line 320
    :goto_8
    iget v3, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 321
    .line 322
    cmpl-float v3, v3, v18

    .line 323
    .line 324
    if-lez v3, :cond_f

    .line 325
    .line 326
    if-eqz v21, :cond_e

    .line 327
    .line 328
    goto :goto_9

    .line 329
    :cond_e
    move v5, v12

    .line 330
    :goto_9
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 331
    .line 332
    .line 333
    move-result v10

    .line 334
    goto :goto_b

    .line 335
    :cond_f
    if-eqz v21, :cond_10

    .line 336
    .line 337
    goto :goto_a

    .line 338
    :cond_10
    move v5, v12

    .line 339
    :goto_a
    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    .line 340
    .line 341
    .line 342
    move-result v7

    .line 343
    :goto_b
    move/from16 v24, v1

    .line 344
    .line 345
    move/from16 v21, v15

    .line 346
    .line 347
    :goto_c
    add-int/lit8 v5, v9, 0x1

    .line 348
    .line 349
    move v4, v6

    .line 350
    move v3, v8

    .line 351
    move v1, v14

    .line 352
    move/from16 v6, v29

    .line 353
    .line 354
    move/from16 v9, v30

    .line 355
    .line 356
    const/4 v2, 0x1

    .line 357
    const/4 v8, -0x2

    .line 358
    const/high16 v12, 0x40000000    # 2.0f

    .line 359
    .line 360
    const/16 v13, 0x8

    .line 361
    .line 362
    const/high16 v15, -0x80000000

    .line 363
    .line 364
    goto/16 :goto_0

    .line 365
    .line 366
    :cond_11
    move/from16 v2, p1

    .line 367
    .line 368
    move v14, v1

    .line 369
    move v8, v3

    .line 370
    move/from16 v29, v6

    .line 371
    .line 372
    move/from16 v30, v9

    .line 373
    .line 374
    move/from16 v15, v21

    .line 375
    .line 376
    move/from16 v3, v22

    .line 377
    .line 378
    const/16 v26, 0x1

    .line 379
    .line 380
    move v6, v4

    .line 381
    move/from16 v4, p2

    .line 382
    .line 383
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 384
    .line 385
    if-lez v1, :cond_12

    .line 386
    .line 387
    invoke-virtual {v0, v14}, Landroidx/appcompat/widget/AlertDialogLayout;->А(I)Z

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    if-eqz v1, :cond_12

    .line 392
    .line 393
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 394
    .line 395
    iget v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->о:I

    .line 396
    .line 397
    add-int/2addr v1, v5

    .line 398
    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 399
    .line 400
    :cond_12
    if-eqz v30, :cond_16

    .line 401
    .line 402
    const/high16 v1, -0x80000000

    .line 403
    .line 404
    if-eq v6, v1, :cond_13

    .line 405
    .line 406
    if-nez v6, :cond_16

    .line 407
    .line 408
    :cond_13
    const/4 v1, 0x0

    .line 409
    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 410
    .line 411
    const/4 v1, 0x0

    .line 412
    :goto_d
    if-ge v1, v14, :cond_16

    .line 413
    .line 414
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 415
    .line 416
    .line 417
    move-result-object v5

    .line 418
    if-nez v5, :cond_14

    .line 419
    .line 420
    iget v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 421
    .line 422
    iput v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 423
    .line 424
    goto :goto_e

    .line 425
    :cond_14
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 426
    .line 427
    .line 428
    move-result v9

    .line 429
    const/16 v12, 0x8

    .line 430
    .line 431
    if-ne v9, v12, :cond_15

    .line 432
    .line 433
    goto :goto_e

    .line 434
    :cond_15
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 435
    .line 436
    .line 437
    move-result-object v5

    .line 438
    check-cast v5, Lׅ/hk0;

    .line 439
    .line 440
    iget v9, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 441
    .line 442
    add-int v12, v9, v11

    .line 443
    .line 444
    iget v13, v5, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 445
    .line 446
    add-int/2addr v12, v13

    .line 447
    iget v5, v5, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 448
    .line 449
    add-int/2addr v12, v5

    .line 450
    invoke-static {v9, v12}, Ljava/lang/Math;->max(II)I

    .line 451
    .line 452
    .line 453
    move-result v5

    .line 454
    iput v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 455
    .line 456
    :goto_e
    add-int/lit8 v1, v1, 0x1

    .line 457
    .line 458
    goto :goto_d

    .line 459
    :cond_16
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 460
    .line 461
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 462
    .line 463
    .line 464
    move-result v5

    .line 465
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 466
    .line 467
    .line 468
    move-result v9

    .line 469
    add-int/2addr v9, v5

    .line 470
    add-int/2addr v9, v1

    .line 471
    iput v9, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 472
    .line 473
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 474
    .line 475
    .line 476
    move-result v1

    .line 477
    invoke-static {v9, v1}, Ljava/lang/Math;->max(II)I

    .line 478
    .line 479
    .line 480
    move-result v1

    .line 481
    const/4 v5, 0x0

    .line 482
    invoke-static {v1, v4, v5}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 483
    .line 484
    .line 485
    move-result v1

    .line 486
    and-int v5, v1, v17

    .line 487
    .line 488
    iget v9, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 489
    .line 490
    sub-int/2addr v5, v9

    .line 491
    if-nez v19, :cond_1b

    .line 492
    .line 493
    if-eqz v5, :cond_17

    .line 494
    .line 495
    cmpl-float v9, v16, v18

    .line 496
    .line 497
    if-lez v9, :cond_17

    .line 498
    .line 499
    goto :goto_12

    .line 500
    :cond_17
    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    .line 501
    .line 502
    .line 503
    move-result v5

    .line 504
    if-eqz v30, :cond_1a

    .line 505
    .line 506
    const/high16 v7, 0x40000000    # 2.0f

    .line 507
    .line 508
    if-eq v6, v7, :cond_1a

    .line 509
    .line 510
    const/4 v6, 0x0

    .line 511
    :goto_f
    if-ge v6, v14, :cond_1a

    .line 512
    .line 513
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 514
    .line 515
    .line 516
    move-result-object v7

    .line 517
    if-eqz v7, :cond_19

    .line 518
    .line 519
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 520
    .line 521
    .line 522
    move-result v9

    .line 523
    const/16 v12, 0x8

    .line 524
    .line 525
    if-ne v9, v12, :cond_18

    .line 526
    .line 527
    goto :goto_10

    .line 528
    :cond_18
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 529
    .line 530
    .line 531
    move-result-object v9

    .line 532
    check-cast v9, Lׅ/hk0;

    .line 533
    .line 534
    iget v9, v9, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 535
    .line 536
    cmpl-float v9, v9, v18

    .line 537
    .line 538
    if-lez v9, :cond_19

    .line 539
    .line 540
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 541
    .line 542
    .line 543
    move-result v9

    .line 544
    const/high16 v10, 0x40000000    # 2.0f

    .line 545
    .line 546
    invoke-static {v9, v10}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 547
    .line 548
    .line 549
    move-result v9

    .line 550
    invoke-static {v11, v10}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 551
    .line 552
    .line 553
    move-result v12

    .line 554
    invoke-virtual {v7, v9, v12}, Landroid/view/View;->measure(II)V

    .line 555
    .line 556
    .line 557
    :cond_19
    :goto_10
    add-int/lit8 v6, v6, 0x1

    .line 558
    .line 559
    goto :goto_f

    .line 560
    :cond_1a
    :goto_11
    move/from16 v21, v15

    .line 561
    .line 562
    goto/16 :goto_1d

    .line 563
    .line 564
    :cond_1b
    :goto_12
    cmpl-float v9, v29, v18

    .line 565
    .line 566
    if-lez v9, :cond_1c

    .line 567
    .line 568
    :goto_13
    const/4 v9, 0x0

    .line 569
    goto :goto_14

    .line 570
    :cond_1c
    move/from16 v29, v16

    .line 571
    .line 572
    goto :goto_13

    .line 573
    :goto_14
    iput v9, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 574
    .line 575
    move v9, v3

    .line 576
    const/4 v3, 0x0

    .line 577
    :goto_15
    if-ge v3, v14, :cond_26

    .line 578
    .line 579
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 580
    .line 581
    .line 582
    move-result-object v10

    .line 583
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 584
    .line 585
    .line 586
    move-result v11

    .line 587
    const/16 v12, 0x8

    .line 588
    .line 589
    if-ne v11, v12, :cond_1d

    .line 590
    .line 591
    move/from16 v16, v3

    .line 592
    .line 593
    goto/16 :goto_1c

    .line 594
    .line 595
    :cond_1d
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 596
    .line 597
    .line 598
    move-result-object v11

    .line 599
    check-cast v11, Lׅ/hk0;

    .line 600
    .line 601
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 602
    .line 603
    cmpl-float v13, v12, v18

    .line 604
    .line 605
    if-lez v13, :cond_22

    .line 606
    .line 607
    int-to-float v13, v5

    .line 608
    mul-float v13, v13, v12

    .line 609
    .line 610
    div-float v13, v13, v29

    .line 611
    .line 612
    float-to-int v13, v13

    .line 613
    sub-float v29, v29, v12

    .line 614
    .line 615
    sub-int/2addr v5, v13

    .line 616
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 617
    .line 618
    .line 619
    move-result v12

    .line 620
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 621
    .line 622
    .line 623
    move-result v16

    .line 624
    add-int v16, v16, v12

    .line 625
    .line 626
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 627
    .line 628
    add-int v16, v16, v12

    .line 629
    .line 630
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 631
    .line 632
    add-int v12, v16, v12

    .line 633
    .line 634
    move/from16 v16, v3

    .line 635
    .line 636
    iget v3, v11, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 637
    .line 638
    invoke-static {v2, v12, v3}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 639
    .line 640
    .line 641
    move-result v3

    .line 642
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 643
    .line 644
    if-nez v12, :cond_20

    .line 645
    .line 646
    const/high16 v12, 0x40000000    # 2.0f

    .line 647
    .line 648
    if-eq v6, v12, :cond_1e

    .line 649
    .line 650
    goto :goto_17

    .line 651
    :cond_1e
    if-lez v13, :cond_1f

    .line 652
    .line 653
    goto :goto_16

    .line 654
    :cond_1f
    const/4 v13, 0x0

    .line 655
    :goto_16
    invoke-static {v13, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 656
    .line 657
    .line 658
    move-result v13

    .line 659
    invoke-virtual {v10, v3, v13}, Landroid/view/View;->measure(II)V

    .line 660
    .line 661
    .line 662
    goto :goto_18

    .line 663
    :cond_20
    const/high16 v12, 0x40000000    # 2.0f

    .line 664
    .line 665
    :goto_17
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 666
    .line 667
    .line 668
    move-result v17

    .line 669
    add-int v13, v17, v13

    .line 670
    .line 671
    if-gez v13, :cond_21

    .line 672
    .line 673
    const/4 v13, 0x0

    .line 674
    :cond_21
    invoke-static {v13, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 675
    .line 676
    .line 677
    move-result v13

    .line 678
    invoke-virtual {v10, v3, v13}, Landroid/view/View;->measure(II)V

    .line 679
    .line 680
    .line 681
    :goto_18
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredState()I

    .line 682
    .line 683
    .line 684
    move-result v3

    .line 685
    and-int/lit16 v3, v3, -0x100

    .line 686
    .line 687
    invoke-static {v9, v3}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 688
    .line 689
    .line 690
    move-result v9

    .line 691
    goto :goto_19

    .line 692
    :cond_22
    move/from16 v16, v3

    .line 693
    .line 694
    :goto_19
    iget v3, v11, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 695
    .line 696
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 697
    .line 698
    add-int/2addr v3, v12

    .line 699
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 700
    .line 701
    .line 702
    move-result v12

    .line 703
    add-int/2addr v12, v3

    .line 704
    invoke-static {v15, v12}, Ljava/lang/Math;->max(II)I

    .line 705
    .line 706
    .line 707
    move-result v13

    .line 708
    const/high16 v15, 0x40000000    # 2.0f

    .line 709
    .line 710
    if-eq v8, v15, :cond_23

    .line 711
    .line 712
    iget v15, v11, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 713
    .line 714
    move/from16 v17, v3

    .line 715
    .line 716
    const/4 v3, -0x1

    .line 717
    if-ne v15, v3, :cond_24

    .line 718
    .line 719
    move/from16 v12, v17

    .line 720
    .line 721
    goto :goto_1a

    .line 722
    :cond_23
    const/4 v3, -0x1

    .line 723
    :cond_24
    :goto_1a
    invoke-static {v7, v12}, Ljava/lang/Math;->max(II)I

    .line 724
    .line 725
    .line 726
    move-result v7

    .line 727
    if-eqz v24, :cond_25

    .line 728
    .line 729
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 730
    .line 731
    if-ne v12, v3, :cond_25

    .line 732
    .line 733
    const/4 v3, 0x1

    .line 734
    goto :goto_1b

    .line 735
    :cond_25
    const/4 v3, 0x0

    .line 736
    :goto_1b
    iget v12, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 737
    .line 738
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 739
    .line 740
    .line 741
    move-result v10

    .line 742
    add-int/2addr v10, v12

    .line 743
    iget v15, v11, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 744
    .line 745
    add-int/2addr v10, v15

    .line 746
    iget v11, v11, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 747
    .line 748
    add-int/2addr v10, v11

    .line 749
    invoke-static {v12, v10}, Ljava/lang/Math;->max(II)I

    .line 750
    .line 751
    .line 752
    move-result v10

    .line 753
    iput v10, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 754
    .line 755
    move/from16 v24, v3

    .line 756
    .line 757
    move v15, v13

    .line 758
    :goto_1c
    add-int/lit8 v3, v16, 0x1

    .line 759
    .line 760
    goto/16 :goto_15

    .line 761
    .line 762
    :cond_26
    iget v3, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 763
    .line 764
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 765
    .line 766
    .line 767
    move-result v5

    .line 768
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 769
    .line 770
    .line 771
    move-result v6

    .line 772
    add-int/2addr v6, v5

    .line 773
    add-int/2addr v6, v3

    .line 774
    iput v6, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 775
    .line 776
    move v5, v7

    .line 777
    move v3, v9

    .line 778
    goto/16 :goto_11

    .line 779
    .line 780
    :goto_1d
    if-nez v24, :cond_27

    .line 781
    .line 782
    const/high16 v15, 0x40000000    # 2.0f

    .line 783
    .line 784
    if-eq v8, v15, :cond_27

    .line 785
    .line 786
    goto :goto_1e

    .line 787
    :cond_27
    move/from16 v5, v21

    .line 788
    .line 789
    :goto_1e
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 790
    .line 791
    .line 792
    move-result v6

    .line 793
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 794
    .line 795
    .line 796
    move-result v7

    .line 797
    add-int/2addr v7, v6

    .line 798
    add-int/2addr v7, v5

    .line 799
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 800
    .line 801
    .line 802
    move-result v5

    .line 803
    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    .line 804
    .line 805
    .line 806
    move-result v5

    .line 807
    invoke-static {v5, v2, v3}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 808
    .line 809
    .line 810
    move-result v2

    .line 811
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 812
    .line 813
    .line 814
    if-eqz v23, :cond_63

    .line 815
    .line 816
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 817
    .line 818
    .line 819
    move-result v1

    .line 820
    const/high16 v15, 0x40000000    # 2.0f

    .line 821
    .line 822
    invoke-static {v1, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 823
    .line 824
    .line 825
    move-result v2

    .line 826
    const/4 v11, 0x0

    .line 827
    :goto_1f
    if-ge v11, v14, :cond_63

    .line 828
    .line 829
    invoke-virtual {v0, v11}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 830
    .line 831
    .line 832
    move-result-object v1

    .line 833
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 834
    .line 835
    .line 836
    move-result v3

    .line 837
    const/16 v12, 0x8

    .line 838
    .line 839
    if-eq v3, v12, :cond_28

    .line 840
    .line 841
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 842
    .line 843
    .line 844
    move-result-object v3

    .line 845
    move-object v6, v3

    .line 846
    check-cast v6, Lׅ/hk0;

    .line 847
    .line 848
    iget v3, v6, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 849
    .line 850
    const/4 v5, -0x1

    .line 851
    if-ne v3, v5, :cond_28

    .line 852
    .line 853
    iget v7, v6, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 854
    .line 855
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 856
    .line 857
    .line 858
    move-result v3

    .line 859
    iput v3, v6, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 860
    .line 861
    const/4 v3, 0x0

    .line 862
    const/4 v5, 0x0

    .line 863
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 864
    .line 865
    .line 866
    iput v7, v6, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 867
    .line 868
    :cond_28
    add-int/lit8 v11, v11, 0x1

    .line 869
    .line 870
    move/from16 v4, p2

    .line 871
    .line 872
    goto :goto_1f

    .line 873
    :cond_29
    move/from16 v2, p1

    .line 874
    .line 875
    move/from16 v29, v6

    .line 876
    .line 877
    move/from16 v30, v9

    .line 878
    .line 879
    const/4 v1, 0x0

    .line 880
    const v17, 0xffffff

    .line 881
    .line 882
    .line 883
    const/16 v18, 0x0

    .line 884
    .line 885
    const/16 v26, 0x1

    .line 886
    .line 887
    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 888
    .line 889
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 890
    .line 891
    .line 892
    move-result v6

    .line 893
    invoke-static {v2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 894
    .line 895
    .line 896
    move-result v7

    .line 897
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 898
    .line 899
    .line 900
    move-result v8

    .line 901
    iget-object v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->р:[I

    .line 902
    .line 903
    const/4 v9, 0x4

    .line 904
    if-eqz v1, :cond_2a

    .line 905
    .line 906
    iget-object v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->p:[I

    .line 907
    .line 908
    if-nez v1, :cond_2b

    .line 909
    .line 910
    :cond_2a
    new-array v1, v9, [I

    .line 911
    .line 912
    iput-object v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->р:[I

    .line 913
    .line 914
    new-array v1, v9, [I

    .line 915
    .line 916
    iput-object v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->p:[I

    .line 917
    .line 918
    :cond_2b
    iget-object v10, v0, Landroidx/appcompat/widget/AlertDialogLayout;->р:[I

    .line 919
    .line 920
    iget-object v11, v0, Landroidx/appcompat/widget/AlertDialogLayout;->p:[I

    .line 921
    .line 922
    const/4 v12, 0x3

    .line 923
    const/16 v27, -0x1

    .line 924
    .line 925
    aput v27, v10, v12

    .line 926
    .line 927
    const/4 v13, 0x2

    .line 928
    aput v27, v10, v13

    .line 929
    .line 930
    aput v27, v10, v26

    .line 931
    .line 932
    const/16 v20, 0x0

    .line 933
    .line 934
    aput v27, v10, v20

    .line 935
    .line 936
    aput v27, v11, v12

    .line 937
    .line 938
    aput v27, v11, v13

    .line 939
    .line 940
    aput v27, v11, v26

    .line 941
    .line 942
    aput v27, v11, v20

    .line 943
    .line 944
    const/high16 v15, 0x40000000    # 2.0f

    .line 945
    .line 946
    if-ne v7, v15, :cond_2c

    .line 947
    .line 948
    const/4 v14, 0x1

    .line 949
    goto :goto_20

    .line 950
    :cond_2c
    const/4 v14, 0x0

    .line 951
    :goto_20
    const/4 v1, 0x0

    .line 952
    const/4 v3, 0x0

    .line 953
    const/4 v4, 0x0

    .line 954
    const/4 v5, 0x0

    .line 955
    const/4 v9, 0x0

    .line 956
    const/4 v12, 0x0

    .line 957
    const/4 v15, 0x0

    .line 958
    const/16 v16, 0x1

    .line 959
    .line 960
    const/16 v19, 0x0

    .line 961
    .line 962
    const/16 v21, 0x4

    .line 963
    .line 964
    const/16 v22, 0x3

    .line 965
    .line 966
    const/16 v23, 0x0

    .line 967
    .line 968
    :goto_21
    const/16 v24, 0x2

    .line 969
    .line 970
    iget-boolean v13, v0, Landroidx/appcompat/widget/AlertDialogLayout;->B:Z

    .line 971
    .line 972
    if-ge v1, v6, :cond_40

    .line 973
    .line 974
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 975
    .line 976
    .line 977
    move-result-object v2

    .line 978
    if-nez v2, :cond_2d

    .line 979
    .line 980
    iget v2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 981
    .line 982
    iput v2, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 983
    .line 984
    move/from16 v2, p1

    .line 985
    .line 986
    move/from16 v33, v1

    .line 987
    .line 988
    move/from16 v32, v4

    .line 989
    .line 990
    move-object/from16 v35, v10

    .line 991
    .line 992
    move-object/from16 v31, v11

    .line 993
    .line 994
    move/from16 v34, v14

    .line 995
    .line 996
    move/from16 v4, p2

    .line 997
    .line 998
    goto/16 :goto_2f

    .line 999
    .line 1000
    :cond_2d
    move/from16 v31, v3

    .line 1001
    .line 1002
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 1003
    .line 1004
    .line 1005
    move-result v3

    .line 1006
    move/from16 v32, v4

    .line 1007
    .line 1008
    const/16 v4, 0x8

    .line 1009
    .line 1010
    if-ne v3, v4, :cond_2e

    .line 1011
    .line 1012
    move/from16 v2, p1

    .line 1013
    .line 1014
    move/from16 v4, p2

    .line 1015
    .line 1016
    move/from16 v33, v1

    .line 1017
    .line 1018
    move-object/from16 v35, v10

    .line 1019
    .line 1020
    move/from16 v34, v14

    .line 1021
    .line 1022
    move/from16 v3, v31

    .line 1023
    .line 1024
    move-object/from16 v31, v11

    .line 1025
    .line 1026
    goto/16 :goto_2f

    .line 1027
    .line 1028
    :cond_2e
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/AlertDialogLayout;->А(I)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v3

    .line 1032
    if-eqz v3, :cond_2f

    .line 1033
    .line 1034
    iget v3, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1035
    .line 1036
    iget v4, v0, Landroidx/appcompat/widget/AlertDialogLayout;->O:I

    .line 1037
    .line 1038
    add-int/2addr v3, v4

    .line 1039
    iput v3, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1040
    .line 1041
    :cond_2f
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v3

    .line 1045
    check-cast v3, Lׅ/hk0;

    .line 1046
    .line 1047
    iget v4, v3, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 1048
    .line 1049
    add-float v23, v23, v4

    .line 1050
    .line 1051
    move/from16 v33, v1

    .line 1052
    .line 1053
    const/high16 v1, 0x40000000    # 2.0f

    .line 1054
    .line 1055
    if-ne v7, v1, :cond_32

    .line 1056
    .line 1057
    iget v1, v3, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1058
    .line 1059
    if-nez v1, :cond_32

    .line 1060
    .line 1061
    cmpl-float v1, v4, v18

    .line 1062
    .line 1063
    if-lez v1, :cond_32

    .line 1064
    .line 1065
    if-eqz v14, :cond_30

    .line 1066
    .line 1067
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1068
    .line 1069
    iget v4, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1070
    .line 1071
    move/from16 v34, v1

    .line 1072
    .line 1073
    iget v1, v3, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1074
    .line 1075
    add-int/2addr v4, v1

    .line 1076
    add-int v4, v4, v34

    .line 1077
    .line 1078
    iput v4, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1079
    .line 1080
    goto :goto_22

    .line 1081
    :cond_30
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1082
    .line 1083
    iget v4, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1084
    .line 1085
    add-int/2addr v4, v1

    .line 1086
    move/from16 v34, v4

    .line 1087
    .line 1088
    iget v4, v3, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1089
    .line 1090
    add-int v4, v34, v4

    .line 1091
    .line 1092
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 1093
    .line 1094
    .line 1095
    move-result v1

    .line 1096
    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1097
    .line 1098
    :goto_22
    if-eqz v13, :cond_31

    .line 1099
    .line 1100
    const/4 v1, 0x0

    .line 1101
    invoke-static {v1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1102
    .line 1103
    .line 1104
    move-result v4

    .line 1105
    invoke-virtual {v2, v4, v4}, Landroid/view/View;->measure(II)V

    .line 1106
    .line 1107
    .line 1108
    move/from16 v4, p2

    .line 1109
    .line 1110
    move-object/from16 v37, v2

    .line 1111
    .line 1112
    move-object/from16 v35, v10

    .line 1113
    .line 1114
    move/from16 v34, v14

    .line 1115
    .line 1116
    move/from16 v36, v15

    .line 1117
    .line 1118
    move/from16 v10, v31

    .line 1119
    .line 1120
    move/from16 v2, p1

    .line 1121
    .line 1122
    move-object v14, v3

    .line 1123
    move-object/from16 v31, v11

    .line 1124
    .line 1125
    move/from16 v11, v32

    .line 1126
    .line 1127
    move/from16 v32, v13

    .line 1128
    .line 1129
    move v13, v5

    .line 1130
    goto/16 :goto_27

    .line 1131
    .line 1132
    :cond_31
    move/from16 v4, p2

    .line 1133
    .line 1134
    move-object/from16 v37, v2

    .line 1135
    .line 1136
    move-object/from16 v35, v10

    .line 1137
    .line 1138
    move/from16 v34, v14

    .line 1139
    .line 1140
    move/from16 v10, v31

    .line 1141
    .line 1142
    const/high16 v15, 0x40000000    # 2.0f

    .line 1143
    .line 1144
    const/16 v36, 0x1

    .line 1145
    .line 1146
    move/from16 v2, p1

    .line 1147
    .line 1148
    move-object v14, v3

    .line 1149
    move-object/from16 v31, v11

    .line 1150
    .line 1151
    move/from16 v11, v32

    .line 1152
    .line 1153
    move/from16 v32, v13

    .line 1154
    .line 1155
    move v13, v5

    .line 1156
    goto/16 :goto_28

    .line 1157
    .line 1158
    :cond_32
    iget v1, v3, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1159
    .line 1160
    if-nez v1, :cond_33

    .line 1161
    .line 1162
    cmpl-float v1, v4, v18

    .line 1163
    .line 1164
    if-lez v1, :cond_33

    .line 1165
    .line 1166
    const/4 v1, -0x2

    .line 1167
    iput v1, v3, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1168
    .line 1169
    const/4 v1, 0x0

    .line 1170
    goto :goto_23

    .line 1171
    :cond_33
    const/high16 v1, -0x80000000

    .line 1172
    .line 1173
    :goto_23
    cmpl-float v4, v23, v18

    .line 1174
    .line 1175
    if-nez v4, :cond_34

    .line 1176
    .line 1177
    iget v4, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1178
    .line 1179
    move/from16 v34, v4

    .line 1180
    .line 1181
    move-object v4, v3

    .line 1182
    move/from16 v3, v34

    .line 1183
    .line 1184
    :goto_24
    move/from16 v34, v5

    .line 1185
    .line 1186
    goto :goto_25

    .line 1187
    :cond_34
    move-object v4, v3

    .line 1188
    const/4 v3, 0x0

    .line 1189
    goto :goto_24

    .line 1190
    :goto_25
    const/4 v5, 0x0

    .line 1191
    move-object/from16 v35, v10

    .line 1192
    .line 1193
    move/from16 v36, v15

    .line 1194
    .line 1195
    move/from16 v10, v31

    .line 1196
    .line 1197
    move v15, v1

    .line 1198
    move-object v1, v2

    .line 1199
    move-object/from16 v31, v11

    .line 1200
    .line 1201
    move/from16 v11, v32

    .line 1202
    .line 1203
    move/from16 v2, p1

    .line 1204
    .line 1205
    move/from16 v32, v13

    .line 1206
    .line 1207
    move/from16 v13, v34

    .line 1208
    .line 1209
    move/from16 v34, v14

    .line 1210
    .line 1211
    move-object v14, v4

    .line 1212
    move/from16 v4, p2

    .line 1213
    .line 1214
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 1215
    .line 1216
    .line 1217
    const/high16 v3, -0x80000000

    .line 1218
    .line 1219
    if-eq v15, v3, :cond_35

    .line 1220
    .line 1221
    iput v15, v14, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1222
    .line 1223
    :cond_35
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 1224
    .line 1225
    .line 1226
    move-result v3

    .line 1227
    if-eqz v34, :cond_36

    .line 1228
    .line 1229
    iget v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1230
    .line 1231
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1232
    .line 1233
    add-int/2addr v15, v3

    .line 1234
    move-object/from16 v37, v1

    .line 1235
    .line 1236
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1237
    .line 1238
    add-int/2addr v15, v1

    .line 1239
    add-int/2addr v15, v5

    .line 1240
    iput v15, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1241
    .line 1242
    goto :goto_26

    .line 1243
    :cond_36
    move-object/from16 v37, v1

    .line 1244
    .line 1245
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1246
    .line 1247
    add-int v5, v1, v3

    .line 1248
    .line 1249
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1250
    .line 1251
    add-int/2addr v5, v15

    .line 1252
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1253
    .line 1254
    add-int/2addr v5, v15

    .line 1255
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 1256
    .line 1257
    .line 1258
    move-result v1

    .line 1259
    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1260
    .line 1261
    :goto_26
    if-eqz v30, :cond_37

    .line 1262
    .line 1263
    invoke-static {v3, v9}, Ljava/lang/Math;->max(II)I

    .line 1264
    .line 1265
    .line 1266
    move-result v9

    .line 1267
    :cond_37
    :goto_27
    const/high16 v15, 0x40000000    # 2.0f

    .line 1268
    .line 1269
    :goto_28
    if-eq v8, v15, :cond_38

    .line 1270
    .line 1271
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1272
    .line 1273
    const/4 v5, -0x1

    .line 1274
    if-ne v1, v5, :cond_38

    .line 1275
    .line 1276
    const/4 v1, 0x1

    .line 1277
    const/16 v19, 0x1

    .line 1278
    .line 1279
    goto :goto_29

    .line 1280
    :cond_38
    const/4 v1, 0x0

    .line 1281
    :goto_29
    iget v3, v14, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 1282
    .line 1283
    iget v5, v14, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 1284
    .line 1285
    add-int/2addr v3, v5

    .line 1286
    invoke-virtual/range {v37 .. v37}, Landroid/view/View;->getMeasuredHeight()I

    .line 1287
    .line 1288
    .line 1289
    move-result v5

    .line 1290
    add-int/2addr v5, v3

    .line 1291
    invoke-virtual/range {v37 .. v37}, Landroid/view/View;->getMeasuredState()I

    .line 1292
    .line 1293
    .line 1294
    move-result v15

    .line 1295
    invoke-static {v12, v15}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 1296
    .line 1297
    .line 1298
    move-result v12

    .line 1299
    if-eqz v32, :cond_3a

    .line 1300
    .line 1301
    invoke-virtual/range {v37 .. v37}, Landroid/view/View;->getBaseline()I

    .line 1302
    .line 1303
    .line 1304
    move-result v15

    .line 1305
    move/from16 v37, v1

    .line 1306
    .line 1307
    const/4 v1, -0x1

    .line 1308
    if-eq v15, v1, :cond_3b

    .line 1309
    .line 1310
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 1311
    .line 1312
    if-gez v1, :cond_39

    .line 1313
    .line 1314
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->K:I

    .line 1315
    .line 1316
    :cond_39
    and-int/lit8 v1, v1, 0x70

    .line 1317
    .line 1318
    shr-int/lit8 v1, v1, 0x4

    .line 1319
    .line 1320
    const/16 v25, -0x2

    .line 1321
    .line 1322
    and-int/lit8 v1, v1, -0x2

    .line 1323
    .line 1324
    shr-int/lit8 v1, v1, 0x1

    .line 1325
    .line 1326
    move/from16 v32, v1

    .line 1327
    .line 1328
    aget v1, v35, v32

    .line 1329
    .line 1330
    invoke-static {v1, v15}, Ljava/lang/Math;->max(II)I

    .line 1331
    .line 1332
    .line 1333
    move-result v1

    .line 1334
    aput v1, v35, v32

    .line 1335
    .line 1336
    aget v1, v31, v32

    .line 1337
    .line 1338
    sub-int v15, v5, v15

    .line 1339
    .line 1340
    invoke-static {v1, v15}, Ljava/lang/Math;->max(II)I

    .line 1341
    .line 1342
    .line 1343
    move-result v1

    .line 1344
    aput v1, v31, v32

    .line 1345
    .line 1346
    goto :goto_2a

    .line 1347
    :cond_3a
    move/from16 v37, v1

    .line 1348
    .line 1349
    :cond_3b
    :goto_2a
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 1350
    .line 1351
    .line 1352
    move-result v1

    .line 1353
    if-eqz v16, :cond_3c

    .line 1354
    .line 1355
    iget v10, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1356
    .line 1357
    const/4 v15, -0x1

    .line 1358
    if-ne v10, v15, :cond_3c

    .line 1359
    .line 1360
    const/4 v10, 0x1

    .line 1361
    goto :goto_2b

    .line 1362
    :cond_3c
    const/4 v10, 0x0

    .line 1363
    :goto_2b
    iget v14, v14, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 1364
    .line 1365
    cmpl-float v14, v14, v18

    .line 1366
    .line 1367
    if-lez v14, :cond_3e

    .line 1368
    .line 1369
    if-eqz v37, :cond_3d

    .line 1370
    .line 1371
    goto :goto_2c

    .line 1372
    :cond_3d
    move v3, v5

    .line 1373
    :goto_2c
    invoke-static {v13, v3}, Ljava/lang/Math;->max(II)I

    .line 1374
    .line 1375
    .line 1376
    move-result v5

    .line 1377
    move v3, v11

    .line 1378
    goto :goto_2e

    .line 1379
    :cond_3e
    if-eqz v37, :cond_3f

    .line 1380
    .line 1381
    goto :goto_2d

    .line 1382
    :cond_3f
    move v3, v5

    .line 1383
    :goto_2d
    invoke-static {v11, v3}, Ljava/lang/Math;->max(II)I

    .line 1384
    .line 1385
    .line 1386
    move-result v3

    .line 1387
    move v5, v13

    .line 1388
    :goto_2e
    move/from16 v32, v3

    .line 1389
    .line 1390
    move/from16 v16, v10

    .line 1391
    .line 1392
    move/from16 v15, v36

    .line 1393
    .line 1394
    move v3, v1

    .line 1395
    :goto_2f
    add-int/lit8 v1, v33, 0x1

    .line 1396
    .line 1397
    move-object/from16 v11, v31

    .line 1398
    .line 1399
    move/from16 v4, v32

    .line 1400
    .line 1401
    move/from16 v14, v34

    .line 1402
    .line 1403
    move-object/from16 v10, v35

    .line 1404
    .line 1405
    const/4 v13, 0x2

    .line 1406
    goto/16 :goto_21

    .line 1407
    .line 1408
    :cond_40
    move-object/from16 v35, v10

    .line 1409
    .line 1410
    move-object/from16 v31, v11

    .line 1411
    .line 1412
    move/from16 v32, v13

    .line 1413
    .line 1414
    move/from16 v34, v14

    .line 1415
    .line 1416
    move/from16 v36, v15

    .line 1417
    .line 1418
    move v10, v3

    .line 1419
    move v11, v4

    .line 1420
    move v13, v5

    .line 1421
    move/from16 v4, p2

    .line 1422
    .line 1423
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1424
    .line 1425
    if-lez v1, :cond_41

    .line 1426
    .line 1427
    invoke-virtual {v0, v6}, Landroidx/appcompat/widget/AlertDialogLayout;->А(I)Z

    .line 1428
    .line 1429
    .line 1430
    move-result v1

    .line 1431
    if-eqz v1, :cond_41

    .line 1432
    .line 1433
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1434
    .line 1435
    iget v3, v0, Landroidx/appcompat/widget/AlertDialogLayout;->O:I

    .line 1436
    .line 1437
    add-int/2addr v1, v3

    .line 1438
    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1439
    .line 1440
    :cond_41
    aget v1, v35, v26

    .line 1441
    .line 1442
    const/4 v5, -0x1

    .line 1443
    if-ne v1, v5, :cond_43

    .line 1444
    .line 1445
    const/16 v20, 0x0

    .line 1446
    .line 1447
    aget v3, v35, v20

    .line 1448
    .line 1449
    if-ne v3, v5, :cond_43

    .line 1450
    .line 1451
    aget v3, v35, v24

    .line 1452
    .line 1453
    if-ne v3, v5, :cond_43

    .line 1454
    .line 1455
    aget v3, v35, v22

    .line 1456
    .line 1457
    if-eq v3, v5, :cond_42

    .line 1458
    .line 1459
    goto :goto_30

    .line 1460
    :cond_42
    move v3, v10

    .line 1461
    goto :goto_31

    .line 1462
    :cond_43
    :goto_30
    aget v3, v35, v22

    .line 1463
    .line 1464
    const/16 v20, 0x0

    .line 1465
    .line 1466
    aget v5, v35, v20

    .line 1467
    .line 1468
    aget v14, v35, v24

    .line 1469
    .line 1470
    invoke-static {v1, v14}, Ljava/lang/Math;->max(II)I

    .line 1471
    .line 1472
    .line 1473
    move-result v1

    .line 1474
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 1475
    .line 1476
    .line 1477
    move-result v1

    .line 1478
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 1479
    .line 1480
    .line 1481
    move-result v1

    .line 1482
    aget v3, v31, v22

    .line 1483
    .line 1484
    aget v5, v31, v20

    .line 1485
    .line 1486
    aget v14, v31, v26

    .line 1487
    .line 1488
    aget v15, v31, v24

    .line 1489
    .line 1490
    invoke-static {v14, v15}, Ljava/lang/Math;->max(II)I

    .line 1491
    .line 1492
    .line 1493
    move-result v14

    .line 1494
    invoke-static {v5, v14}, Ljava/lang/Math;->max(II)I

    .line 1495
    .line 1496
    .line 1497
    move-result v5

    .line 1498
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 1499
    .line 1500
    .line 1501
    move-result v3

    .line 1502
    add-int/2addr v3, v1

    .line 1503
    invoke-static {v10, v3}, Ljava/lang/Math;->max(II)I

    .line 1504
    .line 1505
    .line 1506
    move-result v3

    .line 1507
    :goto_31
    if-eqz v30, :cond_48

    .line 1508
    .line 1509
    const/high16 v1, -0x80000000

    .line 1510
    .line 1511
    if-eq v7, v1, :cond_44

    .line 1512
    .line 1513
    if-nez v7, :cond_48

    .line 1514
    .line 1515
    :cond_44
    const/4 v1, 0x0

    .line 1516
    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1517
    .line 1518
    const/4 v1, 0x0

    .line 1519
    :goto_32
    if-ge v1, v6, :cond_48

    .line 1520
    .line 1521
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 1522
    .line 1523
    .line 1524
    move-result-object v5

    .line 1525
    if-nez v5, :cond_45

    .line 1526
    .line 1527
    iget v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1528
    .line 1529
    iput v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1530
    .line 1531
    goto :goto_33

    .line 1532
    :cond_45
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 1533
    .line 1534
    .line 1535
    move-result v10

    .line 1536
    const/16 v14, 0x8

    .line 1537
    .line 1538
    if-ne v10, v14, :cond_46

    .line 1539
    .line 1540
    goto :goto_33

    .line 1541
    :cond_46
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1542
    .line 1543
    .line 1544
    move-result-object v5

    .line 1545
    check-cast v5, Lׅ/hk0;

    .line 1546
    .line 1547
    if-eqz v34, :cond_47

    .line 1548
    .line 1549
    iget v10, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1550
    .line 1551
    iget v14, v5, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1552
    .line 1553
    add-int/2addr v14, v9

    .line 1554
    iget v5, v5, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1555
    .line 1556
    add-int/2addr v14, v5

    .line 1557
    add-int/2addr v14, v10

    .line 1558
    iput v14, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1559
    .line 1560
    goto :goto_33

    .line 1561
    :cond_47
    iget v10, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1562
    .line 1563
    add-int v14, v10, v9

    .line 1564
    .line 1565
    iget v15, v5, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1566
    .line 1567
    add-int/2addr v14, v15

    .line 1568
    iget v5, v5, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1569
    .line 1570
    add-int/2addr v14, v5

    .line 1571
    invoke-static {v10, v14}, Ljava/lang/Math;->max(II)I

    .line 1572
    .line 1573
    .line 1574
    move-result v5

    .line 1575
    iput v5, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1576
    .line 1577
    :goto_33
    add-int/lit8 v1, v1, 0x1

    .line 1578
    .line 1579
    goto :goto_32

    .line 1580
    :cond_48
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1581
    .line 1582
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 1583
    .line 1584
    .line 1585
    move-result v5

    .line 1586
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 1587
    .line 1588
    .line 1589
    move-result v10

    .line 1590
    add-int/2addr v10, v5

    .line 1591
    add-int/2addr v10, v1

    .line 1592
    iput v10, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1593
    .line 1594
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 1595
    .line 1596
    .line 1597
    move-result v1

    .line 1598
    invoke-static {v10, v1}, Ljava/lang/Math;->max(II)I

    .line 1599
    .line 1600
    .line 1601
    move-result v1

    .line 1602
    const/4 v5, 0x0

    .line 1603
    invoke-static {v1, v2, v5}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 1604
    .line 1605
    .line 1606
    move-result v1

    .line 1607
    and-int v5, v1, v17

    .line 1608
    .line 1609
    iget v10, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1610
    .line 1611
    sub-int/2addr v5, v10

    .line 1612
    if-nez v36, :cond_4d

    .line 1613
    .line 1614
    if-eqz v5, :cond_49

    .line 1615
    .line 1616
    cmpl-float v14, v23, v18

    .line 1617
    .line 1618
    if-lez v14, :cond_49

    .line 1619
    .line 1620
    goto :goto_36

    .line 1621
    :cond_49
    invoke-static {v11, v13}, Ljava/lang/Math;->max(II)I

    .line 1622
    .line 1623
    .line 1624
    move-result v5

    .line 1625
    if-eqz v30, :cond_4c

    .line 1626
    .line 1627
    const/high16 v15, 0x40000000    # 2.0f

    .line 1628
    .line 1629
    if-eq v7, v15, :cond_4c

    .line 1630
    .line 1631
    const/4 v7, 0x0

    .line 1632
    :goto_34
    if-ge v7, v6, :cond_4c

    .line 1633
    .line 1634
    invoke-virtual {v0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 1635
    .line 1636
    .line 1637
    move-result-object v11

    .line 1638
    if-eqz v11, :cond_4b

    .line 1639
    .line 1640
    invoke-virtual {v11}, Landroid/view/View;->getVisibility()I

    .line 1641
    .line 1642
    .line 1643
    move-result v13

    .line 1644
    const/16 v14, 0x8

    .line 1645
    .line 1646
    if-ne v13, v14, :cond_4a

    .line 1647
    .line 1648
    goto :goto_35

    .line 1649
    :cond_4a
    invoke-virtual {v11}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1650
    .line 1651
    .line 1652
    move-result-object v13

    .line 1653
    check-cast v13, Lׅ/hk0;

    .line 1654
    .line 1655
    iget v13, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 1656
    .line 1657
    cmpl-float v13, v13, v18

    .line 1658
    .line 1659
    if-lez v13, :cond_4b

    .line 1660
    .line 1661
    const/high16 v15, 0x40000000    # 2.0f

    .line 1662
    .line 1663
    invoke-static {v9, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1664
    .line 1665
    .line 1666
    move-result v13

    .line 1667
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredHeight()I

    .line 1668
    .line 1669
    .line 1670
    move-result v14

    .line 1671
    invoke-static {v14, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1672
    .line 1673
    .line 1674
    move-result v14

    .line 1675
    invoke-virtual {v11, v13, v14}, Landroid/view/View;->measure(II)V

    .line 1676
    .line 1677
    .line 1678
    :cond_4b
    :goto_35
    add-int/lit8 v7, v7, 0x1

    .line 1679
    .line 1680
    goto :goto_34

    .line 1681
    :cond_4c
    move/from16 v23, v1

    .line 1682
    .line 1683
    const/high16 v17, -0x1000000

    .line 1684
    .line 1685
    const/16 v20, 0x0

    .line 1686
    .line 1687
    goto/16 :goto_47

    .line 1688
    .line 1689
    :cond_4d
    :goto_36
    cmpl-float v3, v29, v18

    .line 1690
    .line 1691
    if-lez v3, :cond_4e

    .line 1692
    .line 1693
    :goto_37
    const/16 v27, -0x1

    .line 1694
    .line 1695
    goto :goto_38

    .line 1696
    :cond_4e
    move/from16 v29, v23

    .line 1697
    .line 1698
    goto :goto_37

    .line 1699
    :goto_38
    aput v27, v35, v22

    .line 1700
    .line 1701
    aput v27, v35, v24

    .line 1702
    .line 1703
    aput v27, v35, v26

    .line 1704
    .line 1705
    const/4 v9, 0x0

    .line 1706
    aput v27, v35, v9

    .line 1707
    .line 1708
    aput v27, v31, v22

    .line 1709
    .line 1710
    aput v27, v31, v24

    .line 1711
    .line 1712
    aput v27, v31, v26

    .line 1713
    .line 1714
    aput v27, v31, v9

    .line 1715
    .line 1716
    iput v9, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1717
    .line 1718
    const/4 v3, -0x1

    .line 1719
    const/4 v9, 0x0

    .line 1720
    :goto_39
    if-ge v9, v6, :cond_5d

    .line 1721
    .line 1722
    invoke-virtual {v0, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 1723
    .line 1724
    .line 1725
    move-result-object v13

    .line 1726
    if-eqz v13, :cond_4f

    .line 1727
    .line 1728
    invoke-virtual {v13}, Landroid/view/View;->getVisibility()I

    .line 1729
    .line 1730
    .line 1731
    move-result v14

    .line 1732
    const/16 v15, 0x8

    .line 1733
    .line 1734
    if-ne v14, v15, :cond_50

    .line 1735
    .line 1736
    :cond_4f
    move/from16 v23, v1

    .line 1737
    .line 1738
    const/high16 v17, -0x1000000

    .line 1739
    .line 1740
    const/16 v25, -0x2

    .line 1741
    .line 1742
    goto/16 :goto_44

    .line 1743
    .line 1744
    :cond_50
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1745
    .line 1746
    .line 1747
    move-result-object v14

    .line 1748
    check-cast v14, Lׅ/hk0;

    .line 1749
    .line 1750
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 1751
    .line 1752
    cmpl-float v17, v15, v18

    .line 1753
    .line 1754
    if-lez v17, :cond_55

    .line 1755
    .line 1756
    const/high16 v17, -0x1000000

    .line 1757
    .line 1758
    int-to-float v10, v5

    .line 1759
    mul-float v10, v10, v15

    .line 1760
    .line 1761
    div-float v10, v10, v29

    .line 1762
    .line 1763
    float-to-int v10, v10

    .line 1764
    sub-float v29, v29, v15

    .line 1765
    .line 1766
    sub-int/2addr v5, v10

    .line 1767
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 1768
    .line 1769
    .line 1770
    move-result v15

    .line 1771
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 1772
    .line 1773
    .line 1774
    move-result v23

    .line 1775
    add-int v23, v23, v15

    .line 1776
    .line 1777
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 1778
    .line 1779
    add-int v23, v23, v15

    .line 1780
    .line 1781
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 1782
    .line 1783
    add-int v15, v23, v15

    .line 1784
    .line 1785
    move/from16 v23, v1

    .line 1786
    .line 1787
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1788
    .line 1789
    invoke-static {v4, v15, v1}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 1790
    .line 1791
    .line 1792
    move-result v1

    .line 1793
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1794
    .line 1795
    if-nez v15, :cond_53

    .line 1796
    .line 1797
    const/high16 v15, 0x40000000    # 2.0f

    .line 1798
    .line 1799
    if-eq v7, v15, :cond_51

    .line 1800
    .line 1801
    goto :goto_3b

    .line 1802
    :cond_51
    if-lez v10, :cond_52

    .line 1803
    .line 1804
    goto :goto_3a

    .line 1805
    :cond_52
    const/4 v10, 0x0

    .line 1806
    :goto_3a
    invoke-static {v10, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1807
    .line 1808
    .line 1809
    move-result v10

    .line 1810
    invoke-virtual {v13, v10, v1}, Landroid/view/View;->measure(II)V

    .line 1811
    .line 1812
    .line 1813
    goto :goto_3c

    .line 1814
    :cond_53
    const/high16 v15, 0x40000000    # 2.0f

    .line 1815
    .line 1816
    :goto_3b
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 1817
    .line 1818
    .line 1819
    move-result v28

    .line 1820
    add-int v10, v28, v10

    .line 1821
    .line 1822
    if-gez v10, :cond_54

    .line 1823
    .line 1824
    const/4 v10, 0x0

    .line 1825
    :cond_54
    invoke-static {v10, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1826
    .line 1827
    .line 1828
    move-result v10

    .line 1829
    invoke-virtual {v13, v10, v1}, Landroid/view/View;->measure(II)V

    .line 1830
    .line 1831
    .line 1832
    :goto_3c
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredState()I

    .line 1833
    .line 1834
    .line 1835
    move-result v1

    .line 1836
    and-int v1, v1, v17

    .line 1837
    .line 1838
    invoke-static {v12, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 1839
    .line 1840
    .line 1841
    move-result v12

    .line 1842
    goto :goto_3d

    .line 1843
    :cond_55
    move/from16 v23, v1

    .line 1844
    .line 1845
    const/high16 v17, -0x1000000

    .line 1846
    .line 1847
    :goto_3d
    if-eqz v34, :cond_56

    .line 1848
    .line 1849
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1850
    .line 1851
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 1852
    .line 1853
    .line 1854
    move-result v10

    .line 1855
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1856
    .line 1857
    add-int/2addr v10, v15

    .line 1858
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1859
    .line 1860
    add-int/2addr v10, v15

    .line 1861
    add-int/2addr v10, v1

    .line 1862
    iput v10, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1863
    .line 1864
    :goto_3e
    const/high16 v15, 0x40000000    # 2.0f

    .line 1865
    .line 1866
    goto :goto_3f

    .line 1867
    :cond_56
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1868
    .line 1869
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 1870
    .line 1871
    .line 1872
    move-result v10

    .line 1873
    add-int/2addr v10, v1

    .line 1874
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1875
    .line 1876
    add-int/2addr v10, v15

    .line 1877
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1878
    .line 1879
    add-int/2addr v10, v15

    .line 1880
    invoke-static {v1, v10}, Ljava/lang/Math;->max(II)I

    .line 1881
    .line 1882
    .line 1883
    move-result v1

    .line 1884
    iput v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1885
    .line 1886
    goto :goto_3e

    .line 1887
    :goto_3f
    if-eq v8, v15, :cond_57

    .line 1888
    .line 1889
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1890
    .line 1891
    const/4 v15, -0x1

    .line 1892
    if-ne v1, v15, :cond_57

    .line 1893
    .line 1894
    const/4 v1, 0x1

    .line 1895
    goto :goto_40

    .line 1896
    :cond_57
    const/4 v1, 0x0

    .line 1897
    :goto_40
    iget v10, v14, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 1898
    .line 1899
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 1900
    .line 1901
    add-int/2addr v10, v15

    .line 1902
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 1903
    .line 1904
    .line 1905
    move-result v15

    .line 1906
    add-int/2addr v15, v10

    .line 1907
    invoke-static {v3, v15}, Ljava/lang/Math;->max(II)I

    .line 1908
    .line 1909
    .line 1910
    move-result v3

    .line 1911
    if-eqz v1, :cond_58

    .line 1912
    .line 1913
    goto :goto_41

    .line 1914
    :cond_58
    move v10, v15

    .line 1915
    :goto_41
    invoke-static {v11, v10}, Ljava/lang/Math;->max(II)I

    .line 1916
    .line 1917
    .line 1918
    move-result v1

    .line 1919
    if-eqz v16, :cond_59

    .line 1920
    .line 1921
    iget v10, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1922
    .line 1923
    const/4 v11, -0x1

    .line 1924
    if-ne v10, v11, :cond_5a

    .line 1925
    .line 1926
    const/4 v10, 0x1

    .line 1927
    goto :goto_42

    .line 1928
    :cond_59
    const/4 v11, -0x1

    .line 1929
    :cond_5a
    const/4 v10, 0x0

    .line 1930
    :goto_42
    if-eqz v32, :cond_5c

    .line 1931
    .line 1932
    invoke-virtual {v13}, Landroid/view/View;->getBaseline()I

    .line 1933
    .line 1934
    .line 1935
    move-result v13

    .line 1936
    if-eq v13, v11, :cond_5c

    .line 1937
    .line 1938
    iget v11, v14, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 1939
    .line 1940
    if-gez v11, :cond_5b

    .line 1941
    .line 1942
    iget v11, v0, Landroidx/appcompat/widget/AlertDialogLayout;->K:I

    .line 1943
    .line 1944
    :cond_5b
    and-int/lit8 v11, v11, 0x70

    .line 1945
    .line 1946
    shr-int/lit8 v11, v11, 0x4

    .line 1947
    .line 1948
    const/16 v25, -0x2

    .line 1949
    .line 1950
    and-int/lit8 v11, v11, -0x2

    .line 1951
    .line 1952
    shr-int/lit8 v11, v11, 0x1

    .line 1953
    .line 1954
    aget v14, v35, v11

    .line 1955
    .line 1956
    invoke-static {v14, v13}, Ljava/lang/Math;->max(II)I

    .line 1957
    .line 1958
    .line 1959
    move-result v14

    .line 1960
    aput v14, v35, v11

    .line 1961
    .line 1962
    aget v14, v31, v11

    .line 1963
    .line 1964
    sub-int/2addr v15, v13

    .line 1965
    invoke-static {v14, v15}, Ljava/lang/Math;->max(II)I

    .line 1966
    .line 1967
    .line 1968
    move-result v13

    .line 1969
    aput v13, v31, v11

    .line 1970
    .line 1971
    goto :goto_43

    .line 1972
    :cond_5c
    const/16 v25, -0x2

    .line 1973
    .line 1974
    :goto_43
    move v11, v1

    .line 1975
    move/from16 v16, v10

    .line 1976
    .line 1977
    :goto_44
    add-int/lit8 v9, v9, 0x1

    .line 1978
    .line 1979
    move/from16 v1, v23

    .line 1980
    .line 1981
    goto/16 :goto_39

    .line 1982
    .line 1983
    :cond_5d
    move/from16 v23, v1

    .line 1984
    .line 1985
    const/high16 v17, -0x1000000

    .line 1986
    .line 1987
    iget v1, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 1988
    .line 1989
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 1990
    .line 1991
    .line 1992
    move-result v5

    .line 1993
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 1994
    .line 1995
    .line 1996
    move-result v7

    .line 1997
    add-int/2addr v7, v5

    .line 1998
    add-int/2addr v7, v1

    .line 1999
    iput v7, v0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 2000
    .line 2001
    aget v1, v35, v26

    .line 2002
    .line 2003
    const/4 v5, -0x1

    .line 2004
    if-ne v1, v5, :cond_5f

    .line 2005
    .line 2006
    const/16 v20, 0x0

    .line 2007
    .line 2008
    aget v7, v35, v20

    .line 2009
    .line 2010
    if-ne v7, v5, :cond_5f

    .line 2011
    .line 2012
    aget v7, v35, v24

    .line 2013
    .line 2014
    if-ne v7, v5, :cond_5f

    .line 2015
    .line 2016
    aget v7, v35, v22

    .line 2017
    .line 2018
    if-eq v7, v5, :cond_5e

    .line 2019
    .line 2020
    goto :goto_45

    .line 2021
    :cond_5e
    const/16 v20, 0x0

    .line 2022
    .line 2023
    goto :goto_46

    .line 2024
    :cond_5f
    :goto_45
    aget v5, v35, v22

    .line 2025
    .line 2026
    const/16 v20, 0x0

    .line 2027
    .line 2028
    aget v7, v35, v20

    .line 2029
    .line 2030
    aget v9, v35, v24

    .line 2031
    .line 2032
    invoke-static {v1, v9}, Ljava/lang/Math;->max(II)I

    .line 2033
    .line 2034
    .line 2035
    move-result v1

    .line 2036
    invoke-static {v7, v1}, Ljava/lang/Math;->max(II)I

    .line 2037
    .line 2038
    .line 2039
    move-result v1

    .line 2040
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 2041
    .line 2042
    .line 2043
    move-result v1

    .line 2044
    aget v5, v31, v22

    .line 2045
    .line 2046
    aget v7, v31, v20

    .line 2047
    .line 2048
    aget v9, v31, v26

    .line 2049
    .line 2050
    aget v10, v31, v24

    .line 2051
    .line 2052
    invoke-static {v9, v10}, Ljava/lang/Math;->max(II)I

    .line 2053
    .line 2054
    .line 2055
    move-result v9

    .line 2056
    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    .line 2057
    .line 2058
    .line 2059
    move-result v7

    .line 2060
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 2061
    .line 2062
    .line 2063
    move-result v5

    .line 2064
    add-int/2addr v5, v1

    .line 2065
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 2066
    .line 2067
    .line 2068
    move-result v1

    .line 2069
    move v3, v1

    .line 2070
    :goto_46
    move v5, v11

    .line 2071
    :goto_47
    if-nez v16, :cond_60

    .line 2072
    .line 2073
    const/high16 v15, 0x40000000    # 2.0f

    .line 2074
    .line 2075
    if-eq v8, v15, :cond_60

    .line 2076
    .line 2077
    move v3, v5

    .line 2078
    :cond_60
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 2079
    .line 2080
    .line 2081
    move-result v1

    .line 2082
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 2083
    .line 2084
    .line 2085
    move-result v5

    .line 2086
    add-int/2addr v5, v1

    .line 2087
    add-int/2addr v5, v3

    .line 2088
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 2089
    .line 2090
    .line 2091
    move-result v1

    .line 2092
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 2093
    .line 2094
    .line 2095
    move-result v1

    .line 2096
    and-int v3, v12, v17

    .line 2097
    .line 2098
    or-int v3, v23, v3

    .line 2099
    .line 2100
    shl-int/lit8 v5, v12, 0x10

    .line 2101
    .line 2102
    invoke-static {v1, v4, v5}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 2103
    .line 2104
    .line 2105
    move-result v1

    .line 2106
    invoke-virtual {v0, v3, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 2107
    .line 2108
    .line 2109
    if-eqz v19, :cond_63

    .line 2110
    .line 2111
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 2112
    .line 2113
    .line 2114
    move-result v1

    .line 2115
    const/high16 v15, 0x40000000    # 2.0f

    .line 2116
    .line 2117
    invoke-static {v1, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 2118
    .line 2119
    .line 2120
    move-result v4

    .line 2121
    const/4 v11, 0x0

    .line 2122
    :goto_48
    if-ge v11, v6, :cond_63

    .line 2123
    .line 2124
    invoke-virtual {v0, v11}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 2125
    .line 2126
    .line 2127
    move-result-object v1

    .line 2128
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 2129
    .line 2130
    .line 2131
    move-result v3

    .line 2132
    const/16 v12, 0x8

    .line 2133
    .line 2134
    if-eq v3, v12, :cond_61

    .line 2135
    .line 2136
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2137
    .line 2138
    .line 2139
    move-result-object v3

    .line 2140
    move-object v7, v3

    .line 2141
    check-cast v7, Lׅ/hk0;

    .line 2142
    .line 2143
    iget v3, v7, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 2144
    .line 2145
    const/4 v15, -0x1

    .line 2146
    if-ne v3, v15, :cond_62

    .line 2147
    .line 2148
    iget v8, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 2149
    .line 2150
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 2151
    .line 2152
    .line 2153
    move-result v3

    .line 2154
    iput v3, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 2155
    .line 2156
    const/4 v3, 0x0

    .line 2157
    const/4 v5, 0x0

    .line 2158
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 2159
    .line 2160
    .line 2161
    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 2162
    .line 2163
    goto :goto_49

    .line 2164
    :cond_61
    const/4 v15, -0x1

    .line 2165
    :cond_62
    :goto_49
    add-int/lit8 v11, v11, 0x1

    .line 2166
    .line 2167
    move-object/from16 v0, p0

    .line 2168
    .line 2169
    move/from16 v2, p1

    .line 2170
    .line 2171
    goto :goto_48

    .line 2172
    :cond_63
    return-void
.end method

.method public final B(Landroid/graphics/Canvas;I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/appcompat/widget/AlertDialogLayout;->C:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    iget v2, p0, Landroidx/appcompat/widget/AlertDialogLayout;->O:I

    .line 9
    .line 10
    add-int/2addr v2, p2

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    sub-int/2addr v3, v4

    .line 20
    sub-int/2addr v3, v1

    .line 21
    iget-object v1, p0, Landroidx/appcompat/widget/AlertDialogLayout;->О:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    invoke-virtual {v1, p2, v0, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Landroidx/appcompat/widget/AlertDialogLayout;->О:Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/hk0;

    .line 2
    .line 3
    return p1
.end method

.method public final generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 3

    .line 1
    const/4 v0, -0x2

    .line 2
    iget v1, p0, Landroidx/appcompat/widget/AlertDialogLayout;->y:I

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    new-instance v1, Lׅ/hk0;

    .line 7
    .line 8
    invoke-direct {v1, v0, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 9
    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_0
    const/4 v2, 0x1

    .line 13
    if-ne v1, v2, :cond_1

    .line 14
    .line 15
    new-instance v1, Lׅ/hk0;

    .line 16
    .line 17
    const/4 v2, -0x1

    .line 18
    invoke-direct {v1, v2, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 19
    .line 20
    .line 21
    return-object v1

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    .line 1
    new-instance v0, Lׅ/hk0;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 2
    invoke-direct {v0, v1, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public final generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 3
    instance-of v0, p1, Lׅ/hk0;

    if-eqz v0, :cond_0

    .line 4
    new-instance v0, Lׅ/hk0;

    check-cast p1, Lׅ/hk0;

    .line 5
    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    return-object v0

    .line 6
    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v0, :cond_1

    .line 7
    new-instance v0, Lׅ/hk0;

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 8
    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    return-object v0

    .line 9
    :cond_1
    new-instance v0, Lׅ/hk0;

    .line 10
    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public final getBaseline()I
    .locals 5

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/AlertDialogLayout;->A:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroid/view/ViewGroup;->getBaseline()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-le v1, v0, :cond_6

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getBaseline()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, -0x1

    .line 25
    if-ne v2, v3, :cond_2

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    return v3

    .line 30
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    const-string v1, "mBaselineAlignedChildIndex of LinearLayout points to a View that doesn\'t know how to get its baseline."

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_2
    iget v0, p0, Landroidx/appcompat/widget/AlertDialogLayout;->x:I

    .line 39
    .line 40
    iget v3, p0, Landroidx/appcompat/widget/AlertDialogLayout;->y:I

    .line 41
    .line 42
    const/4 v4, 0x1

    .line 43
    if-ne v3, v4, :cond_5

    .line 44
    .line 45
    iget v3, p0, Landroidx/appcompat/widget/AlertDialogLayout;->K:I

    .line 46
    .line 47
    and-int/lit8 v3, v3, 0x70

    .line 48
    .line 49
    const/16 v4, 0x30

    .line 50
    .line 51
    if-eq v3, v4, :cond_5

    .line 52
    .line 53
    const/16 v4, 0x10

    .line 54
    .line 55
    if-eq v3, v4, :cond_4

    .line 56
    .line 57
    const/16 v4, 0x50

    .line 58
    .line 59
    if-eq v3, v4, :cond_3

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    sub-int/2addr v0, v3

    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    sub-int/2addr v0, v3

    .line 76
    iget v3, p0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 77
    .line 78
    sub-int/2addr v0, v3

    .line 79
    goto :goto_0

    .line 80
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    sub-int/2addr v3, v4

    .line 89
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    sub-int/2addr v3, v4

    .line 94
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    sub-int/2addr v3, v4

    .line 99
    iget v4, p0, Landroidx/appcompat/widget/AlertDialogLayout;->H:I

    .line 100
    .line 101
    sub-int/2addr v3, v4

    .line 102
    div-int/lit8 v3, v3, 0x2

    .line 103
    .line 104
    add-int/2addr v0, v3

    .line 105
    :cond_5
    :goto_0
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Lׅ/hk0;

    .line 110
    .line 111
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 112
    .line 113
    add-int/2addr v0, v1

    .line 114
    add-int/2addr v0, v2

    .line 115
    return v0

    .line 116
    :cond_6
    new-instance v0, Ljava/lang/RuntimeException;

    .line 117
    .line 118
    const-string v1, "mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds."

    .line 119
    .line 120
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw v0
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/AlertDialogLayout;->О:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_6

    .line 6
    .line 7
    :cond_0
    iget v0, p0, Landroidx/appcompat/widget/AlertDialogLayout;->y:I

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-ne v0, v3, :cond_4

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    :goto_0
    iget v4, p0, Landroidx/appcompat/widget/AlertDialogLayout;->о:I

    .line 20
    .line 21
    if-ge v2, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    if-eqz v5, :cond_1

    .line 28
    .line 29
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eq v6, v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Landroidx/appcompat/widget/AlertDialogLayout;->А(I)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_1

    .line 40
    .line 41
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Lׅ/hk0;

    .line 46
    .line 47
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    iget v6, v6, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 52
    .line 53
    sub-int/2addr v5, v6

    .line 54
    sub-int/2addr v5, v4

    .line 55
    invoke-virtual {p0, p1, v5}, Landroidx/appcompat/widget/AlertDialogLayout;->В(Landroid/graphics/Canvas;I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/AlertDialogLayout;->А(I)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_c

    .line 66
    .line 67
    sub-int/2addr v0, v3

    .line 68
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-nez v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    sub-int/2addr v0, v1

    .line 83
    sub-int/2addr v0, v4

    .line 84
    goto :goto_1

    .line 85
    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Lׅ/hk0;

    .line 90
    .line 91
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 96
    .line 97
    add-int/2addr v0, v1

    .line 98
    :goto_1
    invoke-virtual {p0, p1, v0}, Landroidx/appcompat/widget/AlertDialogLayout;->В(Landroid/graphics/Canvas;I)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    sget-boolean v4, Lׅ/i82;->В:Z

    .line 107
    .line 108
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-ne v4, v3, :cond_5

    .line 113
    .line 114
    const/4 v4, 0x1

    .line 115
    goto :goto_2

    .line 116
    :cond_5
    const/4 v4, 0x0

    .line 117
    :goto_2
    iget v5, p0, Landroidx/appcompat/widget/AlertDialogLayout;->O:I

    .line 118
    .line 119
    if-ge v2, v0, :cond_8

    .line 120
    .line 121
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    if-eqz v6, :cond_7

    .line 126
    .line 127
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    if-eq v7, v1, :cond_7

    .line 132
    .line 133
    invoke-virtual {p0, v2}, Landroidx/appcompat/widget/AlertDialogLayout;->А(I)Z

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    if-eqz v7, :cond_7

    .line 138
    .line 139
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    check-cast v7, Lׅ/hk0;

    .line 144
    .line 145
    if-eqz v4, :cond_6

    .line 146
    .line 147
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    iget v6, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 152
    .line 153
    add-int/2addr v5, v6

    .line 154
    goto :goto_3

    .line 155
    :cond_6
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    iget v7, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 160
    .line 161
    sub-int/2addr v6, v7

    .line 162
    sub-int v5, v6, v5

    .line 163
    .line 164
    :goto_3
    invoke-virtual {p0, p1, v5}, Landroidx/appcompat/widget/AlertDialogLayout;->B(Landroid/graphics/Canvas;I)V

    .line 165
    .line 166
    .line 167
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_8
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/AlertDialogLayout;->А(I)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_c

    .line 175
    .line 176
    sub-int/2addr v0, v3

    .line 177
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    if-nez v0, :cond_a

    .line 182
    .line 183
    if-eqz v4, :cond_9

    .line 184
    .line 185
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    goto :goto_5

    .line 190
    :cond_9
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    :goto_4
    sub-int/2addr v0, v1

    .line 199
    sub-int/2addr v0, v5

    .line 200
    goto :goto_5

    .line 201
    :cond_a
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    check-cast v1, Lׅ/hk0;

    .line 206
    .line 207
    if-eqz v4, :cond_b

    .line 208
    .line 209
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_b
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 221
    .line 222
    add-int/2addr v0, v1

    .line 223
    :goto_5
    invoke-virtual {p0, p1, v0}, Landroidx/appcompat/widget/AlertDialogLayout;->B(Landroid/graphics/Canvas;I)V

    .line 224
    .line 225
    .line 226
    :cond_c
    :goto_6
    return-void
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.appcompat.widget.LinearLayoutCompat"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.appcompat.widget.LinearLayoutCompat"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sub-int/2addr p4, p2

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    sub-int p2, p4, p2

    .line 11
    .line 12
    sub-int/2addr p4, p1

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sub-int/2addr p4, v0

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget v2, p0, Landroidx/appcompat/widget/AlertDialogLayout;->K:I

    .line 27
    .line 28
    and-int/lit8 v3, v2, 0x70

    .line 29
    .line 30
    const v4, 0x800007

    .line 31
    .line 32
    .line 33
    and-int/2addr v2, v4

    .line 34
    const/16 v4, 0x10

    .line 35
    .line 36
    if-eq v3, v4, :cond_1

    .line 37
    .line 38
    const/16 v4, 0x50

    .line 39
    .line 40
    if-eq v3, v4, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    add-int/2addr v3, p5

    .line 52
    sub-int/2addr v3, p3

    .line 53
    sub-int p3, v3, v0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    sub-int/2addr p5, p3

    .line 61
    sub-int/2addr p5, v0

    .line 62
    div-int/lit8 p5, p5, 0x2

    .line 63
    .line 64
    add-int p3, p5, v3

    .line 65
    .line 66
    :goto_0
    const/4 p5, 0x0

    .line 67
    iget-object v0, p0, Landroidx/appcompat/widget/AlertDialogLayout;->О:Landroid/graphics/drawable/Drawable;

    .line 68
    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    :goto_1
    if-ge p5, v1, :cond_8

    .line 78
    .line 79
    invoke-virtual {p0, p5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    if-eqz v3, :cond_7

    .line 84
    .line 85
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    const/16 v5, 0x8

    .line 90
    .line 91
    if-eq v4, v5, :cond_7

    .line 92
    .line 93
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredHeight()I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    check-cast v6, Lׅ/hk0;

    .line 106
    .line 107
    iget v7, v6, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 108
    .line 109
    if-gez v7, :cond_3

    .line 110
    .line 111
    move v7, v2

    .line 112
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    invoke-static {v7, v8}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    and-int/lit8 v7, v7, 0x7

    .line 121
    .line 122
    const/4 v8, 0x1

    .line 123
    if-eq v7, v8, :cond_5

    .line 124
    .line 125
    const/4 v8, 0x5

    .line 126
    if-eq v7, v8, :cond_4

    .line 127
    .line 128
    iget v7, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 129
    .line 130
    add-int/2addr v7, p1

    .line 131
    goto :goto_3

    .line 132
    :cond_4
    sub-int v7, p2, v4

    .line 133
    .line 134
    iget v8, v6, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 135
    .line 136
    :goto_2
    sub-int/2addr v7, v8

    .line 137
    goto :goto_3

    .line 138
    :cond_5
    sub-int v7, p4, v4

    .line 139
    .line 140
    div-int/lit8 v7, v7, 0x2

    .line 141
    .line 142
    add-int/2addr v7, p1

    .line 143
    iget v8, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 144
    .line 145
    add-int/2addr v7, v8

    .line 146
    iget v8, v6, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :goto_3
    invoke-virtual {p0, p5}, Landroidx/appcompat/widget/AlertDialogLayout;->А(I)Z

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    if-eqz v8, :cond_6

    .line 154
    .line 155
    add-int/2addr p3, v0

    .line 156
    :cond_6
    iget v8, v6, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 157
    .line 158
    add-int/2addr p3, v8

    .line 159
    add-int/2addr v4, v7

    .line 160
    add-int v8, p3, v5

    .line 161
    .line 162
    invoke-virtual {v3, v7, p3, v4, v8}, Landroid/view/View;->layout(IIII)V

    .line 163
    .line 164
    .line 165
    iget v3, v6, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 166
    .line 167
    add-int/2addr v5, v3

    .line 168
    add-int/2addr v5, p3

    .line 169
    move p3, v5

    .line 170
    :cond_7
    add-int/lit8 p5, p5, 0x1

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_8
    return-void
.end method

.method public final onMeasure(II)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v6

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    move-object v4, v2

    .line 12
    move-object v5, v4

    .line 13
    const/4 v7, 0x0

    .line 14
    :goto_0
    const/16 v8, 0x8

    .line 15
    .line 16
    if-ge v7, v6, :cond_6

    .line 17
    .line 18
    invoke-virtual {v0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v9

    .line 22
    invoke-virtual {v9}, Landroid/view/View;->getVisibility()I

    .line 23
    .line 24
    .line 25
    move-result v10

    .line 26
    if-ne v10, v8, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    invoke-virtual {v9}, Landroid/view/View;->getId()I

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    const v10, 0x7f0d01e5

    .line 34
    .line 35
    .line 36
    if-ne v8, v10, :cond_1

    .line 37
    .line 38
    move-object v2, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const v10, 0x7f0d01e2

    .line 41
    .line 42
    .line 43
    if-ne v8, v10, :cond_2

    .line 44
    .line 45
    move-object v4, v9

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const v10, 0x7f0d01e8

    .line 48
    .line 49
    .line 50
    if-eq v8, v10, :cond_3

    .line 51
    .line 52
    const v10, 0x7f0d0525

    .line 53
    .line 54
    .line 55
    if-ne v8, v10, :cond_4

    .line 56
    .line 57
    :cond_3
    if-eqz v5, :cond_5

    .line 58
    .line 59
    :cond_4
    invoke-virtual/range {p0 .. p2}, Landroidx/appcompat/widget/AlertDialogLayout;->A(II)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_5
    move-object v5, v9

    .line 64
    :goto_1
    add-int/lit8 v7, v7, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_6
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    invoke-static {v1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 76
    .line 77
    .line 78
    move-result v10

    .line 79
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 84
    .line 85
    .line 86
    move-result v12

    .line 87
    add-int/2addr v12, v11

    .line 88
    if-eqz v2, :cond_7

    .line 89
    .line 90
    invoke-virtual {v2, v1, v3}, Landroid/view/View;->measure(II)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 94
    .line 95
    .line 96
    move-result v11

    .line 97
    add-int/2addr v12, v11

    .line 98
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredState()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    invoke-static {v3, v2}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    goto :goto_2

    .line 107
    :cond_7
    const/4 v2, 0x0

    .line 108
    :goto_2
    if-eqz v4, :cond_8

    .line 109
    .line 110
    invoke-virtual {v4, v1, v3}, Landroid/view/View;->measure(II)V

    .line 111
    .line 112
    .line 113
    invoke-static {v4}, Landroidx/appcompat/widget/AlertDialogLayout;->х(Landroid/view/View;)I

    .line 114
    .line 115
    .line 116
    move-result v11

    .line 117
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    .line 118
    .line 119
    .line 120
    move-result v13

    .line 121
    sub-int/2addr v13, v11

    .line 122
    add-int/2addr v12, v11

    .line 123
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredState()I

    .line 124
    .line 125
    .line 126
    move-result v14

    .line 127
    invoke-static {v2, v14}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    goto :goto_3

    .line 132
    :cond_8
    const/4 v11, 0x0

    .line 133
    const/4 v13, 0x0

    .line 134
    :goto_3
    if-eqz v5, :cond_a

    .line 135
    .line 136
    if-nez v7, :cond_9

    .line 137
    .line 138
    const/4 v14, 0x0

    .line 139
    goto :goto_4

    .line 140
    :cond_9
    sub-int v14, v9, v12

    .line 141
    .line 142
    invoke-static {v3, v14}, Ljava/lang/Math;->max(II)I

    .line 143
    .line 144
    .line 145
    move-result v14

    .line 146
    invoke-static {v14, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 147
    .line 148
    .line 149
    move-result v14

    .line 150
    :goto_4
    invoke-virtual {v5, v1, v14}, Landroid/view/View;->measure(II)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 154
    .line 155
    .line 156
    move-result v14

    .line 157
    add-int/2addr v12, v14

    .line 158
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredState()I

    .line 159
    .line 160
    .line 161
    move-result v15

    .line 162
    invoke-static {v2, v15}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    goto :goto_5

    .line 167
    :cond_a
    const/4 v14, 0x0

    .line 168
    :goto_5
    sub-int/2addr v9, v12

    .line 169
    const/high16 v15, 0x40000000    # 2.0f

    .line 170
    .line 171
    if-eqz v4, :cond_c

    .line 172
    .line 173
    sub-int/2addr v12, v11

    .line 174
    invoke-static {v9, v13}, Ljava/lang/Math;->min(II)I

    .line 175
    .line 176
    .line 177
    move-result v13

    .line 178
    if-lez v13, :cond_b

    .line 179
    .line 180
    sub-int/2addr v9, v13

    .line 181
    add-int/2addr v11, v13

    .line 182
    :cond_b
    invoke-static {v11, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 183
    .line 184
    .line 185
    move-result v11

    .line 186
    invoke-virtual {v4, v1, v11}, Landroid/view/View;->measure(II)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    .line 190
    .line 191
    .line 192
    move-result v11

    .line 193
    add-int/2addr v12, v11

    .line 194
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredState()I

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    invoke-static {v2, v4}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    :cond_c
    if-eqz v5, :cond_d

    .line 203
    .line 204
    if-lez v9, :cond_d

    .line 205
    .line 206
    sub-int/2addr v12, v14

    .line 207
    add-int/2addr v14, v9

    .line 208
    invoke-static {v14, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    invoke-virtual {v5, v1, v4}, Landroid/view/View;->measure(II)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    add-int/2addr v12, v4

    .line 220
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredState()I

    .line 221
    .line 222
    .line 223
    move-result v4

    .line 224
    invoke-static {v2, v4}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    :cond_d
    const/4 v4, 0x0

    .line 229
    const/4 v5, 0x0

    .line 230
    :goto_6
    if-ge v4, v6, :cond_f

    .line 231
    .line 232
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 237
    .line 238
    .line 239
    move-result v9

    .line 240
    if-eq v9, v8, :cond_e

    .line 241
    .line 242
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 243
    .line 244
    .line 245
    move-result v7

    .line 246
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 247
    .line 248
    .line 249
    move-result v5

    .line 250
    :cond_e
    add-int/lit8 v4, v4, 0x1

    .line 251
    .line 252
    goto :goto_6

    .line 253
    :cond_f
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 258
    .line 259
    .line 260
    move-result v7

    .line 261
    add-int/2addr v7, v4

    .line 262
    add-int/2addr v7, v5

    .line 263
    invoke-static {v7, v1, v2}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    move/from16 v4, p2

    .line 268
    .line 269
    invoke-static {v12, v4, v3}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 274
    .line 275
    .line 276
    if-eq v10, v15, :cond_11

    .line 277
    .line 278
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    invoke-static {v1, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    const/4 v7, 0x0

    .line 287
    :goto_7
    if-ge v7, v6, :cond_11

    .line 288
    .line 289
    invoke-virtual {v0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 294
    .line 295
    .line 296
    move-result v3

    .line 297
    if-eq v3, v8, :cond_10

    .line 298
    .line 299
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    move-object v9, v3

    .line 304
    check-cast v9, Lׅ/hk0;

    .line 305
    .line 306
    iget v3, v9, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 307
    .line 308
    const/4 v5, -0x1

    .line 309
    if-ne v3, v5, :cond_10

    .line 310
    .line 311
    iget v10, v9, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 312
    .line 313
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 314
    .line 315
    .line 316
    move-result v3

    .line 317
    iput v3, v9, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 318
    .line 319
    const/4 v3, 0x0

    .line 320
    const/4 v5, 0x0

    .line 321
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 322
    .line 323
    .line 324
    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 325
    .line 326
    :cond_10
    add-int/lit8 v7, v7, 0x1

    .line 327
    .line 328
    move-object/from16 v0, p0

    .line 329
    .line 330
    move/from16 v4, p2

    .line 331
    .line 332
    goto :goto_7

    .line 333
    :cond_11
    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final А(I)Z
    .locals 4

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/AlertDialogLayout;->o:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    and-int/lit8 p1, v0, 0x1

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return v2

    .line 12
    :cond_0
    return v1

    .line 13
    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ne p1, v3, :cond_3

    .line 18
    .line 19
    and-int/lit8 p1, v0, 0x4

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v1

    .line 25
    :cond_3
    and-int/lit8 v0, v0, 0x2

    .line 26
    .line 27
    if-eqz v0, :cond_5

    .line 28
    .line 29
    sub-int/2addr p1, v2

    .line 30
    :goto_0
    if-ltz p1, :cond_5

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/16 v3, 0x8

    .line 41
    .line 42
    if-eq v0, v3, :cond_4

    .line 43
    .line 44
    return v2

    .line 45
    :cond_4
    add-int/lit8 p1, p1, -0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_5
    return v1
.end method

.method public final В(Landroid/graphics/Canvas;I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/appcompat/widget/AlertDialogLayout;->C:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    sub-int/2addr v2, v3

    .line 17
    sub-int/2addr v2, v1

    .line 18
    iget v1, p0, Landroidx/appcompat/widget/AlertDialogLayout;->о:I

    .line 19
    .line 20
    add-int/2addr v1, p2

    .line 21
    iget-object v3, p0, Landroidx/appcompat/widget/AlertDialogLayout;->О:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    invoke-virtual {v3, v0, p2, v2, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Landroidx/appcompat/widget/AlertDialogLayout;->О:Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
