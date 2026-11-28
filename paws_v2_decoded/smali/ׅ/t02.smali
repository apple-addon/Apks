.class public abstract Lׅ/t02;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:Lׅ/cy0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/cy0;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, Lׅ/cy0;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/t02;->В:Lׅ/cy0;

    .line 9
    .line 10
    return-void
.end method

.method public static A([Lׅ/p50;I)Lׅ/p50;
    .locals 10

    .line 1
    and-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x190

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/16 v0, 0x2bc

    .line 9
    .line 10
    :goto_0
    and-int/lit8 p1, p1, 0x2

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    :goto_1
    array-length v3, p0

    .line 20
    const/4 v4, 0x0

    .line 21
    const v5, 0x7fffffff

    .line 22
    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    :goto_2
    if-ge v6, v3, :cond_4

    .line 26
    .line 27
    aget-object v7, p0, v6

    .line 28
    .line 29
    iget v8, v7, Lׅ/p50;->B:I

    .line 30
    .line 31
    sub-int/2addr v8, v0

    .line 32
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    mul-int/lit8 v8, v8, 0x2

    .line 37
    .line 38
    iget-boolean v9, v7, Lׅ/p50;->А:Z

    .line 39
    .line 40
    if-ne v9, p1, :cond_2

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    goto :goto_3

    .line 44
    :cond_2
    const/4 v9, 0x1

    .line 45
    :goto_3
    add-int/2addr v8, v9

    .line 46
    if-eqz v4, :cond_3

    .line 47
    .line 48
    if-gt v5, v8, :cond_3

    .line 49
    .line 50
    goto :goto_4

    .line 51
    :cond_3
    move-object v4, v7

    .line 52
    move v5, v8

    .line 53
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    return-object v4
.end method

.method public static B(Landroid/widget/TextView;Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lׅ/m91;->K0:[I

    .line 6
    .line 7
    invoke-virtual {v0, p2, v1, p3, p4}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    const/4 p3, 0x0

    .line 12
    invoke-virtual {p2, p3, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 17
    .line 18
    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    invoke-static {p0, p1, p3}, Lׅ/t02;->А(Landroid/widget/TextView;Landroid/content/Context;I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public static X(Landroid/graphics/Paint;Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-static {p2}, Landroid/graphics/Typeface;->defaultFromStyle(I)Landroid/graphics/Typeface;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-eqz p2, :cond_1

    .line 9
    .line 10
    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    sget-object p1, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 16
    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 18
    const/4 v1, 0x0

    .line 19
    if-lez p2, :cond_6

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eq v2, p1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 28
    .line 29
    .line 30
    :cond_2
    if-eqz p1, :cond_3

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/graphics/Typeface;->getStyle()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    goto :goto_1

    .line 37
    :cond_3
    const/4 v2, 0x0

    .line 38
    :goto_1
    not-int v2, v2

    .line 39
    and-int/2addr p2, v2

    .line 40
    and-int/lit8 v2, p2, 0x1

    .line 41
    .line 42
    if-eqz v2, :cond_4

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    :cond_4
    invoke-virtual {p0, v1}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 46
    .line 47
    .line 48
    and-int/lit8 p2, p2, 0x2

    .line 49
    .line 50
    if-eqz p2, :cond_5

    .line 51
    .line 52
    const/high16 v0, -0x41800000    # -0.25f

    .line 53
    .line 54
    :cond_5
    invoke-virtual {p0, v0}, Landroid/graphics/Paint;->setTextSkewX(F)V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_6
    invoke-virtual {p0}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    if-eq p2, p1, :cond_7

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 65
    .line 66
    .line 67
    :cond_7
    invoke-virtual {p0, v1}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, Landroid/graphics/Paint;->setTextSkewX(F)V

    .line 71
    .line 72
    .line 73
    :goto_2
    return-object p1
.end method

.method public static x(Landroid/content/Context;Landroid/graphics/Paint;Lׅ/s02;Landroid/util/TypedValue;II)Landroid/graphics/Typeface;
    .locals 7

    .line 1
    if-eqz p3, :cond_2

    .line 2
    .line 3
    iget-object v0, p3, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-string v0, "res/"

    .line 12
    .line 13
    invoke-virtual {v3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget v4, p3, Landroid/util/TypedValue;->resourceId:I

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    move-object v1, p0

    .line 27
    move v5, p5

    .line 28
    invoke-static/range {v1 .. v6}, Lׅ/t02;->х(Landroid/content/Context;Landroid/content/res/Resources;Ljava/lang/String;IIZ)Landroid/graphics/Typeface;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v5, p5

    .line 34
    invoke-static {v3, v5}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :goto_0
    if-eqz p0, :cond_3

    .line 39
    .line 40
    invoke-static {p1, p0, v5}, Lׅ/t02;->X(Landroid/graphics/Paint;Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-eqz p2, :cond_1

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->getFontMetricsInt(Landroid/graphics/Paint$FontMetricsInt;)I

    .line 47
    .line 48
    .line 49
    :cond_1
    return-object p0

    .line 50
    :cond_2
    move v5, p5

    .line 51
    const/4 p0, 0x0

    .line 52
    :cond_3
    const/4 p3, 0x1

    .line 53
    if-eq p4, p3, :cond_6

    .line 54
    .line 55
    const/4 p3, 0x2

    .line 56
    if-eq p4, p3, :cond_5

    .line 57
    .line 58
    const/4 p3, 0x3

    .line 59
    if-eq p4, p3, :cond_4

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    sget-object p0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_5
    sget-object p0, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_6
    sget-object p0, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 69
    .line 70
    :goto_1
    invoke-static {p1, p0, v5}, Lׅ/t02;->X(Landroid/graphics/Paint;Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p2, :cond_7

    .line 75
    .line 76
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->getFontMetricsInt(Landroid/graphics/Paint$FontMetricsInt;)I

    .line 77
    .line 78
    .line 79
    :cond_7
    return-object p0
.end method

.method public static y(Landroid/content/Context;Landroid/content/res/Resources$Theme;Landroid/content/res/TypedArray;Landroid/graphics/Paint;Lׅ/s02;IIIIIIII)Landroid/content/res/ColorStateList;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    move/from16 v0, p9

    .line 10
    .line 11
    move/from16 v5, p10

    .line 12
    .line 13
    move/from16 v6, p11

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    move/from16 v8, p12

    .line 17
    .line 18
    invoke-virtual {v2, v8, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 19
    .line 20
    .line 21
    move-result v8

    .line 22
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v10, 0x17

    .line 25
    .line 26
    if-lt v9, v10, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, v5}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {v5, v1, v2}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    :goto_0
    const/4 v9, -0x1

    .line 38
    move/from16 v11, p5

    .line 39
    .line 40
    invoke-virtual {v2, v11, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 41
    .line 42
    .line 43
    move-result v11

    .line 44
    const/4 v12, 0x1

    .line 45
    if-eq v11, v9, :cond_b

    .line 46
    .line 47
    sget-object v15, Lׅ/m91;->I0:[I

    .line 48
    .line 49
    move-object/from16 v13, p1

    .line 50
    .line 51
    invoke-virtual {v13, v11, v15}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 52
    .line 53
    .line 54
    move-result-object v11

    .line 55
    invoke-virtual {v11}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 56
    .line 57
    .line 58
    move-result v13

    .line 59
    const/4 v14, 0x0

    .line 60
    const/16 v15, 0x14

    .line 61
    .line 62
    const/16 v16, -0x1

    .line 63
    .line 64
    const/16 v17, 0x0

    .line 65
    .line 66
    const/16 v18, 0x0

    .line 67
    .line 68
    :goto_1
    if-ge v14, v13, :cond_a

    .line 69
    .line 70
    invoke-virtual {v11, v14}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    const/4 v9, 0x3

    .line 75
    if-ne v7, v9, :cond_3

    .line 76
    .line 77
    if-nez v5, :cond_2

    .line 78
    .line 79
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 80
    .line 81
    if-lt v5, v10, :cond_1

    .line 82
    .line 83
    invoke-virtual {v11, v7}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    goto :goto_2

    .line 88
    :cond_1
    invoke-static {v7, v1, v11}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    :cond_2
    :goto_2
    const/4 v9, 0x0

    .line 93
    goto :goto_3

    .line 94
    :cond_3
    if-nez v7, :cond_4

    .line 95
    .line 96
    invoke-virtual {v11, v7, v15}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    move v15, v7

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    if-ne v7, v12, :cond_5

    .line 103
    .line 104
    const/4 v9, -0x1

    .line 105
    invoke-virtual {v11, v7, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 106
    .line 107
    .line 108
    move-result v16

    .line 109
    goto :goto_2

    .line 110
    :cond_5
    const/4 v9, -0x1

    .line 111
    const/4 v10, 0x2

    .line 112
    if-ne v7, v10, :cond_6

    .line 113
    .line 114
    invoke-virtual {v11, v7, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 115
    .line 116
    .line 117
    move-result v17

    .line 118
    goto :goto_2

    .line 119
    :cond_6
    const/4 v9, 0x5

    .line 120
    if-ne v7, v9, :cond_7

    .line 121
    .line 122
    sget-object v9, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 123
    .line 124
    invoke-virtual {v11, v7, v9}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 125
    .line 126
    .line 127
    move-object/from16 v18, v9

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_7
    const/4 v9, 0x4

    .line 131
    if-ne v7, v9, :cond_8

    .line 132
    .line 133
    if-eqz v4, :cond_2

    .line 134
    .line 135
    const/4 v9, 0x0

    .line 136
    invoke-virtual {v11, v7, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    iput-boolean v7, v4, Lׅ/s02;->В:Z

    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_8
    const/4 v9, 0x0

    .line 144
    const/4 v10, 0x6

    .line 145
    if-ne v7, v10, :cond_9

    .line 146
    .line 147
    if-nez v8, :cond_9

    .line 148
    .line 149
    invoke-virtual {v11, v7, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    move v8, v7

    .line 154
    :cond_9
    :goto_3
    add-int/lit8 v14, v14, 0x1

    .line 155
    .line 156
    const/4 v7, 0x0

    .line 157
    const/4 v9, -0x1

    .line 158
    const/16 v10, 0x17

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_a
    invoke-virtual {v11}, Landroid/content/res/TypedArray;->recycle()V

    .line 162
    .line 163
    .line 164
    move v13, v15

    .line 165
    move/from16 v9, v16

    .line 166
    .line 167
    move/from16 v7, v17

    .line 168
    .line 169
    :goto_4
    move/from16 v10, p6

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_b
    const/4 v9, 0x0

    .line 173
    const/4 v7, 0x0

    .line 174
    const/4 v9, -0x1

    .line 175
    const/16 v13, 0x14

    .line 176
    .line 177
    const/16 v18, 0x0

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :goto_5
    invoke-virtual {v2, v10, v13}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 181
    .line 182
    .line 183
    move-result v10

    .line 184
    move/from16 v11, p7

    .line 185
    .line 186
    invoke-virtual {v2, v11, v7}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 187
    .line 188
    .line 189
    move-result v7

    .line 190
    move/from16 v11, p8

    .line 191
    .line 192
    invoke-virtual {v2, v11, v9}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 193
    .line 194
    .line 195
    move-result v9

    .line 196
    invoke-virtual {v2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 197
    .line 198
    .line 199
    move-result v11

    .line 200
    if-eqz v11, :cond_c

    .line 201
    .line 202
    sget-object v11, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 203
    .line 204
    invoke-virtual {v2, v0, v11}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 205
    .line 206
    .line 207
    move-object/from16 v18, v11

    .line 208
    .line 209
    :cond_c
    if-eqz v8, :cond_d

    .line 210
    .line 211
    :try_start_0
    invoke-static {v1}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    const/4 v11, 0x0

    .line 216
    invoke-virtual {v0, v8, v11}, Lׅ/v02;->B(IF)F

    .line 217
    .line 218
    .line 219
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 220
    int-to-float v8, v10

    .line 221
    mul-float v8, v8, v0

    .line 222
    .line 223
    float-to-int v10, v8

    .line 224
    goto :goto_6

    .line 225
    :catchall_0
    move-exception v0

    .line 226
    const-string v8, "TextWidgetUtils"

    .line 227
    .line 228
    const-string v11, ""

    .line 229
    .line 230
    invoke-static {v8, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 231
    .line 232
    .line 233
    :cond_d
    :goto_6
    invoke-virtual {v3, v12}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 234
    .line 235
    .line 236
    int-to-float v0, v10

    .line 237
    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 238
    .line 239
    .line 240
    move-object/from16 p5, v1

    .line 241
    .line 242
    move-object/from16 p6, v3

    .line 243
    .line 244
    move-object/from16 p7, v4

    .line 245
    .line 246
    move/from16 p10, v7

    .line 247
    .line 248
    move/from16 p9, v9

    .line 249
    .line 250
    move-object/from16 p8, v18

    .line 251
    .line 252
    invoke-static/range {p5 .. p10}, Lׅ/t02;->x(Landroid/content/Context;Landroid/graphics/Paint;Lׅ/s02;Landroid/util/TypedValue;II)Landroid/graphics/Typeface;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    move-object/from16 v11, p8

    .line 257
    .line 258
    if-eqz v4, :cond_10

    .line 259
    .line 260
    const/4 v9, -0x1

    .line 261
    if-eq v6, v9, :cond_e

    .line 262
    .line 263
    iget-boolean v3, v4, Lׅ/s02;->В:Z

    .line 264
    .line 265
    invoke-virtual {v2, v6, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    iput-boolean v2, v4, Lׅ/s02;->В:Z

    .line 270
    .line 271
    :cond_e
    iput v0, v4, Lׅ/s02;->B:F

    .line 272
    .line 273
    if-eqz v11, :cond_f

    .line 274
    .line 275
    iget-object v14, v11, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 276
    .line 277
    goto :goto_7

    .line 278
    :cond_f
    const/4 v14, 0x0

    .line 279
    :goto_7
    iput-object v14, v4, Lׅ/s02;->А:Ljava/lang/CharSequence;

    .line 280
    .line 281
    iput-object v1, v4, Lׅ/s02;->A:Landroid/graphics/Typeface;

    .line 282
    .line 283
    invoke-virtual {v1}, Landroid/graphics/Typeface;->getStyle()I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    iput v0, v4, Lׅ/s02;->х:I

    .line 288
    .line 289
    :cond_10
    if-eqz v5, :cond_11

    .line 290
    .line 291
    return-object v5

    .line 292
    :cond_11
    const/high16 v0, -0x10000

    .line 293
    .line 294
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    return-object v0
.end method

.method public static А(Landroid/widget/TextView;Landroid/content/Context;I)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p1}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, p2, v0}, Lׅ/v02;->B(IF)F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextSize()F

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    mul-float p2, p2, p1

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p0, p1, p2}, Landroid/widget/TextView;->setTextSize(IF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    const-string p1, "TextWidgetUtils"

    .line 23
    .line 24
    const-string p2, ""

    .line 25
    .line 26
    invoke-static {p1, p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static В(Landroid/widget/TextView;Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lׅ/m91;->L0:[I

    .line 6
    .line 7
    invoke-virtual {v0, p2, v1, p3, p4}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    sget-object p3, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 12
    .line 13
    const/4 p4, 0x2

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p2, p4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-virtual {p2, v4, p3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const/4 v5, -0x1

    .line 28
    invoke-virtual {p2, v2, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    const/4 v7, 0x0

    .line 33
    if-eq v6, v5, :cond_3

    .line 34
    .line 35
    invoke-virtual {v0, v6, v1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v4, p3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object p3, v7

    .line 47
    :goto_0
    if-nez v3, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0, p4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    :cond_2
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    move-object p3, v7

    .line 58
    :goto_1
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 59
    .line 60
    .line 61
    if-eqz p3, :cond_7

    .line 62
    .line 63
    iget-object p2, p3, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 64
    .line 65
    if-eqz p2, :cond_7

    .line 66
    .line 67
    invoke-interface {p2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    const-string p2, "res/"

    .line 72
    .line 73
    invoke-virtual {v6, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-eqz p2, :cond_7

    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    if-eqz p2, :cond_6

    .line 84
    .line 85
    invoke-virtual {p2}, Landroid/graphics/Typeface;->getStyle()I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 90
    .line 91
    .line 92
    move-result-object p4

    .line 93
    invoke-virtual {p4}, Landroid/graphics/Paint;->isFakeBoldText()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_4

    .line 98
    .line 99
    or-int/lit8 p2, p2, 0x1

    .line 100
    .line 101
    :cond_4
    move v2, p2

    .line 102
    invoke-virtual {p4}, Landroid/graphics/Paint;->getTextSkewX()F

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    const/4 p4, 0x0

    .line 107
    cmpl-float p2, p2, p4

    .line 108
    .line 109
    if-lez p2, :cond_5

    .line 110
    .line 111
    or-int/lit8 v2, v2, 0x2

    .line 112
    .line 113
    :cond_5
    move v8, v2

    .line 114
    goto :goto_2

    .line 115
    :cond_6
    const/4 v8, 0x0

    .line 116
    :goto_2
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    iget v7, p3, Landroid/util/TypedValue;->resourceId:I

    .line 121
    .line 122
    const/4 v9, 0x1

    .line 123
    move-object v4, p1

    .line 124
    invoke-static/range {v4 .. v9}, Lׅ/t02;->х(Landroid/content/Context;Landroid/content/res/Resources;Ljava/lang/String;IIZ)Landroid/graphics/Typeface;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-eqz p1, :cond_8

    .line 129
    .line 130
    invoke-virtual {p0, p1, v8}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_7
    move-object v4, p1

    .line 135
    :cond_8
    :goto_3
    if-eqz v3, :cond_9

    .line 136
    .line 137
    invoke-static {p0, v4, v3}, Lׅ/t02;->А(Landroid/widget/TextView;Landroid/content/Context;I)V

    .line 138
    .line 139
    .line 140
    :cond_9
    return-void
.end method

.method public static Х(Landroid/view/View;Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/maxmpz/widget/base/FastTextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/maxmpz/widget/base/FastTextView;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    instance-of v0, p0, Lׅ/p02;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p0, Lׅ/p02;

    .line 16
    .line 17
    invoke-interface {p0, p1}, Lׅ/p02;->p(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    instance-of v0, p0, Landroid/widget/TextView;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    check-cast p0, Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    throw p1
.end method

.method public static х(Landroid/content/Context;Landroid/content/res/Resources;Ljava/lang/String;IIZ)Landroid/graphics/Typeface;
    .locals 17

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v0, p3

    .line 4
    .line 5
    move/from16 v1, p4

    .line 6
    .line 7
    const-string v9, "Failed to parse xml resource "

    .line 8
    .line 9
    const-string v10, "Failed to read xml resource "

    .line 10
    .line 11
    const-string v11, "Failed to find font-family tag for file="

    .line 12
    .line 13
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    add-int/lit8 v5, v3, -0x4

    .line 18
    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x4

    .line 21
    const/4 v4, 0x1

    .line 22
    const-string v6, ".xml"

    .line 23
    .line 24
    move-object/from16 v3, p2

    .line 25
    .line 26
    invoke-virtual/range {v3 .. v8}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    move-object v12, v3

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    new-instance v3, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v5, "-"

    .line 42
    .line 43
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    move-object v13, v3

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object v13, v12

    .line 56
    :goto_0
    sget-object v14, Lׅ/t02;->В:Lׅ/cy0;

    .line 57
    .line 58
    invoke-virtual {v14, v13}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Landroid/graphics/Typeface;

    .line 63
    .line 64
    if-eqz v3, :cond_1

    .line 65
    .line 66
    return-object v3

    .line 67
    :cond_1
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 68
    .line 69
    const/16 v6, 0x1a

    .line 70
    .line 71
    const-string v7, ""

    .line 72
    .line 73
    const-string v15, "TextWidgetUtils"

    .line 74
    .line 75
    if-lt v5, v6, :cond_3

    .line 76
    .line 77
    :try_start_0
    invoke-virtual {v2, v0}, Landroid/content/res/Resources;->getFont(I)Landroid/graphics/Typeface;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    if-eqz v3, :cond_2

    .line 82
    .line 83
    if-eqz v1, :cond_2

    .line 84
    .line 85
    invoke-static {v3, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    move-object v3, v0

    .line 90
    goto :goto_1

    .line 91
    :catchall_0
    move-exception v0

    .line 92
    goto :goto_2

    .line 93
    :cond_2
    :goto_1
    invoke-virtual {v14, v13, v3}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    return-object v3

    .line 97
    :goto_2
    invoke-static {v15, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 98
    .line 99
    .line 100
    return-object v3

    .line 101
    :cond_3
    const/16 v16, 0x0

    .line 102
    .line 103
    if-eqz v4, :cond_8

    .line 104
    .line 105
    :try_start_1
    invoke-virtual {v2, v0}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 106
    .line 107
    .line 108
    move-result-object v3
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_9
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_8
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 109
    :try_start_2
    invoke-static {v3, v2}, Lׅ/pl2;->n(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;)Lׅ/n50;

    .line 110
    .line 111
    .line 112
    move-result-object v4
    :try_end_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_2 .. :try_end_2} :catch_7
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_6
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 113
    if-nez v4, :cond_4

    .line 114
    .line 115
    :try_start_3
    invoke-virtual {v11, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 120
    .line 121
    .line 122
    invoke-interface {v3}, Landroid/content/res/XmlResourceParser;->close()V

    .line 123
    .line 124
    .line 125
    return-object v16

    .line 126
    :catchall_1
    move-exception v0

    .line 127
    move-object/from16 v16, v3

    .line 128
    .line 129
    goto/16 :goto_b

    .line 130
    .line 131
    :catch_0
    move-exception v0

    .line 132
    goto/16 :goto_7

    .line 133
    .line 134
    :catch_1
    move-exception v0

    .line 135
    goto/16 :goto_9

    .line 136
    .line 137
    :cond_4
    :try_start_4
    instance-of v5, v4, Lׅ/o50;
    :try_end_4
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_6
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 138
    .line 139
    if-eqz v5, :cond_7

    .line 140
    .line 141
    :try_start_5
    check-cast v4, Lׅ/o50;

    .line 142
    .line 143
    iget-object v4, v4, Lׅ/o50;->В:[Lׅ/p50;

    .line 144
    .line 145
    invoke-static {v4, v1}, Lׅ/t02;->A([Lׅ/p50;I)Lׅ/p50;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    if-eqz v4, :cond_6

    .line 150
    .line 151
    iget-object v0, v4, Lׅ/p50;->В:Ljava/lang/String;
    :try_end_5
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 152
    .line 153
    if-eqz v0, :cond_5

    .line 154
    .line 155
    move-object v7, v0

    .line 156
    :cond_5
    :try_start_6
    iget v0, v4, Lׅ/p50;->Х:I
    :try_end_6
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 157
    .line 158
    move-object v12, v7

    .line 159
    goto :goto_3

    .line 160
    :catch_2
    move-exception v0

    .line 161
    move-object v12, v7

    .line 162
    goto/16 :goto_7

    .line 163
    .line 164
    :catch_3
    move-exception v0

    .line 165
    move-object v12, v7

    .line 166
    goto/16 :goto_9

    .line 167
    .line 168
    :cond_6
    :goto_3
    move-object v6, v3

    .line 169
    move v3, v0

    .line 170
    :goto_4
    move-object v4, v12

    .line 171
    goto :goto_6

    .line 172
    :cond_7
    move-object v1, v4

    .line 173
    const/4 v4, 0x0

    .line 174
    const/4 v5, 0x0

    .line 175
    const/4 v7, 0x0

    .line 176
    move/from16 v6, p4

    .line 177
    .line 178
    move/from16 v8, p5

    .line 179
    .line 180
    move-object v11, v3

    .line 181
    move v3, v0

    .line 182
    move-object/from16 v0, p0

    .line 183
    .line 184
    :try_start_7
    invoke-static/range {v0 .. v8}, Lׅ/b42;->В(Landroid/content/Context;Lׅ/n50;Landroid/content/res/Resources;ILjava/lang/String;IILׅ/pl2;Z)Landroid/graphics/Typeface;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-virtual {v14, v13, v0}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_7 .. :try_end_7} :catch_5
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 189
    .line 190
    .line 191
    invoke-interface {v11}, Landroid/content/res/XmlResourceParser;->close()V

    .line 192
    .line 193
    .line 194
    return-object v0

    .line 195
    :catchall_2
    move-exception v0

    .line 196
    :goto_5
    move-object/from16 v16, v11

    .line 197
    .line 198
    goto/16 :goto_b

    .line 199
    .line 200
    :catch_4
    move-exception v0

    .line 201
    move-object v3, v11

    .line 202
    goto :goto_7

    .line 203
    :catch_5
    move-exception v0

    .line 204
    move-object v3, v11

    .line 205
    goto/16 :goto_9

    .line 206
    .line 207
    :catchall_3
    move-exception v0

    .line 208
    move-object v11, v3

    .line 209
    goto :goto_5

    .line 210
    :catch_6
    move-exception v0

    .line 211
    move-object v11, v3

    .line 212
    goto :goto_7

    .line 213
    :catch_7
    move-exception v0

    .line 214
    move-object v11, v3

    .line 215
    goto :goto_9

    .line 216
    :catchall_4
    move-exception v0

    .line 217
    goto :goto_b

    .line 218
    :catch_8
    move-exception v0

    .line 219
    move-object/from16 v3, v16

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :catch_9
    move-exception v0

    .line 223
    move-object/from16 v3, v16

    .line 224
    .line 225
    goto :goto_9

    .line 226
    :cond_8
    move/from16 v3, p3

    .line 227
    .line 228
    move-object/from16 v6, v16

    .line 229
    .line 230
    goto :goto_4

    .line 231
    :goto_6
    :try_start_8
    sget-object v0, Lׅ/b42;->В:Lׅ/sz1;

    .line 232
    .line 233
    move-object/from16 v1, p0

    .line 234
    .line 235
    move-object/from16 v2, p1

    .line 236
    .line 237
    move/from16 v5, p4

    .line 238
    .line 239
    invoke-virtual/range {v0 .. v5}, Lׅ/sz1;->y(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;I)Landroid/graphics/Typeface;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    move v1, v5

    .line 244
    if-eqz v0, :cond_9

    .line 245
    .line 246
    const/4 v5, 0x0

    .line 247
    invoke-static {v2, v3, v4, v5, v1}, Lׅ/b42;->B(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    sget-object v2, Lׅ/b42;->B:Lׅ/xn0;

    .line 252
    .line 253
    invoke-virtual {v2, v1, v0}, Lׅ/xn0;->у(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    :cond_9
    invoke-virtual {v14, v13, v0}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_8
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_8 .. :try_end_8} :catch_b
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_a
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 257
    .line 258
    .line 259
    if-eqz v6, :cond_a

    .line 260
    .line 261
    invoke-interface {v6}, Landroid/content/res/XmlResourceParser;->close()V

    .line 262
    .line 263
    .line 264
    :cond_a
    return-object v0

    .line 265
    :catchall_5
    move-exception v0

    .line 266
    move-object/from16 v16, v6

    .line 267
    .line 268
    goto :goto_b

    .line 269
    :catch_a
    move-exception v0

    .line 270
    move-object v12, v4

    .line 271
    move-object v3, v6

    .line 272
    goto :goto_7

    .line 273
    :catch_b
    move-exception v0

    .line 274
    move-object v12, v4

    .line 275
    move-object v3, v6

    .line 276
    goto :goto_9

    .line 277
    :goto_7
    :try_start_9
    invoke-virtual {v10, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-static {v15, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 282
    .line 283
    .line 284
    if-eqz v3, :cond_b

    .line 285
    .line 286
    :goto_8
    invoke-interface {v3}, Landroid/content/res/XmlResourceParser;->close()V

    .line 287
    .line 288
    .line 289
    goto :goto_a

    .line 290
    :goto_9
    :try_start_a
    invoke-virtual {v9, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-static {v15, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 295
    .line 296
    .line 297
    if-eqz v3, :cond_b

    .line 298
    .line 299
    goto :goto_8

    .line 300
    :cond_b
    :goto_a
    return-object v16

    .line 301
    :goto_b
    if-eqz v16, :cond_c

    .line 302
    .line 303
    invoke-interface/range {v16 .. v16}, Landroid/content/res/XmlResourceParser;->close()V

    .line 304
    .line 305
    .line 306
    :cond_c
    throw v0
.end method
