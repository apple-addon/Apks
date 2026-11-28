.class public Lcom/maxmpz/widget/base/RatingBar;
.super Lׅ/pg;
.source "_"

# interfaces
.implements Lׅ/v91;


# instance fields
.field public C:Landroid/graphics/drawable/Drawable;

.field public O:I

.field public a:Landroid/graphics/drawable/Drawable;

.field public b:I

.field public c:I

.field public d:Landroid/graphics/drawable/Drawable;

.field public e:I

.field public f:I

.field public g:F

.field public h:I

.field public i:Lׅ/s91;

.field public j:F

.field public final k:I

.field public l:I

.field public m:Lׅ/bn1;

.field public final n:Lׅ/t91;

.field public o:Landroid/content/res/ColorStateList;

.field public final p:I

.field public q:Lׅ/t91;

.field public r:Lׅ/t91;

.field public s:Z

.field public t:F

.field public u:F

.field public О:I

.field public С:Landroid/graphics/drawable/Drawable;

.field public о:I

.field public final р:I

.field public с:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput v1, p0, Lcom/maxmpz/widget/base/RatingBar;->f:I

    .line 15
    .line 16
    const/high16 v2, 0x3f800000    # 1.0f

    .line 17
    .line 18
    iput v2, p0, Lcom/maxmpz/widget/base/RatingBar;->j:F

    .line 19
    .line 20
    const/16 v2, 0x4b

    .line 21
    .line 22
    iput v2, p0, Lcom/maxmpz/widget/base/RatingBar;->k:I

    .line 23
    .line 24
    new-instance v2, Lׅ/t91;

    .line 25
    .line 26
    const-string v3, "MAIN"

    .line 27
    .line 28
    invoke-direct {v2, v3}, Lׅ/t91;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Lcom/maxmpz/widget/base/RatingBar;->n:Lׅ/t91;

    .line 32
    .line 33
    const/high16 v2, -0x40800000    # -1.0f

    .line 34
    .line 35
    iput v2, p0, Lcom/maxmpz/widget/base/RatingBar;->t:F

    .line 36
    .line 37
    iput v2, p0, Lcom/maxmpz/widget/base/RatingBar;->u:F

    .line 38
    .line 39
    sget-object v3, Lׅ/m91;->m0:[I

    .line 40
    .line 41
    invoke-virtual {p1, p2, v3, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 46
    .line 47
    const/16 v4, 0x17

    .line 48
    .line 49
    const/4 v5, 0x4

    .line 50
    if-lt v3, v4, :cond_0

    .line 51
    .line 52
    invoke-virtual {p2, v5}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-static {v5, p1, p2}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :goto_0
    iput-object p1, p0, Lcom/maxmpz/widget/base/RatingBar;->o:Landroid/content/res/ColorStateList;

    .line 62
    .line 63
    const/4 p1, 0x5

    .line 64
    const/4 v3, -0x1

    .line 65
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    iput p1, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 70
    .line 71
    const/4 p1, 0x6

    .line 72
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iput p1, p0, Lcom/maxmpz/widget/base/RatingBar;->о:I

    .line 77
    .line 78
    const/4 p1, 0x1

    .line 79
    invoke-virtual {p2, v1, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_1

    .line 84
    .line 85
    invoke-virtual {p0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 86
    .line 87
    .line 88
    :cond_1
    const/4 v3, 0x2

    .line 89
    invoke-virtual {p2, v3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    if-eqz v3, :cond_3

    .line 94
    .line 95
    iget-object v4, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 96
    .line 97
    if-eq v3, v4, :cond_3

    .line 98
    .line 99
    iput-object v3, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 100
    .line 101
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    if-eqz v5, :cond_2

    .line 106
    .line 107
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    const/4 v5, 0x0

    .line 113
    :goto_1
    iput v5, p0, Lcom/maxmpz/widget/base/RatingBar;->c:I

    .line 114
    .line 115
    iget-object v5, p0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 116
    .line 117
    invoke-virtual {p0, v3, v5}, Lcom/maxmpz/widget/base/RatingBar;->i(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v4, v3, p1}, Lcom/maxmpz/widget/base/RatingBar;->k(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Z)V

    .line 121
    .line 122
    .line 123
    :cond_3
    const/16 v3, 0xb

    .line 124
    .line 125
    invoke-virtual {p2, v3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    if-eqz v3, :cond_5

    .line 130
    .line 131
    iget-object v4, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 132
    .line 133
    if-eq v3, v4, :cond_5

    .line 134
    .line 135
    iput-object v3, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 136
    .line 137
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    if-eqz v5, :cond_4

    .line 142
    .line 143
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    goto :goto_2

    .line 148
    :cond_4
    const/4 v5, 0x0

    .line 149
    :goto_2
    iput v5, p0, Lcom/maxmpz/widget/base/RatingBar;->b:I

    .line 150
    .line 151
    iget-object v5, p0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 152
    .line 153
    invoke-virtual {p0, v3, v5}, Lcom/maxmpz/widget/base/RatingBar;->i(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, v4, v3, p1}, Lcom/maxmpz/widget/base/RatingBar;->k(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Z)V

    .line 157
    .line 158
    .line 159
    :cond_5
    const/4 v3, 0x3

    .line 160
    invoke-virtual {p2, v3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    iput-object v3, p0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 165
    .line 166
    if-eqz v3, :cond_7

    .line 167
    .line 168
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    iput v4, p0, Lcom/maxmpz/widget/base/RatingBar;->e:I

    .line 177
    .line 178
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 179
    .line 180
    .line 181
    instance-of v4, v3, Landroid/graphics/drawable/RippleDrawable;

    .line 182
    .line 183
    if-eqz v4, :cond_6

    .line 184
    .line 185
    move-object v4, v3

    .line 186
    check-cast v4, Landroid/graphics/drawable/RippleDrawable;

    .line 187
    .line 188
    invoke-static {v4}, Lcom/maxmpz/utils/AUtils;->В(Landroid/graphics/drawable/RippleDrawable;)V

    .line 189
    .line 190
    .line 191
    :cond_6
    invoke-virtual {p0, v0, v3, v1}, Lcom/maxmpz/widget/base/RatingBar;->k(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Z)V

    .line 192
    .line 193
    .line 194
    :cond_7
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    const/4 v3, 0x7

    .line 199
    and-int/2addr v0, v3

    .line 200
    iput v0, p0, Lcom/maxmpz/widget/base/RatingBar;->l:I

    .line 201
    .line 202
    const/16 v0, 0x9

    .line 203
    .line 204
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    iput v0, p0, Lcom/maxmpz/widget/base/RatingBar;->р:I

    .line 209
    .line 210
    const/16 v0, 0xa

    .line 211
    .line 212
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    iput v0, p0, Lcom/maxmpz/widget/base/RatingBar;->p:I

    .line 217
    .line 218
    const/16 v0, 0xc

    .line 219
    .line 220
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/RatingBar;->s:Z

    .line 225
    .line 226
    invoke-virtual {p2, v3, p1, p1, v2}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    iput v0, p0, Lcom/maxmpz/widget/base/RatingBar;->u:F

    .line 231
    .line 232
    const/16 v0, 0x8

    .line 233
    .line 234
    invoke-virtual {p2, v0, p1, p1, v2}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    iput p1, p0, Lcom/maxmpz/widget/base/RatingBar;->t:F

    .line 239
    .line 240
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 241
    .line 242
    .line 243
    return-void
.end method

.method public static d(Landroid/content/res/TypedArray;Landroid/graphics/drawable/Drawable;I)Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    invoke-virtual {p0, p2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    if-gt v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, p2, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 29
    .line 30
    const/16 v1, 0x16

    .line 31
    .line 32
    if-lt v0, v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, p2}, Landroid/content/res/TypedArray;->hasValueOrEmpty(I)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_2

    .line 39
    .line 40
    :goto_0
    const/4 p0, 0x0

    .line 41
    return-object p0

    .line 42
    :cond_2
    if-nez p1, :cond_3

    .line 43
    .line 44
    sget-object p0, Lׅ/ng;->x:Lׅ/bg;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_3
    return-object p1
.end method


# virtual methods
.method public final I0(Lׅ/nm1;IZ)V
    .locals 9

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/pg;->I0(Lׅ/nm1;IZ)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 5
    .line 6
    move-object v5, p1

    .line 7
    check-cast v5, Lׅ/r91;

    .line 8
    .line 9
    if-eqz v5, :cond_8

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lׅ/pg;->y:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 15
    .line 16
    .line 17
    move-result-object v7

    .line 18
    iget-object p2, p0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 24
    .line 25
    .line 26
    move-object p2, v0

    .line 27
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 32
    .line 33
    .line 34
    move-object v8, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object v8, v1

    .line 37
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget v2, p0, Lcom/maxmpz/widget/base/RatingBar;->c:I

    .line 42
    .line 43
    iget-object v3, v5, Lׅ/r91;->А:Landroid/graphics/drawable/Drawable;

    .line 44
    .line 45
    iget v4, v5, Lׅ/r91;->A:I

    .line 46
    .line 47
    move-object v0, p0

    .line 48
    move v6, p3

    .line 49
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/base/RatingBar;->b(Landroid/graphics/drawable/Drawable;ILandroid/graphics/drawable/Drawable;ILׅ/r91;Z[I)Landroid/graphics/drawable/Drawable;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    if-eqz p2, :cond_3

    .line 54
    .line 55
    iput-boolean p1, v0, Lׅ/pg;->P:Z

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    move-object v0, p0

    .line 59
    move v6, p3

    .line 60
    :cond_3
    :goto_1
    iget-object v1, v0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 61
    .line 62
    if-eqz v1, :cond_4

    .line 63
    .line 64
    iget v2, v0, Lcom/maxmpz/widget/base/RatingBar;->b:I

    .line 65
    .line 66
    iget-object v3, v5, Lׅ/r91;->х:Landroid/graphics/drawable/Drawable;

    .line 67
    .line 68
    iget v4, v5, Lׅ/r91;->Х:I

    .line 69
    .line 70
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/base/RatingBar;->b(Landroid/graphics/drawable/Drawable;ILandroid/graphics/drawable/Drawable;ILׅ/r91;Z[I)Landroid/graphics/drawable/Drawable;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    if-eqz v8, :cond_4

    .line 75
    .line 76
    iput-boolean p1, v0, Lׅ/pg;->P:Z

    .line 77
    .line 78
    :cond_4
    iput-object p2, v0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 79
    .line 80
    iput-object v8, v0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 81
    .line 82
    iget p2, v5, Lׅ/r91;->x:I

    .line 83
    .line 84
    iget p3, v0, Lcom/maxmpz/widget/base/RatingBar;->e:I

    .line 85
    .line 86
    if-eq p2, p3, :cond_5

    .line 87
    .line 88
    iput-boolean p1, v0, Lׅ/pg;->P:Z

    .line 89
    .line 90
    :cond_5
    const/4 p2, 0x0

    .line 91
    iput p2, v0, Lׅ/pg;->K:F

    .line 92
    .line 93
    iget p2, v0, Lcom/maxmpz/widget/base/RatingBar;->l:I

    .line 94
    .line 95
    iget p3, v5, Lׅ/r91;->y:I

    .line 96
    .line 97
    if-ne p2, p3, :cond_6

    .line 98
    .line 99
    iget-boolean p2, v0, Lcom/maxmpz/widget/base/RatingBar;->s:Z

    .line 100
    .line 101
    iget-boolean p3, v5, Lׅ/r91;->у:Z

    .line 102
    .line 103
    if-eq p2, p3, :cond_7

    .line 104
    .line 105
    :cond_6
    new-instance p2, Lׅ/t91;

    .line 106
    .line 107
    const-string p3, "WORK"

    .line 108
    .line 109
    iget-object v1, v0, Lcom/maxmpz/widget/base/RatingBar;->n:Lׅ/t91;

    .line 110
    .line 111
    invoke-direct {p2, p3, v1}, Lׅ/t91;-><init>(Ljava/lang/String;Lׅ/t91;)V

    .line 112
    .line 113
    .line 114
    iput-object p2, v0, Lcom/maxmpz/widget/base/RatingBar;->r:Lׅ/t91;

    .line 115
    .line 116
    new-instance p2, Lׅ/t91;

    .line 117
    .line 118
    const-string p3, "TARG"

    .line 119
    .line 120
    invoke-direct {p2, p3, v1}, Lׅ/t91;-><init>(Ljava/lang/String;Lׅ/t91;)V

    .line 121
    .line 122
    .line 123
    iput-object p2, v0, Lcom/maxmpz/widget/base/RatingBar;->q:Lׅ/t91;

    .line 124
    .line 125
    iput-boolean p1, v0, Lׅ/pg;->P:Z

    .line 126
    .line 127
    :cond_7
    const/4 p1, 0x0

    .line 128
    iput-boolean p1, v0, Lׅ/pg;->y:Z

    .line 129
    .line 130
    return-void

    .line 131
    :cond_8
    move-object v0, p0

    .line 132
    return-void
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/pg;->B:Lׅ/og;

    .line 2
    .line 3
    check-cast v0, Lׅ/r91;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lׅ/pg;->y:Z

    .line 10
    .line 11
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    iget-object v4, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const/16 v6, 0xff

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    if-eqz p2, :cond_a

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    sget-object v8, Lׅ/ox0;->В:Lׅ/bg;

    .line 30
    .line 31
    if-eq v1, v8, :cond_1

    .line 32
    .line 33
    if-eq v1, v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {v2, v7}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 42
    .line 43
    iget v1, v0, Lׅ/r91;->A:I

    .line 44
    .line 45
    iput v1, p0, Lcom/maxmpz/widget/base/RatingBar;->c:I

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-virtual {v2, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    if-eqz v4, :cond_4

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    sget-object v1, Lׅ/ox0;->В:Lׅ/bg;

    .line 56
    .line 57
    if-eq v3, v1, :cond_3

    .line 58
    .line 59
    if-eq v3, v4, :cond_3

    .line 60
    .line 61
    invoke-virtual {v4, v7}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 65
    .line 66
    .line 67
    iput-object v3, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 68
    .line 69
    iget v1, v0, Lׅ/r91;->Х:I

    .line 70
    .line 71
    iput v1, p0, Lcom/maxmpz/widget/base/RatingBar;->b:I

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 75
    .line 76
    .line 77
    :cond_4
    :goto_1
    iget-object v1, v0, Lׅ/r91;->B:Landroid/content/res/ColorStateList;

    .line 78
    .line 79
    iput-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->o:Landroid/content/res/ColorStateList;

    .line 80
    .line 81
    iget-object v1, v0, Lׅ/r91;->X:Landroid/graphics/drawable/Drawable;

    .line 82
    .line 83
    iget-object v2, p0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 84
    .line 85
    invoke-virtual {p0, v2, v1, v5}, Lcom/maxmpz/widget/base/RatingBar;->k(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Z)V

    .line 86
    .line 87
    .line 88
    iput-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 89
    .line 90
    iget v2, v0, Lׅ/r91;->x:I

    .line 91
    .line 92
    iput v2, p0, Lcom/maxmpz/widget/base/RatingBar;->e:I

    .line 93
    .line 94
    if-eqz v1, :cond_5

    .line 95
    .line 96
    invoke-virtual {v1, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 97
    .line 98
    .line 99
    :cond_5
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->l:I

    .line 100
    .line 101
    iget v2, v0, Lׅ/r91;->y:I

    .line 102
    .line 103
    if-ne v1, v2, :cond_6

    .line 104
    .line 105
    iget-boolean v1, p0, Lcom/maxmpz/widget/base/RatingBar;->s:Z

    .line 106
    .line 107
    iget-boolean v3, v0, Lׅ/r91;->у:Z

    .line 108
    .line 109
    if-eq v1, v3, :cond_8

    .line 110
    .line 111
    :cond_6
    iput v2, p0, Lcom/maxmpz/widget/base/RatingBar;->l:I

    .line 112
    .line 113
    iget-boolean v1, v0, Lׅ/r91;->у:Z

    .line 114
    .line 115
    iput-boolean v1, p0, Lcom/maxmpz/widget/base/RatingBar;->s:Z

    .line 116
    .line 117
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->q:Lׅ/t91;

    .line 118
    .line 119
    if-eqz v1, :cond_7

    .line 120
    .line 121
    iget-object v2, p0, Lcom/maxmpz/widget/base/RatingBar;->n:Lׅ/t91;

    .line 122
    .line 123
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    iget v3, v1, Lׅ/t91;->B:I

    .line 127
    .line 128
    iput v3, v2, Lׅ/t91;->B:I

    .line 129
    .line 130
    iget v3, v1, Lׅ/t91;->А:I

    .line 131
    .line 132
    iput v3, v2, Lׅ/t91;->А:I

    .line 133
    .line 134
    iget v3, v1, Lׅ/t91;->A:F

    .line 135
    .line 136
    iput v3, v2, Lׅ/t91;->A:F

    .line 137
    .line 138
    iget v3, v1, Lׅ/t91;->х:F

    .line 139
    .line 140
    iput v3, v2, Lׅ/t91;->х:F

    .line 141
    .line 142
    iget v1, v1, Lׅ/t91;->Х:F

    .line 143
    .line 144
    iput v1, v2, Lׅ/t91;->Х:F

    .line 145
    .line 146
    :cond_7
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/RatingBar;->e()V

    .line 147
    .line 148
    .line 149
    :cond_8
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->u:F

    .line 150
    .line 151
    iget v2, v0, Lׅ/r91;->K:F

    .line 152
    .line 153
    cmpl-float v1, v1, v2

    .line 154
    .line 155
    if-nez v1, :cond_9

    .line 156
    .line 157
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->t:F

    .line 158
    .line 159
    iget v3, v0, Lׅ/r91;->К:F

    .line 160
    .line 161
    cmpl-float v1, v1, v3

    .line 162
    .line 163
    if-eqz v1, :cond_f

    .line 164
    .line 165
    :cond_9
    iput v2, p0, Lcom/maxmpz/widget/base/RatingBar;->u:F

    .line 166
    .line 167
    iget v0, v0, Lׅ/r91;->К:F

    .line 168
    .line 169
    iput v0, p0, Lcom/maxmpz/widget/base/RatingBar;->t:F

    .line 170
    .line 171
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/base/RatingBar;->q(II)V

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_a
    if-eqz v1, :cond_b

    .line 184
    .line 185
    if-eq v1, v2, :cond_b

    .line 186
    .line 187
    invoke-virtual {v1, v7}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 188
    .line 189
    .line 190
    :cond_b
    if-eqz v3, :cond_c

    .line 191
    .line 192
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 193
    .line 194
    if-eq v3, v0, :cond_c

    .line 195
    .line 196
    invoke-virtual {v3, v7}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 197
    .line 198
    .line 199
    :cond_c
    if-eqz v2, :cond_d

    .line 200
    .line 201
    invoke-virtual {v2, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 202
    .line 203
    .line 204
    :cond_d
    if-eqz v4, :cond_e

    .line 205
    .line 206
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 207
    .line 208
    .line 209
    :cond_e
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 210
    .line 211
    if-eqz v0, :cond_f

    .line 212
    .line 213
    invoke-virtual {v0, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 214
    .line 215
    .line 216
    :cond_f
    :goto_2
    iput-boolean v5, p0, Lׅ/pg;->y:Z

    .line 217
    .line 218
    iput-object v7, p0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 219
    .line 220
    iput-object v7, p0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 221
    .line 222
    iput-object v7, p0, Lcom/maxmpz/widget/base/RatingBar;->r:Lׅ/t91;

    .line 223
    .line 224
    iput-object v7, p0, Lcom/maxmpz/widget/base/RatingBar;->q:Lׅ/t91;

    .line 225
    .line 226
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/pg;->Q(Lׅ/nm1;ZII)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 230
    .line 231
    .line 232
    return-void
.end method

.method public final W0(Lׅ/nm1;F)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/pg;->W0(Lׅ/nm1;F)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/widget/base/RatingBar;->r:Lׅ/t91;

    .line 5
    .line 6
    iget-object p2, p0, Lcom/maxmpz/widget/base/RatingBar;->q:Lׅ/t91;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget v0, p0, Lׅ/pg;->K:F

    .line 13
    .line 14
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->n:Lׅ/t91;

    .line 15
    .line 16
    iget v2, v1, Lׅ/t91;->B:I

    .line 17
    .line 18
    iget v3, p2, Lׅ/t91;->B:I

    .line 19
    .line 20
    invoke-static {v2, v3, v0}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p1, Lׅ/t91;->B:I

    .line 25
    .line 26
    iget v0, p0, Lׅ/pg;->K:F

    .line 27
    .line 28
    iget v2, v1, Lׅ/t91;->А:I

    .line 29
    .line 30
    iget v3, p2, Lׅ/t91;->А:I

    .line 31
    .line 32
    invoke-static {v2, v3, v0}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput v0, p1, Lׅ/t91;->А:I

    .line 37
    .line 38
    iget v0, p0, Lׅ/pg;->K:F

    .line 39
    .line 40
    iget v2, v1, Lׅ/t91;->A:F

    .line 41
    .line 42
    iget v3, p2, Lׅ/t91;->A:F

    .line 43
    .line 44
    invoke-static {v0, v2, v3}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iput v0, p1, Lׅ/t91;->A:F

    .line 49
    .line 50
    iget v0, p0, Lׅ/pg;->K:F

    .line 51
    .line 52
    iget v2, v1, Lׅ/t91;->х:F

    .line 53
    .line 54
    iget v3, p2, Lׅ/t91;->х:F

    .line 55
    .line 56
    invoke-static {v0, v2, v3}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    iput v0, p1, Lׅ/t91;->х:F

    .line 61
    .line 62
    iget v0, p0, Lׅ/pg;->K:F

    .line 63
    .line 64
    iget v1, v1, Lׅ/t91;->Х:F

    .line 65
    .line 66
    iget p2, p2, Lׅ/t91;->Х:F

    .line 67
    .line 68
    invoke-static {v0, v1, p2}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    iput p2, p1, Lׅ/t91;->Х:F

    .line 73
    .line 74
    :cond_0
    return-void
.end method

.method public final b(Landroid/graphics/drawable/Drawable;ILandroid/graphics/drawable/Drawable;ILׅ/r91;Z[I)Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    sget-object v0, Lׅ/ox0;->В:Lׅ/bg;

    .line 2
    .line 3
    if-eq p3, v0, :cond_5

    .line 4
    .line 5
    if-eqz p3, :cond_5

    .line 6
    .line 7
    iget-object v0, p5, Lׅ/r91;->B:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->o:Landroid/content/res/ColorStateList;

    .line 13
    .line 14
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->o:Landroid/content/res/ColorStateList;

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    if-ne p2, p4, :cond_1

    .line 19
    .line 20
    goto :goto_3

    .line 21
    :cond_1
    if-eqz v0, :cond_4

    .line 22
    .line 23
    if-eqz p6, :cond_2

    .line 24
    .line 25
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    if-ne p3, p1, :cond_3

    .line 30
    .line 31
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object p4

    .line 39
    invoke-virtual {p3, p4}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    :cond_3
    :goto_1
    iget-object p4, p5, Lׅ/r91;->B:Landroid/content/res/ColorStateList;

    .line 48
    .line 49
    invoke-virtual {p3, p4}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 50
    .line 51
    .line 52
    const/4 p4, -0x1

    .line 53
    :cond_4
    if-eq p4, p2, :cond_7

    .line 54
    .line 55
    invoke-virtual {p3, p7}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 56
    .line 57
    .line 58
    invoke-static {p3}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p3, p2}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p3, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 72
    .line 73
    .line 74
    return-object p3

    .line 75
    :cond_5
    iget-object p2, p5, Lׅ/r91;->B:Landroid/content/res/ColorStateList;

    .line 76
    .line 77
    if-eqz p2, :cond_7

    .line 78
    .line 79
    iget-object p3, p0, Lcom/maxmpz/widget/base/RatingBar;->o:Landroid/content/res/ColorStateList;

    .line 80
    .line 81
    if-eq p2, p3, :cond_7

    .line 82
    .line 83
    if-eqz p6, :cond_6

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    goto :goto_2

    .line 90
    :cond_6
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    invoke-virtual {p2, p3}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 107
    .line 108
    .line 109
    :goto_2
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p5, Lׅ/r91;->B:Landroid/content/res/ColorStateList;

    .line 117
    .line 118
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2, p7}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 122
    .line 123
    .line 124
    invoke-static {p2}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 128
    .line 129
    .line 130
    return-object p2

    .line 131
    :cond_7
    :goto_3
    const/4 p1, 0x0

    .line 132
    return-object p1
.end method

.method public final c()Lׅ/og;
    .locals 2

    .line 1
    new-instance v0, Lׅ/r91;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/pg;->A:Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    iput-object v1, v0, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->o:Landroid/content/res/ColorStateList;

    .line 11
    .line 12
    iput-object v1, v0, Lׅ/r91;->B:Landroid/content/res/ColorStateList;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    iput-object v1, v0, Lׅ/r91;->А:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->c:I

    .line 19
    .line 20
    iput v1, v0, Lׅ/r91;->A:I

    .line 21
    .line 22
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    iput-object v1, v0, Lׅ/r91;->х:Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->b:I

    .line 27
    .line 28
    iput v1, v0, Lׅ/r91;->Х:I

    .line 29
    .line 30
    iget-object v1, p0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    iput-object v1, v0, Lׅ/r91;->X:Landroid/graphics/drawable/Drawable;

    .line 33
    .line 34
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->e:I

    .line 35
    .line 36
    iput v1, v0, Lׅ/r91;->x:I

    .line 37
    .line 38
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->l:I

    .line 39
    .line 40
    iput v1, v0, Lׅ/r91;->y:I

    .line 41
    .line 42
    iget-boolean v1, p0, Lcom/maxmpz/widget/base/RatingBar;->s:Z

    .line 43
    .line 44
    iput-boolean v1, v0, Lׅ/r91;->у:Z

    .line 45
    .line 46
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->u:F

    .line 47
    .line 48
    iput v1, v0, Lׅ/r91;->K:F

    .line 49
    .line 50
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->t:F

    .line 51
    .line 52
    iput v1, v0, Lׅ/r91;->К:F

    .line 53
    .line 54
    return-object v0
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 70
    .line 71
    .line 72
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 73
    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 87
    .line 88
    .line 89
    :cond_4
    return-void
.end method

.method public final e()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->l:I

    .line 6
    .line 7
    iget-object v2, p0, Lcom/maxmpz/widget/base/RatingBar;->n:Lׅ/t91;

    .line 8
    .line 9
    iget-boolean v3, p0, Lcom/maxmpz/widget/base/RatingBar;->s:Z

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/maxmpz/widget/base/RatingBar;->f(IILׅ/t91;Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final f(IILׅ/t91;Z)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x5

    .line 4
    if-eqz p4, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    iget v4, p0, Lcom/maxmpz/widget/base/RatingBar;->j:F

    .line 11
    .line 12
    iget v5, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 13
    .line 14
    int-to-float v5, v5

    .line 15
    mul-float v4, v4, v5

    .line 16
    .line 17
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    add-int/2addr v4, v3

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    add-int/2addr v3, v4

    .line 27
    if-eq p2, v0, :cond_1

    .line 28
    .line 29
    if-eq p2, v2, :cond_0

    .line 30
    .line 31
    iput v1, p3, Lׅ/t91;->B:I

    .line 32
    .line 33
    iput v3, p3, Lׅ/t91;->А:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sub-int v1, p1, v3

    .line 37
    .line 38
    iput v1, p3, Lׅ/t91;->B:I

    .line 39
    .line 40
    iput p1, p3, Lׅ/t91;->А:I

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    sub-int/2addr v1, v3

    .line 48
    div-int/lit8 v1, v1, 0x2

    .line 49
    .line 50
    iput v1, p3, Lׅ/t91;->B:I

    .line 51
    .line 52
    add-int/2addr v1, v3

    .line 53
    iput v1, p3, Lׅ/t91;->А:I

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iput v1, p3, Lׅ/t91;->B:I

    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    iget v3, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 63
    .line 64
    mul-int/lit8 v3, v3, 0x5

    .line 65
    .line 66
    add-int/2addr v3, v1

    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    add-int/2addr v1, v3

    .line 72
    iput v1, p3, Lׅ/t91;->А:I

    .line 73
    .line 74
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    iget v3, p0, Lcom/maxmpz/widget/base/RatingBar;->j:F

    .line 79
    .line 80
    iget v4, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 81
    .line 82
    int-to-float v4, v4

    .line 83
    mul-float v3, v3, v4

    .line 84
    .line 85
    if-eq p2, v0, :cond_4

    .line 86
    .line 87
    if-eq p2, v2, :cond_3

    .line 88
    .line 89
    int-to-float v4, v1

    .line 90
    iput v4, p3, Lׅ/t91;->Х:F

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    sub-int v4, p1, v4

    .line 98
    .line 99
    iget v5, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 100
    .line 101
    sub-int/2addr v4, v5

    .line 102
    int-to-float v4, v4

    .line 103
    iput v4, p3, Lׅ/t91;->Х:F

    .line 104
    .line 105
    :goto_1
    const/4 v4, 0x0

    .line 106
    goto :goto_2

    .line 107
    :cond_4
    int-to-float v4, v1

    .line 108
    sub-int v5, p1, v1

    .line 109
    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    sub-int/2addr v5, v6

    .line 115
    int-to-float v5, v5

    .line 116
    sub-float/2addr v5, v3

    .line 117
    const/high16 v6, 0x40000000    # 2.0f

    .line 118
    .line 119
    div-float/2addr v5, v6

    .line 120
    add-float/2addr v4, v5

    .line 121
    iput v4, p3, Lׅ/t91;->Х:F

    .line 122
    .line 123
    :goto_2
    if-eqz p4, :cond_7

    .line 124
    .line 125
    if-eq p2, v0, :cond_6

    .line 126
    .line 127
    if-eq p2, v2, :cond_5

    .line 128
    .line 129
    int-to-float p1, v1

    .line 130
    iput p1, p3, Lׅ/t91;->A:F

    .line 131
    .line 132
    add-float/2addr p1, v3

    .line 133
    iput p1, p3, Lׅ/t91;->х:F

    .line 134
    .line 135
    return-void

    .line 136
    :cond_5
    iget p2, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 137
    .line 138
    mul-int/lit8 p2, p2, 0x5

    .line 139
    .line 140
    add-int/2addr p2, v1

    .line 141
    int-to-float p2, p2

    .line 142
    sub-float/2addr p2, v3

    .line 143
    iput p2, p3, Lׅ/t91;->A:F

    .line 144
    .line 145
    int-to-float p1, p1

    .line 146
    iput p1, p3, Lׅ/t91;->х:F

    .line 147
    .line 148
    return-void

    .line 149
    :cond_6
    iput v4, p3, Lׅ/t91;->A:F

    .line 150
    .line 151
    add-float/2addr v4, v3

    .line 152
    iput v4, p3, Lׅ/t91;->х:F

    .line 153
    .line 154
    return-void

    .line 155
    :cond_7
    int-to-float p1, v1

    .line 156
    iput p1, p3, Lׅ/t91;->A:F

    .line 157
    .line 158
    iget p1, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 159
    .line 160
    mul-int/lit8 p1, p1, 0x5

    .line 161
    .line 162
    add-int/2addr p1, v1

    .line 163
    int-to-float p1, p1

    .line 164
    iput p1, p3, Lׅ/t91;->х:F

    .line 165
    .line 166
    return-void
.end method

.method public final g(FZ)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 2
    .line 3
    if-lez v0, :cond_9

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    sub-float/2addr p1, v0

    .line 11
    const/high16 v0, 0x3f000000    # 0.5f

    .line 12
    .line 13
    add-float/2addr p1, v0

    .line 14
    float-to-int p1, p1

    .line 15
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->l:I

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x5

    .line 19
    const/4 v3, 0x1

    .line 20
    if-eq v0, v3, :cond_2

    .line 21
    .line 22
    if-eq v0, v2, :cond_1

    .line 23
    .line 24
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 25
    .line 26
    div-int v4, p1, v0

    .line 27
    .line 28
    add-int/2addr v4, v3

    .line 29
    div-int/lit8 v0, v0, 0x2

    .line 30
    .line 31
    if-ge p1, v0, :cond_0

    .line 32
    .line 33
    :goto_0
    const/4 p1, 0x1

    .line 34
    goto :goto_2

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 38
    .line 39
    div-int v4, p1, v0

    .line 40
    .line 41
    rsub-int/lit8 v4, v4, 0x5

    .line 42
    .line 43
    mul-int/lit8 v5, v0, 0x5

    .line 44
    .line 45
    div-int/lit8 v0, v0, 0x2

    .line 46
    .line 47
    sub-int/2addr v5, v0

    .line 48
    if-le p1, v5, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    sub-int/2addr v0, v4

    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    sub-int/2addr v0, v4

    .line 65
    int-to-float v0, v0

    .line 66
    const/high16 v4, 0x40000000    # 2.0f

    .line 67
    .line 68
    div-float/2addr v0, v4

    .line 69
    iget v5, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 70
    .line 71
    mul-int/lit8 v6, v5, 0x5

    .line 72
    .line 73
    int-to-float v6, v6

    .line 74
    div-float/2addr v6, v4

    .line 75
    sub-float/2addr v0, v6

    .line 76
    int-to-float p1, p1

    .line 77
    sub-float v6, p1, v0

    .line 78
    .line 79
    int-to-float v5, v5

    .line 80
    div-float/2addr v6, v5

    .line 81
    float-to-double v5, v6

    .line 82
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 83
    .line 84
    .line 85
    move-result-wide v5

    .line 86
    double-to-int v5, v5

    .line 87
    cmpl-float v6, p1, v0

    .line 88
    .line 89
    if-lez v6, :cond_3

    .line 90
    .line 91
    iget v6, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 92
    .line 93
    int-to-float v6, v6

    .line 94
    div-float/2addr v6, v4

    .line 95
    add-float/2addr v6, v0

    .line 96
    cmpg-float p1, p1, v6

    .line 97
    .line 98
    if-gez p1, :cond_3

    .line 99
    .line 100
    const/4 p1, 0x1

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    const/4 p1, 0x0

    .line 103
    :goto_1
    move v4, v5

    .line 104
    :goto_2
    if-gez v4, :cond_4

    .line 105
    .line 106
    const/4 v2, 0x0

    .line 107
    goto :goto_3

    .line 108
    :cond_4
    if-le v4, v2, :cond_5

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_5
    move v2, v4

    .line 112
    :goto_3
    if-ne v2, v3, :cond_7

    .line 113
    .line 114
    if-eqz p2, :cond_6

    .line 115
    .line 116
    if-eqz p1, :cond_8

    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_6
    iget p1, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 120
    .line 121
    if-ne p1, v3, :cond_8

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_7
    if-nez v2, :cond_8

    .line 125
    .line 126
    if-nez p2, :cond_8

    .line 127
    .line 128
    iget p1, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 129
    .line 130
    if-nez p1, :cond_8

    .line 131
    .line 132
    const/4 v1, 0x1

    .line 133
    goto :goto_4

    .line 134
    :cond_8
    move v1, v2

    .line 135
    :goto_4
    iget p1, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 136
    .line 137
    if-eq v1, p1, :cond_9

    .line 138
    .line 139
    iput v1, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 140
    .line 141
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 142
    .line 143
    .line 144
    :cond_9
    return-void
.end method

.method public final h()V
    .locals 10

    .line 1
    const-class v0, Lׅ/b61;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, v0, v1}, Lcom/maxmpz/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lׅ/b61;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 15
    .line 16
    invoke-interface {v0}, Lׅ/yg0;->B()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    const-wide/16 v2, 0x0

    .line 21
    .line 22
    cmp-long v4, v0, v2

    .line 23
    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget v3, p0, Lcom/maxmpz/widget/base/RatingBar;->р:I

    .line 31
    .line 32
    invoke-static {v2, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    iget v7, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    iget v6, p0, Lcom/maxmpz/widget/base/RatingBar;->p:I

    .line 44
    .line 45
    move-object v5, p0

    .line 46
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public final i(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 11
    .line 12
    :cond_0
    iget v2, p0, Lcom/maxmpz/widget/base/RatingBar;->о:I

    .line 13
    .line 14
    if-ne v2, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    iput v2, p0, Lcom/maxmpz/widget/base/RatingBar;->о:I

    .line 21
    .line 22
    :cond_1
    const/4 v1, 0x1

    .line 23
    iput-boolean v1, p0, Lׅ/pg;->y:Z

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {p1, v1, v1, v0, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 27
    .line 28
    .line 29
    if-eqz p2, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    iput-boolean v1, p0, Lׅ/pg;->y:Z

    .line 39
    .line 40
    return-void
.end method

.method public final j(IZ)V
    .locals 1

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x5

    .line 6
    if-le p1, v0, :cond_1

    .line 7
    .line 8
    const/4 p1, 0x5

    .line 9
    :cond_1
    :goto_0
    iput p1, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/RatingBar;->l(I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    iget-object p2, p0, Lcom/maxmpz/widget/base/RatingBar;->i:Lׅ/s91;

    .line 23
    .line 24
    if-eqz p2, :cond_3

    .line 25
    .line 26
    invoke-virtual {p2}, Lׅ/e5;->B()Lׅ/e5;

    .line 27
    .line 28
    .line 29
    :cond_3
    int-to-float p1, p1

    .line 30
    iput p1, p0, Lcom/maxmpz/widget/base/RatingBar;->j:F

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/RatingBar;->e()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final jumpDrawablesToCurrentState()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 23
    .line 24
    .line 25
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 30
    .line 31
    .line 32
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 33
    .line 34
    if-eqz v0, :cond_4

    .line 35
    .line 36
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 37
    .line 38
    .line 39
    :cond_4
    return-void
.end method

.method public final k(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    if-eqz p2, :cond_3

    .line 11
    .line 12
    invoke-virtual {p2, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v0, 0x0

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    :goto_0
    invoke-virtual {p2, p1, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 26
    .line 27
    .line 28
    if-eqz p3, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, Lcom/maxmpz/widget/base/RatingBar;->o:Landroid/content/res/ColorStateList;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 51
    .line 52
    .line 53
    :cond_3
    return-void
.end method

.method public final l(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->i:Lׅ/s91;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/s91;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/s91;-><init>(Lcom/maxmpz/widget/base/RatingBar;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->i:Lׅ/s91;

    .line 11
    .line 12
    new-instance v1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 13
    .line 14
    invoke-direct {v1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, v0, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->j:F

    .line 21
    .line 22
    int-to-float v2, p1

    .line 23
    cmpl-float v1, v1, v2

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-virtual {v0}, Lׅ/e5;->A()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    iget v1, v0, Lׅ/s91;->р:F

    .line 38
    .line 39
    cmpl-float v1, v1, v2

    .line 40
    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    :goto_0
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->j:F

    .line 45
    .line 46
    iput v1, v0, Lׅ/s91;->P:F

    .line 47
    .line 48
    int-to-float p1, p1

    .line 49
    iput p1, v0, Lׅ/s91;->р:F

    .line 50
    .line 51
    sub-float/2addr p1, v1

    .line 52
    const/high16 v1, 0x3f000000    # 0.5f

    .line 53
    .line 54
    add-float/2addr p1, v1

    .line 55
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    float-to-int p1, p1

    .line 60
    iget v1, p0, Lcom/maxmpz/widget/base/RatingBar;->k:I

    .line 61
    .line 62
    mul-int p1, p1, v1

    .line 63
    .line 64
    if-ge p1, v1, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    move v1, p1

    .line 68
    :goto_1
    int-to-long v1, v1

    .line 69
    invoke-virtual {v0, v1, v2}, Lׅ/e5;->X(J)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final l0(Lׅ/nm1;ILandroid/util/AttributeSet;IIILׅ/nm1;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p6

    .line 5
    sget-object v0, Lׅ/m91;->n0:[I

    .line 6
    .line 7
    invoke-virtual {p6, p3, v0, p4, p5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v6, 0x1

    .line 12
    move-object v1, p0

    .line 13
    move-object v3, p1

    .line 14
    move v5, p2

    .line 15
    move-object v4, p7

    .line 16
    invoke-virtual/range {v1 .. v6}, Lׅ/pg;->с(Landroid/content/res/TypedArray;Lׅ/nm1;Lׅ/nm1;II)Lׅ/og;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lׅ/r91;

    .line 21
    .line 22
    iget-object p2, p1, Lׅ/r91;->А:Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    const/4 p3, 0x2

    .line 25
    invoke-static {v2, p2, p3}, Lcom/maxmpz/widget/base/RatingBar;->d(Landroid/content/res/TypedArray;Landroid/graphics/drawable/Drawable;I)Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iput-object p2, p1, Lׅ/r91;->А:Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    const/4 p3, 0x0

    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    sget-object p4, Lׅ/ng;->x:Lׅ/bg;

    .line 35
    .line 36
    if-eq p2, p4, :cond_1

    .line 37
    .line 38
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p2, :cond_0

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p2, 0x0

    .line 50
    :goto_0
    iput p2, p1, Lׅ/r91;->A:I

    .line 51
    .line 52
    :cond_1
    iget-object p2, p1, Lׅ/r91;->х:Landroid/graphics/drawable/Drawable;

    .line 53
    .line 54
    const/4 p4, 0x7

    .line 55
    invoke-static {v2, p2, p4}, Lcom/maxmpz/widget/base/RatingBar;->d(Landroid/content/res/TypedArray;Landroid/graphics/drawable/Drawable;I)Landroid/graphics/drawable/Drawable;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    iput-object p2, p1, Lׅ/r91;->х:Landroid/graphics/drawable/Drawable;

    .line 60
    .line 61
    if-eqz p2, :cond_3

    .line 62
    .line 63
    sget-object p5, Lׅ/ng;->x:Lׅ/bg;

    .line 64
    .line 65
    if-eq p2, p5, :cond_3

    .line 66
    .line 67
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    if-eqz p2, :cond_2

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    const/4 p2, 0x0

    .line 79
    :goto_1
    iput p2, p1, Lׅ/r91;->Х:I

    .line 80
    .line 81
    :cond_3
    const/4 p2, 0x4

    .line 82
    invoke-virtual {v2, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 83
    .line 84
    .line 85
    move-result p5

    .line 86
    if-eqz p5, :cond_5

    .line 87
    .line 88
    sget p5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 89
    .line 90
    const/16 p7, 0x17

    .line 91
    .line 92
    if-lt p5, p7, :cond_4

    .line 93
    .line 94
    invoke-virtual {v2, p2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    goto :goto_2

    .line 99
    :cond_4
    invoke-static {p2, p6, v2}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    :goto_2
    iput-object p2, p1, Lׅ/r91;->B:Landroid/content/res/ColorStateList;

    .line 104
    .line 105
    :cond_5
    const/4 p2, 0x3

    .line 106
    invoke-virtual {v2, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 107
    .line 108
    .line 109
    move-result p5

    .line 110
    if-eqz p5, :cond_7

    .line 111
    .line 112
    invoke-virtual {v2, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    iput-object p2, p1, Lׅ/r91;->X:Landroid/graphics/drawable/Drawable;

    .line 117
    .line 118
    if-eqz p2, :cond_7

    .line 119
    .line 120
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 121
    .line 122
    .line 123
    instance-of p5, p2, Landroid/graphics/drawable/RippleDrawable;

    .line 124
    .line 125
    if-eqz p5, :cond_6

    .line 126
    .line 127
    move-object p5, p2

    .line 128
    check-cast p5, Landroid/graphics/drawable/RippleDrawable;

    .line 129
    .line 130
    invoke-static {p5}, Lcom/maxmpz/utils/AUtils;->В(Landroid/graphics/drawable/RippleDrawable;)V

    .line 131
    .line 132
    .line 133
    :cond_6
    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    iput p2, p1, Lׅ/r91;->x:I

    .line 138
    .line 139
    :cond_7
    iget p2, v1, Lcom/maxmpz/widget/base/RatingBar;->l:I

    .line 140
    .line 141
    invoke-virtual {v2, p3, p2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    and-int/2addr p2, p4

    .line 146
    iput p2, p1, Lׅ/r91;->y:I

    .line 147
    .line 148
    const/16 p2, 0x8

    .line 149
    .line 150
    const/4 p3, 0x1

    .line 151
    invoke-virtual {v2, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 152
    .line 153
    .line 154
    move-result p2

    .line 155
    iput-boolean p2, p1, Lׅ/r91;->у:Z

    .line 156
    .line 157
    const/4 p2, 0x5

    .line 158
    const/high16 p4, -0x40800000    # -1.0f

    .line 159
    .line 160
    invoke-virtual {v2, p2, p3, p3, p4}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    iput p2, p1, Lׅ/r91;->K:F

    .line 165
    .line 166
    const/4 p2, 0x6

    .line 167
    invoke-virtual {v2, p2, p3, p3, p4}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 168
    .line 169
    .line 170
    move-result p2

    .line 171
    iput p2, p1, Lׅ/r91;->К:F

    .line 172
    .line 173
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 174
    .line 175
    .line 176
    return-void
.end method

.method public final n(IZ)V
    .locals 0

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/base/RatingBar;->j(IZ)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/base/RatingBar;->j(IZ)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-virtual {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final o()Lׅ/og;
    .locals 1

    .line 1
    new-instance v0, Lׅ/r91;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->i:Lׅ/s91;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-super/range {p0 .. p1}, Lׅ/pg;->onDraw(Landroid/graphics/Canvas;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 13
    .line 14
    .line 15
    iget-object v3, v0, Lׅ/pg;->B:Lׅ/og;

    .line 16
    .line 17
    check-cast v3, Lׅ/r91;

    .line 18
    .line 19
    iget-object v4, v0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    iget-object v5, v0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    iget-object v6, v0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    iget-object v7, v0, Lcom/maxmpz/widget/base/RatingBar;->n:Lׅ/t91;

    .line 26
    .line 27
    const/4 v8, 0x1

    .line 28
    const/16 v9, 0xff

    .line 29
    .line 30
    const/4 v10, 0x0

    .line 31
    if-eqz v3, :cond_4

    .line 32
    .line 33
    iput-boolean v8, v0, Lׅ/pg;->y:Z

    .line 34
    .line 35
    iget-object v11, v0, Lcom/maxmpz/widget/base/RatingBar;->r:Lׅ/t91;

    .line 36
    .line 37
    if-eqz v11, :cond_0

    .line 38
    .line 39
    move-object v7, v11

    .line 40
    :cond_0
    const/high16 v11, 0x437f0000    # 255.0f

    .line 41
    .line 42
    iget v12, v0, Lׅ/pg;->K:F

    .line 43
    .line 44
    mul-float v12, v12, v11

    .line 45
    .line 46
    const/high16 v11, 0x3f000000    # 0.5f

    .line 47
    .line 48
    add-float/2addr v12, v11

    .line 49
    float-to-int v11, v12

    .line 50
    rsub-int v12, v11, 0xff

    .line 51
    .line 52
    iget-object v13, v3, Lׅ/r91;->X:Landroid/graphics/drawable/Drawable;

    .line 53
    .line 54
    iget v14, v3, Lׅ/r91;->x:I

    .line 55
    .line 56
    iget v15, v0, Lcom/maxmpz/widget/base/RatingBar;->e:I

    .line 57
    .line 58
    if-ne v14, v15, :cond_1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    if-eqz v13, :cond_2

    .line 62
    .line 63
    iget v9, v7, Lׅ/t91;->B:I

    .line 64
    .line 65
    iget v14, v7, Lׅ/t91;->А:I

    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 68
    .line 69
    .line 70
    move-result v15

    .line 71
    invoke-virtual {v13, v9, v10, v14, v15}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v13, v11}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v13, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    move v9, v12

    .line 81
    :goto_0
    if-eqz v6, :cond_3

    .line 82
    .line 83
    invoke-virtual {v6, v9}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 84
    .line 85
    .line 86
    :cond_3
    iput-boolean v10, v0, Lׅ/pg;->y:Z

    .line 87
    .line 88
    move v9, v12

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    const/4 v11, 0x0

    .line 91
    :goto_1
    if-eqz v6, :cond_5

    .line 92
    .line 93
    iput-boolean v8, v0, Lׅ/pg;->y:Z

    .line 94
    .line 95
    iget v12, v7, Lׅ/t91;->B:I

    .line 96
    .line 97
    iget v13, v7, Lׅ/t91;->А:I

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 100
    .line 101
    .line 102
    move-result v14

    .line 103
    invoke-virtual {v6, v12, v10, v13, v14}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 104
    .line 105
    .line 106
    iput-boolean v10, v0, Lׅ/pg;->y:Z

    .line 107
    .line 108
    invoke-virtual {v6, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 109
    .line 110
    .line 111
    :cond_5
    if-eqz v4, :cond_d

    .line 112
    .line 113
    iget v6, v0, Lcom/maxmpz/widget/base/RatingBar;->о:I

    .line 114
    .line 115
    sub-int/2addr v2, v6

    .line 116
    div-int/lit8 v2, v2, 0x2

    .line 117
    .line 118
    iget v6, v0, Lcom/maxmpz/widget/base/RatingBar;->l:I

    .line 119
    .line 120
    const/4 v12, 0x5

    .line 121
    if-eq v6, v12, :cond_6

    .line 122
    .line 123
    iget v6, v0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    iget v6, v0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 127
    .line 128
    neg-int v6, v6

    .line 129
    :goto_2
    iget v13, v7, Lׅ/t91;->A:F

    .line 130
    .line 131
    iget v14, v7, Lׅ/t91;->х:F

    .line 132
    .line 133
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 134
    .line 135
    .line 136
    move-result v15

    .line 137
    int-to-float v15, v15

    .line 138
    const/4 v12, 0x0

    .line 139
    invoke-virtual {v1, v13, v12, v14, v15}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 140
    .line 141
    .line 142
    iget v7, v7, Lׅ/t91;->Х:F

    .line 143
    .line 144
    int-to-float v2, v2

    .line 145
    invoke-virtual {v1, v7, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 146
    .line 147
    .line 148
    if-eqz v3, :cond_b

    .line 149
    .line 150
    iget-object v2, v0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 151
    .line 152
    iget-object v3, v0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 153
    .line 154
    if-eqz v2, :cond_b

    .line 155
    .line 156
    iput-boolean v8, v0, Lׅ/pg;->y:Z

    .line 157
    .line 158
    invoke-virtual {v2, v11}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v4, v9}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 162
    .line 163
    .line 164
    if-eqz v3, :cond_7

    .line 165
    .line 166
    invoke-virtual {v3, v11}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 167
    .line 168
    .line 169
    :cond_7
    if-eqz v5, :cond_8

    .line 170
    .line 171
    invoke-virtual {v5, v9}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 172
    .line 173
    .line 174
    :cond_8
    iput-boolean v10, v0, Lׅ/pg;->y:Z

    .line 175
    .line 176
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 177
    .line 178
    .line 179
    const/4 v7, 0x0

    .line 180
    :goto_3
    iget v8, v0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 181
    .line 182
    if-ge v7, v8, :cond_9

    .line 183
    .line 184
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 185
    .line 186
    .line 187
    int-to-float v8, v6

    .line 188
    invoke-virtual {v1, v8, v12}, Landroid/graphics/Canvas;->translate(FF)V

    .line 189
    .line 190
    .line 191
    add-int/lit8 v7, v7, 0x1

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_9
    if-eqz v3, :cond_a

    .line 195
    .line 196
    :goto_4
    const/4 v2, 0x5

    .line 197
    if-ge v8, v2, :cond_a

    .line 198
    .line 199
    invoke-virtual {v3, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 200
    .line 201
    .line 202
    int-to-float v2, v6

    .line 203
    invoke-virtual {v1, v2, v12}, Landroid/graphics/Canvas;->translate(FF)V

    .line 204
    .line 205
    .line 206
    add-int/lit8 v8, v8, 0x1

    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_a
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 210
    .line 211
    .line 212
    :cond_b
    :goto_5
    iget v2, v0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 213
    .line 214
    if-ge v10, v2, :cond_c

    .line 215
    .line 216
    invoke-virtual {v4, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 217
    .line 218
    .line 219
    int-to-float v2, v6

    .line 220
    invoke-virtual {v1, v2, v12}, Landroid/graphics/Canvas;->translate(FF)V

    .line 221
    .line 222
    .line 223
    add-int/lit8 v10, v10, 0x1

    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_c
    if-eqz v5, :cond_d

    .line 227
    .line 228
    const/4 v3, 0x5

    .line 229
    :goto_6
    if-ge v2, v3, :cond_d

    .line 230
    .line 231
    invoke-virtual {v5, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 232
    .line 233
    .line 234
    int-to-float v4, v6

    .line 235
    invoke-virtual {v1, v4, v12}, Landroid/graphics/Canvas;->translate(FF)V

    .line 236
    .line 237
    .line 238
    add-int/lit8 v2, v2, 0x1

    .line 239
    .line 240
    goto :goto_6

    .line 241
    :cond_d
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 242
    .line 243
    .line 244
    return-void
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    const/16 v0, 0x17

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x3e

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x42

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    const/16 v0, 0xa0

    .line 14
    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    add-int/2addr v0, v1

    .line 22
    const/4 v2, 0x5

    .line 23
    if-le v0, v2, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    :cond_1
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/base/RatingBar;->j(IZ)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/RatingBar;->h()V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    return p1
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p3, p1, Lׅ/pg;->B:Lׅ/og;

    .line 6
    .line 7
    instance-of p5, p3, Lׅ/r91;

    .line 8
    .line 9
    if-eqz p5, :cond_0

    .line 10
    .line 11
    check-cast p3, Lׅ/r91;

    .line 12
    .line 13
    iget-object p5, p1, Lcom/maxmpz/widget/base/RatingBar;->q:Lׅ/t91;

    .line 14
    .line 15
    if-eqz p5, :cond_0

    .line 16
    .line 17
    sub-int/2addr p4, p2

    .line 18
    iget p2, p3, Lׅ/r91;->y:I

    .line 19
    .line 20
    iget-boolean p3, p3, Lׅ/r91;->у:Z

    .line 21
    .line 22
    invoke-virtual {p0, p4, p2, p5, p3}, Lcom/maxmpz/widget/base/RatingBar;->f(IILׅ/t91;Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    add-int/2addr v2, v0

    .line 19
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget v3, p0, Lcom/maxmpz/widget/base/RatingBar;->O:I

    .line 24
    .line 25
    if-lez v3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    :goto_0
    iget v4, p0, Lcom/maxmpz/widget/base/RatingBar;->о:I

    .line 33
    .line 34
    if-lez v4, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    :goto_1
    mul-int/lit8 v3, v3, 0x5

    .line 42
    .line 43
    add-int/2addr v1, v3

    .line 44
    add-int/2addr v2, v4

    .line 45
    :cond_2
    const/4 v0, 0x0

    .line 46
    invoke-static {v1, p1, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    invoke-static {v2, p2, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/pg;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    if-ne p1, p3, :cond_1

    .line 5
    .line 6
    if-eq p2, p4, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    return-void

    .line 10
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/RatingBar;->e()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/base/RatingBar;->q(II)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_c

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    sget-object v2, Lׅ/mm1;->К:[I

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    if-eqz v0, :cond_9

    .line 24
    .line 25
    if-eq v0, v3, :cond_4

    .line 26
    .line 27
    const/4 v4, 0x2

    .line 28
    if-eq v0, v4, :cond_1

    .line 29
    .line 30
    const/4 v4, 0x3

    .line 31
    if-eq v0, v4, :cond_4

    .line 32
    .line 33
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1

    .line 38
    :cond_1
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->f:I

    .line 39
    .line 40
    if-ne v0, v3, :cond_2

    .line 41
    .line 42
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->g:F

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    sub-float/2addr v0, v1

    .line 49
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    mul-int/lit8 v1, v1, 0x2

    .line 66
    .line 67
    int-to-float v1, v1

    .line 68
    cmpl-float v0, v0, v1

    .line 69
    .line 70
    if-lez v0, :cond_2

    .line 71
    .line 72
    iput v4, p0, Lcom/maxmpz/widget/base/RatingBar;->f:I

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->cancelLongPress()V

    .line 75
    .line 76
    .line 77
    :cond_2
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->f:I

    .line 78
    .line 79
    if-ne v0, v4, :cond_3

    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    invoke-virtual {p0, p1, v3}, Lcom/maxmpz/widget/base/RatingBar;->g(FZ)V

    .line 86
    .line 87
    .line 88
    :cond_3
    return v3

    .line 89
    :cond_4
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->m:Lׅ/bn1;

    .line 90
    .line 91
    if-eqz v0, :cond_5

    .line 92
    .line 93
    check-cast v0, Lcom/maxmpz/widget/list/PowerList;

    .line 94
    .line 95
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 96
    .line 97
    invoke-interface {v0, p1, v1}, Lׅ/x61;->A(Landroid/view/MotionEvent;Z)V

    .line 98
    .line 99
    .line 100
    :cond_5
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->f:I

    .line 101
    .line 102
    if-eqz v0, :cond_8

    .line 103
    .line 104
    if-ne v0, v3, :cond_6

    .line 105
    .line 106
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/base/RatingBar;->g(FZ)V

    .line 111
    .line 112
    .line 113
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    invoke-virtual {p0, v0, v4}, Lcom/maxmpz/widget/base/RatingBar;->drawableHotspotChanged(FF)V

    .line 122
    .line 123
    .line 124
    invoke-super {p0, v1}, Landroid/view/View;->setPressed(Z)V

    .line 125
    .line 126
    .line 127
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->h:I

    .line 128
    .line 129
    iget v4, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 130
    .line 131
    if-eq v0, v4, :cond_7

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/RatingBar;->h()V

    .line 134
    .line 135
    .line 136
    :cond_7
    iput v1, p0, Lcom/maxmpz/widget/base/RatingBar;->f:I

    .line 137
    .line 138
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 139
    .line 140
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/RatingBar;->l(I)V

    .line 145
    .line 146
    .line 147
    invoke-static {p0}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    if-eqz v0, :cond_8

    .line 152
    .line 153
    check-cast v0, Lׅ/rm1;

    .line 154
    .line 155
    aput v1, v2, v1

    .line 156
    .line 157
    aput v1, v2, v3

    .line 158
    .line 159
    const v1, 0x3e4ccccd    # 0.2f

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, p0, v2, v1}, Lׅ/rm1;->К(Landroid/view/View;[IF)Z

    .line 163
    .line 164
    .line 165
    :cond_8
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 166
    .line 167
    .line 168
    return v3

    .line 169
    :cond_9
    const-class v0, Lׅ/bn1;

    .line 170
    .line 171
    const/4 v4, 0x0

    .line 172
    invoke-static {p0, v0, v4}, Lcom/maxmpz/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    check-cast v0, Lׅ/bn1;

    .line 177
    .line 178
    iput-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->m:Lׅ/bn1;

    .line 179
    .line 180
    if-eqz v0, :cond_a

    .line 181
    .line 182
    check-cast v0, Lcom/maxmpz/widget/list/PowerList;

    .line 183
    .line 184
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 185
    .line 186
    invoke-interface {v0, p1, v3}, Lׅ/x61;->A(Landroid/view/MotionEvent;Z)V

    .line 187
    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_a
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-interface {v0, v3}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 195
    .line 196
    .line 197
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    invoke-virtual {p0, v0, v4}, Lcom/maxmpz/widget/base/RatingBar;->drawableHotspotChanged(FF)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, v3}, Lcom/maxmpz/widget/base/RatingBar;->setPressed(Z)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    iput v0, p0, Lcom/maxmpz/widget/base/RatingBar;->g:F

    .line 216
    .line 217
    iput v3, p0, Lcom/maxmpz/widget/base/RatingBar;->f:I

    .line 218
    .line 219
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 220
    .line 221
    iput v0, p0, Lcom/maxmpz/widget/base/RatingBar;->h:I

    .line 222
    .line 223
    const/4 v0, 0x5

    .line 224
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/RatingBar;->l(I)V

    .line 225
    .line 226
    .line 227
    invoke-static {p0}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    if-eqz v0, :cond_b

    .line 232
    .line 233
    check-cast v0, Lׅ/rm1;

    .line 234
    .line 235
    const v4, 0x7f0d0403

    .line 236
    .line 237
    .line 238
    aput v4, v2, v1

    .line 239
    .line 240
    aput v1, v2, v3

    .line 241
    .line 242
    const v1, 0x3ee66666    # 0.45f

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, p0, v2, v1}, Lׅ/rm1;->К(Landroid/view/View;[IF)Z

    .line 246
    .line 247
    .line 248
    :cond_b
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 249
    .line 250
    .line 251
    return v3

    .line 252
    :cond_c
    :goto_1
    return v1
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public final performLongClick()Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x5

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput v2, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 11
    .line 12
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 13
    .line 14
    .line 15
    invoke-static {p0, v1}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x3

    .line 19
    iput v0, p0, Lcom/maxmpz/widget/base/RatingBar;->f:I

    .line 20
    .line 21
    invoke-super {p0, v1}, Landroid/view/View;->setPressed(Z)V

    .line 22
    .line 23
    .line 24
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->О:I

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/RatingBar;->l(I)V

    .line 32
    .line 33
    .line 34
    invoke-static {p0}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    check-cast v0, Lׅ/rm1;

    .line 41
    .line 42
    sget-object v3, Lׅ/mm1;->К:[I

    .line 43
    .line 44
    aput v1, v3, v1

    .line 45
    .line 46
    aput v1, v3, v2

    .line 47
    .line 48
    const v1, 0x3e4ccccd    # 0.2f

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p0, v3, v1}, Lׅ/rm1;->К(Landroid/view/View;[IF)Z

    .line 52
    .line 53
    .line 54
    :cond_1
    invoke-super {p0}, Landroid/view/View;->performLongClick()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    return v0
.end method

.method public final q(II)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/RatingBar;->u:F

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    cmpl-float v2, v0, v1

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    int-to-float p1, p1

    .line 10
    mul-float v0, v0, p1

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->setPivotX(F)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget p1, p0, Lcom/maxmpz/widget/base/RatingBar;->t:F

    .line 16
    .line 17
    cmpl-float v0, p1, v1

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    int-to-float p2, p2

    .line 22
    mul-float p1, p1, p2

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroid/view/View;->setPivotY(F)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final setPressed(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    invoke-super {p0, p1}, Landroid/view/View;->setPressed(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    sget-object v0, Lׅ/ng;->x:Lׅ/bg;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->C:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->С:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->с:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->a:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/maxmpz/widget/base/RatingBar;->d:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    if-eq p1, v0, :cond_1

    .line 24
    .line 25
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    :cond_1
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_2
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public final о(Lׅ/og;Lׅ/og;)V
    .locals 1

    .line 1
    iget-object v0, p2, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object v0, p1, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    check-cast p1, Lׅ/r91;

    .line 6
    .line 7
    check-cast p2, Lׅ/r91;

    .line 8
    .line 9
    iget-object v0, p2, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    iput-object v0, p1, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    iget-object v0, p2, Lׅ/r91;->B:Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    iput-object v0, p1, Lׅ/r91;->B:Landroid/content/res/ColorStateList;

    .line 16
    .line 17
    iget-object v0, p2, Lׅ/r91;->А:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    iput-object v0, p1, Lׅ/r91;->А:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    iget v0, p2, Lׅ/r91;->A:I

    .line 22
    .line 23
    iput v0, p1, Lׅ/r91;->A:I

    .line 24
    .line 25
    iget-object v0, p2, Lׅ/r91;->х:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    iput-object v0, p1, Lׅ/r91;->х:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    iget v0, p2, Lׅ/r91;->Х:I

    .line 30
    .line 31
    iput v0, p1, Lׅ/r91;->Х:I

    .line 32
    .line 33
    iget-object v0, p2, Lׅ/r91;->X:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    iput-object v0, p1, Lׅ/r91;->X:Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    iget v0, p2, Lׅ/r91;->x:I

    .line 38
    .line 39
    iput v0, p1, Lׅ/r91;->x:I

    .line 40
    .line 41
    iget v0, p2, Lׅ/r91;->y:I

    .line 42
    .line 43
    iput v0, p1, Lׅ/r91;->y:I

    .line 44
    .line 45
    iget-boolean v0, p2, Lׅ/r91;->у:Z

    .line 46
    .line 47
    iput-boolean v0, p1, Lׅ/r91;->у:Z

    .line 48
    .line 49
    iget v0, p2, Lׅ/r91;->K:F

    .line 50
    .line 51
    iput v0, p1, Lׅ/r91;->K:F

    .line 52
    .line 53
    iget p2, p2, Lׅ/r91;->К:F

    .line 54
    .line 55
    iput p2, p1, Lׅ/r91;->К:F

    .line 56
    .line 57
    return-void
.end method
